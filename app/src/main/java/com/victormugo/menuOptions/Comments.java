package com.victormugo.menuOptions;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import com.victormugo.core.Core;
import com.victormugo.activities.R;

/**
 * Created by Victor on 25/09/2015.
 */
public class Comments extends Activity {
    private EditText nombre;
    private EditText mail;
    private EditText comentario;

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
        Core.removeTitle(Comments.this);

        super.onCreate(savedInstanceState);

        setContentView(R.layout.comments);

        Core.Analytics(getApplicationContext(), "Comments"); //Analytics

        nombre      = (EditText)findViewById(R.id.commentsName);
        mail        = (EditText) findViewById(R.id.commentsEmail);
        comentario  = (EditText)findViewById(R.id.commentsComment);
    }

    public void back(View v) {
        finish();
    }

    public void sendComment(View v) {
        if (nombre.getText().toString().equals("")) {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.commentsNameError), Toast.LENGTH_SHORT).show();
            return;
        }

        if (mail.getText().toString().equals("")) {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.commentsMailError), Toast.LENGTH_SHORT).show();
            return;
        }

        if (!Core.isValidEmail(mail.getText().toString())) {
            Toast.makeText(getApplicationContext(), "KO", Toast.LENGTH_SHORT).show();
            return;
        }

        if (comentario.getText().toString().equals("")) {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.commentsCommentError), Toast.LENGTH_SHORT).show();
            return;
        }

        sendEmail();
    }

    protected void sendEmail() {
        String[] recipients = {"victor@victormugo.com"};
        Intent email = new Intent(Intent.ACTION_SEND, Uri.parse("mailto:"));
        // prompts email clients only
        email.setType("message/rfc822");
        email.putExtra(Intent.EXTRA_EMAIL, recipients);
        email.putExtra(Intent.EXTRA_SUBJECT, nombre.getText().toString());
        email.putExtra(Intent.EXTRA_TEXT, comentario.getText().toString());
        try {
            // the user can choose the email client
            startActivity(Intent.createChooser(email, "Choose an email client from..."));
        } catch (android.content.ActivityNotFoundException ex) {
            Toast.makeText(getApplication(), "No email client installed.", Toast.LENGTH_LONG).show();
        }
    }
}
