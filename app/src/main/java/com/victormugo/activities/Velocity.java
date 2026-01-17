package com.victormugo.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TextView;
import android.view.View.OnClickListener;

import com.victormugo.core.Core;
import com.victormugo.menuOptions.Menu;

/**
 * Created by Victor on 25/09/2015.
 */

public class Velocity extends Activity {

	private TextView info1;
	private TextView info2;
	private TextView info3;
	private TextView info4;
	private TextView info5;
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
		
		Core.removeTitle(Velocity.this); //Eliminar barra de titulo
		
		setContentView(R.layout.velocidad);

		Core.admobView(Velocity.this); // Buscar AdView como recurso y cargar una solicitud.

		Core.Analytics(getApplicationContext(), "Velocity"); //Analytics

		info1 = (TextView) findViewById(R.id.velocityKmsResult);
		info2 = (TextView) findViewById(R.id.velocityMsResult);
		info3 = (TextView) findViewById(R.id.velocityKmhResult);
		info4 = (TextView) findViewById(R.id.velocityMmsResult);
		info5 = (TextView) findViewById(R.id.velocityMicromsResult);
		value = (EditText) findViewById(R.id.editVelocity);

		Spinner spinner = (Spinner) findViewById(R.id.spinnerVelocity);
        
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this, R.array.velocidad_elegir, android.R.layout.simple_spinner_item);
        
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
    	
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

			public void onItemSelected(AdapterView<?> arg0, View arg1, int arg2, long arg3) {
				selected = arg0.getSelectedItemPosition();
				calcular();
			}

			public void onNothingSelected(AdapterView<?> arg0) {}
		});

		menuButton = (ImageButton) findViewById(R.id.velocityMenu);
		menuButton.setOnClickListener(new OnClickListener() {

			@Override
			public void onClick(View v) {
				Intent intent = new Intent(Velocity.this, Menu.class);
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
		float kms 		= 0;
		float ms 		= 0;
		float kmh 		= 0;
		float mms 		= 0;
		float microms 	= 0;

		switch ( selected ) {
			case 0: //km/s
				kms = (float) (Float.parseFloat(valor));
				ms = (float) (Float.parseFloat(valor) * 1000);
				kmh = (float) (Float.parseFloat(valor) * 3600);
				mms = (float) (Float.parseFloat(valor) * 1000000);
				microms = (float) (Float.parseFloat(valor) * 1000000000);

				info1.setText(String.valueOf(kms));
				info2.setText(String.valueOf(ms));
				info3.setText(String.valueOf(kmh));
				info4.setText(String.valueOf(mms));
				info5.setText(String.valueOf(microms));

				break;

			case 1: //m/s
				kms = (float) (Float.parseFloat(valor) / 1000);
				ms = (float) (Float.parseFloat(valor));
				kmh = (float) (Float.parseFloat(valor) * 3.6);
				mms = (float) (Float.parseFloat(valor) * 1000);
				microms = (float) (Float.parseFloat(valor) * 1000000);

				info1.setText(String.valueOf(kms));
				info2.setText(String.valueOf(ms));
				info3.setText(String.valueOf(kmh));
				info4.setText(String.valueOf(mms));
				info5.setText(String.valueOf(microms));

				break;

			case 2: //km/h
				kms = (float) (Float.parseFloat(valor) * 0.0002777778);
				ms = (float) (Float.parseFloat(valor) * 0.2777777778);
				kmh = (float) (Float.parseFloat(valor));
				mms = (float) (Float.parseFloat(valor) * 2.7777777778 * 100);
				microms = (float) (Float.parseFloat(valor) * 2.7777777778 * 100000);

				info1.setText(String.valueOf(kms));
				info2.setText(String.valueOf(ms));
				info3.setText(String.valueOf(kmh));
				info4.setText(String.valueOf(mms));
				info5.setText(String.valueOf(microms));

				break;

			case 3: //mm/s
				kms = (float) (Float.parseFloat(valor) * 0.000001);
				ms = (float) (Float.parseFloat(valor) * 0.001);
				kmh = (float) (Float.parseFloat(valor) * 0.0036);
				mms = (float) (Float.parseFloat(valor));
				microms = (float) (Float.parseFloat(valor) * 1000);

				info1.setText(String.valueOf(kms));
				info2.setText(String.valueOf(ms));
				info3.setText(String.valueOf(kmh));
				info4.setText(String.valueOf(mms));
				info5.setText(String.valueOf(microms));

				break;

			case 4: //microm/s
				kms = (float) (Float.parseFloat(valor) / 1000000000);
				ms = (float) (Float.parseFloat(valor) * 0.000001);
				kmh = (float) (Float.parseFloat(valor) * 0.0000036);
				mms = (float) (Float.parseFloat(valor) * 0.001);
				microms = (float) (Float.parseFloat(valor));

				info1.setText(String.valueOf(kms));
				info2.setText(String.valueOf(ms));
				info3.setText(String.valueOf(kmh));
				info4.setText(String.valueOf(mms));
				info5.setText(String.valueOf(microms));

				break;

			default:
		}
	}

	public void back(View v) {
		finish();
	}
}
	