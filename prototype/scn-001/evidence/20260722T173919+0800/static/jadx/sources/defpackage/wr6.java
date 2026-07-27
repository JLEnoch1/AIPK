package defpackage;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0;

/* JADX INFO: loaded from: classes3.dex */
public final class wr6 extends x0 implements s26 {
    private static final wr6 zzb;

    static {
        wr6 wr6Var = new wr6();
        zzb = wr6Var;
        x0.z(wr6.class, wr6Var);
    }

    private wr6() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        ro6 ro6Var = null;
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\u0000", null);
        }
        if (i2 == 3) {
            return new wr6();
        }
        if (i2 == 4) {
            return new zp6(ro6Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
