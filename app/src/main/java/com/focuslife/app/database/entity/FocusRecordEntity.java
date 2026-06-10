package com.focuslife.app.database.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/**
 * 专注记录实体 — 对应 focus_record_table
 * 外键关联 TaskEntity
 */
@Entity(
    tableName = "focus_record_table",
    foreignKeys = @ForeignKey(
        entity = TaskEntity.class,
        parentColumns = "id",
        childColumns = "taskId",
        onDelete = ForeignKey.CASCADE
    ),
    indices = @Index("taskId")
)
public class FocusRecordEntity {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    private long id;

    @ColumnInfo(name = "taskId")
    private long taskId;

    /** 开始时间戳（毫秒） */
    @ColumnInfo(name = "startTime")
    private long startTime;

    /** 结束时间戳（毫秒） */
    @ColumnInfo(name = "endTime")
    private long endTime;

    /** 专注时长（分钟） */
    @ColumnInfo(name = "duration")
    private int duration;

    /** 日期（yyyy-MM-dd 格式） */
    @ColumnInfo(name = "createDate")
    private String createDate;

    // ====== 构造函数 ======

    public FocusRecordEntity(long taskId, long startTime, long endTime, int duration, String createDate) {
        this.taskId = taskId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.duration = duration;
        this.createDate = createDate;
    }

    // ====== Getter / Setter ======

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getTaskId() { return taskId; }
    public void setTaskId(long taskId) { this.taskId = taskId; }

    public long getStartTime() { return startTime; }
    public void setStartTime(long startTime) { this.startTime = startTime; }

    public long getEndTime() { return endTime; }
    public void setEndTime(long endTime) { this.endTime = endTime; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    public String getCreateDate() { return createDate; }
    public void setCreateDate(String createDate) { this.createDate = createDate; }
}
