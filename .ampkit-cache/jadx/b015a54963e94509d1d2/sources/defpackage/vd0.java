package defpackage;

import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes3.dex */
public class vd0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SparseIntArray f27065a = new SparseIntArray(0);

    public static zx2 a() {
        return new zx2(0, b(), f27065a);
    }

    private static int b() {
        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        return iMin > 16777216 ? (iMin / 4) * 3 : iMin / 2;
    }
}
