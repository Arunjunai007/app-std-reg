package com.example.ex1_62;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button b;
    Spinner s;
    String user,pass,loc;
    EditText e1,e2;
    @SuppressLint("WrongViewCast")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            b = (Button)findViewById(R.id.button2);
            e1 = (EditText)findViewById(R.id.editTextText);
            e2 = (EditText)findViewById(R.id.editTextTextPassword);
            s = (Spinner)findViewById(R.id.spinner);
            b.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    user = e1.getText().toString();
                    pass = e2.getText().toString();
                    loc = s.getSelectedItem().toString();
                    if(user.equals(pass)) {
                        Toast.makeText(getApplication(), "Success", Toast.LENGTH_LONG).show();
                    }
                    else {
                        Toast.makeText(getApplicationContext(), "failed", Toast.LENGTH_LONG).show();
                    }
                    Intent i = new Intent(getApplicationContext(), MainActivity2.class);
                    Bundle bun = new Bundle();
                    bun.putString("name",user);
                    bun.putString("pass",pass);
                    bun.putString("city",loc);
                    i.putExtras(bun);
                    startActivity(i);
                }
            });
            return insets;
        });
    }
}