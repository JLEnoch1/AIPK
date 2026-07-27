package defpackage;

import com.bouncycastle.math.ec.ECPoint;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class dx4 {
    public static byte[] a(ECPoint eCPoint) {
        return eCPoint.getY().toBigInteger().toByteArray();
    }
}
