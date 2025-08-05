package com.mahditaz.cling;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

public class InfoActivity extends AppCompatActivity {
    String info_type;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        displayThemeColour();

        super.onCreate(savedInstanceState);
        Intent i = getIntent();
        info_type = i.getStringExtra("info_type");
        if (info_type.equals("devInfo")) {setContentView(R.layout.activity_info);}
        else {setContentView(R.layout.user_manual);}

        setTitleAndHeaderColour();
    }


    private void displayThemeColour(){
        String colour = StaticData.currentThemeColour;
        Resources.Theme theme = super.getTheme();
        if (colour.equals("yellow")) theme.applyStyle(R.style.Base_Theme_Cling, true);
        else if (colour.equals("purple")) theme.applyStyle(R.style.PurpleTheme, true);
        else theme.applyStyle(R.style.GreenTheme, true);
    }

    private void setTitleAndHeaderColour(){
        TextView t1 = findViewById(R.id.infoActivityHeaderText);
        TextView t2 = findViewById(R.id.infoActivityTitleText);
        View t3 = findViewById(R.id.infoHolder);

        int colourId, drawableId; String colour = StaticData.currentThemeColour;

        if (colour.equals("purple")) {
            colourId = R.color.purple1;
            drawableId = R.drawable.purple_rounded_bg;
        }
        else if (colour.equals("green")) {
            colourId = R.color.green1;
            drawableId = R.drawable.green_rounded_bg;
        }
        else {
            colourId = R.color.yellow1;
            drawableId = R.drawable.yellow_rounded_bg;
        }

        t1.setTextColor(ContextCompat.getColor(this, colourId));
        t2.setBackgroundColor(ContextCompat.getColor(this, colourId));

        if (info_type.equals("devInfo")) t3.setBackgroundResource(drawableId);
        else t3.setBackgroundColor(ContextCompat.getColor(this, colourId));
    }
}