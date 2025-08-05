package com.mahditaz.cling;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.mahditaz.cling.databinding.FragmentSettingsBinding;

public class SettingsFragment extends Fragment {
    FragmentSettingsBinding binding;
    public SettingsFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentSettingsBinding.inflate(inflater, container, false);
        binding.setHandler(new SettingsClickHandlers(getContext()));
        setButtonColours();
        return binding.getRoot();
    }

    private void setButtonColours(){
        int drawableId; String colour = StaticData.currentThemeColour;

        if (colour.equals("purple")) {drawableId = R.drawable.purple_rounded_bg_2;}
        else if (colour.equals("green")) {drawableId = R.drawable.green_rounded_bg_2;}
        else {drawableId = R.drawable.yellow_rounded_bg_2;}

        binding.changeThemeTextBtn.setBackgroundResource(drawableId);
        binding.userManualTextBtn.setBackgroundResource(drawableId);
        binding.devInfoTextBtn.setBackgroundResource(drawableId);
    }
}