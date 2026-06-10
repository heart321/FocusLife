package com.focuslife.app.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.focuslife.app.database.AppDatabase;
import com.focuslife.app.database.entity.TaskEntity;
import com.focuslife.app.repository.TaskRepository;

import java.util.List;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

/**
 * 任务列表 ViewModel
 */
public class TaskViewModel extends AndroidViewModel {

    private final TaskRepository taskRepository;
    private final CompositeDisposable disposables = new CompositeDisposable();

    // ====== LiveData ======
    private final MutableLiveData<List<TaskEntity>> tasks = new MutableLiveData<>();
    private final MutableLiveData<String> currentCategory = new MutableLiveData<>("全部");
    private final MutableLiveData<String> searchKeyword = new MutableLiveData<>("");
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>(false);

    public TaskViewModel(@NonNull Application application) {
        super(application);
        taskRepository = new TaskRepository(AppDatabase.getInstance(application));
        loadAllTasks();
    }

    /** 加载全部任务 */
    public void loadAllTasks() {
        isLoading.setValue(true);
        disposables.add(taskRepository.getAllTasksRx()
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                taskList -> {
                    tasks.setValue(taskList);
                    isLoading.setValue(false);
                },
                e -> isLoading.setValue(false)
            ));
    }

    /** 按分类筛选 */
    public void filterByCategory(String category) {
        currentCategory.setValue(category);
        if ("全部".equals(category)) {
            loadAllTasks();
        } else {
            isLoading.setValue(true);
            disposables.add(taskRepository.getAllTasksRx()
                .map(list -> {
                    java.util.ArrayList<com.focuslife.app.database.entity.TaskEntity> filtered =
                        new java.util.ArrayList<>();
                    for (com.focuslife.app.database.entity.TaskEntity t : list) {
                        if (category.equals(t.getCategory())) {
                            filtered.add(t);
                        }
                    }
                    return filtered;
                })
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                    filtered -> {
                        tasks.setValue(filtered);
                        isLoading.setValue(false);
                    },
                    e -> isLoading.setValue(false)
                ));
        }
    }

    /** 搜索任务 */
    public void searchTasks(String keyword) {
        searchKeyword.setValue(keyword);
        if (keyword == null || keyword.isEmpty()) {
            loadAllTasks();
        } else {
            isLoading.setValue(true);
            String lowerKeyword = keyword.toLowerCase();
            disposables.add(taskRepository.getAllTasksRx()
                .map(list -> {
                    java.util.ArrayList<com.focuslife.app.database.entity.TaskEntity> filtered =
                        new java.util.ArrayList<>();
                    for (com.focuslife.app.database.entity.TaskEntity t : list) {
                        if (t.getTitle() != null &&
                            t.getTitle().toLowerCase().contains(lowerKeyword)) {
                            filtered.add(t);
                        }
                    }
                    return filtered;
                })
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                    filtered -> {
                        tasks.setValue(filtered);
                        isLoading.setValue(false);
                    },
                    e -> isLoading.setValue(false)
                ));
        }
    }

    /** 添加任务 */
    public void addTask(TaskEntity task) {
        disposables.add(taskRepository.insert(task)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                id -> loadAllTasks(),
                Throwable::printStackTrace
            ));
    }

    /** 更新任务 */
    public void updateTask(TaskEntity task) {
        disposables.add(taskRepository.update(task)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                () -> loadAllTasks(),
                Throwable::printStackTrace
            ));
    }

    /** 删除任务 */
    public void deleteTask(TaskEntity task) {
        disposables.add(taskRepository.delete(task)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                () -> loadAllTasks(),
                Throwable::printStackTrace
            ));
    }

    /** 完成任务 */
    public void completeTask(TaskEntity task) {
        task.setStatus(2); // 已完成
        updateTask(task);
    }

    // ====== Getter ======

    public LiveData<List<TaskEntity>> getTasks() { return tasks; }
    public LiveData<String> getCurrentCategory() { return currentCategory; }
    public LiveData<Boolean> getIsLoading() { return isLoading; }

    @Override
    protected void onCleared() {
        super.onCleared();
        disposables.clear();
    }
}
