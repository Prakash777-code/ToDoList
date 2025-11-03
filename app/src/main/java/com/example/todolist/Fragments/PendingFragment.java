package com.example.todolist.Fragments;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.todolist.Adapters.TaskAdapter;
import com.example.todolist.R;
import com.example.todolist.Models.Task;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class PendingFragment extends Fragment {

    private RecyclerView recyclerView;
    private TaskAdapter adapter;
    private ArrayList<Task> taskList = new ArrayList<>();

    private FloatingActionButton fabAdd;


    public static ArrayList<Task> completedTasks = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_pending, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        fabAdd = view.findViewById(R.id.folatingButton);


        adapter = new TaskAdapter(taskList, new TaskAdapter.OnTaskCompleteListener() {
            @Override
            public void onTaskCompleted(Task completedTask) {

                completedTasks.add(completedTask);


                CompletedFragment frag = (CompletedFragment) requireActivity()
                        .getSupportFragmentManager()
                        .findFragmentByTag("android:switcher:" + R.id.viewPager + ":1");
                if (frag != null) frag.refreshList();

                Toast.makeText(getContext(), "Task marked as completed!", Toast.LENGTH_SHORT).show();
            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);

        fabAdd.setOnClickListener(v -> showAddTaskDialog());

        return view;
    }

    private void showAddTaskDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle(getString(R.string.add_task_title));

        final EditText input = new EditText(getContext());
        input.setHint(getString(R.string.enter_task_name_hint));
        input.setInputType(InputType.TYPE_CLASS_TEXT);
        builder.setView(input);

        builder.setPositiveButton("Add", (dialog, which) -> {
            String title = input.getText().toString().trim();
            if (!title.isEmpty()) {
                String dateTime = new SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
                        .format(new Date());
                Task newTask = new Task(title, dateTime);
                taskList.add(newTask);
                adapter.notifyItemInserted(taskList.size() - 1);
            } else {
                Toast.makeText(getContext(), "Task cannot be empty!", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancel", (d, w) -> d.cancel());
        builder.show();
    }
}
