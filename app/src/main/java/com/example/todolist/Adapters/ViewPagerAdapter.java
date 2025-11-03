package com.example.todolist.Adapters;
import com.example.todolist.Utils.AppConstant;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.example.todolist.Fragments.CompletedFragment;
import com.example.todolist.Fragments.PendingFragment;

public  class ViewPagerAdapter extends FragmentPagerAdapter {
    public ViewPagerAdapter(@NonNull FragmentManager fm) {
        super(fm);
    }

    @NonNull
    @Override
    public Fragment getItem(int position) {
        if(position == 0){
            return new PendingFragment();
        } else {
            return new CompletedFragment();
        }
    }

    @Override
    public int getCount() {
        return 2;
    }

    @Override
    public CharSequence getPageTitle(int position) {
        if(position == 0){
            return AppConstant.TabTask;
        }
        else {
            return AppConstant.TabCompleted;
        }
    }
};


