package com.focuslife.app.ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.focuslife.app.R;
import com.focuslife.app.databinding.FragmentHomeBinding;
import com.focuslife.app.model.WeatherData;
import com.focuslife.app.ui.activity.TaskEditActivity;
import com.focuslife.app.viewmodel.HomeViewModel;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

/**
 * 首页 Fragment — 暗色赛博仪表盘
 */
public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private HomeViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(HomeViewModel.class);

        setupDate();
        setupObservers();
        setupClickListeners();
    }

    /** 设置日期显示 */
    private void setupDate() {
        Calendar cal = Calendar.getInstance();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy年M月d日 EEEE", Locale.CHINESE);
        binding.tvDate.setText(sdf.format(cal.getTime()));
    }

    private void setupObservers() {
        // 问候语
        viewModel.getGreeting().observe(getViewLifecycleOwner(),
            greeting -> binding.tvGreeting.setText(greeting));

        // 天气
        viewModel.getWeather().observe(getViewLifecycleOwner(), this::updateWeatherUI);

        // 今日数据 — 更新 Hero Card 统计
        viewModel.getTodayFocusMinutes().observe(getViewLifecycleOwner(), minutes -> {
            int mins = minutes != null ? minutes : 0;
            binding.tvHeroFocus.setText(HomeViewModel.formatFocusMinutes(mins));
            updateProgressRing();
        });

        viewModel.getTodayPomodoroCount().observe(getViewLifecycleOwner(), count -> {
            int c = count != null ? count : 0;
            binding.tvHeroTasks.setText(String.valueOf(c));
            updateProgressRing();
        });

        viewModel.getCompletedCount().observe(getViewLifecycleOwner(), completed -> {
            int c = completed != null ? completed : 0;
            binding.tvHeroRate.setText(c + "%");
        });

        viewModel.getTaskCount().observe(getViewLifecycleOwner(), count -> {
            // 更新本周统计
            binding.tvWeekTasks.setText(String.valueOf(count != null ? count : 0));
        });

        // 天气加载状态
        viewModel.getWeatherLoading().observe(getViewLifecycleOwner(), loading -> {
            if (loading != null && loading) {
                binding.tvWeatherTemp.setText("...");
            }
        });
    }

    /** 更新进度环 */
    private void updateProgressRing() {
        Integer minutes = viewModel.getTodayFocusMinutes().getValue();
        Integer pomodoro = viewModel.getTodayPomodoroCount().getValue();
        // 效率分：基于专注时长和番茄数综合计算
        int focusScore = Math.min((minutes != null ? minutes : 0) * 2, 60);
        int pomodoroBonus = Math.min((pomodoro != null ? pomodoro : 0) * 10, 40);
        int totalScore = Math.min(focusScore + pomodoroBonus, 100);
        binding.tvProgressPercent.setText(totalScore + "%");
        binding.progressRing.setProgress(totalScore);
    }

    /** 更新天气 UI */
    private void updateWeatherUI(WeatherData data) {
        if (data == null) return;
        binding.tvWeatherTemp.setText(data.getTemperature() + "℃");
    }

    private void setupClickListeners() {
        // FAB — 创建任务
        binding.fabCreateTask.setOnClickListener(v ->
            startActivity(new Intent(getActivity(), TaskEditActivity.class)));

        // 天气区域点击刷新
        binding.llWeather.setOnClickListener(v -> viewModel.refreshWeather());

        // 查看全部统计
        binding.tvViewAll.setOnClickListener(v -> {
            if (getActivity() != null) {
                com.google.android.material.bottomnavigation.BottomNavigationView nav =
                    getActivity().findViewById(R.id.bottom_nav);
                if (nav != null) {
                    nav.setSelectedItemId(R.id.navigation_analytics);
                }
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
