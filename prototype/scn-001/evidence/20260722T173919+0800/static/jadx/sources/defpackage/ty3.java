package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.v0;

/* JADX INFO: loaded from: classes3.dex */
public final class ty3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f26623c;
    public final long d;
    public final long e;
    public final v0 f;
    public final int g;

    @Nullable
    public final long[] h;

    @Nullable
    public final long[] i;
    public final int j;

    @Nullable
    private final uy3[] k;

    public ty3(int i, int i2, long j, long j2, long j3, v0 v0Var, int i3, @Nullable uy3[] uy3VarArr, int i4, @Nullable long[] jArr, @Nullable long[] jArr2) {
        this.f26621a = i;
        this.f26622b = i2;
        this.f26623c = j;
        this.d = j2;
        this.e = j3;
        this.f = v0Var;
        this.g = i3;
        this.k = uy3VarArr;
        this.j = i4;
        this.h = jArr;
        this.i = jArr2;
    }

    @Nullable
    public uy3 a(int i) {
        uy3[] uy3VarArr = this.k;
        if (uy3VarArr == null) {
            return null;
        }
        return uy3VarArr[i];
    }
}
