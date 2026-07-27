package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.s26;

/* JADX INFO: loaded from: classes3.dex */
public class t0 extends s0 implements s26 {
    protected t0(u0 u0Var) {
        super(u0Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.s0
    protected final void o() {
        super.o();
        if (((u0) this.f10852b).zzb != o0.d()) {
            u0 u0Var = (u0) this.f10852b;
            u0Var.zzb = u0Var.zzb.clone();
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.s0
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final u0 V() {
        if (!((u0) this.f10852b).C()) {
            return (u0) this.f10852b;
        }
        ((u0) this.f10852b).zzb.g();
        return (u0) super.V();
    }
}
