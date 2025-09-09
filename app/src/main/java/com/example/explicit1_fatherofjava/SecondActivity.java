package com.example.explicit1_fatherofjava;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView textView2 = findViewById(R.id.textView2);
        String answer = getIntent().getStringExtra("answer");
        textView2.setText(answer);

        if(answer.equalsIgnoreCase("Cristiano Ronaldo"))
        {
            textView2.setTextColor(ContextCompat.getColor(this,R.color.green));
        }
        else
        {
            textView2.setTextColor((ContextCompat.getColor(this,R.color.red)));
        }

    }
}