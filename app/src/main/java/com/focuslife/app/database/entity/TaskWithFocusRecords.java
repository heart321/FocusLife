package com.focuslife.app.database.entity;

import androidx.room.Embedded;
import androidx.room.Relation;

import java.util.List;

/**
 * 任务 + 关联专注记录 — Room 一对多关系
 */
public class TaskWithFocusRecords {

    @Embedded
    public TaskEntity task;

    @Relation(
        parentColumn = "id",
        entityColumn = "taskId"
    )
    public List<FocusRecordEntity> records;
}
