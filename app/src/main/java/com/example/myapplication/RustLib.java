package com.example.myapplication;

import android.util.Log;

public class RustLib {

    static {
        try {
            System.loadLibrary("add");
        } catch (UnsatisfiedLinkError e) {
            // Handle the error
        }
    }

    public static native String add(double left, double right);
}
