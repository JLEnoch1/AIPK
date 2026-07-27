package defpackage;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0;

/* JADX INFO: loaded from: classes3.dex */
public final class ay6 extends x0 implements s26 {
    private static final ay6 zzb;

    static {
        ay6 ay6Var = new ay6();
        zzb = ay6Var;
        x0.z(ay6.class, ay6Var);
    }

    private ay6() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        ow6 ow6Var = null;
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\u0000", null);
        }
        if (i2 == 3) {
            return new ay6();
        }
        if (i2 == 4) {
            return new cx6(ow6Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
