package com.secret.prettyhezi.Upload;

import android.os.Bundle;
import android.widget.LinearLayout;
import com.secret.prettyhezi.Upload.n;
import com.secret.prettyhezi.t;

/* JADX INFO: loaded from: classes.dex */
public class YcSWX extends CheckBaseActivity {
    LinearLayout C;
    com.secret.prettyhezi.controls.a D = null;

    @Override // com.secret.prettyhezi.Upload.CheckBaseActivity
    protected void W0() {
        LinearLayout linearLayout = new LinearLayout(this);
        this.C = linearLayout;
        this.f7418v.addView(linearLayout, new LinearLayout.LayoutParams(-1, Z0()));
    }

    @Override // com.secret.prettyhezi.Upload.CheckBaseActivity
    protected void b1(String str) {
        n nVar = (n) com.secret.prettyhezi.f.d(str, n.class);
        if (nVar.code != 200) {
            t.d(this, nVar.err);
            return;
        }
        n.a aVar = nVar.data;
        com.secret.prettyhezi.Server.t tVar = aVar.data;
        e1(tVar.id, aVar.label, aVar.content, tVar.na, tVar.mt);
        f1(tVar);
    }

    void f1(com.secret.prettyhezi.Server.t tVar) {
        com.secret.prettyhezi.controls.a aVar = this.D;
        if (aVar != null) {
            aVar.a();
        }
        this.C.removeAllViews();
        com.secret.prettyhezi.controls.a aVar2 = new com.secret.prettyhezi.controls.a(this, -1, -1L, tVar.images(), null);
        this.D = aVar2;
        this.C.addView(aVar2, new LinearLayout.LayoutParams(-1, Z0()));
    }

    @Override // com.secret.prettyhezi.Upload.CheckBaseActivity, com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }
}
