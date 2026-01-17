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
import android.widget.AdapterView.OnItemSelectedListener;

import com.victormugo.core.Core;
import com.victormugo.menuOptions.Menu;

/**
 * Created by Victor on 25/09/2015.
 */

public class Longitude extends Activity {

	private TextView info1;
	private TextView info2;
	private TextView info3;
	private TextView info4;
	private TextView info5;
	private TextView info6;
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
	public void onBackPressed() {
		super.onBackPressed();
	}
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		
		Core.removeTitle(Longitude.this); //Eliminar barra de titulo
		
		setContentView(R.layout.longitud);
		
		// Buscar AdView como recurso y cargar una solicitud.
        Core.admobView(Longitude.this);

		Core.Analytics(getApplicationContext(), "Longitude"); //Analytics

		info1 = (TextView) findViewById(R.id.longitudeKilometroResult);
		info2 = (TextView) findViewById(R.id.longitudeMetroResult);
		info3 = (TextView) findViewById(R.id.longitudeDecimetroResult);
		info4 = (TextView) findViewById(R.id.longitudeCentimetroResult);
		info5 = (TextView) findViewById(R.id.longitudeMilimetroResult);
		info6 = (TextView) findViewById(R.id.longitudeMicrometroResult);
		value = (EditText) findViewById(R.id.editLongitude);
			
		Spinner spinner = (Spinner) findViewById(R.id.spinnerLongitude);
        
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this, R.array.longitud_elegir, android.R.layout.simple_spinner_item);
        
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
    	spinner.setSelection(0);
    	
        spinner.setOnItemSelectedListener(new OnItemSelectedListener() {

			public void onItemSelected(AdapterView<?> arg0, View arg1, int arg2, long arg3) {
				selected = arg0.getSelectedItemPosition();
				calcular();
			}

			public void onNothingSelected(AdapterView<?> arg0) {
			}
		});

		menuButton = (ImageButton) findViewById(R.id.longitudeMenu);
		menuButton.setOnClickListener(new View.OnClickListener() {

			@Override
			public void onClick(View v) {
				Intent intent = new Intent(Longitude.this, Menu.class);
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
		float kilometro = 0;
		float metro = 0;
		float decimetro = 0;
		float centimetro = 0;
		float milimetro = 0;
		float micrometro = 0;

		switch (selected) {
			case 0: //Kilometros
				kilometro = (float) (Float.parseFloat(valor));
				metro = (float) (Float.parseFloat(valor)*(1000));
				decimetro = (float) (metro * 10000);
				centimetro =  (float) (decimetro * 100000);
				milimetro = (float) (centimetro * 1000000);
				micrometro = (float) (milimetro * 1000000000);

				info1.setText(String.valueOf(kilometro));
				info2.setText(String.valueOf(metro));
				info3.setText(String.valueOf(decimetro));
				info4.setText(String.valueOf(centimetro));
				info5.setText(String.valueOf(milimetro));
				info6.setText(String.valueOf(micrometro));

				break;

			case 1: //Metro
				kilometro = (float) (Float.parseFloat(valor)/1000);
				metro = (float) (Float.parseFloat(valor));
				decimetro = (float) (metro * 10000);
				centimetro =  (float) (decimetro * 100000);
				milimetro = (float) (centimetro * 1000000);
				micrometro = (float) (milimetro * 1000000000);

				info1.setText(String.valueOf(kilometro));
				info2.setText(String.valueOf(metro));
				info3.setText(String.valueOf(decimetro));
				info4.setText(String.valueOf(centimetro));
				info5.setText(String.valueOf(milimetro));
				info6.setText(String.valueOf(micrometro));

				break;

			case 2: //Decimetro
				kilometro = (float) (Float.parseFloat(valor)/(1000*10));
				metro = (float) (Float.parseFloat(valor)/(10));
				decimetro = (float) (Float.parseFloat(valor));
				centimetro =  (float) (decimetro * 10);
				milimetro = (float) (centimetro * 100);
				micrometro = (float) (milimetro * 100000);

				info1.setText(String.valueOf(kilometro));
				info2.setText(String.valueOf(metro));
				info3.setText(String.valueOf(decimetro));
				info4.setText(String.valueOf(centimetro));
				info5.setText(String.valueOf(milimetro));
				info6.setText(String.valueOf(micrometro));

				break;

			case 3: //Centimetro
				kilometro = (float) (Float.parseFloat(valor)/(1000*10*10));
				metro = (float) (Float.parseFloat(valor)/(10*10));
				decimetro = (float) (Float.parseFloat(valor)/(10));
				centimetro =  (float) (Float.parseFloat(valor));
				milimetro = (float) (centimetro * 10);
				micrometro = (float) (milimetro * 10000);

				info1.setText(String.valueOf(kilometro));
				info2.setText(String.valueOf(metro));
				info3.setText(String.valueOf(decimetro));
				info4.setText(String.valueOf(centimetro));
				info5.setText(String.valueOf(milimetro));
				info6.setText(String.valueOf(micrometro));

				break;

			case 4: //Milimetro
				kilometro = (float) (Float.parseFloat(valor)/1000000);
				metro = (float) (Float.parseFloat(valor)/(1000));
				decimetro = (float) (Float.parseFloat(valor)/(100));
				centimetro =  (float) (Float.parseFloat(valor)/(10));
				milimetro = (float) (Float.parseFloat(valor));
				micrometro = (float) (milimetro * 1000);

				info1.setText(String.valueOf(kilometro));
				info2.setText(String.valueOf(metro));
				info3.setText(String.valueOf(decimetro));
				info4.setText(String.valueOf(centimetro));
				info5.setText(String.valueOf(milimetro));
				info6.setText(String.valueOf(micrometro));

				break;

			case 5: //Micrometro
				kilometro = (float) (Float.parseFloat(valor)/(100000000));
				metro = (float) (Float.parseFloat(valor)/(1000000));
				decimetro = (float) (Float.parseFloat(valor)/(100000));
				centimetro =  (float) (Float.parseFloat(valor)/(10000));
				milimetro = (float) (Float.parseFloat(valor)/(1000));
				micrometro = (float) (Float.parseFloat(valor));

				info1.setText(String.valueOf(kilometro));
				info2.setText(String.valueOf(metro));
				info3.setText(String.valueOf(decimetro));
				info4.setText(String.valueOf(centimetro));
				info5.setText(String.valueOf(milimetro));
				info6.setText(String.valueOf(micrometro));

				break;

			default:
		}
	}

	public void back(View v) {
		finish();
	}
}