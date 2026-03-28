package com.example.testapp;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
 private EditText edtName;
 private Button showName;
 private Spinner sp ;
 private TextView txtData;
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

        setupViews();
        pindSpinner();

        showName.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            String msg = "";
            String name = edtName.getText().toString();
            String lang = sp.getSelectedItem().toString();
            if(!name.isEmpty()){
                msg = "Welcome " + name ;
                msg += " , " + lang;
            }else{
                msg = "please entry name";
            }
            Toast.makeText(MainActivity.this, msg, Toast.LENGTH_SHORT).show();
            txtData.setText(msg);
        }
    });
    }

    private void pindSpinner() {
        String [] pl = PLDataAcces.getPL();
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this , android.R.layout.simple_spinner_item , pl);
        sp.setAdapter(adapter);
    }

    public void setupViews(){
        edtName = findViewById(R.id.nameEnter);
        showName = findViewById(R.id.showName);
        sp = findViewById(R.id.spinnerId);
        txtData = findViewById(R.id.txtData);
    }

}