package com.victormugo.menuOptions;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;

import com.victormugo.core.Core;
import com.victormugo.activities.R;

/**
 * Created by Victor on 26/09/2015.
 */
public class Menu extends Activity {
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
    protected void onCreate(Bundle savedInstanceState) {
        Core.removeTitle(Menu.this); //Eliminar barra de titulo

        super.onCreate(savedInstanceState);

        setContentView(R.layout.menuoptions);

        // Buscar AdView como recurso y cargar una solicitud.
        Core.admobView(Menu.this);

        Core.Analytics(getApplicationContext(), "Menu"); //Analytics
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
    }

    public void notification(View button) {
        Intent intent;

        switch (button.getId()) {

            case R.id.menuInstructions:
                intent = new Intent(Menu.this, Instructions.class);
                startActivity(intent);
                break;

            case R.id.menuAbout:
                intent = new Intent(Menu.this, About.class);
                startActivity(intent);
                break;

            case R.id.menuValue:
                final String appPackageName = getPackageName(); // getPackageName() from Context or Activity object
                try {
                    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=" + appPackageName)));
                } catch (android.content.ActivityNotFoundException anfe) {
                    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=" + appPackageName)));
                }
                break;

            case R.id.menuComments:
                intent = new Intent(Menu.this, Comments.class);
                startActivity(intent);
                break;

            case R.id.menuShare:
                Intent sharingIntent = new Intent(android.content.Intent.ACTION_SEND);
                sharingIntent.setType("text/plain");
                String shareBody = getResources().getString(R.string.app_name);
                sharingIntent.putExtra(android.content.Intent.EXTRA_SUBJECT, getResources().getString(R.string.download));
                sharingIntent.putExtra(android.content.Intent.EXTRA_TEXT, shareBody);
                startActivity(Intent.createChooser(sharingIntent, getResources().getString(R.string.share)));
                break;

            default:
        }
    }

    public void back(View v) {
        finish();
    }
}
