package com.mahditaz.cling;

import android.app.Application;
import android.os.Looper;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import android.os.Handler;

public class NotesViewModel extends AndroidViewModel {
    private StickyNotesDAO dao;
    ExecutorService executor;
    Handler handler;


    public NotesViewModel(@NonNull Application application) {
        super(application);

        StickyNotesDB db = StickyNotesDB.getInstance(application);
        this.dao = db.getDAO();
        executor = Executors.newSingleThreadExecutor();
        handler = new Handler(Looper.getMainLooper());
    }

    public void addNote(StickyNotes note){
        executor.execute(new Runnable() {
            @Override public void run() {dao.insert(note);}
        });
    }
    public void deleteNote(StickyNotes note){
        executor.execute(new Runnable() {
            @Override public void run() {dao.delete(note);}
        });
    }
    public void updateNote(StickyNotes note){
        executor.execute(new Runnable() {
            @Override public void run() {dao.update(note);}
        });
    }
    public LiveData<List<StickyNotes>> getAllNotes(){
        return dao.getAllNotes();
    }
    public void deleteAllNotes(){
        executor.execute(new Runnable() {
            @Override public void run() {dao.deleteAllNotes();}
        });
    }
}
