package com.focuslife.app.database.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * 每日统计实体 — 对应 daily_stats_table
 * 独立统计表，缓存每日效率数据
 */
@Entity(tableName = "daily_stats_table")
public class DailyStatsEntity {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    private long id;

    /** 日期（yyyy-MM-dd 格式） */
    @ColumnInfo(name = "date")
    private String date;

    /** 专注时长（分钟） */
    @ColumnInfo(name = "focusMinutes")
    private int focusMinutes;

    /** 已完成任务数 */
    @ColumnInfo(name = "completedTasks")
    private int completedTasks;

    /** 番茄钟次数 */
    @ColumnInfo(name = "pomodoroCount")
    private int pomodoroCount;

    /** 效率指数（0~100） */
    @ColumnInfo(name = "efficiencyScore")
    private float efficiencyScore;

    // ====== 构造函数 ======

    public DailyStatsEntity(String date, int focusMinutes, int completedTasks,
                            int pomodoroCount, float efficiencyScore) {
        this.date = date;
        this.focusMinutes = focusMinutes;
        this.completedTasks = completedTasks;
        this.pomodoroCount = pomodoroCount;
        this.efficiencyScore = efficiencyScore;
    }

    // ====== Getter / Setter ======

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public int getFocusMinutes() { return focusMinutes; }
    public void setFocusMinutes(int focusMinutes) { this.focusMinutes = focusMinutes; }

    public int getCompletedTasks() { return completedTasks; }
    public void setCompletedTasks(int completedTasks) { this.completedTasks = completedTasks; }

    public int getPomodoroCount() { return pomodoroCount; }
    public void setPomodoroCount(int pomodoroCount) { this.pomodoroCount = pomodoroCount; }

    public float getEfficiencyScore() { return efficiencyScore; }
    public void setEfficiencyScore(float efficiencyScore) { this.efficiencyScore = efficiencyScore; }
}
