package com.focuslife.app.repository;

import androidx.lifecycle.LiveData;

import com.focuslife.app.database.AppDatabase;
import com.focuslife.app.database.dao.FocusRecordDao;
import com.focuslife.app.database.entity.FocusRecordEntity;

import java.util.List;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.schedulers.Schedulers;

/**
 * 专注仓库 — 封装 FocusRecordDao 访问
 */
public class FocusRepository {

    private final FocusRecordDao focusRecordDao;

    public FocusRepository(AppDatabase database) {
        this.focusRecordDao = database.focusRecordDao();
    }

    // ====== 查询 ======

    public LiveData<List<FocusRecordEntity>> getAllRecords() {
        return focusRecordDao.getAllRecords();
    }

    public Flowable<List<FocusRecordEntity>> getAllRecordsRx() {
        return focusRecordDao.getAllRecordsRx().subscribeOn(Schedulers.io());
    }

    public LiveData<List<FocusRecordEntity>> getRecordsByTaskId(long taskId) {
        return focusRecordDao.getRecordsByTaskId(taskId);
    }

    public Single<List<FocusRecordEntity>> getRecordsByDate(String date) {
        return focusRecordDao.getRecordsByDate(date).subscribeOn(Schedulers.io());
    }

    public Single<List<FocusRecordEntity>> getRecordsBetween(String startDate, String endDate) {
        return focusRecordDao.getRecordsBetween(startDate, endDate).subscribeOn(Schedulers.io());
    }

    public Single<Integer> getFocusMinutesByDate(String date) {
        return focusRecordDao.getFocusMinutesByDate(date).subscribeOn(Schedulers.io());
    }

    public Single<Integer> getPomodoroCountByDate(String date) {
        return focusRecordDao.getPomodoroCountByDate(date).subscribeOn(Schedulers.io());
    }

    public Single<Integer> getFocusMinutesBetween(String startDate, String endDate) {
        return focusRecordDao.getFocusMinutesBetween(startDate, endDate).subscribeOn(Schedulers.io());
    }

    public Single<Integer> getPomodoroCountBetween(String startDate, String endDate) {
        return focusRecordDao.getPomodoroCountBetween(startDate, endDate).subscribeOn(Schedulers.io());
    }

    public Single<List<FocusRecordDao.DailyFocusSummary>> getDailyFocusSummary() {
        return focusRecordDao.getDailyFocusSummary().subscribeOn(Schedulers.io());
    }

    // ====== 写入 ======

    public Single<Long> insert(FocusRecordEntity record) {
        return focusRecordDao.insert(record).subscribeOn(Schedulers.io());
    }

    public Completable update(FocusRecordEntity record) {
        return focusRecordDao.update(record).subscribeOn(Schedulers.io());
    }

    public Completable delete(FocusRecordEntity record) {
        return focusRecordDao.delete(record).subscribeOn(Schedulers.io());
    }
}
