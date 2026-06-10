package com.focuslife.app.network.retrofit;

import com.focuslife.app.BuildConfig;
import com.focuslife.app.network.api.QWeatherApi;

import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * Retrofit 客户端单例 — 和风天气
 */
public class RetrofitClient {

    private static volatile RetrofitClient instance;
    private final QWeatherApi api;
    private final String apiKey;

    private RetrofitClient() {
        // 从 BuildConfig 读取 API Key
        apiKey = BuildConfig.QWEATHER_API_KEY;

        // OkHttp 日志拦截器
        HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
        logging.setLevel(BuildConfig.DEBUG
            ? HttpLoggingInterceptor.Level.BODY
            : HttpLoggingInterceptor.Level.NONE);

        // OkHttp 客户端
        OkHttpClient client = new OkHttpClient.Builder()
            .addInterceptor(logging)
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(15, TimeUnit.SECONDS)
            .writeTimeout(15, TimeUnit.SECONDS)
            .build();

        // Retrofit 实例
        Retrofit retrofit = new Retrofit.Builder()
            .baseUrl(QWeatherApi.BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .addCallAdapterFactory(RxJava3CallAdapterFactory.create())
            .build();

        api = retrofit.create(QWeatherApi.class);
    }

    public static RetrofitClient getInstance() {
        if (instance == null) {
            synchronized (RetrofitClient.class) {
                if (instance == null) {
                    instance = new RetrofitClient();
                }
            }
        }
        return instance;
    }

    public QWeatherApi getApi() {
        return api;
    }

    public String getApiKey() {
        return apiKey;
    }
}
