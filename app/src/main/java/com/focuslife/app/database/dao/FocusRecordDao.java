package com.focuslife.app.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.focuslife.app.database.entity.FocusRecordEntity;

import java.util.List;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Single;

/**
 * 专注记录 DAO — focus_record_table 数据访问
 */
@Dao
public interface FocusRecordDao {

    // ====== 查询 ======

    /** 获取所有专注记录（按开始时间降序） */
    @Query("SELECT * FROM focus_record_table ORDER BY startTime DESC")
    LiveData<List<FocusRecordEntity>> getAllRecords();

    /** RxJava 版本 */
    @Query("SELECT * FROM focus_record_table ORDER BY startTime DESC")
    Flowable<List<FocusRecordEntity>> getAllRecordsRx();

    /** 按任务ID查询 */
    @Query("SELECT * FROM focus_record_table WHERE taskId = :taskId ORDER BY startTime DESC")
    LiveData<List<FocusRecordEntity>> getRecordsByTaskId(long taskId);

    /** 按日期查询 */
    @Query("SELECT * FROM focus_record_table WHERE createDate = :date ORDER BY startTime DESC")
    Single<List<FocusRecordEntity>> getRecordsByDate(String date);

    /** 按日期范围查询 */
    @Query("SELECT * FROM focus_record_table WHERE createDate BETWEEN :startDate AND :endDate")
    Single<List<FocusRecordEntity>> getRecordsBetween(String startDate, String endDate);

    /** 今日专注总时长（分钟） */
    @Query("SELECT COALESCE(SUM(duration), 0) FROM focus_record_table WHERE createDate = :date")
    Single<Integer> getFocusMinutesByDate(String date);

    /** 今日番茄钟次数 */
    @Query("SELECT COUNT(*) FROM focus_record_table WHERE createDate = :date")
    Single<Integer> getPomodoroCountByDate(String date);

    /** 本周专注时长（分钟） */
    @Query("SELECT COALESCE(SUM(duration), 0) FROM focus_record_table " +
           "WHERE createDate BETWEEN :weekStart AND :weekEnd")
    Single<Integer> getFocusMinutesBetween(String weekStart, String weekEnd);

    /** 本周番茄钟次数 */
    @Query("SELECT COUNT(*) FROM focus_record_table " +
           "WHERE createDate BETWEEN :weekStart AND :weekEnd")
    Single<Integer> getPomodoroCountBetween(String weekStart, String weekEnd);

    /** 按日期分组统计每日专注时长（用于折线图） */
    @Query("SELECT createDate, SUM(duration) as totalMinutes " +
           "FROM focus_record_table GROUP BY createDate ORDER BY createDate")
    Single<List<DailyFocusSummary>> getDailyFocusSummary();

    // ====== 写入 ======

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Single<Long> insert(FocusRecordEntity record);

    @Update
    Completable update(FocusRecordEntity record);

    @Delete
    Completable delete(FocusRecordEntity record);

    /**
     * 每日专注摘要
     */
    class DailyFocusSummary {
        public String createDate;
        public int totalMinutes;
    }
}
