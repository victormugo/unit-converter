package com.victormugo.activities;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Typeface;
import android.widget.Toast;

import com.victormugo.core.Core;
import com.victormugo.menuOptions.Menu;

/**
 * Created by Victor on 25/09/2015.
 */

public class Main extends Activity 
{
	private TextView 	titulo;
	private ImageButton menuButton;
	private boolean 	doubleBackToExitPressedOnce = false;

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
	public void onBackPressed() {
		if (doubleBackToExitPressedOnce) {
			super.onBackPressed();
			return;
		}

		this.doubleBackToExitPressedOnce = true;
		Toast.makeText(this, getResources().getString(R.string.salir), Toast.LENGTH_SHORT).show();

		new Handler().postDelayed(new Runnable() {
			@Override
			public void run() {
				doubleBackToExitPressedOnce = false;
			}
		}, 2000);
	}

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		Core.removeTitle(Main.this);

		super.onCreate(savedInstanceState);

		setContentView(R.layout.main);
		
		// Buscar AdView como recurso y cargar una solicitud.
        Core.admobView(Main.this);

		Core.Analytics(getApplicationContext(), "Splash"); //Analytics

        //Add flat font type manteka
        Typeface tf = Typeface.createFromAsset(getApplicationContext().getAssets(),"fonts/manteka.ttf");
        
        titulo = (TextView) findViewById(R.id.tituloMain);
        titulo.setTypeface(tf);

		menuButton = (ImageButton) findViewById(R.id.mainMenu);
		menuButton.setOnClickListener(new View.OnClickListener() {

			@Override
			public void onClick(View v) {
				Intent intent = new Intent(Main.this, Menu.class);
				startActivity(intent);
			}
		});
	}
	
	@Override
	public void onDestroy() { super.onDestroy(); }

	public void notification(View button){
		Intent intent;

		switch (button.getId()){

			case R.id.mainCalculadora:
				intent = new Intent(this, Calculator.class);
				startActivity(intent);
				break;

			case R.id.mainTiempo:
				intent = new Intent(this, Time.class);
				startActivity(intent);
				break;

			case R.id.mainLongitud:
				intent = new Intent(this, Longitude.class);
				startActivity(intent);
				break;

			case R.id.mainVelocidad:
				intent = new Intent(Main.this, Velocity.class);
				startActivity(intent);
				break;

			case R.id.mainEnergia:
				intent = new Intent(Main.this, Energy.class);
				startActivity(intent);
				break;

			case R.id.mainTemperatura:
				intent = new Intent(Main.this, Temperature.class);
				startActivity(intent);
				break;

			case R.id.mainFuerza:
				intent = new Intent(Main.this, Force.class);
				startActivity(intent);
				break;

			case R.id.mainArea:
				intent = new Intent(Main.this, Area.class);
				startActivity(intent);
				break;

			case R.id.mainAngle:
				intent = new Intent(this, Angle.class);
				startActivity(intent);
				break;

			case R.id.mainFrequency:
				break;

			case R.id.mainMass:
				break;

			case R.id.mainPressure:
				break;

			case R.id.mainWeight:
				break;

			default:
		}
	}
}