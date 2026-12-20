package com.reyan.tools;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import android.widget.Toast;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        checkPermission();
    }

    @Override
    protected void onResume() {
        super.onResume();
        checkPermission();
    }

    private void checkPermission() {
        if (Settings.canDrawOverlays(this)) {
            Intent service = new Intent();
            service.setClassName(
                this,
                "com.reyan.tools.FloatingService"
            );
            startService(service);
            finish();
        } else {
            Intent intent = new Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:" + getPackageName())
            );
            startActivity(intent);

            Toast.makeText(
                this,
                "Aktifkan izin tampil di atas aplikasi lain",
                Toast.LENGTH_LONG
            ).show();
        }
    }
}
