package com.focuslife.app.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.focuslife.app.databinding.FragmentProfileBinding;

/**
 * 个人页 Fragment — 暗色赛博风格
 */
public class ProfileFragment extends Fragment {

    private FragmentProfileBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        setupClickListeners();
    }

    private void setupClickListeners() {
        // 成就
        binding.llAchievements.setOnClickListener(v ->
            Toast.makeText(getContext(), "成就系统即将上线", Toast.LENGTH_SHORT).show());

        // 历史记录
        binding.llHistory.setOnClickListener(v ->
            Toast.makeText(getContext(), "历史记录即将上线", Toast.LENGTH_SHORT).show());

        // 设置
        binding.llSettings.setOnClickListener(v ->
            Toast.makeText(getContext(), "设置即将上线", Toast.LENGTH_SHORT).show());

        // 关于
        binding.llAbout.setOnClickListener(v ->
            Toast.makeText(getContext(), "FocusLife v1.0 — 暗色赛博版", Toast.LENGTH_SHORT).show());
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
