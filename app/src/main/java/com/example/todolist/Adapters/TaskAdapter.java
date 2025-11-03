package com.example.todolist.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.todolist.R;
import com.example.todolist.Models.Task;

import java.util.ArrayList;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    private ArrayList<Task> taskList;
    private OnTaskCompleteListener listener;

    public interface OnTaskCompleteListener {
        void onTaskCompleted(Task completedTask);
    }

    public TaskAdapter(ArrayList<Task> taskList, OnTaskCompleteListener listener) {
        this.taskList = taskList != null ? taskList : new ArrayList<>();
        this.listener = listener;
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {

        int pos = holder.getAdapterPosition();
        if (pos == RecyclerView.NO_POSITION) return;

        Task t = taskList.get(pos);
        holder.txtTitle.setText(t.getTitle());
        holder.txtDateTime.setText(t.getDateTime());


        if (listener == null) {
            holder.btnComplete.setVisibility(View.GONE);
            holder.btnComplete.setOnClickListener(null);
        } else {
            holder.btnComplete.setVisibility(View.VISIBLE);
            holder.btnComplete.setOnClickListener(v -> {
                int currentPos = holder.getAdapterPosition();
                if (currentPos == RecyclerView.NO_POSITION) return;
                Task current = taskList.get(currentPos);


                listener.onTaskCompleted(current);


                taskList.remove(currentPos);
                notifyItemRemoved(currentPos);
            });
        }
    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }

    static class TaskViewHolder extends RecyclerView.ViewHolder {
        TextView txtTitle, txtDateTime;
        Button btnComplete;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTitle = itemView.findViewById(R.id.taskTextView);
            txtDateTime = itemView.findViewById(R.id.taskDateTime);
            btnComplete = itemView.findViewById(R.id.btnComplete);
        }
    }
}
