package com.focuslife.app.ui.activity;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.CountDownTimer;
import android.os.IBinder;

import androidx.core.app.NotificationCompat;

/**
 * 番茄钟前台服务 — 后台计时（为将来扩展保留）
 * 当前版本番茄钟在 FocusFragment 中通过 CountDownTimer 实现，
 * 此 Service 用于后续支持后台运行番茄钟。
 */
public class FocusTimerService extends Service {

    private static final String CHANNEL_ID = "focus_timer_channel";
    private static final int NOTIFICATION_ID = 1001;

    private CountDownTimer countDownTimer;
    private long remainingMillis;
    private boolean isRunning = false;

    @Override
    public void onCreate() {
        super.onCreate();
        createNotificationChannel();
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        String action = intent != null ? intent.getStringExtra("action") : null;

        if ("start".equals(action)) {
            long totalMillis = intent.getLongExtra("total_millis", 25 * 60 * 1000);
            startTimer(totalMillis);
        } else if ("stop".equals(action)) {
            stopTimer();
            stopSelf();
        }

        return START_STICKY;
    }

    private void startTimer(long totalMillis) {
        remainingMillis = totalMillis;
        isRunning = true;

        // 前台通知
        Notification notification = buildNotification("专注中...");
        startForeground(NOTIFICATION_ID, notification);

        countDownTimer = new CountDownTimer(remainingMillis, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                remainingMillis = millisUntilFinished;
            }

            @Override
            public void onFinish() {
                isRunning = false;
                Notification finishNotification = buildNotification("专注完成！");
                NotificationManager nm = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
                if (nm != null) nm.notify(NOTIFICATION_ID, finishNotification);
                stopForeground(false);
                stopSelf();
            }
        }.start();
    }

    private void stopTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        isRunning = false;
    }

    private Notification buildNotification(String content) {
        Intent intent = new Intent(this, MainActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(
            this, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        return new NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("FocusLife 专注")
            .setContentText(content)
            .setSmallIcon(android.R.drawable.ic_media_play)
            .setContentIntent(pendingIntent)
            .setOngoing(true)
            .build();
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                CHANNEL_ID,
                "番茄钟计时",
                NotificationManager.IMPORTANCE_LOW
            );
            channel.setDescription("番茄钟后台计时通知");
            NotificationManager nm = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
            if (nm != null) nm.createNotificationChannel(channel);
        }
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public void onDestroy() {
        stopTimer();
        super.onDestroy();
    }
}
