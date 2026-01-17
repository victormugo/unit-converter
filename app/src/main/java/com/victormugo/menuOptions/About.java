package com.victormugo.menuOptions;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.victormugo.core.Core;
import com.victormugo.activities.R;

/**
 * Created by Victor on 25/09/2015.
 */

public class About extends Activity {

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		Core.removeTitle(About.this);

		super.onCreate(savedInstanceState);

		setContentView(R.layout.acercade);

		Core.Analytics(getApplicationContext(), "About"); //Analytics


		TextView LinkButton = (TextView) findViewById(R.id.info8AcercaDe);
		LinkButton.setOnClickListener(new View.OnClickListener() {          
			public void onClick(View v) {
				Uri uri = Uri.parse("http://www.victormugo.com");
				Intent openBrowser = new Intent(Intent.ACTION_VIEW, uri);
				startActivity(openBrowser);
			}
		});
	}

	@Override
	protected void onDestroy() {
		super.onDestroy();
	}

	@Override
	protected void onPause() {
		super.onPause();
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
	protected void onStart() {
		super.onStart();
	}

	@Override
	protected void onStop() {
		super.onStop();
	}

	public void back(View v) {
		finish();
	}
}
