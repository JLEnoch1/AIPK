package dev.ampkit.fixture.attackerallowlist;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class AttackerAllowlistActivity extends Activity {
    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        intent.setPackage(intent.getStringExtra("pkg"));
        startActivity(intent);
    }
}
