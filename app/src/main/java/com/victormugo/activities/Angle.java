package com.victormugo.activities;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TextView;

import com.victormugo.core.Core;
import com.victormugo.menuOptions.Menu;

/**
 * Created by Victor on 25/09/2015.
 */
public class Angle extends Activity {

    private TextView info1;
    private TextView info2;
    private TextView info3;
    private TextView info4;
    private TextView info5;
    private TextView info6;
    private TextView info7;
    private TextView info8;
    private TextView info9;
    private TextView info10;
    private TextView info11;
    private TextView info12;
    private EditText value;
    private ImageButton menuButton;
    private int selected;

    @Override
    protected void onStart() {
        super.onStart();
    }

    @Override
    protected void onRestart() {
        super.onRestart();
    }

    @Override
    protected void onResume() {
        super.onResume();
    }

    @Override
    protected void onPause() {
        super.onPause();
    }

    @Override
    protected void onStop() {
        super.onStop();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Core.removeTitle(Angle.this); //Eliminar barra de titulo

        setContentView(R.layout.angulo);

        Core.admobView(Angle.this); // Buscar AdView como recurso y cargar una solicitud.

        Core.Analytics(getApplicationContext(), "Angle"); //Analytics

        info1 = (TextView) findViewById(R.id.angleGradosResult);
        info2 = (TextView) findViewById(R.id.angleRadResult);
        info3 = (TextView) findViewById(R.id.angleRadResult);
        info4 = (TextView) findViewById(R.id.angleRadResult);
        info5 = (TextView) findViewById(R.id.angleRadResult);
        info6 = (TextView) findViewById(R.id.angleRadResult);
        info7 = (TextView) findViewById(R.id.angleRadResult);
        info8 = (TextView) findViewById(R.id.angleRadResult);
        info9 = (TextView) findViewById(R.id.angleRadResult);
        info10 = (TextView) findViewById(R.id.angleRadResult);
        info11 = (TextView) findViewById(R.id.angleRadResult);
        info12 = (TextView) findViewById(R.id.angleRadResult);
        value = (EditText) findViewById(R.id.editAngle);

        Spinner spinner = (Spinner) findViewById(R.id.spinnerAngle);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this, R.array.angulos_elegir, android.R.layout.simple_spinner_item);

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
        spinner.setSelection(0);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

            public void onItemSelected(AdapterView<?> arg0, View arg1, int arg2, long arg3) {
                selected = arg0.getSelectedItemPosition();
                calcular();
            }

            public void onNothingSelected(AdapterView<?> arg0) {
            }
        });

        menuButton = (ImageButton) findViewById(R.id.angleMenu);
        menuButton.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Angle.this, Menu.class);
                startActivity(intent);
            }
        });
    }

    public void update (View v) {
        calcular();
    }

    private void calcular() {
        InputMethodManager mgr = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        mgr.hideSoftInputFromWindow(value.getWindowToken(), 0);

        if(!value.getText().toString().equals("")) {
            String valor = value.getText().toString();
            calculo(valor);
        } else {
        }
    }

    private void calculo(String valor) {
        float grados        = 0;
        float radianes      = 0;
        float circulo       = 0;
        float gon           = 0;
        float anguloRecto   = 0;
        float minuto        = 0;
        float quadrante     = 0;
        float revolucion    = 0;
        float segundo       = 0;
        float sexante       = 0;
        float sign          = 0;
        float vuelta        = 0;

        switch (selected) {
            case 0: //Grados
                grados = (Float.parseFloat(valor));
                radianes = (float) (Float.parseFloat(valor) * Math.PI) / 180;

                info1.setText(String.valueOf(grados));
                info2.setText(String.valueOf(radianes));

                break;

            case 1: //Radianes
                break;

            case 2:
                break;

            case 3:

                break;

            default:
        }
    }

    public void back(View v) {
        finish();
    }
}
