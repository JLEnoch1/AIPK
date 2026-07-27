package defpackage;

import android.graphics.ColorSpace;
import android.util.Pair;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class bj1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final Pair<Integer, Integer> f2133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final ColorSpace f2134b;

    public bj1(int i, int i2, @Nullable ColorSpace colorSpace) {
        this.f2133a = (i == -1 || i2 == -1) ? null : new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
        this.f2134b = colorSpace;
    }

    @Nullable
    public ColorSpace a() {
        return this.f2134b;
    }

    @Nullable
    public Pair<Integer, Integer> b() {
        return this.f2133a;
    }
}
