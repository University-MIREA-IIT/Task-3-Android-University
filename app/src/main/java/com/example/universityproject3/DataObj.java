package com.example.universityproject3;

import android.app.Activity;

import androidx.appcompat.app.AppCompatActivity;

import java.io.Serializable;

public class DataObj implements Serializable {
    private String text;
    private AppCompatActivity last_activity;

    public DataObj(String text, AppCompatActivity last_activity) {
        this.text = text;
        this.last_activity = last_activity;
    }

    public String getText() {
        return text;
    }

    public AppCompatActivity getLastActivity() {
        return last_activity;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setLastActivity(AppCompatActivity last_activity) {
        this.last_activity = last_activity;
    }
}
