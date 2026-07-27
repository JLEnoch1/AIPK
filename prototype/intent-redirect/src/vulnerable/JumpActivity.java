package dev.ampkit.fixture.vulnerable;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

/**
 * FIX-IR-VULN-001: Vulnerable intent redirect fixture.
 * Exported Activity receives external Intent and forwards it
 * to startActivity without any guard.
 * Expected verdict: actionable_static, guard.status = not_seen
 */
public class JumpActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        startActivity(intent);
    }
}
