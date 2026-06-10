package com.focuslife.app.ui.fragment;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.focuslife.app.databinding.FragmentFocusBinding;
import com.focuslife.app.viewmodel.FocusViewModel;
import com.focuslife.app.viewmodel.FocusViewModel.FocusState;

/**
 * 番茄钟专注 Fragment — 核心计时页面
 */
public class FocusFragment extends Fragment {

    private FragmentFocusBinding binding;
    private FocusViewModel viewModel;
    private CountDownTimer countDownTimer;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentFocusBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(FocusViewModel.class);

        setupObservers();
        setupClickListeners();
    }

    private void setupObservers() {
        // 计时状态
        viewModel.getFocusState().observe(getViewLifecycleOwner(), this::updateUIForState);

        // 剩余时间
        viewModel.getRemainingMillis().observe(getViewLifecycleOwner(), millis -> {
            binding.tvTimer.setText(FocusViewModel.formatTime(millis));
            long total = viewModel.getTotalMillis().getValue() != null
                ? viewModel.getTotalMillis().getValue() : 1;
            float progress = FocusViewModel.getProgress(millis, total);
            binding.progressRing.setProgress((int) (progress * 100));
        });

        // 是否休息模式
        viewModel.getIsBreak().observe(getViewLifecycleOwner(), isBreak -> {
            binding.tvMode.setText(Boolean.TRUE.equals(isBreak) ? "休息中" : "专注中");
        });

        // 当前循环
        viewModel.getCurrentCycle().observe(getViewLifecycleOwner(), cycle -> {
            binding.tvCycle.setText("第 " + cycle + " 次");
        });
    }

    private void updateUIForState(FocusState state) {
        switch (state) {
            case IDLE:
                binding.btnStart.setText("开始");
                binding.btnStart.setVisibility(View.VISIBLE);
                binding.btnPause.setVisibility(View.GONE);
                binding.btnStop.setVisibility(View.GONE);
                binding.tvTimer.setText(FocusViewModel.formatTime(
                    viewModel.getFocusMinutes() * 60 * 1000L));
                binding.progressRing.setProgress(0);
                stopCountDown();
                break;

            case RUNNING:
                binding.btnStart.setVisibility(View.GONE);
                binding.btnPause.setVisibility(View.VISIBLE);
                binding.btnStop.setVisibility(View.VISIBLE);
                binding.btnPause.setText("暂停");
                startCountDown(viewModel.getRemainingMillis().getValue() != null
                    ? viewModel.getRemainingMillis().getValue()
                    : viewModel.getFocusMinutes() * 60 * 1000L);
                break;

            case PAUSED:
                binding.btnPause.setText("继续");
                stopCountDown();
                break;

            case COMPLETED:
                binding.btnStart.setVisibility(View.VISIBLE);
                binding.btnStart.setText("开始");
                binding.btnPause.setVisibility(View.GONE);
                binding.btnStop.setVisibility(View.GONE);
                stopCountDown();

                // 短暂显示完成提示
                binding.tvTimer.setText("完成!");
                new android.os.Handler(android.os.Looper.getMainLooper())
                    .postDelayed(() -> viewModel.reset(), 2000);
                break;
        }
    }

    private void startCountDown(long millis) {
        stopCountDown();
        countDownTimer = new CountDownTimer(millis, 50) {
            @Override
            public void onTick(long millisUntilFinished) {
                viewModel.updateRemainingMillis(millisUntilFinished);
            }

            @Override
            public void onFinish() {
                viewModel.stop();
            }
        }.start();
    }

    private void stopCountDown() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
            countDownTimer = null;
        }
    }

    private void setupClickListeners() {
        binding.btnStart.setOnClickListener(v -> viewModel.startFocus());
        binding.btnPause.setOnClickListener(v -> {
            FocusState state = viewModel.getFocusState().getValue();
            if (state == FocusState.PAUSED) {
                viewModel.resume();
            } else {
                viewModel.pause();
            }
        });
        binding.btnStop.setOnClickListener(v -> viewModel.stop());
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        stopCountDown();
        binding = null;
    }
}
