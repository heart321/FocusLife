package com.focuslife.app.ui.fragment;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.focuslife.app.database.dao.FocusRecordDao;
import com.focuslife.app.database.dao.TaskDao;
import com.focuslife.app.database.entity.DailyStatsEntity;
import com.focuslife.app.databinding.FragmentStatisticsBinding;
import com.focuslife.app.viewmodel.StatisticsViewModel;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;

import java.util.ArrayList;
import java.util.List;

/**
 * 数据统计 Fragment — Dashboard 风格
 */
public class StatisticsFragment extends Fragment {

    private FragmentStatisticsBinding binding;
    private StatisticsViewModel viewModel;

    // 图表主色 — 暗色赛博主题
    private static final int CHART_GREEN = Color.parseColor("#C8FF2E");
    private static final int CHART_PURPLE = Color.parseColor("#A855F7");
    private static final int CHART_ORANGE = Color.parseColor("#FF8A3D");
    private static final int CHART_RED = Color.parseColor("#FF6B35");

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentStatisticsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(StatisticsViewModel.class);

        setupObservers();
    }

    private void setupObservers() {
        // 今日统计
        viewModel.getTodayStats().observe(getViewLifecycleOwner(), this::updateScoreCard);

        // 专注趋势（折线图）
        viewModel.getFocusTrend().observe(getViewLifecycleOwner(), this::updateLineChart);

        // 分类统计（柱状图）
        viewModel.getCategoryCounts().observe(getViewLifecycleOwner(), this::updateBarChart);

        // 完成率（饼图）
        viewModel.getCompletionRate().observe(getViewLifecycleOwner(), this::updatePieChart);
    }

    /** 更新效率指数卡片 */
    private void updateScoreCard(DailyStatsEntity stats) {
        if (stats == null) return;
        float score = stats.getEfficiencyScore();
        binding.tvScore.setText(StatisticsViewModel.formatScore(score));
        binding.tvScoreLevel.setText(StatisticsViewModel.getLevel(score));
        binding.scoreProgress.setProgress((int) score);

        binding.tvTodayFocus.setText(stats.getFocusMinutes() + " 分钟");
        binding.tvTodayPomodoro.setText(stats.getPomodoroCount() + " 次");
        binding.tvTodayTasks.setText(stats.getCompletedTasks() + " 个");
    }

    /** 更新折线图 — 每日专注趋势 */
    private void updateLineChart(List<FocusRecordDao.DailyFocusSummary> summaries) {
        if (summaries == null || summaries.isEmpty()) return;

        List<Entry> entries = new ArrayList<>();
        List<String> labels = new ArrayList<>();

        for (int i = 0; i < summaries.size(); i++) {
            FocusRecordDao.DailyFocusSummary s = summaries.get(i);
            entries.add(new Entry(i, s.totalMinutes));
            // 取日期后两位显示
            String date = s.createDate;
            if (date != null && date.length() >= 5) {
                labels.add(date.substring(5)); // MM-dd
            } else {
                labels.add(String.valueOf(i));
            }
        }

        LineDataSet dataSet = new LineDataSet(entries, "专注时长(分钟)");
        dataSet.setColor(CHART_GREEN);
        dataSet.setValueTextColor(CHART_GREEN);
        dataSet.setLineWidth(2.5f);
        dataSet.setCircleColor(CHART_GREEN);
        dataSet.setCircleRadius(4f);
        dataSet.setDrawFilled(true);
        dataSet.setFillColor(CHART_GREEN);
        dataSet.setFillAlpha(30);
        dataSet.setMode(LineDataSet.Mode.CUBIC_BEZIER);

        LineData lineData = new LineData(dataSet);
        binding.lineChart.setData(lineData);

        // X轴标签
        XAxis xAxis = binding.lineChart.getXAxis();
        xAxis.setValueFormatter(new IndexAxisValueFormatter(labels));
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setGranularity(1f);

        binding.lineChart.getDescription().setEnabled(false);
        binding.lineChart.animateX(500);
        binding.lineChart.invalidate();
    }

    /** 更新柱状图 — 任务分类统计 */
    private void updateBarChart(List<TaskDao.CategoryCount> counts) {
        if (counts == null || counts.isEmpty()) return;

        List<BarEntry> entries = new ArrayList<>();
        List<String> labels = new ArrayList<>();
        int[] colors = {CHART_PURPLE, CHART_GREEN, CHART_ORANGE, CHART_RED,
            Color.parseColor("#C084FC")};

        for (int i = 0; i < counts.size(); i++) {
            TaskDao.CategoryCount cc = counts.get(i);
            entries.add(new BarEntry(i, cc.count));
            labels.add(cc.category);
        }

        BarDataSet dataSet = new BarDataSet(entries, "任务分类");
        dataSet.setColors(colors);
        dataSet.setValueTextSize(12f);

        BarData barData = new BarData(dataSet);
        binding.barChart.setData(barData);

        XAxis xAxis = binding.barChart.getXAxis();
        xAxis.setValueFormatter(new IndexAxisValueFormatter(labels));
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setGranularity(1f);

        binding.barChart.getDescription().setEnabled(false);
        binding.barChart.animateY(500);
        binding.barChart.invalidate();
    }

    /** 更新饼图 — 任务完成率 */
    private void updatePieChart(float[] rates) {
        if (rates == null || rates.length < 2) return;

        List<PieEntry> entries = new ArrayList<>();
        entries.add(new PieEntry(rates[0], "已完成"));
        entries.add(new PieEntry(rates[1], "未完成"));

        List<Integer> colors = new ArrayList<>();
        colors.add(CHART_GREEN);
        colors.add(Color.parseColor("#7A7F91"));

        PieDataSet dataSet = new PieDataSet(entries, "");
        dataSet.setColors(colors);
        dataSet.setValueTextSize(14f);
        dataSet.setValueTextColor(Color.WHITE);
        dataSet.setSliceSpace(3f);

        PieData pieData = new PieData(dataSet);
        binding.pieChart.setData(pieData);
        binding.pieChart.setUsePercentValues(true);
        binding.pieChart.getDescription().setEnabled(false);
        binding.pieChart.setHoleRadius(55f);
        binding.pieChart.setTransparentCircleRadius(60f);
        binding.pieChart.setCenterText("完成率");
        binding.pieChart.setCenterTextSize(14f);
        binding.pieChart.animateY(800);
        binding.pieChart.invalidate();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
