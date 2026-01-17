package com.victormugo.activities;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.TextView;

import com.victormugo.core.Core;

import java.util.Timer;
import java.util.TimerTask;

/**
 * Created by Victor on 25/09/2015.
 */

public class Splash extends Activity {
	private static final long SPLASH_SCREEN_DELAY = 1000 * 2;
	private TextView		tituloCargando;
	
	@Override
	public void onBackPressed() {}

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		// TODO Auto-generated method stub
		super.onCreate(savedInstanceState);
		
		Core.removeTitle(Splash.this);
		
	    setContentView(R.layout.cargando);

		//Add flat font type manteka
		Typeface tf = Typeface.createFromAsset(getApplicationContext().getAssets(),"fonts/manteka.ttf");

		tituloCargando = (TextView) findViewById(R.id.splashTitle);
		tituloCargando.setTypeface(tf);

		TimerTask task = new TimerTask() {
			@Override
			public void run() {
				Intent mainIntent = new Intent().setClass(Splash.this, Main.class);
				startActivity(mainIntent);

				finish();
			}
		};

		Timer timer = new Timer();
		timer.schedule(task, SPLASH_SCREEN_DELAY);
	}

	@Override
	protected void onDestroy() { super.onDestroy(); }

	@Override
	protected void onPause() { super.onPause(); }

	@Override
	protected void onRestart() { super.onRestart(); }

	@Override
	protected void onResume() { super.onResume(); }

	@Override
	protected void onStart() { super.onStart(); }

	@Override
	protected void onStop() { super.onStop(); }
}