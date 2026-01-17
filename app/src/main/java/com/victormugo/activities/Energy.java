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

public class Energy extends Activity{

	private TextView info1;
	private TextView info2;
	private TextView info3;
	private TextView info4;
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
	protected void onCreate(Bundle savedInstanceState){
		super.onCreate(savedInstanceState);
		
		Core.removeTitle(Energy.this); //Eliminar barra de titulo
		
		setContentView(R.layout.energia);
	
		// Buscar AdView como recurso y cargar una solicitud.
        Core.admobView(Energy.this);

		Core.Analytics(getApplicationContext(), "Energy"); //Analytics

		info1 = (TextView) findViewById(R.id.energyKwhResult);
		info2 = (TextView) findViewById(R.id.energyMjResult);
		info3 = (TextView) findViewById(R.id.energyKjResult);
		info4 = (TextView) findViewById(R.id.energyJResult);
		value = (EditText) findViewById(R.id.editEnergy);

		Spinner spinner = (Spinner) findViewById(R.id.spinnerEnergy);
        
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this, R.array.energy_elegir, android.R.layout.simple_spinner_item);
        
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

		menuButton = (ImageButton) findViewById(R.id.energyMenu);
		menuButton.setOnClickListener(new View.OnClickListener() {

			@Override
			public void onClick(View v) {
				Intent intent = new Intent(Energy.this, Menu.class);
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
		float kwh = 0;
		float mj = 0;
		float kj = 0;
		float j = 0;

		switch (selected) {
		case 0: //Kwh
			kwh = (float) (Float.parseFloat(valor));
			mj = (float) (Float.parseFloat(valor)*(3.6));
			kj = (float) (Float.parseFloat(valor) * 3600);
			j =  (float) (Float.parseFloat(valor) * 3600000);

			info1.setText(String.valueOf(kwh));
			info2.setText(String.valueOf(mj));
			info3.setText(String.valueOf(kj));
			info4.setText(String.valueOf(j));

			break;

		case 1: //mj
			kwh = (float) (Float.parseFloat(valor)/0.2777777778);
			mj = (float) (Float.parseFloat(valor));
			kj = (float) (Float.parseFloat(valor) * 1000);
			j =  (float) (Float.parseFloat(valor) * 1000);

			info1.setText(String.valueOf(kwh));
			info2.setText(String.valueOf(mj));
			info3.setText(String.valueOf(kj));
			info4.setText(String.valueOf(j));

			break;

		case 2: //kj
			kwh = (float) (Float.parseFloat(valor)/(0.0002777778));
			mj = (float) (Float.parseFloat(valor)/(0.001));
			kj = (float) (Float.parseFloat(valor));
			j =  (float) (Float.parseFloat(valor) * 1000);

			info1.setText(String.valueOf(kwh));
			info2.setText(String.valueOf(mj));
			info3.setText(String.valueOf(kj));
			info4.setText(String.valueOf(j));

			break;

		case 3: //j
			kwh = (float) (Float.parseFloat(valor)/(2.8*0.0000001));
			mj = (float) (Float.parseFloat(valor)/(0.000001));
			kj = (float) (Float.parseFloat(valor)/(0.001));
			j =  (float) (Float.parseFloat(valor));

			info1.setText(String.valueOf(kwh));
			info2.setText(String.valueOf(mj));
			info3.setText(String.valueOf(kj));
			info4.setText(String.valueOf(j));

			break;

		default:
		}
	}

	public void back(View v) {
		finish();
	}
}
