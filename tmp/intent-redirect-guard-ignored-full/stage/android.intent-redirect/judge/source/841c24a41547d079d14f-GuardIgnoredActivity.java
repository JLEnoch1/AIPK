package dev.ampkit.fixture.guardignored;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class GuardIgnoredActivity extends Activity {
    private static final String TRUSTED_PACKAGE = "com.trusted.app";

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        intent.setPackage(TRUSTED_PACKAGE);
        isTargetAllowed(intent);
        startActivity(intent);
    }

    private boolean isTargetAllowed(Intent intent) {
        return intent.getPackage() != null;
    }
}
