package com.mahditaz.cling;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "STICKY_NOTES")
public class StickyNotes {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private String note, lastModified;

    public StickyNotes(String note) {
        this.note = note;
        this.lastModified = "000000000";
    }

    public StickyNotes() {}

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}
    public String getNote() {return note;}
    public void setNote(String note) {this.note = note;}
    public String getLastModified() {return lastModified;}
    public void setLastModified(String lastModified) {this.lastModified = lastModified;}
}
