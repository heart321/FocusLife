package com.focuslife.app.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.focuslife.app.database.AppDatabase;
import com.focuslife.app.database.dao.FocusRecordDao;
import com.focuslife.app.database.dao.TaskDao;
import com.focuslife.app.database.entity.DailyStatsEntity;
import com.focuslife.app.repository.FocusRepository;
import com.focuslife.app.repository.StatisticsRepository;
import com.focuslife.app.repository.TaskRepository;

import java.util.List;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

/**
 * 统计页 ViewModel — 效率数据分析和图表数据
 */
public class StatisticsViewModel extends AndroidViewModel {

    private final StatisticsRepository statisticsRepository;
    private final TaskRepository taskRepository;
    private final CompositeDisposable disposables = new CompositeDisposable();

    // ====== LiveData ======
    private final MutableLiveData<DailyStatsEntity> todayStats = new MutableLiveData<>();
    private final MutableLiveData<List<DailyStatsEntity>> weekStats = new MutableLiveData<>();
    private final MutableLiveData<List<DailyStatsEntity>> monthStats = new MutableLiveData<>();
    private final MutableLiveData<List<FocusRecordDao.DailyFocusSummary>> focusTrend = new MutableLiveData<>();
    private final MutableLiveData<List<TaskDao.CategoryCount>> categoryCounts = new MutableLiveData<>();
    private final MutableLiveData<float[]> completionRate = new MutableLiveData<>();
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>(false);

    public StatisticsViewModel(@NonNull Application application) {
        super(application);
        AppDatabase db = AppDatabase.getInstance(application);
        statisticsRepository = new StatisticsRepository(db);
        taskRepository = new TaskRepository(db);

        loadAllStats();
    }

    /** 加载所有统计数据 */
    public void loadAllStats() {
        isLoading.setValue(true);

        // 加载今日统计
        disposables.add(statisticsRepository.getTodayStats()
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(todayStats::setValue));

        // 加载本周统计
        disposables.add(statisticsRepository.getWeekStats()
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(weekStats::setValue));

        // 加载本月统计
        disposables.add(statisticsRepository.getMonthStats()
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(monthStats::setValue));

        // 加载专注趋势（折线图数据）
        disposables.add(statisticsRepository.getDailyFocusSummary()
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                focusTrend::setValue,
                e -> focusTrend.setValue(null)
            ));

        // 加载分类统计（柱状图数据）
        disposables.add(statisticsRepository.getCategoryCounts()
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                categoryCounts::setValue,
                e -> categoryCounts.setValue(null)
            ));

        // 加载完成率（饼图数据）
        disposables.add(statisticsRepository.getTaskCompletionRate()
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                completionRate::setValue,
                e -> completionRate.setValue(new float[]{0, 0})
            ));

        // 加载完成
        disposables.add(statisticsRepository.getTodayStats()
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                s -> isLoading.setValue(false),
                e -> isLoading.setValue(false)
            ));
    }

    /** 格式化效率指数 */
    public static String formatScore(float score) {
        return String.format("%.0f", score);
    }

    /** 获取效率等级 */
    public static String getLevel(float score) {
        return StatisticsRepository.getEfficiencyLevel(score);
    }

    // ====== Getter ======

    public LiveData<DailyStatsEntity> getTodayStats() { return todayStats; }
    public LiveData<List<DailyStatsEntity>> getWeekStats() { return weekStats; }
    public LiveData<List<DailyStatsEntity>> getMonthStats() { return monthStats; }
    public LiveData<List<FocusRecordDao.DailyFocusSummary>> getFocusTrend() { return focusTrend; }
    public LiveData<List<TaskDao.CategoryCount>> getCategoryCounts() { return categoryCounts; }
    public LiveData<float[]> getCompletionRate() { return completionRate; }
    public LiveData<Boolean> getIsLoading() { return isLoading; }

    @Override
    protected void onCleared() {
        super.onCleared();
        disposables.clear();
    }
}
