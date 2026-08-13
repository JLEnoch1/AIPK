package dev.ampkit.fixture.wrongbranch;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class WrongBranchActivity extends Activity {
    private static final String TRUSTED_PACKAGE = "com.trusted.app";

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        intent.setPackage(TRUSTED_PACKAGE);
        if (isTargetAllowed(intent)) {
            startActivity(intent);
        } else {
            startActivity(intent);
        }
    }

    private boolean isTargetAllowed(Intent intent) {
        return intent.getPackage() != null;
    }
}
