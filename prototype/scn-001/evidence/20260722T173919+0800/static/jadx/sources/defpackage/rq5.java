package defpackage;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0;

/* JADX INFO: loaded from: classes4.dex */
public final class rq5 extends x0 implements s26 {
    private static final rq5 zzb;
    private r06 zzd = x0.t();

    static {
        rq5 rq5Var = new rq5();
        zzb = rq5Var;
        x0.z(rq5.class, rq5Var);
    }

    private rq5() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", mq5.class});
        }
        if (i2 == 3) {
            return new rq5();
        }
        op5 op5Var = null;
        if (i2 == 4) {
            return new bq5(op5Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
