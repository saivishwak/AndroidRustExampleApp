package com.example.myapplication;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

public class MainActivity extends Activity {

    private static final String TAG = "MainActivity";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Create a simple TextView programmatically
        TextView textView = new TextView(this);
        textView.setTextSize(18);
        textView.setPadding(50, 50, 50, 50);

        try {
            Log.d(TAG, "Attempting to call RustLib.add(10.0, 20.0)");
            // Call the Rust function to add two numbers
            String result = RustLib.add(20.0, 40.0);
            textView.setText(String.format("Result: %s", result));

        } catch (UnsatisfiedLinkError e) {
            String errorMsg =
                "Native function not found: " + e.getMessage();
            textView.setText(errorMsg);
        } catch (Exception e) {
            String errorMsg =
                    "Error calling Rust function: " + e.getMessage();
            textView.setText(errorMsg);
        }

        // Set the TextView as the content view
        setContentView(textView);
        Log.d(TAG, "MainActivity onCreate completed");
    }
}
