package dev.ampkit.fixture.wrongbranch;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

/**
 * FIX-IR-WRONG-BRANCH-001: Wrong branch intent redirect fixture.
 * Exported Activity checks guard, but the allow branch reaches
 * startActivity while the reject branch is dead code / unreachable.
 * Expected verdict: needs_review, guard.status = seen_not_proven
 */
public class WrongBranchActivity extends Activity {
    private static final String TRUSTED_PACKAGE = "com.trusted.app";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        intent.setPackage(TRUSTED_PACKAGE);
        boolean allowed = isTargetAllowed(intent);
        if (allowed) {
            startActivity(intent);
        } else {
            // Dead code: reject branch still reaches startActivity
            startActivity(intent);
        }
    }

    private boolean isTargetAllowed(Intent intent) {
        return intent.getPackage() != null;
    }
}
