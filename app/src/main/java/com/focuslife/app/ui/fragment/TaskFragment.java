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
import androidx.recyclerview.widget.LinearLayoutManager;

import com.focuslife.app.database.entity.TaskEntity;
import com.focuslife.app.databinding.FragmentTaskBinding;
import com.focuslife.app.ui.activity.TaskEditActivity;
import com.focuslife.app.ui.adapter.TaskAdapter;
import com.focuslife.app.viewmodel.TaskViewModel;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.ArrayList;

/**
 * 任务列表 Fragment
 */
public class TaskFragment extends Fragment {

    private FragmentTaskBinding binding;
    private TaskViewModel viewModel;
    private TaskAdapter adapter;
    private String currentCategory = "全部";

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentTaskBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(TaskViewModel.class);

        setupRecyclerView();
        setupCategoryChips();
        setupSearch();
        setupClickListeners();
        observeData();
    }

    private void setupRecyclerView() {
        adapter = new TaskAdapter();
        binding.recyclerTasks.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recyclerTasks.setAdapter(adapter);

        adapter.setOnTaskClickListener(new TaskAdapter.OnTaskClickListener() {
            @Override
            public void onTaskClick(TaskEntity task) {
                // 打开编辑页
                Intent intent = new Intent(getActivity(), TaskEditActivity.class);
                intent.putExtra(TaskEditActivity.EXTRA_TASK_ID, task.getId());
                intent.putExtra(TaskEditActivity.EXTRA_TASK_TITLE, task.getTitle());
                intent.putExtra(TaskEditActivity.EXTRA_TASK_DESC, task.getDescription());
                intent.putExtra(TaskEditActivity.EXTRA_TASK_PRIORITY, task.getPriority());
                intent.putExtra(TaskEditActivity.EXTRA_TASK_CATEGORY, task.getCategory());
                intent.putExtra(TaskEditActivity.EXTRA_TASK_DEADLINE, task.getDeadline());
                startActivity(intent);
            }

            @Override
            public void onTaskComplete(TaskEntity task) {
                viewModel.completeTask(task);
            }

            @Override
            public void onTaskDelete(TaskEntity task) {
                new MaterialAlertDialogBuilder(requireContext())
                    .setTitle("删除任务")
                    .setMessage("确定要删除 \"" + task.getTitle() + "\" 吗？")
                    .setPositiveButton("删除", (d, w) -> viewModel.deleteTask(task))
                    .setNegativeButton("取消", null)
                    .show();
            }
        });
    }

    private void setupCategoryChips() {
        binding.chipAll.setOnClickListener(v -> selectCategory("全部"));
        binding.chipStudy.setOnClickListener(v -> selectCategory("学习"));
        binding.chipWork.setOnClickListener(v -> selectCategory("工作"));
        binding.chipExercise.setOnClickListener(v -> selectCategory("运动"));
        binding.chipReading.setOnClickListener(v -> selectCategory("阅读"));

        // 默认选中"全部"
        binding.chipAll.setChecked(true);
    }

    private void selectCategory(String category) {
        currentCategory = category;
        // 重置所有 chip 选中状态
        binding.chipAll.setChecked("全部".equals(category));
        binding.chipStudy.setChecked("学习".equals(category));
        binding.chipWork.setChecked("工作".equals(category));
        binding.chipExercise.setChecked("运动".equals(category));
        binding.chipReading.setChecked("阅读".equals(category));

        viewModel.filterByCategory(category);
    }

    private void setupSearch() {
        binding.searchView.setOnQueryTextListener(new androidx.appcompat.widget.SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                viewModel.searchTasks(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                if (newText.isEmpty()) {
                    viewModel.loadAllTasks();
                }
                return false;
            }
        });
    }

    private void setupClickListeners() {
        binding.fabAddTask.setOnClickListener(v ->
            startActivity(new Intent(getActivity(), TaskEditActivity.class)));
    }

    private void observeData() {
        viewModel.getTasks().observe(getViewLifecycleOwner(), tasks -> {
            adapter.setTasks(tasks != null ? tasks : new ArrayList<>());
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
