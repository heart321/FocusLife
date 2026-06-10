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

import com.focuslife.app.databinding.FragmentHomeBinding;
import com.focuslife.app.model.WeatherData;
import com.focuslife.app.ui.activity.TaskEditActivity;
import com.focuslife.app.viewmodel.HomeViewModel;

/**
 * 首页 Fragment — 展示今日概览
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

        setupObservers();
        setupClickListeners();
    }

    private void setupObservers() {
        // 问候语
        viewModel.getGreeting().observe(getViewLifecycleOwner(),
            greeting -> binding.tvGreeting.setText(greeting));

        // 天气
        viewModel.getWeather().observe(getViewLifecycleOwner(), this::updateWeatherUI);

        // 今日专注时长
        viewModel.getTodayFocusMinutes().observe(getViewLifecycleOwner(), minutes -> {
            binding.tvFocusDuration.setText(HomeViewModel.formatFocusMinutes(minutes != null ? minutes : 0));
        });

        // 今日番茄数
        viewModel.getTodayPomodoroCount().observe(getViewLifecycleOwner(), count -> {
            binding.tvPomodoroCount.setText(String.valueOf(count != null ? count : 0));
        });

        // 任务统计
        viewModel.getTaskCount().observe(getViewLifecycleOwner(), count -> {
            binding.tvTaskCount.setText(String.valueOf(count != null ? count : 0));
        });

        viewModel.getCompletedCount().observe(getViewLifecycleOwner(), completed -> {
            binding.tvCompletedCount.setText(String.valueOf(completed != null ? completed : 0));
        });
    }

    private void updateWeatherUI(WeatherData data) {
        if (data == null) return;
        binding.tvWeatherTemp.setText(data.getTemperature() + "℃");
        binding.tvWeatherCity.setText(data.getBriefInfo());
    }

    private void setupClickListeners() {
        // 开始专注
        binding.btnStartFocus.setOnClickListener(v -> {
            // 切换到专注页（通过 Activity 找到 BottomNav）
            if (getActivity() != null) {
                com.google.android.material.bottomnavigation.BottomNavigationView nav =
                    getActivity().findViewById(com.focuslife.app.R.id.bottom_nav);
                if (nav != null) {
                    nav.setSelectedItemId(com.focuslife.app.R.id.navigation_focus);
                }
            }
        });

        // 添加任务
        binding.btnAddTask.setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), TaskEditActivity.class));
        });

        // 查看统计
        binding.btnViewStats.setOnClickListener(v -> {
            if (getActivity() != null) {
                com.google.android.material.bottomnavigation.BottomNavigationView nav =
                    getActivity().findViewById(com.focuslife.app.R.id.bottom_nav);
                if (nav != null) {
                    nav.setSelectedItemId(com.focuslife.app.R.id.navigation_statistics);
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
