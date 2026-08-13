package dev.ampkit.fixture.guardignored;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

/**
 * FIX-IR-GUARD-IGNORED-001: Guard-ignored intent redirect fixture.
 * Exported Activity calls isTargetAllowed (guard seen) but
 * the return value is NOT used to control the startActivity branch.
 * Expected verdict: needs_review, guard.status = seen_not_proven
 */
public class GuardIgnoredActivity extends Activity {
    private static final String TRUSTED_PACKAGE = "com.trusted.app";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        intent.setPackage(TRUSTED_PACKAGE);
        isTargetAllowed(intent);  // Guard called but result unused
        startActivity(intent);
    }

    private boolean isTargetAllowed(Intent intent) {
        return intent.getPackage() != null;
    }
}
