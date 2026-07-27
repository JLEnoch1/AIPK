package com.secret.prettyhezi.Registration;

import android.os.Bundle;
import android.widget.LinearLayout;
import com.secret.prettyhezi.QxCkV;

/* JADX INFO: loaded from: classes.dex */
public class RC31m6p2J extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7170r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    e f7171s;

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f7170r = linearLayoutD0;
        N(linearLayoutD0, "已使用注册码");
        e eVar = new e(this, 0);
        this.f7171s = eVar;
        this.f7170r.addView(eVar, new LinearLayout.LayoutParams(-1, 0, 1.0f));
    }
}
