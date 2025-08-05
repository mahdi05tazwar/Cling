package com.mahditaz.cling;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.mahditaz.cling.databinding.FragmentNotesBinding;

import java.util.ArrayList;
import java.util.List;

public class NotesFragment extends Fragment {
    FragmentNotesBinding binding;
    RecyclerView RV;
    NotesRVAdapter adapter;
    NotesViewModel viewModel;
    ArrayList<StickyNotes> notes = new ArrayList<>();
    public NotesFragment() {}


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentNotesBinding.inflate(inflater, container, false);
        setButtonBackgroundColours();
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(NotesViewModel.class);

        RV = binding.notesRV;
        RV.setLayoutManager(new GridLayoutManager(getContext(), 2));
        adapter = new NotesRVAdapter(getContext(), notes);

        viewModel.getAllNotes().observe(getViewLifecycleOwner(), new Observer<List<StickyNotes>>() {
            @Override
            public void onChanged(List<StickyNotes> stickyNotes) {
                notes.clear();
                for (StickyNotes note: stickyNotes) notes.add(note);
                adapter.setNotes(notes);
            }
        });

        //viewModel.deleteAllNotes();
        //StickyNotes note = new StickyNotes("Enter your note here! Max length: 100 characters");
        //viewModel.addNote(note);


        adapter.setModifier(new DBModifier() {
            @Override public void update(StickyNotes note) {viewModel.updateNote(note);}
            @Override public void delete(StickyNotes note) {viewModel.deleteNote(note);}
        });

        adapter.setFragmentNotesBinding(binding);
        RV.setAdapter(adapter);

        binding.addNoteFAB.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View view) {viewModel.addNote(new StickyNotes(""));}
        });

        binding.updateNoteFAB.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View view) {
                if (StaticData.currentNote != null) viewModel.updateNote(StaticData.currentNote);
                else Toast.makeText(getContext(), "Select a note first!", Toast.LENGTH_SHORT).show();
            }
        });

        binding.deleteNoteFAB.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View view) {
                if (StaticData.currentNote != null) viewModel.deleteNote(StaticData.currentNote);
                else Toast.makeText(getContext(), "Select a note first!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setButtonBackgroundColours(){
        int colourId; String colour = StaticData.currentThemeColour;

        if (colour.equals("purple")) {colourId = R.color.purple2;}
        else if (colour.equals("green")) {colourId = R.color.green2;}
        else {colourId = R.color.yellow2;}

        binding.addNoteFAB.setBackgroundTintList(ContextCompat.getColorStateList(getContext(), colourId));
        binding.updateNoteFAB.setBackgroundTintList(ContextCompat.getColorStateList(getContext(), R.color.disabledColor));
        binding.deleteNoteFAB.setBackgroundTintList(ContextCompat.getColorStateList(getContext(), R.color.disabledColor));
    }
}