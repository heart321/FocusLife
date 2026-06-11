package com.focuslife.app.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.focuslife.app.database.entity.DailyStatsEntity;
import com.focuslife.app.databinding.FragmentAnalyticsBinding;
import com.focuslife.app.viewmodel.StatisticsViewModel;

/**
 * 数据分析 Fragment — 暗色赛博仪表盘统计页
 */
public class AnalyticsFragment extends Fragment {

    private FragmentAnalyticsBinding binding;
    private StatisticsViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentAnalyticsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(StatisticsViewModel.class);

        setupObservers();
    }

    private void setupObservers() {
        // 今日统计（包含效率分、专注时长、番茄数、完成任务）
        viewModel.getTodayStats().observe(getViewLifecycleOwner(), stats -> {
            if (stats != null) {
                binding.tvScore.setText(StatisticsViewModel.formatScore(stats.getEfficiencyScore()));
                binding.tvScoreLevel.setText(StatisticsViewModel.getLevel(stats.getEfficiencyScore()));
                binding.scoreProgress.setProgress((int) stats.getEfficiencyScore());

                binding.tvTodayFocus.setText(formatMinutes(stats.getFocusMinutes()));
                binding.tvTodayPomodoro.setText(String.valueOf(stats.getPomodoroCount()));
                binding.tvTodayTasks.setText(String.valueOf(stats.getCompletedTasks()));
            }
        });
    }

    /** 格式化分钟 */
    private String formatMinutes(int minutes) {
        if (minutes >= 60) {
            int hours = minutes / 60;
            int mins = minutes % 60;
            return hours + "h" + (mins > 0 ? mins + "m" : "");
        }
        return minutes + "m";
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
