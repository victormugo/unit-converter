package com.victormugo.activities;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.AdapterView.OnItemSelectedListener;

import com.victormugo.core.Core;

/**
 * Created by Victor on 25/09/2015.
 */

public class Bandwidth extends Activity {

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
	private TextView info13;
	private TextView info14;
	private TextView info15;
	private TextView info16;
	private TextView info17;
	private TextView info18;
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);

		Core.removeTitle(Bandwidth.this); //Eliminar barra de titulo

		setContentView(R.layout.bandwidth);

		Core.admobView(Bandwidth.this); // Buscar AdView como recurso y cargar una solicitud.

		Core.Analytics(getApplicationContext(), "Bandwidth"); //Analytics
        
        info1 = (TextView) findViewById(R.id.resultado_kwh);
		info2 = (TextView) findViewById(R.id.resultado_mj);
		info3 = (TextView) findViewById(R.id.resultado_kj);
		info4 = (TextView) findViewById(R.id.resultado_j);
			
		Spinner spinner = (Spinner) findViewById(R.id.spinner);
        
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this, R.array.energy_elegir, android.R.layout.simple_spinner_item);
        
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
    	spinner.setSelection(0);
    	
        spinner.setOnItemSelectedListener(new OnItemSelectedListener() {

            public void onItemSelected(AdapterView<?> arg0, View arg1,int arg2, long arg3) {
                
                int index = arg0.getSelectedItemPosition();
                
                seleccionar(index);
            }

            public void onNothingSelected(AdapterView<?> arg0) {
                
            }
        });
	}
	
	public void seleccionar(int index) {
		EditText txt1 = (EditText) findViewById(R.id.edit_energia);
		if(!txt1.getText().toString().equals("")) {
			String valor = txt1.getText().toString(); //Valor que ha introducido el usuario.
			
			float kwh = 0;
			float mj = 0;
			float kj = 0;
			float j = 0;
			
			switch (index) {
	        case 0: //blanco
	        	// do nothing
	        	break;
	        	
	        case 1: //Kwh
	        	kwh = (float) (Float.parseFloat(valor));
	        	mj = (float) (Float.parseFloat(valor)*(3.6));
	        	kj = (float) (Float.parseFloat(valor) * 3600); 
	        	j =  (float) (Float.parseFloat(valor) * 3600000);
	        	
	        	info1.setText(String.valueOf(kwh));
	        	info2.setText(String.valueOf(mj));
	        	info3.setText(String.valueOf(kj));
	        	info4.setText(String.valueOf(j));
	        	
	        	break;
	        	
	        case 2: //mj
	        	kwh = (float) (Float.parseFloat(valor)/0.2777777778);
	        	mj = (float) (Float.parseFloat(valor));
	        	kj = (float) (Float.parseFloat(valor) * 1000); 
	        	j =  (float) (Float.parseFloat(valor) * 1000);
	        	
	        	info1.setText(String.valueOf(kwh));
	        	info2.setText(String.valueOf(mj));
	        	info3.setText(String.valueOf(kj));
	        	info4.setText(String.valueOf(j));
	        	
	        	break;
	        	
	        case 3: //kj
	        	kwh = (float) (Float.parseFloat(valor)/(0.0002777778));
	        	mj = (float) (Float.parseFloat(valor)/(0.001));
	        	kj = (float) (Float.parseFloat(valor));
	        	j =  (float) (Float.parseFloat(valor) * 1000);
	        	
	        	info1.setText(String.valueOf(kwh));
	        	info2.setText(String.valueOf(mj));
	        	info3.setText(String.valueOf(kj));
	        	info4.setText(String.valueOf(j));
	        	
	        	break;
	        	
	        case 4: //j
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
	}
}
