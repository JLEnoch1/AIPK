package defpackage;

import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;

/* JADX INFO: loaded from: classes4.dex */
final class y24 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f28270c = {1, 1, 2};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w24 f28271a = new w24();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x24 f28272b = new x24();

    y24() {
    }

    g83 a(int i, om omVar, int i2) throws NotFoundException {
        int[] iArrN = z24.n(omVar, i2, false, f28270c);
        try {
            return this.f28272b.b(i, omVar, iArrN);
        } catch (ReaderException unused) {
            return this.f28271a.b(i, omVar, iArrN);
        }
    }
}
