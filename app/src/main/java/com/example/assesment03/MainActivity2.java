package com.example.assesment03;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);

        final Button backbtn = findViewById(R.id.backbtn);
        final TextView name = findViewById(R.id.name);
        final TextView agetext = findViewById(R.id.agetext);
        final TextView gender2 = findViewById(R.id.gender2);

        Intent intent = getIntent();


        String str = intent.getStringExtra("MY_MESSAGE");
        String title = getIntent().getStringExtra("TITLE_KEY");
        String bdayStr = intent.getStringExtra("BDAY_KEY");
        name.setText(str.toString());
        if (title != null) gender2.setText(title);

        if (bdayStr != null && bdayStr.length() == 8) {
            try {

                SimpleDateFormat sdf = new SimpleDateFormat("MMddyyyy", Locale.US);
                Date birthDate = sdf.parse(bdayStr);

                Calendar today = Calendar.getInstance();
                Calendar dob = Calendar.getInstance();
                dob.setTime(birthDate);

                int age = today.get(Calendar.YEAR) - dob.get(Calendar.YEAR);

                if (today.get(Calendar.DAY_OF_YEAR) < dob.get(Calendar.DAY_OF_YEAR)) {
                    age--;
                }

                agetext.setText(String.valueOf(age));
            } catch (ParseException e) {
                agetext.setText("Invalid date");
            }
                backbtn.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(MainActivity2.this, MainActivity.class);
                        startActivity(intent);
                    }
                });
            }
        }
    }