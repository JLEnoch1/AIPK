package com.secret.prettyhezi;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import com.secret.prettyhezi.View.e0;

/* JADX INFO: loaded from: classes.dex */
public class UeNRoK extends A4OkeE {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    long f7384x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f7385y;

    @Override // com.secret.prettyhezi.A4OkeE
    public RelativeLayout T0() {
        return N(this.f6105r, t0(R.string.followers));
    }

    @Override // com.secret.prettyhezi.A4OkeE
    public View V0() {
        String strC;
        e0 e0Var = new e0(this);
        int i6 = this.f7385y;
        if (i6 != 2) {
            if (i6 == 1) {
                strC = com.secret.prettyhezi.Server.v.c(this.f7384x, 999);
            }
            return e0Var;
        }
        strC = com.secret.prettyhezi.Server.v.j(this.f7384x, 999);
        e0Var.g(strC);
        return e0Var;
    }

    @Override // com.secret.prettyhezi.A4OkeE
    public void W0(int i6) {
        if (this.f6106s.getChildCount() > 0) {
            View childAt = this.f6106s.getChildAt(0);
            if (childAt instanceof com.secret.prettyhezi.View.t) {
                ((com.secret.prettyhezi.View.t) childAt).D(i6);
            }
        }
    }

    @Override // com.secret.prettyhezi.A4OkeE
    protected void X0() {
        super.X0();
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f7384x = extras.getLong("id");
            this.f7385y = extras.getInt("type");
        }
    }

    @Override // com.secret.prettyhezi.A4OkeE, com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }
}
