package com.focuslife.app.ui.activity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.focuslife.app.R;
import com.focuslife.app.database.entity.TaskEntity;
import com.focuslife.app.databinding.ActivityTaskEditBinding;
import com.focuslife.app.viewmodel.TaskViewModel;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.timepicker.MaterialTimePicker;
import com.google.android.material.timepicker.TimeFormat;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/**
 * 任务编辑页 — 支持新增和编辑
 */
public class TaskEditActivity extends AppCompatActivity {

    public static final String EXTRA_TASK_ID = "task_id";
    public static final String EXTRA_TASK_TITLE = "task_title";
    public static final String EXTRA_TASK_DESC = "task_desc";
    public static final String EXTRA_TASK_PRIORITY = "task_priority";
    public static final String EXTRA_TASK_CATEGORY = "task_category";
    public static final String EXTRA_TASK_DEADLINE = "task_deadline";

    private ActivityTaskEditBinding binding;
    private TaskViewModel viewModel;
    private long taskId = -1;
    private long deadlineTimestamp = 0;
    private String selectedCategory = "工作";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityTaskEditBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(TaskViewModel.class);

        // 分类下拉
        String[] categories = {"学习", "工作", "阅读", "运动", "其他"};
        ArrayAdapter<String> categoryAdapter = new ArrayAdapter<>(
            this, android.R.layout.simple_spinner_dropdown_item, categories);
        binding.spinnerCategory.setAdapter(categoryAdapter);

        // 加载已有数据（编辑模式）
        if (getIntent().hasExtra(EXTRA_TASK_ID)) {
            loadExistingTask();
        } else {
            // 默认截止时间为今天 23:59
            Calendar cal = Calendar.getInstance();
            cal.set(Calendar.HOUR_OF_DAY, 23);
            cal.set(Calendar.MINUTE, 59);
            deadlineTimestamp = cal.getTimeInMillis();
            updateDeadlineDisplay();
        }

        // 截止时间选择
        binding.btnPickDeadline.setOnClickListener(v -> showDatePicker());

        // 保存按钮
        binding.btnSave.setOnClickListener(v -> saveTask());

        // 返回按钮
        binding.btnBack.setOnClickListener(v -> finish());
    }

    private void loadExistingTask() {
        taskId = getIntent().getLongExtra(EXTRA_TASK_ID, -1);
        binding.etTitle.setText(getIntent().getStringExtra(EXTRA_TASK_TITLE));
        binding.etDescription.setText(getIntent().getStringExtra(EXTRA_TASK_DESC));

        int priority = getIntent().getIntExtra(EXTRA_TASK_PRIORITY, 1);
        binding.radioGroupPriority.check(
            priority == 2 ? R.id.radio_high :
            priority == 1 ? R.id.radio_medium : R.id.radio_low);

        selectedCategory = getIntent().getStringExtra(EXTRA_TASK_CATEGORY);
        if (selectedCategory == null) selectedCategory = "工作";

        // 设置分类 spinner
        String[] categories = {"学习", "工作", "阅读", "运动", "其他"};
        for (int i = 0; i < categories.length; i++) {
            if (categories[i].equals(selectedCategory)) {
                binding.spinnerCategory.setSelection(i);
                break;
            }
        }

        deadlineTimestamp = getIntent().getLongExtra(EXTRA_TASK_DEADLINE, 0);
        if (deadlineTimestamp > 0) updateDeadlineDisplay();
    }

    private void showDatePicker() {
        MaterialDatePicker<Long> datePicker = MaterialDatePicker.Builder.datePicker()
            .setSelection(deadlineTimestamp > 0 ? deadlineTimestamp : MaterialDatePicker.todayInUtcMilliseconds())
            .build();

        datePicker.addOnPositiveButtonClickListener(selection -> {
            // 选择日期后再选时间
            Calendar cal = Calendar.getInstance();
            cal.setTimeInMillis(selection);
            deadlineTimestamp = cal.getTimeInMillis();

            MaterialTimePicker timePicker = new MaterialTimePicker.Builder()
                .setTimeFormat(TimeFormat.CLOCK_24H)
                .setHour(23)
                .setMinute(59)
                .build();

            timePicker.addOnPositiveButtonClickListener(v -> {
                cal.set(Calendar.HOUR_OF_DAY, timePicker.getHour());
                cal.set(Calendar.MINUTE, timePicker.getMinute());
                deadlineTimestamp = cal.getTimeInMillis();
                updateDeadlineDisplay();
            });

            timePicker.show(getSupportFragmentManager(), "time_picker");
        });

        datePicker.show(getSupportFragmentManager(), "date_picker");
    }

    private void updateDeadlineDisplay() {
        SimpleDateFormat sdf = new SimpleDateFormat("MM月dd日 HH:mm", Locale.getDefault());
        binding.tvDeadline.setText(sdf.format(new Date(deadlineTimestamp)));
    }

    private void saveTask() {
        String title = binding.etTitle.getText().toString().trim();
        if (title.isEmpty()) {
            Toast.makeText(this, "请输入任务标题", Toast.LENGTH_SHORT).show();
            return;
        }

        String description = binding.etDescription.getText().toString().trim();

        int priority;
        int checkedId = binding.radioGroupPriority.getCheckedRadioButtonId();
        if (checkedId == R.id.radio_high) priority = 2;
        else if (checkedId == R.id.radio_low) priority = 0;
        else priority = 1;

        selectedCategory = binding.spinnerCategory.getSelectedItem().toString();

        if (taskId > 0) {
            // 编辑模式
            TaskEntity task = new TaskEntity(title, description, priority, 0,
                selectedCategory, deadlineTimestamp, System.currentTimeMillis());
            task.setId(taskId);
            viewModel.updateTask(task);
        } else {
            // 新增模式
            TaskEntity task = new TaskEntity(title, description, priority, 0,
                selectedCategory, deadlineTimestamp, System.currentTimeMillis());
            viewModel.addTask(task);
        }

        Toast.makeText(this, taskId > 0 ? "任务已更新" : "任务已创建", Toast.LENGTH_SHORT).show();
        finish();
    }
}
