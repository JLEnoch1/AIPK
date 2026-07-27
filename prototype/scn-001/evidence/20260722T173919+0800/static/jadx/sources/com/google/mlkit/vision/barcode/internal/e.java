package com.google.mlkit.vision.barcode.internal;

import androidx.annotation.NonNull;
import defpackage.hb2;
import defpackage.ik;
import defpackage.sw6;
import defpackage.yq0;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f11612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final yq0 f11613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final hb2 f11614c;

    e(f fVar, yq0 yq0Var, hb2 hb2Var) {
        this.f11612a = fVar;
        this.f11613b = yq0Var;
        this.f11614c = hb2Var;
    }

    public final zzh a(@NonNull ik ikVar) {
        return new zzh(ikVar, (i) this.f11612a.b(ikVar), this.f11613b.a(ikVar.c()), sw6.b(b.d()), this.f11614c);
    }
}
