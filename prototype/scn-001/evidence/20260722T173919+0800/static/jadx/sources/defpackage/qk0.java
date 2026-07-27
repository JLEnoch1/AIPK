package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class qk0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f25602a;

    public static boolean a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f25602a < 800) {
            return true;
        }
        f25602a = jCurrentTimeMillis;
        return false;
    }
}
