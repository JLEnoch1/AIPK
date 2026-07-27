package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.fy5;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
final class w1 extends b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final z1 f10870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    fy5 f10871b = a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzgd f10872c;

    w1(zzgd zzgdVar) {
        this.f10872c = zzgdVar;
        this.f10870a = new z1(zzgdVar, null);
    }

    private final fy5 a() {
        z1 z1Var = this.f10870a;
        if (z1Var.hasNext()) {
            return z1Var.next().iterator();
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f10871b != null;
    }

    @Override // defpackage.fy5
    public final byte zza() {
        fy5 fy5Var = this.f10871b;
        if (fy5Var == null) {
            throw new NoSuchElementException();
        }
        byte bZza = fy5Var.zza();
        if (!this.f10871b.hasNext()) {
            this.f10871b = a();
        }
        return bZza;
    }
}
