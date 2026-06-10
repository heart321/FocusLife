package com.focuslife.app;

import android.app.Application;

import com.focuslife.app.database.AppDatabase;

/**
 * FocusLife Application — 全局初始化入口
 */
public class FocusLifeApp extends Application {

    private static AppDatabase database;

    @Override
    public void onCreate() {
        super.onCreate();
        database = AppDatabase.getInstance(this);
    }

    /** 获取数据库实例 */
    public static AppDatabase getDatabase() {
        return database;
    }
}
