package com.miui.clock.module;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.clock.R;
import java.util.TimeZone;
import miuix.pickerwidget.date.Calendar;

/* loaded from: classes.dex */
public class WeatherBean {
    private static final String FEEL_TEMPERATURE = "feel_temperature";
    private static final String GREENWICH_MEAN_TIME = "GMT";
    private static final String TAG = "WeatherBean";
    private static final int TEMPERATURE_UNIT_DEGREE_CELSIUS = 1;
    private static final int TEMPERATURE_UNIT_FAHRENHEIT_SCALE = 0;
    private static final String WEATHER_TEMPERATURE = "weather_temperature";
    private int UVILevel;
    private int aqiLevel;
    private String cityId;
    private String cityName;
    private String description;
    private boolean feelTemperatureValid;
    private int highestTemperature;
    private int humidity;
    private int lowestTemperature;
    private int pressure;
    private String rainProbability = "--";
    private int rainProbabilityInt;
    private int somatosensoryTemperature;
    private int sunriseHour;
    private int sunriseHourTomorrow;
    private int sunriseMin;
    private int sunriseMinTomorrow;
    private int sunsetHour;
    private int sunsetMin;
    private int temperature;
    private int temperatureUnit;
    private boolean temperatureValid;
    private int ultraviolet;
    private long updateTime;
    private int weatherType;
    private float windAngel;
    private String windStrength;

    public String getCityName() {
        return this.cityName;
    }

    public void setCityName(String str) {
        this.cityName = str;
    }

    public int getHighestTemperature() {
        return this.highestTemperature;
    }

    public void setHighestTemperature(int i) {
        this.highestTemperature = i;
    }

    public int getLowestTemperature() {
        return this.lowestTemperature;
    }

    public void setLowestTemperature(int i) {
        this.lowestTemperature = i;
    }

    public int getUltraviolet() {
        return this.ultraviolet;
    }

    public void setUltraviolet(int i) {
        this.ultraviolet = i;
    }

    public String getCityId() {
        return this.cityId;
    }

    public void setCityId(String str) {
        this.cityId = str;
    }

    public void setWeatherType(int i) {
        this.weatherType = i;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public void setUpdateTime(long j) {
        this.updateTime = j;
    }

    public void setTemperature(String str) {
        this.temperature = getTemperatureWithoutUnit(str, WEATHER_TEMPERATURE);
    }

    public int getTemperature() {
        return this.temperature;
    }

    public void setTemperatureValid(boolean z) {
        this.temperatureValid = z;
    }

    public boolean getTemperatureValid() {
        return this.temperatureValid;
    }

    public void setFeelTemperatureValid(boolean z) {
        this.feelTemperatureValid = z;
    }

    public boolean getFeelTemperatureValid() {
        return this.feelTemperatureValid;
    }

    public void setAqiLevel(int i) {
        this.aqiLevel = i;
    }

    public void setHumidity(int i) {
        this.humidity = i;
    }

    public void setPressure(int i) {
        this.pressure = i;
    }

    public int getPressure() {
        return this.pressure;
    }

    public String getTemperatureWithoutUnit() {
        return String.valueOf(this.temperature);
    }

    public int getHumidity() {
        return this.humidity;
    }

    public void setSunTime(long j, long j2, long j3, boolean z) {
        if (j == j2 || (j == 0 && j2 == 0 && j3 == 0)) {
            Log.d(TAG, "invalid date! sunrise = [" + j + "], sunset = [" + j2 + "], sunriseTomorrow = [" + j3 + "]");
            return;
        }
        Calendar calendar = new Calendar();
        if (z) {
            calendar.setTimeZone(TimeZone.getTimeZone(GREENWICH_MEAN_TIME));
        }
        calendar.setTimeInMillis(j);
        this.sunriseHour = calendar.get(18);
        this.sunriseMin = calendar.get(20);
        calendar.setTimeInMillis(j2);
        this.sunsetHour = calendar.get(18);
        this.sunsetMin = calendar.get(20);
        calendar.setTimeInMillis(j3);
        this.sunriseHourTomorrow = calendar.get(18);
        this.sunriseMinTomorrow = calendar.get(20);
    }

    public int getSunsetMinuteTime() {
        return (this.sunsetHour * 60) + this.sunsetMin;
    }

    public int getSunriseMinuteTime() {
        return (this.sunriseHour * 60) + this.sunriseMin;
    }

    public int getSunriseTomorrowMinuteTime() {
        return (this.sunriseHour * 60) + this.sunriseMin;
    }

    public String getSunriseTimeString() {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(this.sunriseHour);
        sb.append(":");
        int i = this.sunriseMin;
        if (i < 10) {
            valueOf = "0" + this.sunriseMin;
        } else {
            valueOf = Integer.valueOf(i);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public String getSunriseTomorrowTimeString() {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(this.sunriseHourTomorrow);
        sb.append(":");
        int i = this.sunriseMinTomorrow;
        if (i < 10) {
            valueOf = "0" + this.sunriseMinTomorrow;
        } else {
            valueOf = Integer.valueOf(i);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public String getSunsetTimeString(boolean z) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(z ? this.sunsetHour : this.sunsetHour - 12);
        sb.append(":");
        int i = this.sunsetMin;
        if (i < 10) {
            valueOf = "0" + this.sunsetMin;
        } else {
            valueOf = Integer.valueOf(i);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public String getAQILevel() {
        return String.valueOf(this.aqiLevel);
    }

    public int getAqiLevelDescResID() {
        int i = this.aqiLevel;
        if (i > 300) {
            return R.string.miui_lock_aqi_level_description_critical;
        }
        if (i > 201) {
            return R.string.miui_lock_aqi_level_description_serious;
        }
        if (i > 151) {
            return R.string.miui_lock_aqi_level_description_moderate;
        }
        if (i > 101) {
            return R.string.miui_lock_aqi_level_description_mild;
        }
        if (i > 51) {
            return R.string.miui_lock_aqi_level_description_good;
        }
        return R.string.miui_lock_aqi_level_description_excellent;
    }

    public boolean isAQIDateValid() {
        return this.aqiLevel >= 0;
    }

    public String getRainProbability() {
        return this.rainProbability;
    }

    public int getRainProbabilityInt() {
        return this.rainProbabilityInt;
    }

    public void setRainProbability(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.rainProbabilityInt = Integer.parseInt(str.trim());
        } catch (Exception unused) {
            Log.e(TAG, "format rain probability fail");
        }
        this.rainProbability = str;
    }

    public static int getSomatosensoryEmptyResId(int i) {
        if (i == 24 || i == 25) {
            return R.drawable.somatosensory_empty_round;
        }
        return R.drawable.somatosensory_empty;
    }

    public int getSomatosensoryResId(int i) {
        if (i == 24 || i == 25) {
            int i2 = this.somatosensoryTemperature;
            if (i2 > 25) {
                return R.drawable.somatosensory_hot_round;
            }
            if (i2 <= 17) {
                return R.drawable.somatosensory_cold_round;
            }
            return R.drawable.somatosensory_comfortable_round;
        }
        int i3 = this.somatosensoryTemperature;
        if (i3 > 25) {
            return R.drawable.somatosensory_hot;
        }
        if (i3 <= 17) {
            return R.drawable.somatosensory_cold;
        }
        return R.drawable.somatosensory_comfortable;
    }

    public int getIconResId(boolean z, boolean z2) {
        switch (this.weatherType) {
            case 1:
                return z ? z2 ? R.drawable.weather_icon_5_blur : R.drawable.weather_icon_5 : z2 ? R.drawable.weather_icon_3_blur : R.drawable.weather_icon_3;
            case 2:
                return R.drawable.weather_icon_6;
            case 3:
                return z ? z2 ? R.drawable.weather_icon_18_blur : R.drawable.weather_icon_18 : z2 ? R.drawable.weather_icon_0_blur : R.drawable.weather_icon_0;
            case 4:
            case 5:
            case 6:
            case 9:
                return R.drawable.weather_icon_12;
            case 7:
                return z2 ? R.drawable.weather_icon_4_blur : R.drawable.weather_icon_4;
            case 8:
            case 11:
                return R.drawable.weather_icon_14;
            case 10:
                return R.drawable.weather_icon_13;
            case 12:
            case 25:
                return R.drawable.weather_icon_11;
            case 13:
            case 15:
                return z2 ? R.drawable.weather_icon_15_blur : R.drawable.weather_icon_15;
            case 14:
            case 17:
                return R.drawable.weather_icon_17;
            case 16:
                return z2 ? R.drawable.weather_icon_16_blur : R.drawable.weather_icon_16;
            case 18:
            case 19:
            case 20:
            case 21:
                return z2 ? R.drawable.weather_icon_8_blur : R.drawable.weather_icon_8;
            case 22:
                return R.drawable.weather_icon_9;
            case 23:
                return z2 ? R.drawable.weather_icon_7_blur : R.drawable.weather_icon_7;
            case 24:
                return z2 ? R.drawable.weather_icon_10_blur : R.drawable.weather_icon_10;
            default:
                return z ? R.drawable.weather_icon_1 : R.drawable.weather_icon_2;
        }
    }

    public int getWindIconResId() {
        float f = this.windAngel;
        if (f >= 22.5d && f <= 67.5d) {
            return R.drawable.weather_icon_wind_1;
        }
        if (f > 67.5d && f < 112.5d) {
            return R.drawable.weather_icon_wind_2;
        }
        if (f >= 112.5d && f <= 157.5d) {
            return R.drawable.weather_icon_wind_3;
        }
        if (f > 157.5d && f < 202.5d) {
            return R.drawable.weather_icon_wind_4;
        }
        if (f >= 202.5d && f <= 247.5d) {
            return R.drawable.weather_icon_wind_5;
        }
        if (f > 247.5d && f < 292.5d) {
            return R.drawable.weather_icon_wind_6;
        }
        if (f >= 292.5d && f <= 337.5d) {
            return R.drawable.weather_icon_wind_7;
        }
        return R.drawable.weather_icon_wind_0;
    }

    public int getWindDescResId() {
        float f = this.windAngel;
        if (f >= 22.5d && f <= 67.5d) {
            return R.string.wind_direction_1;
        }
        if (f > 67.5d && f < 112.5d) {
            return R.string.wind_direction_2;
        }
        if (f >= 112.5d && f <= 157.5d) {
            return R.string.wind_direction_3;
        }
        if (f > 157.5d && f < 202.5d) {
            return R.string.wind_direction_4;
        }
        if (f >= 202.5d && f <= 247.5d) {
            return R.string.wind_direction_5;
        }
        if (f > 247.5d && f < 292.5d) {
            return R.string.wind_direction_6;
        }
        if (f >= 292.5d && f <= 337.5d) {
            return R.string.wind_direction_7;
        }
        return R.string.wind_direction_0;
    }

    public String getWindStrength() {
        return this.windStrength;
    }

    public void setWindSpeed(String str) {
        this.windStrength = getWindStrength(str);
    }

    private String getWindStrength(String str) {
        float f;
        try {
            f = Float.parseFloat(str.trim());
        } catch (Exception unused) {
            Log.e(TAG, "format wind speed fail");
            f = TextStyleCategoryInfo.MAX_TEXTSIZE;
        }
        return convertSpeedToLevelDesc(f);
    }

    public String getUVILevel() {
        return String.valueOf(this.UVILevel);
    }

    public int getUVILevelDescResID() {
        int i = this.UVILevel;
        if (i <= 2) {
            return R.string.UVI_level_0;
        }
        if (i <= 5) {
            return R.string.UVI_level_1;
        }
        if (i <= 8) {
            return R.string.UVI_level_2;
        }
        if (i <= 10) {
            return R.string.UVI_level_3;
        }
        return R.string.UVI_level_4;
    }

    public void setUVILevel(int i) {
        this.UVILevel = i;
    }

    public void setUVILevel(String str) {
        try {
            this.UVILevel = Integer.parseInt(str.trim());
        } catch (Exception unused) {
            Log.e(TAG, "setUVILevel format fail, value = " + str);
        }
    }

    public void setWindAngel(String str) {
        float f;
        try {
            f = Float.parseFloat(str);
        } catch (Exception unused) {
            Log.e(TAG, "setWindAngel format fail, value = " + str);
            f = TextStyleCategoryInfo.MAX_TEXTSIZE;
        }
        setWindAngel(f);
    }

    public void setWindAngel(float f) {
        this.windAngel = f;
    }

    public String getPressureString() {
        return String.valueOf(this.pressure);
    }

    public int getPressureIconResId() {
        int i = this.pressure;
        if (i < 1013) {
            return R.drawable.pressure_down;
        }
        if (i > 1013) {
            return R.drawable.pressure_up;
        }
        return R.drawable.pressure_normal;
    }

    public String getSomatosensoryTemperatureWithUnit(Context context) {
        return this.somatosensoryTemperature + context.getResources().getString(R.string.temperature_unit);
    }

    public int getSomatosensoryTemperature() {
        return this.somatosensoryTemperature;
    }

    public void setSomatosensoryTemperature(int i) {
        this.somatosensoryTemperature = i;
    }

    public void setSomatosensoryTemperature(String str) {
        this.somatosensoryTemperature = getTemperatureWithoutUnit(str, FEEL_TEMPERATURE);
    }

    private int getTemperatureWithoutUnit(String str, String str2) {
        int indexOf;
        if (!TextUtils.isEmpty(str)) {
            if (this.temperatureUnit == 0) {
                indexOf = str.indexOf("℉");
            } else {
                indexOf = str.indexOf("℃");
            }
            if (indexOf > 0) {
                String substring = str.substring(0, indexOf);
                try {
                    substring = substring.trim();
                    return Integer.parseInt(substring);
                } catch (Exception unused) {
                    Log.e(TAG, "parseInt temperature fail, value =" + substring + ".");
                    this.setTemperatureDataValid(str2, false);
                    return 0;
                }
            }
        }
        setTemperatureDataValid(str2, false);
        return 0;
    }

    private void setTemperatureDataValid(String str, boolean z) {
        if (TextUtils.equals(str, WEATHER_TEMPERATURE)) {
            setTemperatureValid(z);
        } else if (TextUtils.equals(str, FEEL_TEMPERATURE)) {
            setFeelTemperatureValid(z);
        }
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setTemperatureUnit(int i) {
        this.temperatureUnit = i;
    }

    public int getWindDescResIdFull() {
        float f = this.windAngel;
        if (f >= 22.5d && f <= 67.5d) {
            return R.string.wind_direction_1_f;
        }
        if (f > 67.5d && f < 112.5d) {
            return R.string.wind_direction_2;
        }
        if (f >= 112.5d && f <= 157.5d) {
            return R.string.wind_direction_3_f;
        }
        if (f > 157.5d && f < 202.5d) {
            return R.string.wind_direction_4;
        }
        if (f >= 202.5d && f <= 247.5d) {
            return R.string.wind_direction_5_f;
        }
        if (f > 247.5d && f < 292.5d) {
            return R.string.wind_direction_6;
        }
        if (f >= 292.5d && f <= 337.5d) {
            return R.string.wind_direction_7_f;
        }
        return R.string.wind_direction_0;
    }

    private static String convertSpeedToLevelDesc(float f) {
        if (f < TextStyleCategoryInfo.MAX_TEXTSIZE) {
            return "";
        }
        if (f < 6.0f) {
            return "1";
        }
        if (f < 12.0f) {
            return ExifInterface.GPS_MEASUREMENT_2D;
        }
        if (f < 20.0f) {
            return ExifInterface.GPS_MEASUREMENT_3D;
        }
        if (f < 29.0f) {
            return "4";
        }
        if (f < 39.0f) {
            return "5";
        }
        if (f < 50.0f) {
            return "6";
        }
        if (f < 62.0f) {
            return "7";
        }
        if (f < 75.0f) {
            return "8";
        }
        if (f < 89.0f) {
            return "9";
        }
        if (f < 103.0f) {
            return "10";
        }
        if (f < 117.0f) {
            return "11";
        }
        return "12";
    }

    public String toString() {
        return "WeatherBean{weatherType=" + this.weatherType + ", temperature='" + this.temperature + "', temperatureUnit=" + this.temperatureUnit + ", aqiLevel=" + this.aqiLevel + ", humidity=" + this.humidity + ", sunriseHour=" + this.sunriseHour + ", sunriseMin=" + this.sunriseMin + ", sunriseHourTomorrow=" + this.sunriseHourTomorrow + ", sunriseMinTomorrow=" + this.sunriseMinTomorrow + ", sunsetHour=" + this.sunsetHour + ", sunsetMin=" + this.sunsetMin + ", windAngel=" + this.windAngel + ", windStrength='" + this.windStrength + "', pressure=" + this.pressure + ", description='" + this.description + "', rainProbability='" + this.rainProbability + "', somatosensoryTemperature=" + this.somatosensoryTemperature + ", UVILevel=" + this.UVILevel + ", updateTime=" + this.updateTime + '}';
    }

    public String toJsonString() {
        return "{\"weatherType\":" + this.weatherType + ",\"temperature\":" + this.temperature + ",\"temperatureUnit\":" + this.temperatureUnit + ",\"aqiLevel\":" + this.aqiLevel + ",\"humidity\":" + this.humidity + ",\"sunriseHour\":" + this.sunriseHour + ",\"sunriseMin\":" + this.sunriseMin + ",\"sunriseHourTomorrow\":" + this.sunriseHourTomorrow + ",\"sunriseMinTomorrow\":" + this.sunriseMinTomorrow + ",\"sunsetHour\":" + this.sunsetHour + ",\"sunsetMin\":" + this.sunsetMin + ",\"windAngel\":" + this.windAngel + ",\"windStrength\":\"" + this.windStrength + "\",\"pressure\":" + this.pressure + ",\"description\":\"" + this.description + "\",\"rainProbability\":\"" + this.rainProbability + "\",\"rainProbabilityInt\":" + this.rainProbabilityInt + ",\"somatosensoryTemperature\":" + this.somatosensoryTemperature + ",\"UVILevel\":" + this.UVILevel + ",\"updateTime\":" + this.updateTime + '}';
    }
}
