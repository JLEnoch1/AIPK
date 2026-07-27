package com.secret.prettyhezi.Upload;

import android.os.Bundle;
import android.widget.LinearLayout;
import c.abc;
import com.secret.prettyhezi.QxCkV;

/* JADX INFO: loaded from: classes.dex */
public class CIb31BSF extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7413r;

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f7413r = linearLayoutD0;
        N(linearLayoutD0, abc.ams("s7"));
        this.f7413r.addView(new c(this), new LinearLayout.LayoutParams(-1, 0, 1.0f));
    }
}
