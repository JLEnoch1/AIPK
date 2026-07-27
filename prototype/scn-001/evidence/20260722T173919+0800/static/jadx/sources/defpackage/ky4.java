package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ky4 {
    public static /* synthetic */ int a(double d) {
        long jDoubleToLongBits = Double.doubleToLongBits(d);
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }
}
