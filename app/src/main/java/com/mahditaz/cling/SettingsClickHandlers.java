package com.mahditaz.cling;

import android.content.Context;
import android.content.Intent;
import android.view.View;

public class SettingsClickHandlers {
    Context context;
    Intent i;

    public SettingsClickHandlers(Context context) {
        this.context = context;
    }

    public void openThemeSettings(View view){
        i = new Intent(context, ThemeActivity.class);
        context.startActivity(i);
    }

    public void openDevInfo(View view){
        i = new Intent(context, InfoActivity.class);
        i.putExtra("info_type", "devInfo");
        context.startActivity(i);
    }

    public void openUserManual(View view){
        i = new Intent(context, InfoActivity.class);
        i.putExtra("info_type", "userManual");
        context.startActivity(i);
    }
}
