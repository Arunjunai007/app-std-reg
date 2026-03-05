package com.example.ex1_62;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    TextView t1,t2,t3;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            t1 =(TextView)findViewById(R.id.textView);
            t2 =(TextView)findViewById(R.id.textView4);
            t3 =(TextView)findViewById(R.id.textView6);
            Bundle b = getIntent().getExtras();
            t1.setText(b.getString("name"));
            t2.setText(b.getString("pass"));
            t3.setText(b.getString("city"));
            return insets;
        });
    }
}