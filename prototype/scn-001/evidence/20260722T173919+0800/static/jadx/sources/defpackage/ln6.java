package defpackage;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0;

/* JADX INFO: loaded from: classes3.dex */
public final class ln6 extends x0 implements s26 {
    private static final ln6 zzb;
    private r06 zzd = x0.t();
    private r06 zze = x0.t();

    static {
        ln6 ln6Var = new ln6();
        zzb = ln6Var;
        x0.z(ln6.class, ln6Var);
    }

    private ln6() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"zzd", lj6.class, "zze", lj6.class});
        }
        if (i2 == 3) {
            return new ln6();
        }
        tk6 tk6Var = null;
        if (i2 == 4) {
            return new cm6(tk6Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
