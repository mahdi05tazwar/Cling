package com.mahditaz.cling;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.mahditaz.cling.databinding.FragmentNotesBinding;
import com.mahditaz.cling.databinding.NotesItemViewBinding;

import java.util.ArrayList;

public class NotesRVAdapter extends RecyclerView.Adapter<NotesRVAdapter.CustomVH> {

    ArrayList<StickyNotes> notes;
    DBModifier modifier;
    FragmentNotesBinding fragmentNotesBinding;
    Context context;

    public NotesRVAdapter(Context context, ArrayList<StickyNotes> notes){
        this.notes = notes;
        this.context = context;
    }

    public void setNotes(ArrayList<StickyNotes> notes) {
        this.notes = notes;
        notifyDataSetChanged();
    }

    public void setFragmentNotesBinding(FragmentNotesBinding fragmentNotesBinding) {this.fragmentNotesBinding = fragmentNotesBinding;}

    public void setModifier(DBModifier modifier) {this.modifier = modifier;}

    @NonNull
    @Override
    public CustomVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        NotesItemViewBinding binding = DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()), R.layout.notes_item_view, parent, false);
        return new CustomVH(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull CustomVH holder, int position) {
        StickyNotes note = notes.get(position);
        holder.binding.setNote(note);
        setItemBackgroundColour(holder);
    }

    private void setItemBackgroundColour(CustomVH holder){
        int drawableId; String colour = StaticData.currentThemeColour;

        if (colour.equals("purple")) {drawableId = R.drawable.purple_rounded_bg;}
        else if (colour.equals("green")) {drawableId = R.drawable.green_rounded_bg;}
        else {drawableId = R.drawable.yellow_rounded_bg;}

        holder.binding.getRoot().setBackgroundResource(drawableId);
    }

    private void changeButtonBackgroundColours(boolean enabled){
        if (enabled){
            int drawableId; String colour = StaticData.currentThemeColour;

            if (colour.equals("purple")) {drawableId = R.color.purple2;}
            else if (colour.equals("green")) {drawableId = R.color.green2;}
            else {drawableId = R.color.yellow2;}

            fragmentNotesBinding.updateNoteFAB.setBackgroundTintList(ContextCompat.getColorStateList(context, drawableId));
            fragmentNotesBinding.deleteNoteFAB.setBackgroundTintList(ContextCompat.getColorStateList(context, drawableId));
        }
        else {
            fragmentNotesBinding.updateNoteFAB.setBackgroundTintList(ContextCompat.getColorStateList(context, R.color.disabledColor));
            fragmentNotesBinding.deleteNoteFAB.setBackgroundTintList(ContextCompat.getColorStateList(context, R.color.disabledColor));
        }
    }

    @Override
    public int getItemCount() {
        return (notes != null) ? notes.size() : 0;
    }

    public class CustomVH extends RecyclerView.ViewHolder{
        private NotesItemViewBinding binding;
        public CustomVH(@NonNull NotesItemViewBinding binding) {
            super(binding.getRoot());
            this.binding = binding;

            this.binding.noteText.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View view, boolean hasFocus) {
                    if (hasFocus) {
                        StaticData.currentNoteStr = binding.getNote().getNote();
                        StaticData.currentNote = binding.getNote();
                        fragmentNotesBinding.updateNoteFAB.setEnabled(true);
                        fragmentNotesBinding.deleteNoteFAB.setEnabled(true);
                        changeButtonBackgroundColours(true);
                    }
                    if (!hasFocus) {
                        if (binding.noteText.getText().toString().equals(StaticData.currentNoteStr) == false) modifier.update(binding.getNote());
                        StaticData.currentNote = null;
                        StaticData.currentNoteStr = null;
                        fragmentNotesBinding.updateNoteFAB.setEnabled(false);
                        fragmentNotesBinding.deleteNoteFAB.setEnabled(false);
                        changeButtonBackgroundColours(false);
                    }
                }
            });
        }
    }
}
