package com.focuslife.app.database.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.focuslife.app.database.entity.DailyStatsEntity;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Single;

/**
 * 每日统计 DAO — daily_stats_table 数据访问
 */
@Dao
public interface DailyStatsDao {

    /** 按日期查询 */
    @Query("SELECT * FROM daily_stats_table WHERE date = :date LIMIT 1")
    Single<DailyStatsEntity> getStatsByDate(String date);

    /** 按日期范围查询（用于周/月统计） */
    @Query("SELECT * FROM daily_stats_table WHERE date BETWEEN :startDate AND :endDate ORDER BY date")
    Single<java.util.List<DailyStatsEntity>> getStatsBetween(String startDate, String endDate);

    /** 所有历史统计 */
    @Query("SELECT * FROM daily_stats_table ORDER BY date DESC")
    Single<java.util.List<DailyStatsEntity>> getAllStats();

    /** 插入或替换 */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insertOrUpdate(DailyStatsEntity stats);

    /** 更新效率指数 */
    @Query("UPDATE daily_stats_table SET efficiencyScore = :score WHERE date = :date")
    Completable updateEfficiencyScore(String date, float score);
}
