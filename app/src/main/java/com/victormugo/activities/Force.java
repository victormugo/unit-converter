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

public class Force extends Activity {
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
		
		Core.removeTitle(Force.this); //Eliminar barra de titulo
		
		setContentView(R.layout.fuerza);
        
		// Buscar AdView como recurso y cargar una solicitud.
        Core.admobView(Force.this);

		Core.Analytics(getApplicationContext(), "Force"); //Analytics

		info1 = (TextView) findViewById(R.id.forceNanonewtonResult);
		info2 = (TextView) findViewById(R.id.forceMicronewtonResult);
		info3 = (TextView) findViewById(R.id.forceMilinewtonResult);
		info4 = (TextView) findViewById(R.id.forceNewtonResult);
		info5 = (TextView) findViewById(R.id.forceKilonewtonResult);
		info6 = (TextView) findViewById(R.id.forceMegaNewtonResult);
		value = (EditText) findViewById(R.id.editForce);
			
		Spinner spinner = (Spinner) findViewById(R.id.spinnerForce);
        
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this, R.array.fuerza_elegir, android.R.layout.simple_spinner_item);
        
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

		menuButton = (ImageButton) findViewById(R.id.forceMenu);
		menuButton.setOnClickListener(new View.OnClickListener() {

			@Override
			public void onClick(View v) {
				Intent intent = new Intent(Force.this, Menu.class);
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
		float nanonewton = 0;
		float micronewton = 0;
		float milinewton = 0;
		float newton = 0;
		float kilonewton = 0;
		float meganewton = 0;

		switch (selected) {
			case 0: //nanonewton
				nanonewton = (float) (Float.parseFloat(valor));
				micronewton = (float) (Float.parseFloat(valor)*0.01);
				milinewton = (float) (Float.parseFloat(valor)*0.00001);
				newton = (float) (Float.parseFloat(valor)*0.00000001);
				kilonewton = (float) (Float.parseFloat(valor)*0.0000000000001);
				meganewton = (float) (Float.parseFloat(valor)*0.0000000000000001);

				info1.setText(String.valueOf(nanonewton));
				info2.setText(String.valueOf(micronewton));
				info3.setText(String.valueOf(milinewton));
				info4.setText(String.valueOf(newton));
				info5.setText(String.valueOf(kilonewton));
				info6.setText(String.valueOf(meganewton));

				break;

			case 1: //micronewton
				nanonewton = (float) (Float.parseFloat(valor)*1000);
				micronewton = (float) (Float.parseFloat(valor));
				milinewton = (float) (Float.parseFloat(valor)*0.01);
				newton = (float) (Float.parseFloat(valor)*0.00001);
				kilonewton = (float) (Float.parseFloat(valor)*0.00000001);
				meganewton = (float) (Float.parseFloat(valor)*0.0000000000001);

				info1.setText(String.valueOf(nanonewton));
				info2.setText(String.valueOf(micronewton));
				info3.setText(String.valueOf(milinewton));
				info4.setText(String.valueOf(newton));
				info5.setText(String.valueOf(kilonewton));
				info6.setText(String.valueOf(meganewton));

				break;

			case 2: //milinewton
				nanonewton = (float) (Float.parseFloat(valor)*1000000);
				micronewton = (float) (Float.parseFloat(valor)*1000);
				milinewton = (float) (Float.parseFloat(valor));
				newton = (float) (Float.parseFloat(valor)*0.01);
				kilonewton = (float) (Float.parseFloat(valor)*0.00001);
				meganewton = (float) (Float.parseFloat(valor)*0.0000000001);

				info1.setText(String.valueOf(nanonewton));
				info2.setText(String.valueOf(micronewton));
				info3.setText(String.valueOf(milinewton));
				info4.setText(String.valueOf(newton));
				info5.setText(String.valueOf(kilonewton));
				info6.setText(String.valueOf(meganewton));

				break;

			case 3: //newton
				nanonewton = (float) (Float.parseFloat(valor)*1000000000);
				micronewton = (float) (Float.parseFloat(valor)*1000000);
				milinewton = (float) (Float.parseFloat(valor)*1000);
				newton = (float) (Float.parseFloat(valor));
				kilonewton = (float) (Float.parseFloat(valor)*0.01);
				meganewton = (float) (Float.parseFloat(valor)*0.00001);

				info1.setText(String.valueOf(nanonewton));
				info2.setText(String.valueOf(micronewton));
				info3.setText(String.valueOf(milinewton));
				info4.setText(String.valueOf(newton));
				info5.setText(String.valueOf(kilonewton));
				info6.setText(String.valueOf(meganewton));

				break;
			case 4: //kilonewton
				nanonewton = (float) (Float.parseFloat(valor)*1000000000*100*100);
				micronewton = (float) (Float.parseFloat(valor)*1000000000);
				milinewton = (float) (Float.parseFloat(valor)*1000000);
				newton = (float) (Float.parseFloat(valor)*1000);
				kilonewton = (float) (Float.parseFloat(valor));
				meganewton = (float) (Float.parseFloat(valor)*0.01);

				info1.setText(String.valueOf(nanonewton));
				info2.setText(String.valueOf(micronewton));
				info3.setText(String.valueOf(milinewton));
				info4.setText(String.valueOf(newton));
				info5.setText(String.valueOf(kilonewton));
				info6.setText(String.valueOf(meganewton));

				break;
			case 5: //meganewton
				nanonewton = (float) (Float.parseFloat(valor)*100000000*100*100*100*100);
				micronewton = (float) (Float.parseFloat(valor)*1000000000*100*100);
				milinewton = (float) (Float.parseFloat(valor)*1000000000);
				newton = (float) (Float.parseFloat(valor)*1000000);
				kilonewton = (float) (Float.parseFloat(valor)*1000);
				meganewton = (float) (Float.parseFloat(valor));

				info1.setText(String.valueOf(nanonewton));
				info2.setText(String.valueOf(micronewton));
				info3.setText(String.valueOf(milinewton));
				info4.setText(String.valueOf(newton));
				info5.setText(String.valueOf(kilonewton));
				info6.setText(String.valueOf(meganewton));

				break;
			default:
		}
	}

	public void back(View v) {
		finish();
	}
}
