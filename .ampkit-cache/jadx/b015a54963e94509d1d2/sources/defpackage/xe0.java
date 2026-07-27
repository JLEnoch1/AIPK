package defpackage;

import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes3.dex */
public class xe0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f27741a = Runtime.getRuntime().availableProcessors();

    public static SparseIntArray a(int i, int i2, int i3) {
        SparseIntArray sparseIntArray = new SparseIntArray();
        while (i <= i2) {
            sparseIntArray.put(i, i3);
            i *= 2;
        }
        return sparseIntArray;
    }

    public static zx2 b() {
        int i = f27741a;
        return new zx2(4194304, i * 4194304, a(131072, 4194304, i), 131072, 4194304, i);
    }
}
