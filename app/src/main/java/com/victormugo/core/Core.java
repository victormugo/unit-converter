package com.victormugo.core;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.analytics.HitBuilders;
import com.google.android.gms.analytics.Tracker;
import com.victormugo.activities.R;
import com.victormugo.analytics.GoogleAnalyticsApp;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;

/**
 * Created by Victor on 25/09/2015.
 */

public class Core {

	public static void removeTitle(Activity activity) {
		//Remove title bar
		activity.requestWindowFeature(Window.FEATURE_NO_TITLE);
		//Remove notification bar
		activity.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
	}

	public static boolean isValidEmail(CharSequence target) {
		if (target == null) {
			return false;
		} else {
			return android.util.Patterns.EMAIL_ADDRESS.matcher(target).matches();
		}
	}

	public static void admobView(Activity act) {
		AdView adView = (AdView)act.findViewById(R.id.adView);
        AdRequest adRequest = new AdRequest.Builder().build();
        adView.loadAd(adRequest);
	}

	public static void Analytics (Context c, String screenActivity) {
		Tracker t = ((GoogleAnalyticsApp) c).getTracker(GoogleAnalyticsApp.TrackerName.APP_TRACKER);
		t.setScreenName(screenActivity);
		t.send(new HitBuilders.AppViewBuilder().build());
	}
}
