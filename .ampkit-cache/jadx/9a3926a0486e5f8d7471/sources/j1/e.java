package j1;

import com.google.android.exoplayer2.util.y;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f11379a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y f11380b = new y(new byte[65025], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11381c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11383e;

    e() {
    }

    private int a(int i6) {
        int i7;
        int i8 = 0;
        this.f11382d = 0;
        do {
            int i9 = this.f11382d;
            int i10 = i6 + i9;
            f fVar = this.f11379a;
            if (i10 >= fVar.f11390g) {
                break;
            }
            int[] iArr = fVar.f11393j;
            this.f11382d = i9 + 1;
            i7 = iArr[i9 + i6];
            i8 += i7;
        } while (i7 == 255);
        return i8;
    }

    public f b() {
        return this.f11379a;
    }

    public y c() {
        return this.f11380b;
    }

    public boolean d(c1.j jVar) {
        int i6;
        com.google.android.exoplayer2.util.a.g(jVar != null);
        if (this.f11383e) {
            this.f11383e = false;
            this.f11380b.I(0);
        }
        while (!this.f11383e) {
            if (this.f11381c < 0) {
                if (!this.f11379a.d(jVar) || !this.f11379a.b(jVar, true)) {
                    return false;
                }
                f fVar = this.f11379a;
                int iA = fVar.f11391h;
                if ((fVar.f11385b & 1) == 1 && this.f11380b.e() == 0) {
                    iA += a(0);
                    i6 = this.f11382d + 0;
                } else {
                    i6 = 0;
                }
                jVar.h(iA);
                this.f11381c = i6;
            }
            int iA2 = a(this.f11381c);
            int i7 = this.f11381c + this.f11382d;
            if (iA2 > 0) {
                if (this.f11380b.b() < this.f11380b.e() + iA2) {
                    y yVar = this.f11380b;
                    yVar.K(Arrays.copyOf(yVar.c(), this.f11380b.e() + iA2), this.f11380b.e());
                }
                jVar.readFully(this.f11380b.c(), this.f11380b.e(), iA2);
                y yVar2 = this.f11380b;
                yVar2.L(yVar2.e() + iA2);
                this.f11383e = this.f11379a.f11393j[i7 + (-1)] != 255;
            }
            if (i7 == this.f11379a.f11390g) {
                i7 = -1;
            }
            this.f11381c = i7;
        }
        return true;
    }

    public void e() {
        this.f11379a.c();
        this.f11380b.I(0);
        this.f11381c = -1;
        this.f11383e = false;
    }

    public void f() {
        if (this.f11380b.c().length == 65025) {
            return;
        }
        y yVar = this.f11380b;
        yVar.K(Arrays.copyOf(yVar.c(), Math.max(65025, this.f11380b.e())), this.f11380b.e());
    }
}
