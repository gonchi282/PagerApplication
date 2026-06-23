package com.example.pagerapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;

import java.util.Objects;

public class Utils {
    public static <T extends View> T inflate(@NonNull Context context, int resource) {
        return inflate(context, null, resource, false);
    }

    public static <T extends View> T inflate(@NonNull Context context, ViewGroup parent, int resource, boolean attachToRoot) {
        Objects.requireNonNull(context);
        LayoutInflater inflater = LayoutInflater.from(context);
        return (T) inflater.inflate(resource, parent, attachToRoot);
    }
}
