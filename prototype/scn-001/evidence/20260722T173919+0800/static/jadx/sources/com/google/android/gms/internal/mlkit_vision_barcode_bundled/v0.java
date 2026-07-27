package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.b36;
import defpackage.g06;
import defpackage.jz5;
import defpackage.m26;
import defpackage.p26;

/* JADX INFO: loaded from: classes3.dex */
final class v0 implements jz5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f10862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final zzhf f10863b;

    v0(g06 g06Var, int i, zzhf zzhfVar, boolean z, boolean z2) {
        this.f10862a = i;
        this.f10863b = zzhfVar;
    }

    @Override // defpackage.jz5
    public final zzhf D() {
        return this.f10863b;
    }

    @Override // defpackage.jz5
    public final boolean E() {
        return false;
    }

    @Override // defpackage.jz5
    public final zzhg F() {
        return this.f10863b.zza();
    }

    @Override // defpackage.jz5
    public final boolean G() {
        return false;
    }

    @Override // defpackage.jz5
    public final m26 H(m26 m26Var, p26 p26Var) {
        s0 s0Var = (s0) m26Var;
        s0Var.j((x0) p26Var);
        return s0Var;
    }

    @Override // defpackage.jz5
    public final b36 K(b36 b36Var, b36 b36Var2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return this.f10862a - ((v0) obj).f10862a;
    }

    @Override // defpackage.jz5
    public final int zza() {
        return this.f10862a;
    }
}
