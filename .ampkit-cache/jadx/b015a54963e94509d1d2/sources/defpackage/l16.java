package defpackage;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0;

/* JADX INFO: loaded from: classes3.dex */
public final class l16 extends x0 implements s26 {
    private static final l16 zzb;
    private r06 zzd = x0.t();

    static {
        l16 l16Var = new l16();
        zzb = l16Var;
        x0.z(l16.class, l16Var);
    }

    private l16() {
    }

    public static qz5 G() {
        return (qz5) zzb.k();
    }

    static /* synthetic */ void I(l16 l16Var, gw5 gw5Var) {
        gw5Var.getClass();
        r06 r06Var = l16Var.zzd;
        if (!r06Var.S()) {
            l16Var.zzd = x0.u(r06Var);
        }
        l16Var.zzd.add(gw5Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", gw5.class});
        }
        if (i2 == 3) {
            return new l16();
        }
        yx5 yx5Var = null;
        if (i2 == 4) {
            return new qz5(yx5Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
