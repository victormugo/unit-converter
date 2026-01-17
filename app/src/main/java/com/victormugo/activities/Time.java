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

public class Time extends Activity {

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
		super.onCreate(savedInstanceState);
		
		Core.removeTitle(Time.this); //Eliminar barra de titulo
		
		setContentView(R.layout.tiempo);
		
		// Buscar AdView como recurso y cargar una solicitud.
        Core.admobView(Time.this);

		Core.Analytics(getApplicationContext(), "Time"); //Analytics

		info1 = (TextView) findViewById(R.id.timeYearResult);
		info2 = (TextView) findViewById(R.id.timeMonthResult);
		info3 = (TextView) findViewById(R.id.timeWeekResult);
		info4 = (TextView) findViewById(R.id.timeDayResult);
		info5 = (TextView) findViewById(R.id.timeHourResult);
		info6 = (TextView) findViewById(R.id.timeMinuteResult);
		info7 = (TextView) findViewById(R.id.timeSecondResult);
		info8 = (TextView) findViewById(R.id.timeMilisecondResult);
		value = (EditText) findViewById(R.id.editTime);

		Spinner spinner = (Spinner) findViewById(R.id.spinnerTime);
        
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this, R.array.tiempo_elegir, android.R.layout.simple_spinner_item);
        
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

		menuButton = (ImageButton) findViewById(R.id.timeMenu);
		menuButton.setOnClickListener(new View.OnClickListener() {

			@Override
			public void onClick(View v) {
				Intent intent = new Intent(Time.this, Menu.class);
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
	
	public void calculo(String valor) {
		float ano = 0;
		float mes = 0;
		float semana = 0;
		float dia = 0;
		float hora = 0;
		float minuto = 0;
		float segundo = 0;
		float milisegundo = 0;

		switch (selected) {
			case 0: //Años
				ano = (float) (Float.parseFloat(valor));
				mes = (float) (Float.parseFloat(valor)*(12));
				semana = (float) (mes * 4.3482141667);
				dia =  (float) (semana * 7.0000001916);
				hora = (float) (dia * 24);
				minuto = (float) (hora * 60);
				segundo = (float) (minuto * 60);
				milisegundo = (float) (segundo * 1000);

				info1.setText(String.valueOf(ano));
				info2.setText(String.valueOf(mes));
				info3.setText(String.valueOf(semana));
				info4.setText(String.valueOf(dia));
				info5.setText(String.valueOf(hora));
				info6.setText(String.valueOf(minuto));
				info7.setText(String.valueOf(segundo));
				info8.setText(String.valueOf(milisegundo));

				break;

			case 1: //meses
				ano = (float) (Float.parseFloat(valor)/(12));
				mes = (float) (Float.parseFloat(valor));
				semana = (float) (Float.parseFloat(valor) * 4.3482141667);
				dia =  (float) (semana * 7.0000001916);
				hora = (float) (dia * 24);
				minuto = (float) (hora * 60);
				segundo = (float) (minuto * 60);
				milisegundo = (float) (segundo * 1000);

				info1.setText(String.valueOf(ano));
				info2.setText(String.valueOf(mes));
				info3.setText(String.valueOf(semana));
				info4.setText(String.valueOf(dia));
				info5.setText(String.valueOf(hora));
				info6.setText(String.valueOf(minuto));
				info7.setText(String.valueOf(segundo));
				info8.setText(String.valueOf(milisegundo));

				break;

			case 2: //semanas
				ano = (float) (Float.parseFloat(valor)/(4.3482141667*12));
				mes = (float) (Float.parseFloat(valor)/4.3482141667);
				semana = (float) (Float.parseFloat(valor));
				dia =  (float) (semana * 7.0000001916);
				hora = (float) (dia * 24);
				minuto = (float) (hora * 60);
				segundo = (float) (minuto * 60);
				milisegundo = (float) (segundo * 1000);

				info1.setText(String.valueOf(ano));
				info2.setText(String.valueOf(mes));
				info3.setText(String.valueOf(semana));
				info4.setText(String.valueOf(dia));
				info5.setText(String.valueOf(hora));
				info6.setText(String.valueOf(minuto));
				info7.setText(String.valueOf(segundo));
				info8.setText(String.valueOf(milisegundo));

				break;

			case 3: //dias
				ano = (float) (Float.parseFloat(valor)/(7.0000001916*4.3482141667*12));
				mes = (float) (Float.parseFloat(valor)/(7.0000001916*4.3482141667));
				semana = (float) (Float.parseFloat(valor)/(7.0000001916));
				dia = (float) (Float.parseFloat(valor));
				hora = (float) (dia * 24);
				minuto = (float) (hora * 60);
				segundo = (float) (minuto * 60);
				milisegundo = (float) (segundo * 1000);

				info1.setText(String.valueOf(ano));
				info2.setText(String.valueOf(mes));
				info3.setText(String.valueOf(semana));
				info4.setText(String.valueOf(dia));
				info5.setText(String.valueOf(hora));
				info6.setText(String.valueOf(minuto));
				info7.setText(String.valueOf(segundo));
				info8.setText(String.valueOf(milisegundo));

				break;

			case 4: //horas
				ano = (float) (Float.parseFloat(valor)/(24*7.0000001916*4.3482141667*12));
				mes = (float) (Float.parseFloat(valor)/(24*7.0000001916*4.3482141667));
				semana = (float) (Float.parseFloat(valor)/(24*7.0000001916));
				dia =  (float) (Float.parseFloat(valor)/(24));
				hora = (float) (Float.parseFloat(valor));
				minuto = (float) (hora * 60);
				segundo = (float) (minuto * 60);
				milisegundo = (float) (segundo * 1000);

				info1.setText(String.valueOf(ano));
				info2.setText(String.valueOf(mes));
				info3.setText(String.valueOf(semana));
				info4.setText(String.valueOf(dia));
				info5.setText(String.valueOf(hora));
				info6.setText(String.valueOf(minuto));
				info7.setText(String.valueOf(segundo));
				info8.setText(String.valueOf(milisegundo));

				break;

			case 5: //minutos
				ano = (float) (Float.parseFloat(valor)/(60*24*7.0000001916*4.3482141667*12));
				mes = (float) (Float.parseFloat(valor)/(60*24*7.0000001916*4.3482141667));
				semana = (float) (Float.parseFloat(valor)/(60*24*7.0000001916));
				dia =  (float) (Float.parseFloat(valor)/(60*24));
				hora = (float) (Float.parseFloat(valor)/(60));
				minuto = (float) (Float.parseFloat(valor));
				segundo = (float) (minuto * 60);
				milisegundo = (float) (segundo * 1000);

				info1.setText(String.valueOf(ano));
				info2.setText(String.valueOf(mes));
				info3.setText(String.valueOf(semana));
				info4.setText(String.valueOf(dia));
				info5.setText(String.valueOf(hora));
				info6.setText(String.valueOf(minuto));
				info7.setText(String.valueOf(segundo));
				info8.setText(String.valueOf(milisegundo));

				break;

			case 6: //segundos
				ano = (float) (Float.parseFloat(valor)/(60*60*24*7.0000001916*4.3482141667*12));
				mes = (float) (Float.parseFloat(valor)/(60*60*24*7.0000001916*4.3482141667));
				semana = (float) (Float.parseFloat(valor)/(60*60*24*7.0000001916));
				dia =  (float) (Float.parseFloat(valor)/(60*60*24));
				hora = (float) (Float.parseFloat(valor)/(60*60));
				minuto = (float) (Float.parseFloat(valor)/(60));
				segundo = (float) (Float.parseFloat(valor));
				milisegundo = (float) (segundo * 1000);

				info1.setText(String.valueOf(ano));
				info2.setText(String.valueOf(mes));
				info3.setText(String.valueOf(semana));
				info4.setText(String.valueOf(dia));
				info5.setText(String.valueOf(hora));
				info6.setText(String.valueOf(minuto));
				info7.setText(String.valueOf(segundo));
				info8.setText(String.valueOf(milisegundo));

				break;

			case 7: //milisegundos
				ano = (float) (Float.parseFloat(valor)/(1000*60*60*24*7.0000001916*4.3482141667*12));
				mes = (float) (Float.parseFloat(valor)/(1000*60*60*24*7.0000001916*4.3482141667));
				semana = (float) (Float.parseFloat(valor)/(1000*60*60*24*7.0000001916));
				dia =  (float) (Float.parseFloat(valor)/(1000*60*60*24));
				hora = (float) (Float.parseFloat(valor)/(1000*60*60));
				minuto = (float) (Float.parseFloat(valor)/(1000*60));
				segundo = (float) (Float.parseFloat(valor)/(1000));
				milisegundo = (float) (Float.parseFloat(valor));

				info1.setText(String.valueOf(ano));
				info2.setText(String.valueOf(mes));
				info3.setText(String.valueOf(semana));
				info4.setText(String.valueOf(dia));
				info5.setText(String.valueOf(hora));
				info6.setText(String.valueOf(minuto));
				info7.setText(String.valueOf(segundo));
				info8.setText(String.valueOf(milisegundo));

				break;

			default:
		}
	}

	public void back(View v) {
		finish();
	}
}
