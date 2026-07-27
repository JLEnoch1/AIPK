package dev.ampkit.fixture.safe;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

/**
 * FIX-IR-SAFE-001: Safe intent redirect fixture.
 * Exported Activity receives external Intent, calls setPackage
 * with compile-time constant, and uses fail-closed guard.
 * Expected verdict: suppressed, guard.status = proven
 */
public class SafeJumpActivity extends Activity {
    private static final String TRUSTED_PACKAGE = "com.trusted.app";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        intent.setPackage(TRUSTED_PACKAGE);
        boolean allowed = isTargetAllowed(intent);
        if (!allowed) {
            return;
        }
        startActivity(intent);
    }

    private boolean isTargetAllowed(Intent intent) {
        return intent.getPackage() != null;
    }
}
