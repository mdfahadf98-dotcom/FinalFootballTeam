package com.footballteam.app;

import android.app.Activity;
import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsIntent;
import android.net.Uri;

public class MainActivity extends Activity {
    private static final String WEB_APP_URL =
        "https://script.google.com/macros/s/AKfycbx4CCkOwzY-AWhULhl9N9qTPOjAL0FSA1l9nV-f_9y_nqxqMxBm6dIBKa81DF8A8J2J/exec";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        CustomTabsIntent tabs = new CustomTabsIntent.Builder()
            .setShowTitle(true)
            .build();
        tabs.launchUrl(this, Uri.parse(WEB_APP_URL));
        finish();
    }
}
