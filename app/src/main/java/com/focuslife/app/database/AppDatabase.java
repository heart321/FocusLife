package com.focuslife.app.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.focuslife.app.database.dao.DailyStatsDao;
import com.focuslife.app.database.dao.FocusRecordDao;
import com.focuslife.app.database.dao.TaskDao;
import com.focuslife.app.database.entity.DailyStatsEntity;
import com.focuslife.app.database.entity.FocusRecordEntity;
import com.focuslife.app.database.entity.TaskEntity;

/**
 * Room 数据库 — FocusLife 核心数据库
 * 包含三张表：task_table / focus_record_table / daily_stats_table
 */
@Database(
    entities = {
        TaskEntity.class,
        FocusRecordEntity.class,
        DailyStatsEntity.class
    },
    version = 1,
    exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {

    private static volatile AppDatabase INSTANCE;

    // ====== DAO 抽象方法 ======

    public abstract TaskDao taskDao();
    public abstract FocusRecordDao focusRecordDao();
    public abstract DailyStatsDao dailyStatsDao();

    // ====== 单例获取 ======

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                        context.getApplicationContext(),
                        AppDatabase.class,
                        "focuslife_db"
                    )
                    .fallbackToDestructiveMigration()
                    .build();
                }
            }
        }
        return INSTANCE;
    }
}
