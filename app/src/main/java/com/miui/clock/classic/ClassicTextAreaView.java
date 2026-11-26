package com.miui.clock.classic;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.core.content.ContextCompat;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.clock.R;
import com.miui.clock.module.ClassicContentStyle;
import com.miui.clock.module.ClockStyleInfo;
import com.miui.clock.module.HealthBean;
import com.miui.clock.module.MiuiClassicClockInfo;
import com.miui.clock.module.MiuiClassicClockInfoBase;
import com.miui.clock.module.WeatherBean;
import com.miui.clock.utils.ClassicClockTimeUtils;
import com.miui.clock.utils.ClockEffectUtils;
import com.miui.clock.utils.ColorUtils;
import com.miui.clock.utils.DateFormatUtils;
import com.miui.clock.utils.DeviceConfig;
import com.miui.clock.utils.FontUtils;
import com.miui.clock.utils.MutiDeviceDimenAdapter;
import com.xiaomi.onetrack.g.d;
import com.xiaomi.onetrack.util.ac;
import java.text.NumberFormat;
import java.util.Locale;
import miuix.pickerwidget.date.Calendar;

@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes.dex */
public class ClassicTextAreaView extends TextView {
    public String dateForeground;
    public boolean isPreview;
    public Calendar mCalendar;
    public MiuiClassicClockInfoBase mClockInfo;
    public Context mContext;
    public int mCurrentLineType;
    public boolean mHasHealthIcon;
    public boolean mHasWeatherIcon;
    public HealthBean mHealthBean;
    public Drawable mHealthIcon;
    public float mIconWH;
    public boolean mNeedIcon;
    public String mPercentSignPlaceholderText;
    public String mPlaceholderText;
    public Drawable mPointIcon;
    public float mPointIconHeight;
    public float mPointIconWidth;
    public Paint mRectPaint;
    public final Runnable mRequestLayoutRunnable;
    public String mTextSlash;
    public WeatherBean mWeatherBean;
    public Drawable mWeatherIcon;
    public float mWeatherIconMargin;
    public float mWeatherIconWH;
    public boolean needDrawRect;
    public int rectHeight;
    public int rectPadding;
    public int rectRadius;
    public int rectWidth;

    public ClassicTextAreaView(Context context) {
        super(context);
        this.dateForeground = "";
        this.isPreview = false;
        this.mRequestLayoutRunnable = new Runnable() { // from class: com.miui.clock.classic.ClassicTextAreaView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ClassicTextAreaView.this.requestLayout();
            }
        };
        init(context);
    }

    public ClassicTextAreaView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.dateForeground = "";
        this.isPreview = false;
        this.mRequestLayoutRunnable = new Runnable() { // from class: com.miui.clock.classic.ClassicTextAreaView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ClassicTextAreaView.this.requestLayout();
            }
        };
        init(context);
    }

    public ClassicTextAreaView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.dateForeground = "";
        this.isPreview = false;
        this.mRequestLayoutRunnable = new Runnable() { // from class: com.miui.clock.classic.ClassicTextAreaView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ClassicTextAreaView.this.requestLayout();
            }
        };
        init(context);
    }

    public final void scheduleRequestLayout() {
        removeCallbacks(this.mRequestLayoutRunnable);
        post(this.mRequestLayoutRunnable);
    }

    public MiuiClassicClockInfoBase getClockInfo() {
        return this.mClockInfo;
    }

    @Override // android.widget.TextView
    public void setTextColor(@ColorInt int i) {
        setDateTextColor(i);
    }

    public void setDateTextColor(int i) {
        MiuiClassicClockInfoBase miuiClassicClockInfoBase;
        if (DeviceConfig.supportBackgroundBlur(this.mContext) && (miuiClassicClockInfoBase = this.mClockInfo) != null && !ClockStyleInfo.isAODType(miuiClassicClockInfoBase.getDisplayType())) {
            super.setTextColor(this.mClockInfo.getDatePrimaryColor(i));
        } else {
            super.setTextColor(i);
        }
    }

    public final void init(Context context) {
        this.mContext = context;
        setMaxLines(1);
        setEllipsize(TextUtils.TruncateAt.END);
        setTextDirection(2);
        setTypeface(FontUtils.getMiSans(380));
        setFontFeatureSettings("ss01");
        Paint paint = new Paint();
        this.mRectPaint = paint;
        paint.setColor(ColorUtils.setAlphaComponent(getPaint().getColor(), 153));
        this.mRectPaint.setStyle(Paint.Style.FILL);
        this.mTextSlash = getResources().getString(R.string.text_slash);
        this.mPlaceholderText = getResources().getString(R.string.no_data_placeholder_string);
        this.mPercentSignPlaceholderText = getResources().getString(R.string.no_data_placeholder_string_with_percent_sign);
    }

    public void onScreenSizeChange() {
        initSetting();
        initPadding();
    }

    public final void initSetting() {
        setTextSize(0, getTextAreaTextSize());
        updateHeight();
        this.mIconWH = getDimenFloat(R.dimen.health_icon_18);
        this.mWeatherIconWH = getDimen(R.dimen.weather_icon_w_h);
        this.mPointIconWidth = getDimen(R.dimen.point_icon_width);
        this.mPointIconHeight = getDimen(R.dimen.point_icon_height);
        this.mWeatherIconMargin = getDimen(R.dimen.weather_icon_margin);
        this.rectWidth = getDimen(R.dimen.text_placeholder_width_small);
        this.rectHeight = getDimen(R.dimen.text_placeholder_height_small);
        this.rectPadding = getDimen(R.dimen.text_placeholder_padding);
        this.rectRadius = getDimen(R.dimen.text_placeholder_radius);
    }

    public float getTextAreaTextSize() {
        MiuiClassicClockInfoBase miuiClassicClockInfoBase = this.mClockInfo;
        if (miuiClassicClockInfoBase != null && !"classic".equals(miuiClassicClockInfoBase.getTemplateId())) {
            return getDimenFloat(R.dimen.classic_plus_classic_max_text_area_text_size);
        }
        return getDimenFloat(R.dimen.classic_text_area_text_size);
    }

    public final void initPadding() {
        if (this.needDrawRect) {
            if (DeviceConfig.isRTL()) {
                setPadding(this.rectWidth, 0, 0, 0);
                return;
            } else {
                setPadding(0, 0, this.rectWidth, 0);
                return;
            }
        }
        setPadding(0, 0, 0, 0);
    }

    public void setCalendar(Calendar calendar) {
        this.mCalendar = calendar;
    }

    public void initData(MiuiClassicClockInfoBase miuiClassicClockInfoBase, int i) {
        this.mClockInfo = miuiClassicClockInfoBase;
        this.mCurrentLineType = i;
        String str = "";
        if (i == 0) {
            setText("");
            this.mNeedIcon = false;
            this.mPointIcon = null;
            this.mWeatherIcon = null;
            this.mHealthIcon = null;
            this.needDrawRect = false;
            this.dateForeground = "";
            setPadding(0, 0, 0, 0);
            updateIconFlags();
            requestLayout();
            invalidate();
            Log.d("ClassicTextAreaView", "classic line1 is None, return!");
            return;
        }
        boolean isHealthType = ClassicContentStyle.Health.isHealthType(i);
        boolean isWeatherType = ClassicContentStyle.Weather.isWeatherType(i);
        this.mNeedIcon = isHealthType;
        if (isHealthType) {
            Drawable drawable = ContextCompat.getDrawable(this.mContext, HealthBean.getHealthIconByType(i));
            this.mHealthIcon = drawable;
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.mHealthIcon.getIntrinsicHeight());
            }
            this.mPointIcon = null;
            this.mWeatherIcon = null;
        } else {
            this.mHealthIcon = null;
            if (isWeatherType && i == 400) {
                Drawable drawable2 = ContextCompat.getDrawable(this.mContext, R.drawable.classic_placeholder_icon);
                this.mWeatherIcon = drawable2;
                if (drawable2 != null) {
                    drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), this.mWeatherIcon.getIntrinsicHeight());
                }
                this.mPointIcon = null;
            } else {
                Drawable drawable3 = ContextCompat.getDrawable(this.mContext, R.drawable.classic_point_icon);
                this.mPointIcon = drawable3;
                if (drawable3 != null) {
                    drawable3.setBounds(0, 0, drawable3.getIntrinsicWidth(), this.mPointIcon.getIntrinsicHeight());
                }
                this.mWeatherIcon = null;
            }
        }
        if (ClassicContentStyle.isNeedPointIcon(this.mCurrentLineType)) {
            Calendar calendar = this.mCalendar;
            Context context = this.mContext;
            str = calendar.format(context, context.getString(R.string.format_week_day_style2));
        }
        this.dateForeground = str;
        int dateColor = miuiClassicClockInfoBase.getDateColor();
        if (dateColor != 0) {
            setDateTextColor(dateColor);
            if (ClockEffectUtils.isGlowType(this.mClockInfo.getClockEffect()) && DeviceConfig.supportAdvanceVisualEffect(this.mContext)) {
                this.mRectPaint.setColor(ColorUtils.setAlphaComponent(dateColor, 255));
            } else if (DeviceConfig.supportBackgroundBlur(this.mContext) && this.mClockInfo.isAutoPrimaryColor()) {
                if (ClockStyleInfo.isAODType(this.mClockInfo.getDisplayType())) {
                    this.mRectPaint.setColor(ColorUtils.setAlphaComponent(dateColor, 153));
                } else {
                    this.mRectPaint.setColor(Color.parseColor("#FF999999"));
                }
            } else {
                this.mRectPaint.setColor(ColorUtils.setAlphaComponent(dateColor, 153));
            }
            Drawable drawable4 = this.mHealthIcon;
            if (drawable4 != null) {
                drawable4.setTint(dateColor);
            }
            Drawable drawable5 = this.mWeatherIcon;
            if (drawable5 != null) {
                drawable5.setTint(this.mRectPaint.getColor());
            }
            Drawable drawable6 = this.mPointIcon;
            if (drawable6 != null) {
                drawable6.setTint(dateColor);
            }
        }
        if (isWeatherType) {
            updateWeather(this.mWeatherBean);
        } else {
            this.needDrawRect = false;
        }
        if (isHealthType) {
            updateHealth(this.mHealthBean);
            setPadding(0, 0, 0, 0);
        }
        if (!isWeatherType && !isHealthType) {
            setPadding(0, 0, 0, 0);
        }
        initSetting();
        updateIconFlags();
    }

    public void onLanguageChanged() {
        Log.d("ClassicTextAreaView", "ClassicTextAreaView onLanguageChanged");
        setTypeface(FontUtils.getMiSans(380));
        initSetting();
    }

    public final void updateHeight() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = getDimen(R.dimen.classic_plus_text_area_height);
        setLayoutParams(layoutParams);
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    public void setClockDarkMode(boolean z) {
        this.mClockInfo.setPrimaryColor(z ? -1 : -16777216);
        initData(this.mClockInfo, this.mCurrentLineType);
    }

    public void initData(int i, int i2) {
        this.isPreview = true;
        MiuiClassicClockInfo miuiClassicClockInfo = new MiuiClassicClockInfo();
        miuiClassicClockInfo.setPrimaryColor(i);
        initData(miuiClassicClockInfo, i2);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            updateTime();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void updateTime() {
        String str = "";
        String string;
        String string2;
        String str2;
        if (getWindowVisibility() == 0 && this.mCalendar != null) {
            boolean equals = Locale.CHINESE.getLanguage().equals(Locale.getDefault().getLanguage());
            this.mCalendar.setTimeInMillis(System.currentTimeMillis());
            int actualRenderStyle = equals ? this.mCurrentLineType : ClassicContentStyle.getActualRenderStyle(this.mCurrentLineType);
            if (actualRenderStyle != 11) {
                if (actualRenderStyle == 103) {
                    String str3 = getResources().getString(R.string.format_chs_month_day, Integer.valueOf(ClassicClockTimeUtils.getMonthOfYearInt(this.mCalendar)), Integer.valueOf(ClassicClockTimeUtils.getDayOfMonthInt(this.mCalendar))) + ClassicClockTimeUtils.getDayOfWeekString(this.mContext, this.mCalendar);
                    String string3 = getResources().getString(R.string.format_month_day_week_desc, this.mCalendar.format(this.mContext, getResources().getString(R.string.format_full_month_of_year)), String.valueOf(ClassicClockTimeUtils.getDayOfMonthInt(this.mCalendar)), this.mCalendar.format(this.mContext, getResources().getString(R.string.format_full_day_of_week)));
                    String solarTerms = ClassicClockTimeUtils.getSolarTerms(this.mContext, this.mCalendar);
                    String lunarCalendarString = ClassicClockTimeUtils.getLunarCalendarString(this.mContext, this.mCalendar);
                    if (!TextUtils.isEmpty(solarTerms)) {
                        string = getResources().getString(R.string.format_lunar_calendar_solar_terms_continuous, lunarCalendarString, solarTerms);
                        lunarCalendarString = lunarCalendarString + ac.b + solarTerms;
                    } else {
                        string = getResources().getString(R.string.format_lunar_calendar_month_day_2, lunarCalendarString);
                    }
                    setText(getResources().getString(R.string.format_lunar_calendar_solar_terms, str3, string));
                    setContentDescription(string3 + lunarCalendarString);
                } else if (actualRenderStyle != 100) {
                    if (actualRenderStyle == 101) {
                        String solarTerms2 = ClassicClockTimeUtils.getSolarTerms(this.mContext, this.mCalendar);
                        String lunarCalendarString2 = ClassicClockTimeUtils.getLunarCalendarString(this.mContext, this.mCalendar);
                        if (!TextUtils.isEmpty(solarTerms2)) {
                            string2 = getResources().getString(R.string.format_lunar_calendar_solar_terms, lunarCalendarString2, solarTerms2);
                            str2 = lunarCalendarString2 + ac.b + solarTerms2;
                        } else {
                            String sexagenaryCycleString = ClassicClockTimeUtils.getSexagenaryCycleString(this.mContext, this.mCalendar);
                            string2 = getResources().getString(R.string.format_lunar_calendar_solar_terms, sexagenaryCycleString, lunarCalendarString2);
                            str2 = sexagenaryCycleString + ac.b + lunarCalendarString2;
                        }
                        setText(string2);
                        setContentDescription(str2);
                    }
                }
                if (ClassicContentStyle.isNeedPointIcon(this.mCurrentLineType)) {
                    str = "";
                } else {
                    Calendar calendar = this.mCalendar;
                    Context context = this.mContext;
                    str = calendar.format(context, context.getString(R.string.format_week_day_style2));
                }
                this.dateForeground = str;
                scheduleRequestLayout();
            }
            setText(this.mCalendar.format(this.mContext, getResources().getString(R.string.format_month_day_week)));
            setContentDescription(getResources().getString(R.string.format_month_day_week_desc, this.mCalendar.format(this.mContext, getResources().getString(R.string.format_full_month_of_year)), String.valueOf(ClassicClockTimeUtils.getDayOfMonthInt(this.mCalendar)), this.mCalendar.format(this.mContext, getResources().getString(R.string.format_full_day_of_week))));
            if (ClassicContentStyle.isNeedPointIcon(this.mCurrentLineType)) {
            }
            this.dateForeground = str;
            scheduleRequestLayout();
        }
    }

    public void updateWeather(WeatherBean weatherBean) {
        this.mWeatherBean = weatherBean;
        this.needDrawRect = false;
        String str = "";
        if (weatherNeedPlaceMsg()) {
            String string = getResources().getString(R.string.weather_no_data);
            switch (this.mCurrentLineType) {
                case 400:
                    setText(getResources().getString(R.string.normal_temperature_format, this.mPlaceholderText, ""));
                    this.needDrawRect = true;
                    setupWeatherIcon(null);
                    str = string;
                    break;
                case d.b /* 401 */:
                    setText(getResources().getString(R.string.aqi_format, this.mPlaceholderText));
                    str = string;
                    break;
                case 402:
                default:
                    setText("");
                    break;
                case 403:
                case d.c /* 404 */:
                    Resources resources = getResources();
                    int i = R.string.sunrise_time_format;
                    Resources resources2 = getResources();
                    int i2 = R.string.format_hour_minute;
                    String str2 = this.mPlaceholderText;
                    setText(resources.getString(i, resources2.getString(i2, str2, str2)));
                    str = string;
                    break;
                case 405:
                    setText(getResources().getString(R.string.uvi_format, this.mPlaceholderText, ""));
                    this.needDrawRect = true;
                    str = string;
                    break;
                case 406:
                    setText(getResources().getString(R.string.somatosensory_temperature_format, this.mPlaceholderText));
                    str = string;
                    break;
                case 407:
                    setText("");
                    this.needDrawRect = true;
                    str = string;
                    break;
                case 408:
                    setText(getResources().getString(R.string.humidity_format, this.mPercentSignPlaceholderText));
                    str = string;
                    break;
            }
            setContentDescription(str);
        } else {
            switch (this.mCurrentLineType) {
                case 400:
                    if (weatherBean.getTemperatureValid()) {
                        String string2 = getResources().getString(R.string.normal_temperature_format, weatherBean.getTemperatureWithoutUnit(), weatherBean.getDescription());
                        setText(string2);
                        setContentDescription(string2);
                        setupWeatherIcon(weatherBean);
                        break;
                    } else {
                        setText(getResources().getString(R.string.normal_temperature_format, this.mPlaceholderText, ""));
                        this.needDrawRect = true;
                        setContentDescription(getResources().getString(R.string.weather_no_data));
                        setupWeatherIcon(null);
                        break;
                    }
                case d.b /* 401 */:
                    if (weatherBean.isAQIDateValid()) {
                        setText(getResources().getString(R.string.aqi_format, weatherBean.getAQILevel()));
                        setContentDescription(getResources().getString(R.string.aqi_format_desc, weatherBean.getAQILevel()));
                        break;
                    } else {
                        setText(getResources().getString(R.string.aqi_format, this.mPlaceholderText));
                        setContentDescription(getResources().getString(R.string.weather_no_data));
                        break;
                    }
                case 402:
                default:
                    setText("");
                    setContentDescription("");
                    break;
                case 403:
                case d.c /* 404 */:
                    int i3 = (this.mCalendar.get(18) * 60) + this.mCalendar.get(20);
                    if (weatherBean.getSunriseMinuteTime() == 0 && weatherBean.getSunsetMinuteTime() == 0 && weatherBean.getSunriseTomorrowMinuteTime() == 0) {
                        Resources resources3 = getResources();
                        int i4 = R.string.sunrise_time_format;
                        Resources resources4 = getResources();
                        int i5 = R.string.format_hour_minute;
                        String str3 = this.mPlaceholderText;
                        setText(resources3.getString(i4, resources4.getString(i5, str3, str3)));
                        setContentDescription(getResources().getString(R.string.weather_no_data));
                        break;
                    } else if (i3 < weatherBean.getSunriseMinuteTime()) {
                        setText(getResources().getString(R.string.sunrise_time_format, weatherBean.getSunriseTimeString()));
                        setContentDescription(getResources().getString(R.string.sunrise_time_format_desc, weatherBean.getSunriseTimeString()));
                        break;
                    } else if (i3 < weatherBean.getSunsetMinuteTime()) {
                        setText(getResources().getString(R.string.sunset_time_format, weatherBean.getSunsetTimeString(DateFormatUtils.is24HourFormat(this.mContext))));
                        setContentDescription(getResources().getString(R.string.sunset_time_format_desc, weatherBean.getSunsetTimeString(DateFormatUtils.is24HourFormat(this.mContext))));
                        break;
                    } else {
                        setText(getResources().getString(R.string.sunrise_time_format, weatherBean.getSunriseTomorrowTimeString()));
                        setContentDescription(getResources().getString(R.string.sunrise_time_format_tomorrow_desc, weatherBean.getSunriseTomorrowTimeString()));
                        break;
                    }
                case 405:
                    setText(getResources().getString(R.string.uvi_format, weatherBean.getUVILevel(), getResources().getString(weatherBean.getUVILevelDescResID())));
                    setContentDescription(getResources().getString(R.string.uvi_format_desc, weatherBean.getUVILevel(), getResources().getString(weatherBean.getUVILevelDescResID())));
                    break;
                case 406:
                    String string3 = getResources().getString(R.string.somatosensory_temperature_format, Integer.toString(weatherBean.getSomatosensoryTemperature()));
                    setText(string3);
                    setContentDescription(string3);
                    break;
                case 407:
                    String string4 = getResources().getString(R.string.wind_format, getResources().getString(weatherBean.getWindDescResIdFull()), weatherBean.getWindStrength());
                    setText(string4);
                    setContentDescription(string4);
                    break;
                case 408:
                    String string5 = getResources().getString(R.string.humidity_format, NumberFormat.getPercentInstance().format(weatherBean.getHumidity() / 100.0f));
                    setText(string5);
                    setContentDescription(string5);
                    break;
            }
        }
        if (this.needDrawRect) {
            if (DeviceConfig.isRTL()) {
                setPadding(this.rectWidth, 0, 0, 0);
            } else {
                setPadding(0, 0, this.rectWidth, 0);
            }
        } else {
            setPadding(0, 0, 0, 0);
        }
        updateIconFlags();
        scheduleRequestLayout();
    }

    public void updateHealth(HealthBean healthBean) {
        String str;
        SpannableString heatherSpannableString;
        this.mHealthBean = healthBean;
        String str2 = this.mPlaceholderText;
        int i = this.mCurrentLineType;
        int i2 = 0;
        String str3 = null;
        if (i == 500) {
            if (hasStepCountData()) {
                i2 = this.mHealthBean.getStepCountNow();
                int stepCountTarget = this.mHealthBean.getStepCountTarget();
                String stepCountNowString = this.mHealthBean.getStepCountNowString();
                str = this.mHealthBean.getStepCountTargetString();
                str3 = getResources().getString(R.string.health_chart_step_count_schedule_format_desc, getResources().getQuantityString(R.plurals.health_chart_step_count_current_schedule_format_desc, i2, stepCountNowString), getResources().getQuantityString(R.plurals.health_chart_step_count_goal_schedule_format_desc, stepCountTarget, str));
                str2 = stepCountNowString;
            } else {
                str = str2;
            }
            heatherSpannableString = getHeatherSpannableString(R.plurals.health_chart_step_count_schedule_format, i2, str2, str);
        } else if (i == 502) {
            if (hasCaloriesData()) {
                i2 = this.mHealthBean.getCaloriesNow();
                int caloriesTarget = this.mHealthBean.getCaloriesTarget();
                String caloriesNowString = this.mHealthBean.getCaloriesNowString();
                str = this.mHealthBean.getCaloriesTargetString();
                str3 = getResources().getString(R.string.health_chart_calories_schedule_format_desc, getResources().getQuantityString(R.plurals.health_chart_calories_burned_schedule_format_desc, i2, caloriesNowString), getResources().getQuantityString(R.plurals.health_chart_calories_goal_schedule_format_desc, caloriesTarget, str));
                str2 = caloriesNowString;
            } else {
                str = str2;
            }
            heatherSpannableString = getHeatherSpannableString(R.plurals.health_chart_calories_schedule_format, i2, str2, str);
        } else if (i == 504) {
            if (hasStandCountData()) {
                i2 = this.mHealthBean.getStandCountNow();
                int standCountTarget = this.mHealthBean.getStandCountTarget();
                String standCountNowString = this.mHealthBean.getStandCountNowString();
                str = this.mHealthBean.getStandCountTargetString();
                str3 = getResources().getString(R.string.health_chart_stand_schedule_format_desc, getResources().getQuantityString(R.plurals.health_chart_stand_count_schedule_format_desc, i2, standCountNowString), getResources().getQuantityString(R.plurals.health_chart_stand_goal_schedule_format_desc, standCountTarget, str));
                str2 = standCountNowString;
            } else {
                str = str2;
            }
            heatherSpannableString = getHeatherSpannableString(R.plurals.health_chart_stand_schedule_format, i2, str2, str);
        } else {
            if (hasSportTimeData()) {
                i2 = this.mHealthBean.getSportTimeNow();
                int sportTimeTarget = this.mHealthBean.getSportTimeTarget();
                String sportTimeNowString = this.mHealthBean.getSportTimeNowString();
                str = this.mHealthBean.getSportTimeTargetString();
                str3 = getResources().getString(R.string.health_chart_sport_time_schedule_format_desc, getResources().getQuantityString(R.plurals.health_chart_sport_time_current_schedule_format_desc, i2, sportTimeNowString), getResources().getQuantityString(R.plurals.health_chart_sport_time_goal_schedule_format_desc, sportTimeTarget, str));
                str2 = sportTimeNowString;
            } else {
                str = str2;
            }
            heatherSpannableString = getHeatherSpannableString(R.plurals.health_chart_sport_time_schedule_format, i2, str2, str);
        }
        Log.d("ClassicTextAreaView", " CurrentLineType=" + this.mCurrentLineType + " num:" + i2 + " now:" + str2 + " target:" + str);
        setText(heatherSpannableString);
        if (str3 == null) {
            str3 = getResources().getString(R.string.health_no_data);
        }
        setContentDescription(str3);
        updateIconFlags();
        scheduleRequestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0065 A[Catch: Exception -> 0x0032, TryCatch #0 {Exception -> 0x0032, blocks: (B:6:0x000e, B:8:0x0029, B:12:0x0035, B:14:0x0039, B:16:0x0041, B:18:0x0049, B:20:0x0051, B:23:0x005f, B:25:0x0065, B:27:0x006f), top: B:5:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006f A[Catch: Exception -> 0x0032, TRY_LEAVE, TryCatch #0 {Exception -> 0x0032, blocks: (B:6:0x000e, B:8:0x0029, B:12:0x0035, B:14:0x0039, B:16:0x0041, B:18:0x0049, B:20:0x0051, B:23:0x005f, B:25:0x0065, B:27:0x006f), top: B:5:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void setupWeatherIcon(WeatherBean weatherBean) {
        boolean z;
        int iconResId;
        if (weatherBean == null) {
            loadWeatherIcon(R.drawable.classic_placeholder_icon, this.mRectPaint.getColor());
            return;
        }
        try {
            int i = (this.mCalendar.get(18) * 60) + this.mCalendar.get(20);
            boolean z2 = true;
            if (i >= weatherBean.getSunriseMinuteTime() && i <= weatherBean.getSunsetMinuteTime()) {
                z = false;
                if (this.mClockInfo != null || !DeviceConfig.supportBackgroundBlur(this.mContext) || !this.mClockInfo.isAutoSecondaryColor() || !this.mClockInfo.isAutoPrimaryColor() || ClockStyleInfo.isAODType(this.mClockInfo.getDisplayType())) {
                    z2 = false;
                }
                iconResId = weatherBean.getIconResId(z, z2);
                if (iconResId == 0) {
                    loadWeatherIcon(iconResId, this.mClockInfo.getPrimaryColor());
                    return;
                } else {
                    loadWeatherIcon(R.drawable.classic_placeholder_icon, this.mRectPaint.getColor());
                    return;
                }
            }
            z = true;
            if (this.mClockInfo != null) {
            }
            z2 = false;
            iconResId = weatherBean.getIconResId(z, z2);
            if (iconResId == 0) {
            }
        } catch (Exception e) {
            Log.e("ClassicTextAreaView", "load weather icon error", e);
            this.mWeatherIcon = null;
        }
    }

    public final void loadWeatherIcon(int i, int i2) {
        Drawable drawable = ContextCompat.getDrawable(this.mContext, i);
        this.mWeatherIcon = drawable;
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.mWeatherIcon.getIntrinsicHeight());
            if (i2 != 0) {
                this.mWeatherIcon.setTint(i2);
            }
        }
    }

    public final void updateIconFlags() {
        boolean z = this.mNeedIcon;
        boolean z2 = false;
        this.mHasHealthIcon = z && this.mHealthIcon != null;
        if (!z && this.mWeatherIcon != null) {
            z2 = true;
        }
        this.mHasWeatherIcon = z2;
    }

    public final SpannableString getHeatherSpannableString(int i, int i2, String str, String str2) {
        int alphaComponent;
        String quantityString = getResources().getQuantityString(i, i2, str, str2);
        int indexOf = quantityString.indexOf(this.mTextSlash);
        int length = quantityString.length();
        SpannableString spannableString = new SpannableString(quantityString);
        if (ClockEffectUtils.isGlowType(this.mClockInfo.getClockEffect()) && DeviceConfig.supportAdvanceVisualEffect(this.mContext)) {
            alphaComponent = this.mClockInfo.getPrimaryColor();
        } else if (DeviceConfig.supportBackgroundBlur(this.mContext) && this.mClockInfo.isAutoPrimaryColor()) {
            alphaComponent = this.mClockInfo.getPrimaryColor();
        } else {
            alphaComponent = ColorUtils.setAlphaComponent(this.mClockInfo.getPrimaryColor(), 153);
        }
        spannableString.setSpan(new ForegroundColorSpan(alphaComponent), indexOf, length, 17);
        return spannableString;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        Drawable drawable;
        TextPaint paint = getPaint();
        float measureText = paint.measureText(getText().toString());
        float measureText2 = paint.measureText(this.dateForeground);
        boolean z = this.mHasHealthIcon;
        float f = TextStyleCategoryInfo.MAX_TEXTSIZE;
        float f2 = (!z || this.mHealthIcon == null) ? 0.0f : this.mIconWH;
        float f3 = (!this.mHasWeatherIcon || this.mWeatherIcon == null) ? 0.0f : this.mWeatherIconWH;
        float f4 = (this.mNeedIcon || this.mPointIcon == null || !ClassicContentStyle.isNeedPointIcon(this.mCurrentLineType)) ? 0.0f : this.mPointIconWidth;
        float f5 = (!this.mHasWeatherIcon || this.mWeatherIcon == null) ? 0.0f : this.mWeatherIconMargin * 2.0f;
        Log.d("ClassicTextAreaView", "textWidth=" + measureText + " dateWidth" + measureText2 + " iconWidth=" + f2 + " pointWidth=" + f4 + " weatherWidth=" + f3 + " iconMarginWidth=" + f5);
        int paddingStart = (int) (measureText2 + f2 + measureText + f4 + f3 + f5 + ((float) getPaddingStart()) + ((float) getPaddingEnd()));
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f6 = fontMetrics.descent - fontMetrics.ascent;
        float f7 = (this.mHasHealthIcon || this.mHasWeatherIcon) ? this.mIconWH : 0.0f;
        float intrinsicHeight = (this.mNeedIcon || (drawable = this.mPointIcon) == null) ? 0.0f : drawable.getIntrinsicHeight();
        if (this.needDrawRect) {
            f = this.rectHeight;
        }
        int max = ((int) Math.max(f6, Math.max(Math.max(f7, intrinsicHeight), f))) + getPaddingTop() + getPaddingBottom();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(paddingStart, size);
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 == Integer.MIN_VALUE) {
            max = Math.min(max, size2);
        } else if (mode2 != 0) {
            max = size2;
        }
        setMeasuredDimension(size, max);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        int i;
        float f2;
        String charSequence = getText().toString();
        TextPaint paint = getPaint();
        int currentTextColor = getCurrentTextColor();
        paint.setColor(currentTextColor);
        syncPlaceholderColor(currentTextColor);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float measureText = paint.measureText(charSequence);
        float measureText2 = paint.measureText(this.dateForeground);
        boolean z = this.mHasHealthIcon;
        float f3 = TextStyleCategoryInfo.MAX_TEXTSIZE;
        float f4 = (!z || this.mHealthIcon == null) ? 0.0f : this.mIconWH;
        float f5 = (!this.mHasWeatherIcon || this.mWeatherIcon == null) ? 0.0f : this.mWeatherIconWH;
        float f6 = (this.mNeedIcon || this.mPointIcon == null || !ClassicContentStyle.isNeedPointIcon(this.mCurrentLineType)) ? 0.0f : this.mPointIconWidth;
        if (this.mHasWeatherIcon && this.mWeatherIcon != null) {
            f3 = this.mWeatherIconMargin * 2.0f;
        }
        float f7 = measuredHeight;
        float descent = (f7 / 2.0f) - ((paint.descent() + paint.ascent()) / 2.0f);
        float paddingStart = measureText2 + f4 + measureText + f6 + f5 + f3 + getPaddingStart() + getPaddingEnd();
        if (DeviceConfig.isRTL()) {
            float width = getWidth() - paddingStart;
            if (this.needDrawRect) {
                int i2 = this.rectHeight;
                int i3 = this.rectPadding;
                float f8 = ((measuredHeight - i2) + (i3 * 2)) / 2.0f;
                float f9 = width + i3;
                float f10 = (width + this.rectWidth) - i3;
                float f11 = (i2 + f8) - (i3 * 2);
                int i4 = this.rectRadius;
                i = measuredWidth;
                f2 = descent;
                f = f7;
                canvas.drawRoundRect(f9, f8, f10, f11, i4, i4, this.mRectPaint);
                canvas2 = canvas;
                width += this.rectWidth;
            } else {
                canvas2 = canvas;
                f = f7;
                i = measuredWidth;
                f2 = descent;
            }
            float f12 = width;
            canvas2.drawText(charSequence, f12, f2, paint);
            float f13 = f12 + measureText;
            if (this.mNeedIcon && this.mHealthIcon != null) {
                canvas2.save();
                canvas2.translate(f13, (f - this.mIconWH) / 2.0f);
                float intrinsicWidth = this.mIconWH / this.mHealthIcon.getIntrinsicWidth();
                canvas2.scale(intrinsicWidth, intrinsicWidth);
                this.mHealthIcon.draw(canvas2);
                canvas2.restore();
                f13 += f4;
            }
            if (!this.mNeedIcon && this.mPointIcon == null && this.mWeatherIcon != null) {
                canvas2.save();
                float f14 = f13 + this.mWeatherIconMargin;
                canvas2.translate(f14, (f - this.mWeatherIconWH) / 2.0f);
                float intrinsicWidth2 = this.mWeatherIconWH / this.mWeatherIcon.getIntrinsicWidth();
                canvas2.scale(intrinsicWidth2, intrinsicWidth2);
                this.mWeatherIcon.draw(canvas2);
                canvas2.restore();
                f13 = f14 + this.mWeatherIconWH + this.mWeatherIconMargin;
            }
            if (!this.mNeedIcon && this.mPointIcon != null && ClassicContentStyle.isNeedPointIcon(this.mCurrentLineType)) {
                canvas2.save();
                canvas2.translate(f13, (f - this.mPointIconHeight) / 2.0f);
                float intrinsicHeight = this.mPointIconHeight / this.mPointIcon.getIntrinsicHeight();
                canvas2.scale(intrinsicHeight, intrinsicHeight);
                this.mPointIcon.draw(canvas2);
                canvas2.restore();
                f13 += f6;
            }
            float paddingEnd = (i - getPaddingEnd()) - measureText2;
            if (paddingEnd >= f13) {
                f13 = paddingEnd;
            }
            canvas2.drawText(this.dateForeground, f13, f2, paint);
            return;
        }
        float paddingStart2 = getPaddingStart();
        canvas.drawText(this.dateForeground, paddingStart2, descent, paint);
        float f15 = paddingStart2 + measureText2;
        if (!this.mNeedIcon && this.mPointIcon != null && ClassicContentStyle.isNeedPointIcon(this.mCurrentLineType)) {
            canvas.save();
            canvas.translate(f15, (f7 - this.mPointIconHeight) / 2.0f);
            float intrinsicHeight2 = this.mPointIconHeight / this.mPointIcon.getIntrinsicHeight();
            canvas.scale(intrinsicHeight2, intrinsicHeight2);
            this.mPointIcon.draw(canvas);
            canvas.restore();
            f15 += f6;
        }
        if (!this.mNeedIcon && this.mPointIcon == null && this.mWeatherIcon != null) {
            canvas.save();
            float f16 = f15 + this.mWeatherIconMargin;
            canvas.translate(f16, (f7 - this.mWeatherIconWH) / 2.0f);
            float intrinsicWidth3 = this.mWeatherIconWH / this.mWeatherIcon.getIntrinsicWidth();
            canvas.scale(intrinsicWidth3, intrinsicWidth3);
            this.mWeatherIcon.draw(canvas);
            canvas.restore();
            f15 = f16 + this.mWeatherIconWH + this.mWeatherIconMargin;
        }
        if (this.mNeedIcon && this.mHealthIcon != null) {
            canvas.save();
            canvas.translate(f15, (f7 - this.mIconWH) / 2.0f);
            float intrinsicWidth4 = this.mIconWH / this.mHealthIcon.getIntrinsicWidth();
            canvas.scale(intrinsicWidth4, intrinsicWidth4);
            this.mHealthIcon.draw(canvas);
            canvas.restore();
            f15 += this.mIconWH;
        }
        canvas.drawText(charSequence, f15, descent, paint);
        float measureText3 = f15 + paint.measureText(charSequence);
        if (this.needDrawRect) {
            int i5 = this.rectHeight;
            int i6 = this.rectPadding;
            float f17 = ((measuredHeight - i5) + (i6 * 2)) / 2.0f;
            float f18 = (i5 + f17) - (i6 * 2);
            int i7 = this.rectRadius;
            canvas.drawRoundRect(measureText3, f17, this.rectWidth + measureText3, f18, i7, i7, this.mRectPaint);
        }
    }

    public final void syncPlaceholderColor(int i) {
        this.mRectPaint.setColor(i);
        Drawable drawable = this.mWeatherIcon;
        if (drawable != null) {
            drawable.setTint(i);
        }
    }

    public final boolean hasStepCountData() {
        HealthBean healthBean = this.mHealthBean;
        return healthBean != null && healthBean.hasStepCountData();
    }

    public final boolean hasStandCountData() {
        HealthBean healthBean = this.mHealthBean;
        return healthBean != null && healthBean.hasStandCountData();
    }

    public final boolean hasCaloriesData() {
        HealthBean healthBean = this.mHealthBean;
        return healthBean != null && healthBean.hasCaloriesData();
    }

    public final boolean hasSportTimeData() {
        HealthBean healthBean = this.mHealthBean;
        return healthBean != null && healthBean.hasSportTimeData();
    }

    public final boolean weatherNeedPlaceMsg() {
        return this.mWeatherBean == null;
    }

    public int getViewHeight() {
        if (this.mClockInfo == null) {
            return getLineHeight();
        }
        if (DeviceConfig.getScreenRect(getContext()).width() < getPaddingStart() + getPaddingEnd() + getPaint().measureText(getText().toString()) + (MutiDeviceDimenAdapter.getMultiDeviceDimen(getContext(), R.dimen.classic_text_area_margin_start_end, true) * 2.0f)) {
            return getLineHeight() * 2;
        }
        return getLineHeight();
    }

    public void presetData(HealthBean healthBean, WeatherBean weatherBean) {
        this.mHealthBean = healthBean;
        this.mWeatherBean = weatherBean;
    }

    public int getDimen(int i) {
        return (int) (getResources().getDimensionPixelSize(i) * DeviceConfig.calculateScale(getContext()));
    }

    public float getDimenFloat(int i) {
        return getResources().getDimension(i) * DeviceConfig.calculateScale(getContext());
    }
}
