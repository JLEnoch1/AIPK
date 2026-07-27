package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class m0 extends l0 {
    m0() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.l0
    final void a(Object obj) {
        ((u0) obj).zzb.g();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.l0
    final void b(x2 x2Var, Map.Entry entry) throws IOException {
        v0 v0Var = (v0) entry.getKey();
        zzhf zzhfVar = zzhf.zza;
        switch (v0Var.f10863b.ordinal()) {
            case 0:
                x2Var.k(v0Var.f10862a, ((Double) entry.getValue()).doubleValue());
                break;
            case 1:
                x2Var.D(v0Var.f10862a, ((Float) entry.getValue()).floatValue());
                break;
            case 2:
                x2Var.e(v0Var.f10862a, ((Long) entry.getValue()).longValue());
                break;
            case 3:
                x2Var.K(v0Var.f10862a, ((Long) entry.getValue()).longValue());
                break;
            case 4:
                x2Var.i(v0Var.f10862a, ((Integer) entry.getValue()).intValue());
                break;
            case 5:
                x2Var.I(v0Var.f10862a, ((Long) entry.getValue()).longValue());
                break;
            case 6:
                x2Var.v(v0Var.f10862a, ((Integer) entry.getValue()).intValue());
                break;
            case 7:
                x2Var.c(v0Var.f10862a, ((Boolean) entry.getValue()).booleanValue());
                break;
            case 8:
                x2Var.b(v0Var.f10862a, (String) entry.getValue());
                break;
            case 9:
                x2Var.C(v0Var.f10862a, entry.getValue(), t1.a().b(entry.getValue().getClass()));
                break;
            case 10:
                x2Var.d(v0Var.f10862a, entry.getValue(), t1.a().b(entry.getValue().getClass()));
                break;
            case 11:
                x2Var.j(v0Var.f10862a, (zzdf) entry.getValue());
                break;
            case 12:
                x2Var.t(v0Var.f10862a, ((Integer) entry.getValue()).intValue());
                break;
            case 13:
                x2Var.i(v0Var.f10862a, ((Integer) entry.getValue()).intValue());
                break;
            case 14:
                x2Var.o(v0Var.f10862a, ((Integer) entry.getValue()).intValue());
                break;
            case 15:
                x2Var.y(v0Var.f10862a, ((Long) entry.getValue()).longValue());
                break;
            case 16:
                x2Var.q(v0Var.f10862a, ((Integer) entry.getValue()).intValue());
                break;
            case 17:
                x2Var.l(v0Var.f10862a, ((Long) entry.getValue()).longValue());
                break;
        }
    }
}
