package com.example.kelner;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {


    int[] tableIds = {R.id.table1, R.id.table2, R.id.table3, R.id.table4,
            R.id.table5, R.id.table6, R.id.table7, R.id.table8, R.id.table9};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button b = (Button) v;
                String tableName = b.getText().toString();

                Intent intent = new Intent(MainActivity.this, FoodSelector.class);
                intent.putExtra("TABLE_NAME", tableName);
                startActivity(intent);
            }
        };


        for (int id : tableIds) {
            findViewById(id).setOnClickListener(listener);
        }
    }
}