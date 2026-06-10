package com.focuslife.app.model;

/**
 * UI 层使用的统一天气数据模型
 */
public class WeatherData {

    private String city;
    private String temperature;
    private String feelsLike;
    private String weatherText;
    private String weatherIcon;
    private String windDir;
    private String windScale;
    private String humidity;
    private String updateTime;

    /** 未来天气预报 */
    private java.util.List<ForecastDay> forecastDays;

    public WeatherData() {
        forecastDays = new java.util.ArrayList<>();
    }

    // ====== Getter / Setter ======

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getTemperature() { return temperature; }
    public void setTemperature(String temperature) { this.temperature = temperature; }

    public String getFeelsLike() { return feelsLike; }
    public void setFeelsLike(String feelsLike) { this.feelsLike = feelsLike; }

    public String getWeatherText() { return weatherText; }
    public void setWeatherText(String weatherText) { this.weatherText = weatherText; }

    public String getWeatherIcon() { return weatherIcon; }
    public void setWeatherIcon(String weatherIcon) { this.weatherIcon = weatherIcon; }

    public String getWindDir() { return windDir; }
    public void setWindDir(String windDir) { this.windDir = windDir; }

    public String getWindScale() { return windScale; }
    public void setWindScale(String windScale) { this.windScale = windScale; }

    public String getHumidity() { return humidity; }
    public void setHumidity(String humidity) { this.humidity = humidity; }

    public String getUpdateTime() { return updateTime; }
    public void setUpdateTime(String updateTime) { this.updateTime = updateTime; }

    public java.util.List<ForecastDay> getForecastDays() { return forecastDays; }
    public void setForecastDays(java.util.List<ForecastDay> forecastDays) { this.forecastDays = forecastDays; }

    /**
     * 单日预报
     */
    public static class ForecastDay {
        private String date;
        private String tempMax;
        private String tempMin;
        private String iconDay;
        private String textDay;

        public String getDate() { return date; }
        public void setDate(String date) { this.date = date; }

        public String getTempMax() { return tempMax; }
        public void setTempMax(String tempMax) { this.tempMax = tempMax; }

        public String getTempMin() { return tempMin; }
        public void setTempMin(String tempMin) { this.tempMin = tempMin; }

        public String getIconDay() { return iconDay; }
        public void setIconDay(String iconDay) { this.iconDay = iconDay; }

        public String getTextDay() { return textDay; }
        public void setTextDay(String textDay) { this.textDay = textDay; }
    }

    /** 获取温度数值（用于数值判断） */
    public int getTemperatureInt() {
        try {
            return Integer.parseInt(temperature);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    /** 获取简洁天气描述 */
    public String getBriefInfo() {
        return city + " · " + weatherText + " · " + temperature + "℃";
    }
}
