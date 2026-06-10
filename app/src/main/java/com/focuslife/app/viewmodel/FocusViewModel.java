package com.focuslife.app.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.focuslife.app.database.AppDatabase;
import com.focuslife.app.database.entity.FocusRecordEntity;
import com.focuslife.app.database.entity.TaskEntity;
import com.focuslife.app.repository.FocusRepository;
import com.focuslife.app.repository.TaskRepository;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

/**
 * 番茄钟 ViewModel — 管理专注计时和状态
 */
public class FocusViewModel extends AndroidViewModel {

    private final FocusRepository focusRepository;
    private final TaskRepository taskRepository;
    private final CompositeDisposable disposables = new CompositeDisposable();
    private final SimpleDateFormat dateFormat;

    // ====== 计时参数 ======
    private int focusMinutes = 25;
    private int shortBreakMinutes = 5;
    private int longBreakMinutes = 15;
    private int cyclesBeforeLongBreak = 4;

    // ====== 状态 ======
    public enum FocusState { IDLE, RUNNING, PAUSED, COMPLETED }

    private final MutableLiveData<FocusState> focusState = new MutableLiveData<>(FocusState.IDLE);
    private final MutableLiveData<Long> remainingMillis = new MutableLiveData<>(0L);
    private final MutableLiveData<Long> totalMillis = new MutableLiveData<>(0L);
    private final MutableLiveData<Boolean> isBreak = new MutableLiveData<>(false);
    private final MutableLiveData<Integer> currentCycle = new MutableLiveData<>(0);
    private final MutableLiveData<Long> selectedTaskId = new MutableLiveData<>(-1L);
    private final MutableLiveData<List<TaskEntity>> recentTasks = new MutableLiveData<>();

    private long sessionStartTime = 0;
    private int completedCycles = 0;

    public FocusViewModel(@NonNull Application application) {
        super(application);
        AppDatabase db = AppDatabase.getInstance(application);
        focusRepository = new FocusRepository(db);
        taskRepository = new TaskRepository(db);
        dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

        // 初始化默认时长
        updateTotalMillis();
        loadRecentTasks();
    }

    private void updateTotalMillis() {
        totalMillis.setValue(focusMinutes * 60 * 1000L);
        remainingMillis.setValue(focusMinutes * 60 * 1000L);
    }

    private void loadRecentTasks() {
        disposables.add(taskRepository.getAllTasksRx()
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(recentTasks::setValue));
    }

    // ====== 计时操作 ======

    /** 开始专注 */
    public void startFocus() {
        sessionStartTime = System.currentTimeMillis();
        focusState.setValue(FocusState.RUNNING);
        isBreak.setValue(false);
        currentCycle.setValue(completedCycles + 1);
        totalMillis.setValue(focusMinutes * 60 * 1000L);
        remainingMillis.setValue(focusMinutes * 60 * 1000L);
    }

    /** 暂停 */
    public void pause() {
        focusState.setValue(FocusState.PAUSED);
    }

    /** 继续 */
    public void resume() {
        focusState.setValue(FocusState.RUNNING);
    }

    /** 供 Fragment 的 CountDownTimer 更新剩余时间 */
    public void updateRemainingMillis(long millis) {
        remainingMillis.setValue(millis);
    }

    /** 结束（提前终止或完成） */
    public void stop() {
        long now = System.currentTimeMillis();
        int actualMinutes = (int) ((now - sessionStartTime) / 60000);

        // 保存专注记录
        if (actualMinutes > 0 && !Boolean.TRUE.equals(isBreak.getValue())) {
            FocusRecordEntity record = new FocusRecordEntity(
                selectedTaskId.getValue() != null ? selectedTaskId.getValue() : -1,
                sessionStartTime,
                now,
                actualMinutes,
                dateFormat.format(new Date())
            );
            disposables.add(focusRepository.insert(record)
                .subscribeOn(Schedulers.io())
                .subscribe());
        }

        completedCycles++;
        focusState.setValue(FocusState.COMPLETED);

        // 判断是否进入休息
        if (completedCycles % cyclesBeforeLongBreak == 0) {
            startBreak(longBreakMinutes);
        } else {
            startBreak(shortBreakMinutes);
        }
    }

    /** 开始休息 */
    private void startBreak(int breakMinutes) {
        isBreak.setValue(true);
        focusState.setValue(FocusState.RUNNING);
        totalMillis.setValue(breakMinutes * 60 * 1000L);
        remainingMillis.setValue(breakMinutes * 60 * 1000L);
    }

    /** 重置为待开始状态 */
    public void reset() {
        focusState.setValue(FocusState.IDLE);
        isBreak.setValue(false);
        updateTotalMillis();
    }

    // ====== 设置 ======

    public void setFocusMinutes(int minutes) {
        this.focusMinutes = minutes;
        updateTotalMillis();
    }

    public void setShortBreakMinutes(int minutes) {
        this.shortBreakMinutes = minutes;
    }

    public void setLongBreakMinutes(int minutes) {
        this.longBreakMinutes = minutes;
    }

    public void setCyclesBeforeLongBreak(int cycles) {
        this.cyclesBeforeLongBreak = cycles;
    }

    public void setSelectedTaskId(long taskId) {
        this.selectedTaskId.setValue(taskId);
    }

    // ====== Getter ======

    public LiveData<FocusState> getFocusState() { return focusState; }
    public LiveData<Long> getRemainingMillis() { return remainingMillis; }
    public LiveData<Long> getTotalMillis() { return totalMillis; }
    public LiveData<Boolean> getIsBreak() { return isBreak; }
    public LiveData<Integer> getCurrentCycle() { return currentCycle; }
    public LiveData<Long> getSelectedTaskId() { return selectedTaskId; }
    public LiveData<List<TaskEntity>> getRecentTasks() { return recentTasks; }
    public int getFocusMinutes() { return focusMinutes; }
    public int getShortBreakMinutes() { return shortBreakMinutes; }
    public int getLongBreakMinutes() { return longBreakMinutes; }

    /** 格式化毫秒为 mm:ss */
    public static String formatTime(long millis) {
        long totalSeconds = millis / 1000;
        long minutes = totalSeconds / 60;
        long seconds = totalSeconds % 60;
        return String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds);
    }

    /** 计算进度百分比 */
    public static float getProgress(long remaining, long total) {
        if (total == 0) return 0f;
        return 1f - ((float) remaining / total);
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        disposables.clear();
    }
}
