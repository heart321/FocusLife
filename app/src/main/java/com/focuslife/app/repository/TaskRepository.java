package com.focuslife.app.repository;

import androidx.lifecycle.LiveData;

import com.focuslife.app.database.AppDatabase;
import com.focuslife.app.database.dao.TaskDao;
import com.focuslife.app.database.entity.TaskEntity;

import java.util.List;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.schedulers.Schedulers;

/**
 * 任务仓库 — 封装 TaskDao 访问
 */
public class TaskRepository {

    private final TaskDao taskDao;

    public TaskRepository(AppDatabase database) {
        this.taskDao = database.taskDao();
    }

    // ====== 查询 ======

    public LiveData<List<TaskEntity>> getAllTasks() {
        return taskDao.getAllTasks();
    }

    public Flowable<List<TaskEntity>> getAllTasksRx() {
        return taskDao.getAllTasksRx().subscribeOn(Schedulers.io());
    }

    public LiveData<List<TaskEntity>> getTasksByCategory(String category) {
        return taskDao.getTasksByCategory(category);
    }

    public LiveData<List<TaskEntity>> searchTasks(String keyword) {
        return taskDao.searchTasks(keyword);
    }

    public Single<TaskEntity> getTaskById(long taskId) {
        return taskDao.getTaskById(taskId).subscribeOn(Schedulers.io());
    }

    public LiveData<Integer> getTodayTaskCount() {
        return taskDao.getTodayTaskCount();
    }

    public LiveData<Integer> getTodayCompletedCount() {
        return taskDao.getTodayCompletedCount();
    }

    public Single<Integer> getTotalTaskCount() {
        return taskDao.getTotalTaskCount().subscribeOn(Schedulers.io());
    }

    public Single<Integer> getCompletedTaskCount() {
        return taskDao.getCompletedTaskCount().subscribeOn(Schedulers.io());
    }

    public Single<List<TaskDao.CategoryCount>> getCategoryCounts() {
        return taskDao.getCategoryCounts().subscribeOn(Schedulers.io());
    }

    // ====== 写入 ======

    public Single<Long> insert(TaskEntity task) {
        return taskDao.insert(task).subscribeOn(Schedulers.io());
    }

    public Completable update(TaskEntity task) {
        return taskDao.update(task).subscribeOn(Schedulers.io());
    }

    public Completable delete(TaskEntity task) {
        return taskDao.delete(task).subscribeOn(Schedulers.io());
    }

    public Completable deleteById(long taskId) {
        return taskDao.deleteById(taskId).subscribeOn(Schedulers.io());
    }
}
