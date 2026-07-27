package defpackage;

import com.facebook.infer.annotation.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
public class hn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?> f21947a = hn.class;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f21948b = b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f21949c = 384;
    private static volatile gn d;

    @ThreadSafe
    public static gn a() {
        if (d == null) {
            synchronized (hn.class) {
                if (d == null) {
                    d = new gn(f21949c, f21948b);
                }
            }
        }
        return d;
    }

    private static int b() {
        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        return ((long) iMin) > 16777216 ? (iMin / 4) * 3 : iMin / 2;
    }
}
