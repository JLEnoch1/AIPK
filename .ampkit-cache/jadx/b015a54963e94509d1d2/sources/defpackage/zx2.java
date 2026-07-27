package defpackage;

import android.util.SparseIntArray;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class zx2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseIntArray f28809c;
    public final int d;
    public final int e;
    public boolean f;
    public final int g;

    public zx2(int i, int i2, @Nullable SparseIntArray sparseIntArray) {
        this(i, i2, sparseIntArray, 0, Integer.MAX_VALUE, -1);
    }

    public zx2(int i, int i2, @Nullable SparseIntArray sparseIntArray, int i3, int i4, int i5) {
        kz2.i(i >= 0 && i2 >= i);
        this.f28808b = i;
        this.f28807a = i2;
        this.f28809c = sparseIntArray;
        this.d = i3;
        this.e = i4;
        this.g = i5;
    }
}
