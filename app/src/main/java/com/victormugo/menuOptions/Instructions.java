package com.victormugo.menuOptions;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;

import com.victormugo.core.Core;
import com.victormugo.activities.R;

/**
 * Created by Victor on 25/09/2015.
 */
public class Instructions extends Activity {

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
    protected void onDestroy() {
        super.onDestroy();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        Core.removeTitle(Instructions.this);

        super.onCreate(savedInstanceState);

        setContentView(R.layout.instructions);

        Core.Analytics(getApplicationContext(), "Instructions"); //Analytics
    }

    public void back(View v) {
        finish();
    }
}
