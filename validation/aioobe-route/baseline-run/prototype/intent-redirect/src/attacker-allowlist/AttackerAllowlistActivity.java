package dev.ampkit.fixture.attackerallowlist;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

/**
 * FIX-IR-ATTACKER-ALLOWLIST-001: Attacker-controlled allowlist fixture.
 * Exported Activity calls setPackage with argument derived from
 * external input (getStringExtra), making the allowlist attacker-controlled.
 * Expected verdict: needs_review, guard.status = seen_not_proven
 */
public class AttackerAllowlistActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        intent.setPackage(intent.getStringExtra("pkg"));
        startActivity(intent);
    }
}
