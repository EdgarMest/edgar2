package com.example.languageapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class on_boarding3 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_on_boarding3);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void in(View v){
        Intent i = new Intent(this, language_select.class );
        startActivity(i);
        overridePendingTransition(R.anim.next_anim,R.anim.exit_anim);
    }
    public void Skip(View v) {
        Intent s = new Intent(this, language_select.class);
        startActivity(s);
        overridePendingTransition(R.anim.next_anim,R.anim.exit_anim);
    }
}