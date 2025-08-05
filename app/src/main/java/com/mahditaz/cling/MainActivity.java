package com.mahditaz.cling;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Bundle;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.mahditaz.cling.databinding.ActivityMainBinding;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;
    VPAdapter vpAdapter;
    StickyNotesDB db;
    SharedPreferences sharedPref;
    SharedPreferences.Editor editor;
    String currentThemeColour;

    @Override
    protected void onCreate(Bundle savedInstanceState) {


        // THEME STYLE ADJUSTMENTS
        sharedPref = getSharedPreferences("theme_colour", 0);
        currentThemeColour = sharedPref.getString("theme_colour", "none");
        if (currentThemeColour.equals("none")){
            editor = sharedPref.edit();
            editor.putString("theme_colour", "yellow");
            editor.apply();
            currentThemeColour = "yellow";
        }
        StaticData.currentThemeColour = currentThemeColour;
        displayThemeColour();


        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);



        // LOGIC
        db = StickyNotesDB.getInstance(this);

        binding = DataBindingUtil.setContentView(this, R.layout.activity_main);
        setHeaderColour();

        ArrayList<Fragment> fragments = new ArrayList<>(); fragments.add(new NotesFragment()); fragments.add(new SettingsFragment());
        vpAdapter = new VPAdapter(getSupportFragmentManager(), getLifecycle(), fragments);
        binding.VP.setOrientation(ViewPager2.ORIENTATION_HORIZONTAL);
        binding.VP.setAdapter(vpAdapter);

        ArrayList<String> tabNames = new ArrayList<>();tabNames.add("Sticky Notes"); tabNames.add("Settings");
        new TabLayoutMediator(binding.TB, binding.VP, new TabLayoutMediator.TabConfigurationStrategy() {
            @Override public void onConfigureTab(@NonNull TabLayout.Tab tab, int position) {tab.setText(tabNames.get(position));}
        }).attach();

    }

    private void displayThemeColour(){
        String colour = StaticData.currentThemeColour;
        Resources.Theme theme = super.getTheme();
        if (colour.equals("yellow")) theme.applyStyle(R.style.Base_Theme_Cling, true);
        else if (colour.equals("purple")) theme.applyStyle(R.style.PurpleTheme, true);
        else theme.applyStyle(R.style.GreenTheme, true);
    }

    private void setHeaderColour(){
        int colourId; String colour = StaticData.currentThemeColour;

        if (colour.equals("purple")) {colourId = R.color.purple1;}
        else if (colour.equals("green")) {colourId = R.color.green1;}
        else {colourId = R.color.yellow1;}

        binding.mainActivityHeaderText.setTextColor(ContextCompat.getColor(this, colourId));
    }
}