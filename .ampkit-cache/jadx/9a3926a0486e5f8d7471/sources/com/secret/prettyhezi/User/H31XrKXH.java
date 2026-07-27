package com.secret.prettyhezi.User;

import android.os.Bundle;
import android.widget.LinearLayout;
import com.secret.prettyhezi.QxCkV;

/* JADX INFO: loaded from: classes.dex */
public class H31XrKXH extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7711r;

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutC0 = C0(3, 4);
        this.f7711r = linearLayoutC0;
        N(linearLayoutC0, "经验值记录");
        this.f7711r.addView(new k(this), new LinearLayout.LayoutParams(-1, 0, 1.0f));
    }
}
