package com.secret.prettyhezi.share;

import android.os.Bundle;
import android.widget.LinearLayout;
import com.secret.prettyhezi.QxCkV;

/* JADX INFO: loaded from: classes.dex */
public class STt3KWO9I extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f9016r;

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutC0 = C0(3, 4);
        this.f9016r = linearLayoutC0;
        N(linearLayoutC0, "积分记录");
        this.f9016r.addView(new h(this), new LinearLayout.LayoutParams(-1, 0, 1.0f));
    }
}
