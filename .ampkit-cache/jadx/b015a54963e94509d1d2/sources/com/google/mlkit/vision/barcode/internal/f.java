package com.google.mlkit.vision.barcode.internal;

import android.content.Context;
import defpackage.au1;
import defpackage.bw6;
import defpackage.hb2;
import defpackage.ik;
import defpackage.sw6;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends au1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final hb2 f11615b;

    public f(hb2 hb2Var) {
        this.f11615b = hb2Var;
    }

    @Override // defpackage.au1
    protected final /* bridge */ /* synthetic */ Object a(Object obj) {
        ik ikVar = (ik) obj;
        Context contextB = this.f11615b.b();
        bw6 bw6VarB = sw6.b(b.d());
        return new i(this.f11615b, ikVar, (k.b(contextB) || com.google.android.gms.common.b.f().a(contextB) >= 204500000) ? new k(contextB, ikVar, bw6VarB) : new l(contextB, ikVar, bw6VarB), bw6VarB);
    }
}
