package defpackage;

import com.google.android.exoplayer2.source.a0;
import defpackage.rw;

/* JADX INFO: loaded from: classes3.dex */
public final class yk implements rw.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f28430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0[] f28431b;

    public yk(int[] iArr, a0[] a0VarArr) {
        this.f28430a = iArr;
        this.f28431b = a0VarArr;
    }

    public int[] a() {
        int[] iArr = new int[this.f28431b.length];
        int i = 0;
        while (true) {
            a0[] a0VarArr = this.f28431b;
            if (i >= a0VarArr.length) {
                return iArr;
            }
            iArr[i] = a0VarArr[i].G();
            i++;
        }
    }

    public void b(long j) {
        for (a0 a0Var : this.f28431b) {
            a0Var.a0(j);
        }
    }

    @Override // rw.b
    public cz3 f(int i, int i2) {
        int i3 = 0;
        while (true) {
            int[] iArr = this.f28430a;
            if (i3 >= iArr.length) {
                yy1.c("BaseMediaChunkOutput", "Unmatched track of type: " + i2);
                return new pm0();
            }
            if (i2 == iArr[i3]) {
                return this.f28431b[i3];
            }
            i3++;
        }
    }
}
