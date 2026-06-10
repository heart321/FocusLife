package com.focuslife.app.network.api;

import com.focuslife.app.model.WeatherCity;
import com.focuslife.app.model.WeatherForecast;
import com.focuslife.app.model.WeatherNow;

import io.reactivex.rxjava3.core.Single;
import retrofit2.http.GET;
import retrofit2.http.Query;

/**
 * 和风天气 API 接口定义
 * 文档：https://dev.qweather.com/docs/api/
 */
public interface QWeatherApi {

    String BASE_URL = "https://devapi.qweather.com/v7/";

    /** 实时天气 */
    @GET("weather/now")
    Single<WeatherNow> getWeatherNow(
        @Query("location") String locationId,
        @Query("key") String apiKey
    );

    /** 3天天气预报 */
    @GET("weather/3d")
    Single<WeatherForecast> getWeather3Day(
        @Query("location") String locationId,
        @Query("key") String apiKey
    );

    /** 城市搜索 */
    @GET("city/lookup")
    Single<WeatherCity> searchCity(
        @Query("location") String location,
        @Query("key") String apiKey
    );

    /** 热门城市 */
    @GET("city/top")
    Single<WeatherCity> getTopCity(
        @Query("key") String apiKey
    );
}
