package defpackage;

import com.bouncycastle.math.ec.ECPoint;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ot4 {
    public static byte[] a(ECPoint eCPoint) {
        return eCPoint.getX().toBigInteger().toByteArray();
    }
}
