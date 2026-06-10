package com.focuslife.app.repository;

import com.focuslife.app.database.AppDatabase;
import com.focuslife.app.database.dao.DailyStatsDao;
import com.focuslife.app.database.dao.FocusRecordDao;
import com.focuslife.app.database.dao.TaskDao;
import com.focuslife.app.database.entity.DailyStatsEntity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.schedulers.Schedulers;

/**
 * 统计仓库 — 计算效率指数和统计数据
 */
public class StatisticsRepository {

    private final TaskDao taskDao;
    private final FocusRecordDao focusRecordDao;
    private final DailyStatsDao dailyStatsDao;
    private final SimpleDateFormat dateFormat;

    public StatisticsRepository(AppDatabase database) {
        this.taskDao = database.taskDao();
        this.focusRecordDao = database.focusRecordDao();
        this.dailyStatsDao = database.dailyStatsDao();
        this.dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
    }

    // ====== 今日统计 ======

    /** 获取今天的 DailyStats（如果不存在则计算并创建） */
    public Single<DailyStatsEntity> getTodayStats() {
        String today = dateFormat.format(new Date());
        return dailyStatsDao.getStatsByDate(today)
            .subscribeOn(Schedulers.io())
            .flatMap(stats -> Single.just(stats))
            .onErrorResumeNext(throwable -> calculateAndSaveTodayStats());
    }

    /** 计算并保存今日统计 */
    private Single<DailyStatsEntity> calculateAndSaveTodayStats() {
        String today = dateFormat.format(new Date());
        return Single.zip(
            focusRecordDao.getFocusMinutesByDate(today),
            taskDao.getCompletedTaskCount(),
            focusRecordDao.getPomodoroCountByDate(today),
            (focusMinutes, completedTasks, pomodoroCount) -> {
                float score = calculateEfficiencyScore(completedTasks, focusMinutes);
                return new DailyStatsEntity(today, focusMinutes, completedTasks, pomodoroCount, score);
            }
        ).flatMap(stats ->
            dailyStatsDao.insertOrUpdate(stats)
                .andThen(dailyStatsDao.getStatsByDate(today))
        );
    }

    // ====== 周/月统计 ======

    /** 获取本周所有 DailyStats */
    public Single<List<DailyStatsEntity>> getWeekStats() {
        Calendar cal = Calendar.getInstance();
        String endDate = dateFormat.format(cal.getTime());
        // 回到本周一
        cal.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
        String startDate = dateFormat.format(cal.getTime());
        return dailyStatsDao.getStatsBetween(startDate, endDate).subscribeOn(Schedulers.io());
    }

    /** 获取本月所有 DailyStats */
    public Single<List<DailyStatsEntity>> getMonthStats() {
        Calendar cal = Calendar.getInstance();
        String endDate = dateFormat.format(cal.getTime());
        cal.set(Calendar.DAY_OF_MONTH, 1);
        String startDate = dateFormat.format(cal.getTime());
        return dailyStatsDao.getStatsBetween(startDate, endDate).subscribeOn(Schedulers.io());
    }

    /** 获取本周日期范围 */
    public Single<String[]> getWeekRange() {
        Calendar cal = Calendar.getInstance();
        String endDate = dateFormat.format(cal.getTime());
        cal.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
        String startDate = dateFormat.format(cal.getTime());
        return Single.just(new String[]{startDate, endDate});
    }

    /** 获取本月日期范围 */
    public Single<String[]> getMonthRange() {
        Calendar cal = Calendar.getInstance();
        String endDate = dateFormat.format(cal.getTime());
        cal.set(Calendar.DAY_OF_MONTH, 1);
        String startDate = dateFormat.format(cal.getTime());
        return Single.just(new String[]{startDate, endDate});
    }

    // ====== 图表数据 ======

    /** 每日专注摘要（折线图） */
    public Single<List<FocusRecordDao.DailyFocusSummary>> getDailyFocusSummary() {
        return focusRecordDao.getDailyFocusSummary().subscribeOn(Schedulers.io());
    }

    /** 分类统计（柱状图） */
    public Single<List<TaskDao.CategoryCount>> getCategoryCounts() {
        return taskDao.getCategoryCounts().subscribeOn(Schedulers.io());
    }

    /** 任务完成率（饼图） */
    public Single<float[]> getTaskCompletionRate() {
        return Single.zip(
            taskDao.getTotalTaskCount(),
            taskDao.getCompletedTaskCount(),
            (total, completed) -> new float[]{completed, total - completed}
        ).subscribeOn(Schedulers.io());
    }

    // ====== 效率指数计算 ======

    /**
     * 效率指数公式：
     * 效率指数 = (任务完成率 × 0.5) + (专注时长达标率 × 0.3) + (连续打卡率 × 0.2)
     * 评分范围 0 ~ 100
     */
    private float calculateEfficiencyScore(int completedTasks, int focusMinutes) {
        // 任务完成率（假设目标每日5个任务）
        float taskRate = Math.min(completedTasks / 5.0f, 1.0f) * 100;

        // 专注时长达标率（假设目标每日120分钟=2小时）
        float focusRate = Math.min(focusMinutes / 120.0f, 1.0f) * 100;

        // 连续打卡率（简化：当日有专注则100%，否则0%）
        float streakRate = (focusMinutes > 0 || completedTasks > 0) ? 100f : 0f;

        return taskRate * 0.5f + focusRate * 0.3f + streakRate * 0.2f;
    }

    /** 获取效率等级文字 */
    public static String getEfficiencyLevel(float score) {
        if (score >= 85) return "优秀";
        if (score >= 70) return "良好";
        if (score >= 50) return "一般";
        return "待提升";
    }

    /** 获取所有历史 DailyStats */
    public Single<List<DailyStatsEntity>> getAllStats() {
        return dailyStatsDao.getAllStats().subscribeOn(Schedulers.io());
    }
}
