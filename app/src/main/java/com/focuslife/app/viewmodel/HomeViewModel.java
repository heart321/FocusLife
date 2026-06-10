package com.focuslife.app.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.focuslife.app.database.AppDatabase;
import com.focuslife.app.model.WeatherData;
import com.focuslife.app.repository.FocusRepository;
import com.focuslife.app.repository.StatisticsRepository;
import com.focuslife.app.repository.TaskRepository;
import com.focuslife.app.repository.WeatherRepository;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

/**
 * 首页 ViewModel — 汇总今日概览数据
 */
public class HomeViewModel extends AndroidViewModel {

    private final TaskRepository taskRepository;
    private final FocusRepository focusRepository;
    private final WeatherRepository weatherRepository;
    private final StatisticsRepository statisticsRepository;
    private final CompositeDisposable disposables = new CompositeDisposable();
    private final SimpleDateFormat dateFormat;

    // ====== LiveData ======
    private final MutableLiveData<String> greeting = new MutableLiveData<>();
    private final MutableLiveData<WeatherData> weather = new MutableLiveData<>();
    private final MutableLiveData<Integer> todayFocusMinutes = new MutableLiveData<>(0);
    private final MutableLiveData<Integer> todayPomodoroCount = new MutableLiveData<>(0);
    private final MutableLiveData<Integer> taskCount = new MutableLiveData<>(0);
    private final MutableLiveData<Integer> completedCount = new MutableLiveData<>(0);
    private final MutableLiveData<Boolean> weatherLoading = new MutableLiveData<>(false);
    private final MutableLiveData<String> weatherError = new MutableLiveData<>();

    public HomeViewModel(@NonNull Application application) {
        super(application);
        AppDatabase db = AppDatabase.getInstance(application);
        taskRepository = new TaskRepository(db);
        focusRepository = new FocusRepository(db);
        weatherRepository = new WeatherRepository(application);
        statisticsRepository = new StatisticsRepository(db);
        dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

        // 根据时间生成问候语
        updateGreeting();
        // 加载数据
        loadTodayData();
        loadWeather();
    }

    private void updateGreeting() {
        Calendar cal = Calendar.getInstance();
        int hour = cal.get(Calendar.HOUR_OF_DAY);
        if (hour < 11) {
            greeting.setValue("早上好 👋");
        } else if (hour < 14) {
            greeting.setValue("中午好 ☀");
        } else if (hour < 18) {
            greeting.setValue("下午好 🌤");
        } else {
            greeting.setValue("晚上好 🌙");
        }
    }

    /** 加载今日数据 */
    private void loadTodayData() {
        String today = dateFormat.format(new Date());

        // 今日专注时长
        disposables.add(focusRepository.getFocusMinutesByDate(today)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                todayFocusMinutes::setValue,
                e -> todayFocusMinutes.setValue(0)
            ));

        // 今日番茄钟次数
        disposables.add(focusRepository.getPomodoroCountByDate(today)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                todayPomodoroCount::setValue,
                e -> todayPomodoroCount.setValue(0)
            ));
    }

    /** 加载天气 */
    private void loadWeather() {
        // 优先显示缓存天气
        WeatherData cached = weatherRepository.getCachedWeather();
        weather.setValue(cached);

        // 后台请求最新天气（默认北京ID: 101010100）
        weatherLoading.setValue(true);
        disposables.add(weatherRepository.getWeatherNow("101010100")
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                data -> {
                    data.setCity(weatherRepository.getCachedCity());
                    weather.setValue(data);
                    weatherLoading.setValue(false);
                },
                e -> {
                    weatherError.setValue("天气获取失败");
                    weatherLoading.setValue(false);
                }
            ));
    }

    // ====== Getter ======

    public LiveData<String> getGreeting() { return greeting; }
    public LiveData<WeatherData> getWeather() { return weather; }
    public LiveData<Integer> getTodayFocusMinutes() { return todayFocusMinutes; }
    public LiveData<Integer> getTodayPomodoroCount() { return todayPomodoroCount; }
    public LiveData<Integer> getTaskCount() { return taskCount; }
    public LiveData<Integer> getCompletedCount() { return completedCount; }
    public LiveData<Boolean> getWeatherLoading() { return weatherLoading; }
    public LiveData<String> getWeatherError() { return weatherError; }

    /** 刷新天气 */
    public void refreshWeather() {
        loadWeather();
    }

    /** 格式化专注时长显示 */
    public static String formatFocusMinutes(int minutes) {
        if (minutes >= 60) {
            int hours = minutes / 60;
            int mins = minutes % 60;
            return hours + "h" + (mins > 0 ? mins + "m" : "");
        }
        return minutes + "m";
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        disposables.clear();
    }
}
