package com.example.fruits;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ListView listView;
    ArrayList<Fruits> fruits;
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
    // 1- adapter view
        listView = findViewById(R.id.list_view);

      //2- data source
        fruits = new ArrayList<>();
        fruits.add(new Fruits(R.drawable.apple, "Apple"));
        fruits.add(new Fruits(R.drawable.mango, "Mango"));
        fruits.add(new Fruits(R.drawable.blueberries, "BlueBerry"));
        fruits.add(new Fruits(R.drawable.banana, "Banana"));

        custom_adapter adapter = new custom_adapter(fruits, this);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent intent = new Intent(MainActivity.this, description.class);
                intent.putExtra("fruit_index", position);
                startActivity(intent);
            }
        });
    }
}