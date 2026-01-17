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

public class Temperature extends Activity{

	private TextView info1;
	private TextView info2;
	private TextView info3;
	private TextView info4;
	private TextView info5;
	private TextView info6;
	private TextView info7;
	private TextView info8;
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
		Core.removeTitle(Temperature.this); //Eliminar barra de titulo

		super.onCreate(savedInstanceState);

		setContentView(R.layout.temperatura);
		
		// Buscar AdView como recurso y cargar una solicitud.
        Core.admobView(Temperature.this);

		Core.Analytics(getApplicationContext(), "Temperature"); //Analytics

		info1 = (TextView) findViewById(R.id.tempCentigradoResult);
		info2 = (TextView) findViewById(R.id.tempKelvinResult);
		info3 = (TextView) findViewById(R.id.tempFahrenheitResult);
		info4 = (TextView) findViewById(R.id.tempRankineResult);
		info5 = (TextView) findViewById(R.id.tempReaumurResult);
		info6 = (TextView) findViewById(R.id.tempRomerResult);
		info7 = (TextView) findViewById(R.id.tempNewtonResult);
		info8 = (TextView) findViewById(R.id.tempDelisleResult);
		value = (EditText) findViewById(R.id.editTemp);
			
		Spinner spinner = (Spinner) findViewById(R.id.spinnerTemp);
        
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this, R.array.temperatura_elegir, android.R.layout.simple_spinner_item);
        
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

		menuButton = (ImageButton) findViewById(R.id.tempMenu);
		menuButton.setOnClickListener(new View.OnClickListener() {

			@Override
			public void onClick(View v) {
				Intent intent = new Intent(Temperature.this, Menu.class);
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
		float centigrado 	= 0;
		float kelvin 		= 0;
		float fahrenheit 	= 0;
		float rankine 		= 0;
		float reaumur 		= 0;
		float romer 		= 0;
		float newton 		= 0;
		float delisle 		= 0;

		switch (selected) {
			case 0: //Grados Centigrados
				centigrado = (float) (Float.parseFloat(valor));
				kelvin = (float) (Float.parseFloat(valor)+273.15);
				fahrenheit = (float) ((Float.parseFloat(valor)*1.8) + 32);
				rankine = (float) ((Float.parseFloat(valor)+273.15)*1.8);
				reaumur = (float) (Float.parseFloat(valor)*0.8);
				romer = (float) ((Float.parseFloat(valor)*0.525)+7.5);
				newton = (float) (Float.parseFloat(valor)*0.33);
				delisle = (float) ((100-(Float.parseFloat(valor)))*1.5);

				info1.setText(String.valueOf(centigrado));
				info2.setText(String.valueOf(kelvin));
				info3.setText(String.valueOf(fahrenheit));
				info4.setText(String.valueOf(rankine));
				info5.setText(String.valueOf(reaumur));
				info6.setText(String.valueOf(romer));
				info7.setText(String.valueOf(newton));
				info8.setText(String.valueOf(delisle));

				break;

			case 1: //Kelvin
				centigrado = (float) (Float.parseFloat(valor)-273.15);
				kelvin = (float) (Float.parseFloat(valor));
				fahrenheit = (float) ((Float.parseFloat(valor)*1.8)-459.67);
				rankine = (float) (Float.parseFloat(valor)*1.8);
				reaumur = (float) ((Float.parseFloat(valor)-273.15)*0.8);
				romer = (float) (((Float.parseFloat(valor)-273.15)*0.525)+7.5);
				newton = (float) ((Float.parseFloat(valor)-273.15)*0.33);
				delisle = (float) ((373.15-(Float.parseFloat(valor)))*1.5);

				info1.setText(String.valueOf(centigrado));
				info2.setText(String.valueOf(kelvin));
				info3.setText(String.valueOf(fahrenheit));
				info4.setText(String.valueOf(rankine));
				info5.setText(String.valueOf(reaumur));
				info6.setText(String.valueOf(romer));
				info7.setText(String.valueOf(newton));
				info8.setText(String.valueOf(delisle));

				break;

			case 2: //Fahrenheit
				centigrado = (float) ((Float.parseFloat(valor)-32)/1.8);
				kelvin = (float) ((Float.parseFloat(valor)+459.67)/1.8);
				fahrenheit = (float) (Float.parseFloat(valor));
				rankine = (float) (Float.parseFloat(valor)+459.67);
				reaumur = (float) ((Float.parseFloat(valor)-32)*0.45);
				romer = (float) (((Float.parseFloat(valor)-32)*0.292)+7.5);
				newton = (float) ((Float.parseFloat(valor)-32)*0.183333333);
				delisle = (float) ((121-(Float.parseFloat(valor)))*0.833333333);

				info1.setText(String.valueOf(centigrado));
				info2.setText(String.valueOf(kelvin));
				info3.setText(String.valueOf(fahrenheit));
				info4.setText(String.valueOf(rankine));
				info5.setText(String.valueOf(reaumur));
				info6.setText(String.valueOf(romer));
				info7.setText(String.valueOf(newton));
				info8.setText(String.valueOf(delisle));

				break;

			case 3: //Rankine
				centigrado = (float) ((Float.parseFloat(valor)-491.67)*0.555555556);
				kelvin = (float)  (Float.parseFloat(valor)*0.555555556);
				fahrenheit = (float) (Float.parseFloat(valor)-459.67);
				rankine = (float) (Float.parseFloat(valor));
				reaumur = (float) ((Float.parseFloat(valor)-491.67)*0.444444444);
				romer = (float) (((Float.parseFloat(valor)-491.67)*0.291666667)+7.5);
				newton = (float) ((Float.parseFloat(valor)-491.67)*0.183333333);
				delisle = (float) ((580.67-(Float.parseFloat(valor)))*0.833333333);

				info1.setText(String.valueOf(centigrado));
				info2.setText(String.valueOf(kelvin));
				info3.setText(String.valueOf(fahrenheit));
				info4.setText(String.valueOf(rankine));
				info5.setText(String.valueOf(reaumur));
				info6.setText(String.valueOf(romer));
				info7.setText(String.valueOf(newton));
				info8.setText(String.valueOf(delisle));

				break;

			case 4: //Reaumur
				centigrado = (float)  (Float.parseFloat(valor)*1.25);
				kelvin = (float) ((Float.parseFloat(valor)*1.25)+273.15);
				fahrenheit = (float) ((Float.parseFloat(valor)*2.25)+32);
				rankine = (float) ((Float.parseFloat(valor)*2.25)+491.67);
				reaumur = (float) (Float.parseFloat(valor));
				romer = (float) ((Float.parseFloat(valor)*0.65625)+7.5);
				newton = (float) (Float.parseFloat(valor)*0.4125);
				delisle = (float) ((80-(Float.parseFloat(valor)))*1.2);

				info1.setText(String.valueOf(centigrado));
				info2.setText(String.valueOf(kelvin));
				info3.setText(String.valueOf(fahrenheit));
				info4.setText(String.valueOf(rankine));
				info5.setText(String.valueOf(reaumur));
				info6.setText(String.valueOf(romer));
				info7.setText(String.valueOf(newton));
				info8.setText(String.valueOf(delisle));

				break;

			case 5: //Romer
				centigrado = (float) ((Float.parseFloat(valor)-7.5)*1.904761905);
				kelvin = (float) (((Float.parseFloat(valor)-7.5)*1.904761905)+273.15);
				fahrenheit = (float) (((Float.parseFloat(valor)-7.5)*3.428571429)+32);
				rankine = (float) (((Float.parseFloat(valor)-7.5)*3.428571429)+491.67);
				reaumur = (float) ((Float.parseFloat(valor)-7.5)*2.909090909);
				romer = (float) (Float.parseFloat(valor));
				newton = (float) ((Float.parseFloat(valor)-7.5)*0.628571429);
				delisle = (float) ((60-(Float.parseFloat(valor)))*2.857142857);

				info1.setText(String.valueOf(centigrado));
				info2.setText(String.valueOf(kelvin));
				info3.setText(String.valueOf(fahrenheit));
				info4.setText(String.valueOf(rankine));
				info5.setText(String.valueOf(reaumur));
				info6.setText(String.valueOf(romer));
				info7.setText(String.valueOf(newton));
				info8.setText(String.valueOf(delisle));

				break;

			case 6: //Newton
				centigrado = (float) (Float.parseFloat(valor)*3.03030303);
				kelvin = (float) ((Float.parseFloat(valor)*3.03030303)+273.15);
				fahrenheit = (float) ((Float.parseFloat(valor)*5.454545455)+32);
				rankine = (float) ((Float.parseFloat(valor)*5.454545455)+491.67);
				reaumur = (float) (Float.parseFloat(valor)*2.424242424);
				romer = (float) ((Float.parseFloat(valor)*1.590909091)+7.5);
				newton = (float) (Float.parseFloat(valor));
				delisle = (float) ((33-(Float.parseFloat(valor)))*4.545454545);

				info1.setText(String.valueOf(centigrado));
				info2.setText(String.valueOf(kelvin));
				info3.setText(String.valueOf(fahrenheit));
				info4.setText(String.valueOf(rankine));
				info5.setText(String.valueOf(reaumur));
				info6.setText(String.valueOf(romer));
				info7.setText(String.valueOf(newton));
				info8.setText(String.valueOf(delisle));

				break;

			case 7: //Delisle
				centigrado = (float) ((100-(Float.parseFloat(valor))*0.666666667));
				kelvin = (float) ((373.15-(Float.parseFloat(valor))*0.666666667));
				fahrenheit = (float) ((121-(Float.parseFloat(valor))*1.2));
				rankine = (float) ((171.67-(Float.parseFloat(valor))*1.2));
				reaumur = (float) ((80-(Float.parseFloat(valor))*0.833333333));
				romer = (float) ((60-(Float.parseFloat(valor))*0.35));
				newton = (float) ((33-(Float.parseFloat(valor))*0.22));
				delisle = (float) (Float.parseFloat(valor));

				info1.setText(String.valueOf(centigrado));
				info2.setText(String.valueOf(kelvin));
				info3.setText(String.valueOf(fahrenheit));
				info4.setText(String.valueOf(rankine));
				info5.setText(String.valueOf(reaumur));
				info6.setText(String.valueOf(romer));
				info7.setText(String.valueOf(newton));
				info8.setText(String.valueOf(delisle));

				break;

			default:
		}
	}

	public void back(View v) {
		finish();
	}
}