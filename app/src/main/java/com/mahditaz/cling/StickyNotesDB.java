package com.mahditaz.cling;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {StickyNotes.class}, version = 1)
public abstract class StickyNotesDB extends RoomDatabase {
    private static StickyNotesDB instance;
    public abstract StickyNotesDAO getDAO();

    public static synchronized StickyNotesDB getInstance(Context context){
        if (instance == null) instance = Room.databaseBuilder(context.getApplicationContext(), StickyNotesDB.class, "sticky_notes_db").fallbackToDestructiveMigration().build();
        return instance;
    }
}
