package com.mahditaz.cling;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.widget.RadioGroup;
import android.widget.Toast;

import com.mahditaz.cling.databinding.ActivityThemeBinding;

public class ThemeActivity extends AppCompatActivity {
    ActivityThemeBinding binding;
    SharedPreferences sharedPref;
    SharedPreferences.Editor editor;

    Resources.Theme theme;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        // THEME STYLE ADJUSTMENTS
        theme = super.getTheme();
        sharedPref = getSharedPreferences("theme_colour", 0);
        editor = sharedPref.edit();
        //currentThemeColour = sharedPref.getString("theme_colour", "none");
        displayThemeColour();

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_theme);


        // LOGIC
        binding = DataBindingUtil.setContentView(this, R.layout.activity_theme);
        setTitleAndHeaderColour();

        if (StaticData.currentThemeColour.equals("yellow")) binding.rbY.setChecked(true);
        else if (StaticData.currentThemeColour.equals("purple")) binding.rbP.setChecked(true);
        else binding.rbG.setChecked(true);

        binding.RG.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                if (i == R.id.rbY) changeColourTo("yellow");
                else if (i == R.id.rbP) changeColourTo("purple");
                else changeColourTo("green");
            }
        });
    }

    private void changeColourTo(String colour){
        editor.putString("theme_colour", colour);
        editor.apply();

        Toast.makeText(this, "Restart the app to see changes!", Toast.LENGTH_SHORT).show();
    }

    private void setTitleAndHeaderColour(){
        int colourId; String colour = StaticData.currentThemeColour;

        if (colour.equals("purple")) {colourId = R.color.purple1;}
        else if (colour.equals("green")) {colourId = R.color.green1;}
        else {colourId = R.color.yellow1;}

        binding.themeActivityHeaderText.setTextColor(ContextCompat.getColor(this, colourId));
        binding.colourSettingText.setTextColor(ContextCompat.getColor(this, colourId));
        binding.themeActivityTitleText.setBackgroundColor(ContextCompat.getColor(this, colourId));
    }


    private void displayThemeColour(){
        String colour = StaticData.currentThemeColour;
        Resources.Theme theme = super.getTheme();
        if (colour.equals("yellow")) theme.applyStyle(R.style.Base_Theme_Cling, true);
        else if (colour.equals("purple")) theme.applyStyle(R.style.PurpleTheme, true);
        else theme.applyStyle(R.style.GreenTheme, true);
    }
}