package com.example.temp1;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.ToggleButton;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener, RadioGroup.OnCheckedChangeListener {
    private int valor;
    private LinearLayout lay;
    private RadioGroup grupo;
    private CheckBox check;
    private ToggleButton toggle;
    private Switch aSwitch;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        valor = 0;
        Log.v("##", "onCreate - Criando ACTIVITY");
  lay = findViewById(R.id.main);
        lay.setOnClickListener(this);

        SharedPreferences shared = getSharedPreferences("espaco1", 0);
        SharedPreferences.Editor editor = shared.edit();
        editor.putInt("valor", 300);
        editor.apply();

        grupo = findViewById(R.id.grupo);
        grupo.setOnCheckedChangeListener(this);
        aSwitch = findViewById(R.id.switch1);
        aSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton compoundButton, boolean b) {
                String status;
                if(aSwitch.isChecked()){
                    status = "ON";
                    startActivity(new Intent(MainActivity.this, Tela3Programa.class));
                }else{
                    status = "OFF";
                }
                Log.d("##",status);

            }
        });
        check = findViewById(R.id.checkBox);
        check.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton compoundButton, boolean b) {
                String status;
                if(check.isChecked()){
                    status = "ON";
                }else{
                    status = "OFF";
                }
                Log.d("##",status);
            }
        });
        toggle = findViewById(R.id.toggleButton);
        toggle.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton compoundButton, boolean b) {
                String status;
                if(toggle.isChecked()){
                    status = "ON";
                }else{
                    status = "OFF";
                }
                Log.d("##",status);

            }
        });


    }

    protected void onResume() {
        super.onResume();
        valor = valor + 10;
        Log.v("##", "onResume - Pronto para uso");
        Log.v("##", "onResume - valor: "+Integer.toString(valor));

    }

    protected void onStart() {
        super.onStart();
        Log.v("##", "onStart - Inicializando");
    }

    protected void onRestart() {
        super.onRestart();
        Log.v("##", "onRestart - Reiniciando");
    }

    protected void onPause() {
        super.onPause();
        Log.v("##", "onPause - Pausa");
    }

    protected void onStop() {
        super.onStop();
        Log.v("##", "onStop - Parando");

    }
    protected void onDestroy() {
        super.onDestroy();
        Log.v("##", "onDestroy - Destruindo");

    }

    @Override
    public void onClick(View view) {
        startActivity(new Intent(this, MainActivity2.class));
    }

    @Override
    public void onCheckedChanged(@NonNull RadioGroup radioGroup, int i) {
        if(radioGroup == grupo){
            if(i == R.id.radioButton){
                Log.d("##", "RadioButton 1");
            }else if(i == R.id.radioButton2){
                Log.d("##", "RadioButton 2");
            }else if(i == R.id.radioButton3){
                Log.d("##", "RadioButton 3");
            }
        }
        if(i == aSwitch.getId()){
            Log.d("##", "Switch");
        }
        if(i == check.getId()){
            Log.d("##", "CheckBox");

        }
        if(i == toggle.getId()){
            Log.d("##", "ToggleButton");


    }
}}

