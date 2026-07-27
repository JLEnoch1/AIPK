package com.secret.prettyhezi;

import android.os.Bundle;
import android.view.View;
import me.imid.swipebacklayout.lib.SwipeBackLayout;

/* JADX INFO: loaded from: classes.dex */
public class QxCkV extends Yclh4J3zF {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private v4.a f7056q;

    public SwipeBackLayout S0() {
        return this.f7056q.b();
    }

    @Override // android.app.Activity
    public View findViewById(int i6) {
        v4.a aVar;
        View viewFindViewById = super.findViewById(i6);
        return (viewFindViewById != null || (aVar = this.f7056q) == null) ? viewFindViewById : aVar.a(i6);
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        v4.a aVar = new v4.a(this);
        this.f7056q = aVar;
        aVar.c();
    }

    @Override // android.app.Activity
    protected void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        this.f7056q.d();
    }
}
