package com.focuslife.app.repository;

import android.content.Context;
import android.content.SharedPreferences;

import com.focuslife.app.model.WeatherData;
import com.focuslife.app.model.WeatherForecast;
import com.focuslife.app.model.WeatherNow;
import com.focuslife.app.network.retrofit.RetrofitClient;

import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.schedulers.Schedulers;

/**
 * 天气仓库 — 获取天气数据 + SharedPreferences 缓存
 */
public class WeatherRepository {

    private static final String PREF_NAME = "weather_cache";
    private static final String KEY_CITY = "city";
    private static final String KEY_TEMP = "temperature";
    private static final String KEY_TEXT = "weather_text";
    private static final String KEY_UPDATE = "update_time";

    private final RetrofitClient retrofitClient;
    private final SharedPreferences prefs;

    public WeatherRepository(Context context) {
        this.retrofitClient = RetrofitClient.getInstance();
        this.prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    /**
     * 获取实时天气
     * @param locationId 城市 LocationID（如 "101010100" 代表北京）
     */
    public Single<WeatherData> getWeatherNow(String locationId) {
        return retrofitClient.getApi()
            .getWeatherNow(locationId, retrofitClient.getApiKey())
            .subscribeOn(Schedulers.io())
            .map(this::mapToWeatherData)
            .doOnSuccess(this::cacheWeather);
    }

    /**
     * 获取3天天气预报
     */
    public Single<WeatherData> getWeatherForecast(String locationId) {
        return retrofitClient.getApi()
            .getWeather3Day(locationId, retrofitClient.getApiKey())
            .subscribeOn(Schedulers.io())
            .map(response -> {
                WeatherData data = new WeatherData();
                if (response.getDaily() != null) {
                    for (WeatherForecast.DailyWeather dw : response.getDaily()) {
                        WeatherData.ForecastDay fd = new WeatherData.ForecastDay();
                        fd.setDate(dw.getFxDate());
                        fd.setTempMax(dw.getTempMax());
                        fd.setTempMin(dw.getTempMin());
                        fd.setIconDay(dw.getIconDay());
                        fd.setTextDay(dw.getTextDay());
                        data.getForecastDays().add(fd);
                    }
                }
                return data;
            });
    }

    /**
     * 获取缓存天气（App启动时优先展示）
     */
    public WeatherData getCachedWeather() {
        WeatherData data = new WeatherData();
        data.setCity(prefs.getString(KEY_CITY, "北京"));
        data.setTemperature(prefs.getString(KEY_TEMP, "--"));
        data.setWeatherText(prefs.getString(KEY_TEXT, "加载中"));
        return data;
    }

    /** 将 API 响应映射为统一 WeatherData */
    private WeatherData mapToWeatherData(WeatherNow response) {
        WeatherData data = new WeatherData();
        if (response.getNow() != null) {
            WeatherNow.NowWeather now = response.getNow();
            data.setTemperature(now.getTemp());
            data.setFeelsLike(now.getFeelsLike());
            data.setWeatherText(now.getText());
            data.setWeatherIcon(now.getIcon());
            data.setWindDir(now.getWindDir());
            data.setWindScale(now.getWindScale());
            data.setHumidity(now.getHumidity());
        }
        data.setUpdateTime(response.getUpdateTime());
        return data;
    }

    /** 缓存天气到 SharedPreferences */
    private void cacheWeather(WeatherData data) {
        prefs.edit()
            .putString(KEY_TEMP, data.getTemperature())
            .putString(KEY_TEXT, data.getWeatherText())
            .putString(KEY_UPDATE, data.getUpdateTime())
            .apply();
    }

    /** 缓存城市名 */
    public void cacheCity(String city) {
        prefs.edit().putString(KEY_CITY, city).apply();
    }

    /** 获取缓存城市名 */
    public String getCachedCity() {
        return prefs.getString(KEY_CITY, "北京");
    }
}
