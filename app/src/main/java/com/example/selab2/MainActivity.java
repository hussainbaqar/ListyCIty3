package com.example.selab2;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;
import android.widget.EditText;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {
    ListView cityList ;
    ArrayAdapter<String> cityAdapter;
    ArrayList<String> dataList;
    EditText cityInput;
    Button addButton;
    Button deleteButton;
    int selectedIndex = -1;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        cityList = findViewById(R.id.city_list);
        addButton = findViewById(R.id.AddButton);
        deleteButton = findViewById(R.id.DeleteButton);
        String []cities = {"Edmonton", "Vancouver", "Moscow", "Sydney" , "Berlin", "Vienna", "Tokyo","Beijing", "Osaka" , "Karachi"};
        dataList = new ArrayList<>();
        dataList.addAll(Arrays.asList(cities));

        cityAdapter = new ArrayAdapter<>(this,R.layout.content,dataList );
        cityList.setAdapter(cityAdapter);
        cityInput = findViewById(R.id.city_input);
        cityList.setOnItemClickListener((parent, view, position, id) -> {
            selectedIndex = position;
        });
        addButton.setOnClickListener(v -> {
            String cityName = cityInput.getText().toString().trim();

            if (!cityName.isEmpty()) {
                dataList.add(cityName);
                cityAdapter.notifyDataSetChanged();
                cityInput.setText("");
            }
        });
        deleteButton.setOnClickListener(v -> {
            if (selectedIndex != -1) {
                dataList.remove(selectedIndex);
                cityAdapter.notifyDataSetChanged();
                selectedIndex = -1;
            }
        });
        cityAdapter.notifyDataSetChanged();




    }
}