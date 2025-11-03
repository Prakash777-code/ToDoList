package com.example.todolist.Fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.todolist.Adapters.TaskAdapter;
import com.example.todolist.R;
import com.example.todolist.Models.Task;

import java.util.ArrayList;

public class CompletedFragment extends Fragment {

    private RecyclerView recyclerView;
    private TaskAdapter adapter;
    private ArrayList<Task> completedList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_completed, container, false);

        recyclerView = view.findViewById(R.id.completeRecycler);
        completedList = PendingFragment.completedTasks;


        adapter = new TaskAdapter(completedList, null);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);

        return view;
    }


    public void refreshList() {
        if (adapter != null) adapter.notifyDataSetChanged();
    }
}
