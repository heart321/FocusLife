package com.focuslife.app.ui.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.focuslife.app.R;
import com.focuslife.app.database.entity.TaskEntity;
import com.focuslife.app.databinding.ItemTaskBinding;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * 任务列表适配器
 */
public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    private List<TaskEntity> tasks = new ArrayList<>();
    private OnTaskClickListener listener;

    public interface OnTaskClickListener {
        void onTaskClick(TaskEntity task);
        void onTaskComplete(TaskEntity task);
        void onTaskDelete(TaskEntity task);
    }

    public void setOnTaskClickListener(OnTaskClickListener listener) {
        this.listener = listener;
    }

    public void setTasks(List<TaskEntity> tasks) {
        this.tasks = tasks != null ? tasks : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        ItemTaskBinding binding = ItemTaskBinding.inflate(inflater, parent, false);
        return new TaskViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        TaskEntity task = tasks.get(position);
        holder.bind(task);
    }

    @Override
    public int getItemCount() {
        return tasks.size();
    }

    class TaskViewHolder extends RecyclerView.ViewHolder {
        private final ItemTaskBinding binding;

        TaskViewHolder(ItemTaskBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(TaskEntity task) {
            binding.tvTaskTitle.setText(task.getTitle());

            // 截止时间显示
            if (task.getDeadline() > 0) {
                SimpleDateFormat sdf = new SimpleDateFormat("MM/dd HH:mm", Locale.getDefault());
                binding.tvTaskDeadline.setText(sdf.format(new Date(task.getDeadline())));
            } else {
                binding.tvTaskDeadline.setText("");
            }

            // 优先级标识
            switch (task.getPriority()) {
                case 2:
                    binding.chipPriority.setText("高");
                    binding.chipPriority.setChipBackgroundColorResource(R.color.priority_high);
                    binding.chipPriority.setTextColor(binding.getRoot().getResources().getColor(R.color.white, null));
                    break;
                case 1:
                    binding.chipPriority.setText("中");
                    binding.chipPriority.setChipBackgroundColorResource(R.color.priority_medium);
                    binding.chipPriority.setTextColor(binding.getRoot().getResources().getColor(R.color.white, null));
                    break;
                default:
                    binding.chipPriority.setText("低");
                    binding.chipPriority.setChipBackgroundColorResource(R.color.priority_low);
                    binding.chipPriority.setTextColor(binding.getRoot().getResources().getColor(R.color.black, null));
                    break;
            }

            // 状态显示
            if (task.getStatus() == 2) {
                binding.chipStatus.setText("已完成");
                binding.chipStatus.setChipBackgroundColorResource(R.color.status_done);
                binding.chipStatus.setTextColor(binding.getRoot().getResources().getColor(R.color.black, null));
            } else if (task.getStatus() == 1) {
                binding.chipStatus.setText("进行中");
                binding.chipStatus.setChipBackgroundColorResource(R.color.status_in_progress);
                binding.chipStatus.setTextColor(binding.getRoot().getResources().getColor(R.color.white, null));
            } else {
                binding.chipStatus.setText("待完成");
                binding.chipStatus.setChipBackgroundColorResource(R.color.status_todo);
                binding.chipStatus.setTextColor(binding.getRoot().getResources().getColor(R.color.white, null));
            }

            // 分类标签
            binding.chipCategory.setText(task.getCategory());

            // 点击事件
            itemView.setOnClickListener(v -> {
                if (listener != null) listener.onTaskClick(task);
            });

            binding.btnComplete.setOnClickListener(v -> {
                if (listener != null) listener.onTaskComplete(task);
            });

            binding.btnDelete.setOnClickListener(v -> {
                if (listener != null) listener.onTaskDelete(task);
            });
        }
    }
}
