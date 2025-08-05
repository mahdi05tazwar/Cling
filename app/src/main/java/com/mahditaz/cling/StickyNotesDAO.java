package com.mahditaz.cling;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface StickyNotesDAO {
    @Insert void insert(StickyNotes note);
    @Delete void delete(StickyNotes note);
    @Update void update(StickyNotes note);
    @Query("SELECT * FROM STICKY_NOTES") LiveData<List<StickyNotes>> getAllNotes();
    @Query("DELETE FROM STICKY_NOTES") void deleteAllNotes();
}
