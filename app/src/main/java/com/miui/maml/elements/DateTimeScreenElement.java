package com.miui.maml.elements;

import android.content.Context;
import android.text.TextUtils;
import com.miui.maml.ScreenElementRoot;
import com.miui.maml.data.Expression;
import com.miui.maml.util.MamlLog;
import com.miui.maml.util.TextFormatter;
import com.xiaomi.onetrack.api.am;
import java.util.TimeZone;
import miuix.pickerwidget.date.Calendar;
import org.w3c.dom.Element;

/* loaded from: classes2.dex */
public class DateTimeScreenElement extends TextScreenElement {
    public static final String TAG_NAME = "DateTime";
    private DateFormatter mDateFormatter;
    private DateFormatter mDescriptionDateFormatter;

    public class DateFormatter {
        private Calendar mCalendar;
        private int mCurDay;
        private String mLunarDate;
        private String mOldFormat;
        private long mPreValue;
        private String mText;
        private TextFormatter mTextFormatter;
        private Expression mTimeZoneExp;
        private Expression mValueExp;

        public DateFormatter(DateTimeScreenElement dateTimeScreenElement, TextFormatter textFormatter, Expression expression) {
            this(textFormatter, expression, null);
        }

        public DateFormatter(TextFormatter textFormatter, Expression expression, Expression expression2) {
            this.mCalendar = new Calendar();
            this.mCurDay = -1;
            this.mTextFormatter = textFormatter;
            this.mValueExp = expression;
            this.mTimeZoneExp = expression2;
        }

        public String getText() {
            String format;
            TextFormatter textFormatter = this.mTextFormatter;
            if (textFormatter == null || (format = textFormatter.getFormat()) == null) {
                return "";
            }
            Expression expression = this.mValueExp;
            long evaluate = expression != null ? (long) DateTimeScreenElement.this.evaluate(expression) : System.currentTimeMillis();
            if (TextUtils.equals(this.mOldFormat, format) && Math.abs(evaluate - this.mPreValue) < 200) {
                return this.mText;
            }
            this.mOldFormat = format;
            this.mCalendar.setTimeInMillis(evaluate);
            Expression expression2 = this.mTimeZoneExp;
            if (expression2 != null) {
                String evaluateStr = expression2.evaluateStr();
                if (!TextUtils.isEmpty(evaluateStr)) {
                    this.mCalendar.setTimeZone(TimeZone.getTimeZone(evaluateStr));
                }
            }
            Context context = DateTimeScreenElement.this.getContext().mContext;
            int indexOf = format.indexOf("NNNN");
            if (indexOf > -1) {
                if (this.mCalendar.get(9) != this.mCurDay) {
                    this.mLunarDate = this.mCalendar.format(context, "N月e");
                    String format2 = this.mCalendar.format(context, "t");
                    if (format2 != null) {
                        this.mLunarDate += " " + format2;
                    }
                    this.mCurDay = this.mCalendar.get(9);
                    MamlLog.i("DateTimeScreenElement", "get lunar date:" + this.mLunarDate);
                }
                this.mText = (indexOf > 0 ? this.mCalendar.format(context, format.substring(0, indexOf)) : "") + this.mLunarDate + (format.endsWith("NNNN") ? "" : this.mCalendar.format(context, format.substring(indexOf + 4)));
            } else {
                this.mText = this.mCalendar.format(context, format);
            }
            this.mPreValue = evaluate;
            return this.mText;
        }

        public void resetCalendar() {
            this.mCalendar = new Calendar();
        }
    }

    public DateTimeScreenElement(Element element, ScreenElementRoot screenElementRoot) {
        super(element, screenElementRoot);
        Expression build = Expression.build(getVariables(), element.getAttribute(am.t));
        Expression build2 = Expression.build(getVariables(), element.getAttribute("timeZoneId"));
        this.mDateFormatter = new DateFormatter(this.mFormatter, build, build2);
        if (!TextUtils.isEmpty(element.getAttribute("contentDescriptionFormat"))) {
            this.mHasContentDescription = true;
            this.mDescriptionDateFormatter = new DateFormatter(TextFormatter.fromElement(getVariables(), element, null, "contentDescriptionFormat", null, null, null), build, build2);
        } else if (!TextUtils.isEmpty(element.getAttribute("contentDescriptionFormatExp"))) {
            this.mHasContentDescription = true;
            this.mDescriptionDateFormatter = new DateFormatter(TextFormatter.fromElement(getVariables(), element, null, null, null, null, "contentDescriptionFormatExp"), build, build2);
        }
        if (this.mHasContentDescription) {
            this.mRoot.addAccessibleElements(this);
        }
    }

    @Override // com.miui.maml.elements.ScreenElement
    public void resume() {
        super.resume();
        this.mDateFormatter.resetCalendar();
        DateFormatter dateFormatter = this.mDescriptionDateFormatter;
        if (dateFormatter != null) {
            dateFormatter.resetCalendar();
        }
    }

    @Override // com.miui.maml.elements.TextScreenElement
    public String getText() {
        return this.mDateFormatter.getText();
    }

    @Override // com.miui.maml.elements.AnimatedScreenElement
    public String getContentDescription() {
        DateFormatter dateFormatter = this.mDescriptionDateFormatter;
        return dateFormatter != null ? dateFormatter.getText() : super.getContentDescription();
    }
}
