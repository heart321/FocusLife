package com.focuslife.app.model;

import com.google.gson.annotations.SerializedName;

/**
 * 和风天气 — 实时天气响应模型
 */
public class WeatherNow {

    @SerializedName("code")
    private String code;

    @SerializedName("updateTime")
    private String updateTime;

    @SerializedName("now")
    private NowWeather now;

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getUpdateTime() { return updateTime; }
    public void setUpdateTime(String updateTime) { this.updateTime = updateTime; }

    public NowWeather getNow() { return now; }
    public void setNow(NowWeather now) { this.now = now; }

    /**
     * 实时天气详情
     */
    public static class NowWeather {
        @SerializedName("temp")
        private String temp;

        @SerializedName("feelsLike")
        private String feelsLike;

        @SerializedName("icon")
        private String icon;

        @SerializedName("text")
        private String text;

        @SerializedName("windDir")
        private String windDir;

        @SerializedName("windScale")
        private String windScale;

        @SerializedName("humidity")
        private String humidity;

        @SerializedName("precip")
        private String precip;

        public String getTemp() { return temp; }
        public void setTemp(String temp) { this.temp = temp; }

        public String getFeelsLike() { return feelsLike; }
        public void setFeelsLike(String feelsLike) { this.feelsLike = feelsLike; }

        public String getIcon() { return icon; }
        public void setIcon(String icon) { this.icon = icon; }

        public String getText() { return text; }
        public void setText(String text) { this.text = text; }

        public String getWindDir() { return windDir; }
        public void setWindDir(String windDir) { this.windDir = windDir; }

        public String getWindScale() { return windScale; }
        public void setWindScale(String windScale) { this.windScale = windScale; }

        public String getHumidity() { return humidity; }
        public void setHumidity(String humidity) { this.humidity = humidity; }

        public String getPrecip() { return precip; }
        public void setPrecip(String precip) { this.precip = precip; }
    }
}
