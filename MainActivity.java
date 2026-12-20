package com.securelms.app;

import android.os.Build;
import android.os.Bundle;
import android.view.WindowManager;
import android.widget.Toast;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        if (isEmulator()) {
            super.onCreate(savedInstanceState);
            Toast.makeText(this, "هذا التطبيق لا يعمل على المحاكيات!", Toast.LENGTH_LONG).show();
            finishAffinity();
            System.exit(0);
            return;
        }
        super.onCreate(savedInstanceState);
        getWindow().setFlags(
            WindowManager.LayoutParams.FLAG_SECURE,
            WindowManager.LayoutParams.FLAG_SECURE
        );
    }

    private boolean isEmulator() {
        String fingerprint = Build.FINGERPRINT.toLowerCase();
        String model = Build.MODEL.toLowerCase();
        String manufacturer = Build.MANUFACTURER.toLowerCase();
        String brand = Build.BRAND.toLowerCase();
        String device = Build.DEVICE.toLowerCase();
        String product = Build.PRODUCT.toLowerCase();
        String hardware = Build.HARDWARE.toLowerCase();

        return fingerprint.startsWith("generic")
            || fingerprint.startsWith("unknown")
            || fingerprint.contains("test-keys")
            || model.contains("google_sdk")
            || model.contains("emulator")
            || model.contains("android sdk built for x86")
            || manufacturer.contains("genymotion")
            || hardware.contains("goldfish")
            || hardware.contains("ranchu")
            || hardware.contains("vbox")
            || product.contains("sdk")
            || product.contains("emulator")
            || product.contains("simulator")
            || product.contains("nox")
            || product.contains("bluestacks")
            || (brand.startsWith("generic") && device.startsWith("generic"));
    }
}
