package com.example.assesment03;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

     private String title = "";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Spinner dropdown = findViewById(R.id.gender);
        String[] items = new String[]{"Male", "Female"};
      ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, items);
        dropdown.setAdapter(adapter);


      final Button btnClick = findViewById(R.id.btnClick);
      final EditText nametext = findViewById(R.id.nametext);
      final EditText bdaytext = findViewById(R.id.bdaytext);

        dropdown.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selected = parent.getItemAtPosition(position).toString();
                if (selected.equals("Male")) {
                    title = "Mr.";
                } else if (selected.equals("Female")) {
                    title = "Ms.";
                }
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                title = "";
            }
        });

        btnClick.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String str = nametext.getText().toString();
                String bday = bdaytext.getText().toString();

                Intent intent = new Intent(MainActivity.this, MainActivity2.class);
                intent.putExtra("MY_MESSAGE", str);
                intent.putExtra("TITLE_KEY", title);
                intent.putExtra("BDAY_KEY", bday);

                startActivity(intent);
            }
        });
    }
}