package com.focuslife.app.database.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * 任务实体 — 对应 task_table
 */
@Entity(tableName = "task_table")
public class TaskEntity {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    private long id;

    @ColumnInfo(name = "title")
    private String title;

    @ColumnInfo(name = "description")
    private String description;

    /** 优先级：0=低, 1=中, 2=高 */
    @ColumnInfo(name = "priority")
    private int priority;

    /** 状态：0=待完成, 1=进行中, 2=已完成 */
    @ColumnInfo(name = "status")
    private int status;

    /** 分类：学习/工作/阅读/运动/其他 */
    @ColumnInfo(name = "category")
    private String category;

    /** 截止时间戳（毫秒） */
    @ColumnInfo(name = "deadline")
    private long deadline;

    /** 创建时间戳（毫秒） */
    @ColumnInfo(name = "createTime")
    private long createTime;

    // ====== 构造函数 ======

    public TaskEntity(String title, String description, int priority, int status,
                      String category, long deadline, long createTime) {
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.category = category;
        this.deadline = deadline;
        this.createTime = createTime;
    }

    // ====== Getter / Setter ======

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getPriority() { return priority; }
    public void setPriority(int priority) { this.priority = priority; }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public long getDeadline() { return deadline; }
    public void setDeadline(long deadline) { this.deadline = deadline; }

    public long getCreateTime() { return createTime; }
    public void setCreateTime(long createTime) { this.createTime = createTime; }
}
