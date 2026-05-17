package com.example.counterapp;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


import com.example.counterapp.R;

public class MainActivity extends AppCompatActivity {

    private int _counter = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void inc(View view) {
        _counter++;
        TextView textView = findViewById(R.id.text);
        String strCounter = String.valueOf(_counter);
        textView.setText(strCounter);
    }

    public void dec(View view) {
        _counter--;
        TextView textView = findViewById(R.id.text);
        String strCounter = String.valueOf(_counter);
        textView.setText(strCounter);
    }

    public void zero(View view) {
        _counter = 0;
        TextView textView = findViewById(R.id.text);
        String strCounter = String.valueOf(_counter);
        textView.setText(strCounter);
    }
}