package com.focuslife.app.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.focuslife.app.database.entity.TaskEntity;

import java.util.List;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Single;

/**
 * 任务 DAO — task_table 数据访问
 */
@Dao
public interface TaskDao {

    // ====== 查询 ======

    /** 获取所有任务（按优先级降序、创建时间降序） */
    @Query("SELECT * FROM task_table ORDER BY priority DESC, createTime DESC")
    LiveData<List<TaskEntity>> getAllTasks();

    /** RxJava 版本 */
    @Query("SELECT * FROM task_table ORDER BY priority DESC, createTime DESC")
    Flowable<List<TaskEntity>> getAllTasksRx();

    /** 按分类查询 */
    @Query("SELECT * FROM task_table WHERE category = :category ORDER BY priority DESC")
    LiveData<List<TaskEntity>> getTasksByCategory(String category);

    /** 按状态查询 */
    @Query("SELECT * FROM task_table WHERE status = :status ORDER BY priority DESC")
    LiveData<List<TaskEntity>> getTasksByStatus(int status);

    /** 按标题搜索 */
    @Query("SELECT * FROM task_table WHERE title LIKE '%' || :keyword || '%'")
    LiveData<List<TaskEntity>> searchTasks(String keyword);

    /** 获取单个任务 */
    @Query("SELECT * FROM task_table WHERE id = :taskId")
    Single<TaskEntity> getTaskById(long taskId);

    /** 今日任务数量 */
    @Query("SELECT COUNT(*) FROM task_table WHERE date(createTime / 1000, 'unixepoch') = date('now')")
    LiveData<Integer> getTodayTaskCount();

    /** 今日已完成任务数量 */
    @Query("SELECT COUNT(*) FROM task_table WHERE status = 2 AND date(createTime / 1000, 'unixepoch') = date('now')")
    LiveData<Integer> getTodayCompletedCount();

    /** 总任务数 */
    @Query("SELECT COUNT(*) FROM task_table")
    Single<Integer> getTotalTaskCount();

    /** 已完成任务数 */
    @Query("SELECT COUNT(*) FROM task_table WHERE status = 2")
    Single<Integer> getCompletedTaskCount();

    /** 按分类统计任务数 */
    @Query("SELECT category, COUNT(*) as count FROM task_table GROUP BY category")
    Single<List<CategoryCount>> getCategoryCounts();

    // ====== 写入 ======

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Single<Long> insert(TaskEntity task);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Single<List<Long>> insertAll(List<TaskEntity> tasks);

    @Update
    Completable update(TaskEntity task);

    @Delete
    Completable delete(TaskEntity task);

    @Query("DELETE FROM task_table WHERE id = :taskId")
    Completable deleteById(long taskId);

    /**
     * 分类统计结果映射
     */
    class CategoryCount {
        public String category;
        public int count;
    }
}
