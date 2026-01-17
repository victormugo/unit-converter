package com.victormugo.activities;

import android.app.Activity;
import android.os.Bundle;

import com.victormugo.core.Core;

/**
 * Created by Victor on 25/09/2015.
 */
public class Mass extends Activity {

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

        Core.removeTitle(Mass.this); //Eliminar barra de titulo

        setContentView(R.layout.mass);

        Core.admobView(Mass.this); // Buscar AdView como recurso y cargar una solicitud.

        Core.Analytics(getApplicationContext(), "Mass"); //Analytics
    }
}
