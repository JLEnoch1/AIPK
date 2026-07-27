package com.ss.android.downloadlib.activity;

import android.content.Intent;
import android.text.TextUtils;
import defpackage.cz4;
import defpackage.fh5;
import defpackage.ij5;
import defpackage.wy4;

/* JADX INFO: loaded from: classes5.dex */
public class JumpKllkActivity extends TTDelegateActivity {
    @Override // com.ss.android.downloadlib.activity.TTDelegateActivity
    protected void d() {
        Intent intent = getIntent();
        if (getIntent() == null) {
            cz4.a().c("handleIntent is null");
            wy4.u(this);
            return;
        }
        String stringExtra = intent.getStringExtra("p");
        long longExtra = intent.getLongExtra("id", 0L);
        if (TextUtils.isEmpty(stringExtra) || longExtra == 0) {
            cz4.a().c("getPackage or id is null");
            wy4.u(this);
        }
        boolean booleanExtra = intent.getBooleanExtra("dl", false);
        String stringExtra2 = intent.getStringExtra("bk");
        if (booleanExtra && (!TextUtils.isEmpty(stringExtra2))) {
            fh5.u(this, stringExtra, longExtra, stringExtra2, true);
            wy4.u(this);
            return;
        }
        int iOptInt = ij5.f().optInt("ab", 0);
        fh5.v(this, stringExtra, longExtra, iOptInt == 1);
        if (iOptInt != 1) {
            wy4.u(this);
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        wy4.u(this);
    }
}
