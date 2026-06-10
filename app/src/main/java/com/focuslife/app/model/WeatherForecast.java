package com.focuslife.app.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

/**
 * 和风天气 — 3天天气预报响应模型
 */
public class WeatherForecast {

    @SerializedName("code")
    private String code;

    @SerializedName("updateTime")
    private String updateTime;

    @SerializedName("daily")
    private List<DailyWeather> daily;

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getUpdateTime() { return updateTime; }
    public void setUpdateTime(String updateTime) { this.updateTime = updateTime; }

    public List<DailyWeather> getDaily() { return daily; }
    public void setDaily(List<DailyWeather> daily) { this.daily = daily; }

    /**
     * 每日天气预报
     */
    public static class DailyWeather {
        @SerializedName("fxDate")
        private String fxDate;

        @SerializedName("tempMax")
        private String tempMax;

        @SerializedName("tempMin")
        private String tempMin;

        @SerializedName("iconDay")
        private String iconDay;

        @SerializedName("textDay")
        private String textDay;

        @SerializedName("iconNight")
        private String iconNight;

        @SerializedName("textNight")
        private String textNight;

        @SerializedName("windDirDay")
        private String windDirDay;

        @SerializedName("windScaleDay")
        private String windScaleDay;

        @SerializedName("humidity")
        private String humidity;

        public String getFxDate() { return fxDate; }
        public void setFxDate(String fxDate) { this.fxDate = fxDate; }

        public String getTempMax() { return tempMax; }
        public void setTempMax(String tempMax) { this.tempMax = tempMax; }

        public String getTempMin() { return tempMin; }
        public void setTempMin(String tempMin) { this.tempMin = tempMin; }

        public String getIconDay() { return iconDay; }
        public void setIconDay(String iconDay) { this.iconDay = iconDay; }

        public String getTextDay() { return textDay; }
        public void setTextDay(String textDay) { this.textDay = textDay; }

        public String getIconNight() { return iconNight; }
        public void setIconNight(String iconNight) { this.iconNight = iconNight; }

        public String getTextNight() { return textNight; }
        public void setTextNight(String textNight) { this.textNight = textNight; }

        public String getWindDirDay() { return windDirDay; }
        public void setWindDirDay(String windDirDay) { this.windDirDay = windDirDay; }

        public String getWindScaleDay() { return windScaleDay; }
        public void setWindScaleDay(String windScaleDay) { this.windScaleDay = windScaleDay; }

        public String getHumidity() { return humidity; }
        public void setHumidity(String humidity) { this.humidity = humidity; }
    }
}
