package com.victormugo.activities;

import android.app.Activity;
import android.os.Bundle;

import com.victormugo.connector.Connector;
import com.victormugo.core.Core;

/**
 * Created by Victor on 29/09/2015.
 */
public class Currency extends Activity {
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
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Core.removeTitle(Currency.this); //Eliminar barra de titulo

        setContentView(R.layout.currency);

        Core.admobView(Currency.this); // Buscar AdView como recurso y cargar una solicitud.

        Core.Analytics(getApplicationContext(), "Currency"); //Analytics

        //Recoger los valores para cargarlos en los spinners
        try {
            Connector.executeRequest("https://currencyconverter.p.mashape.com/availablecurrencies", "GET", "");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
    }
}
