package defpackage;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import defpackage.h60;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes3.dex */
public final class xt2 extends bm3 {
    private final cq2 o;
    private final cq2 p;
    private final a q;

    @Nullable
    private Inflater r;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final cq2 f27865a = new cq2();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f27866b = new int[256];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f27867c;
        private int d;
        private int e;
        private int f;
        private int g;
        private int h;
        private int i;

        /* JADX INFO: Access modifiers changed from: private */
        public void e(cq2 cq2Var, int i) {
            int I;
            if (i < 4) {
                return;
            }
            cq2Var.T(3);
            int i2 = i - 4;
            if ((cq2Var.F() & 128) != 0) {
                if (i2 < 7 || (I = cq2Var.I()) < 4) {
                    return;
                }
                this.h = cq2Var.L();
                this.i = cq2Var.L();
                this.f27865a.O(I - 4);
                i2 -= 7;
            }
            int iF = this.f27865a.f();
            int iG = this.f27865a.g();
            if (iF >= iG || i2 <= 0) {
                return;
            }
            int iMin = Math.min(i2, iG - iF);
            cq2Var.j(this.f27865a.e(), iF, iMin);
            this.f27865a.S(iF + iMin);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(cq2 cq2Var, int i) {
            if (i < 19) {
                return;
            }
            this.d = cq2Var.L();
            this.e = cq2Var.L();
            cq2Var.T(11);
            this.f = cq2Var.L();
            this.g = cq2Var.L();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(cq2 cq2Var, int i) {
            if (i % 5 != 2) {
                return;
            }
            cq2Var.T(2);
            Arrays.fill(this.f27866b, 0);
            int i2 = i / 5;
            for (int i3 = 0; i3 < i2; i3++) {
                int iF = cq2Var.F();
                int iF2 = cq2Var.F();
                int iF3 = cq2Var.F();
                int iF4 = cq2Var.F();
                double d = iF2;
                double d2 = iF3 - 128;
                double d3 = iF4 - 128;
                this.f27866b[iF] = (p54.q((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255) << 8) | (cq2Var.F() << 24) | (p54.q((int) ((1.402d * d2) + d), 0, 255) << 16) | p54.q((int) (d + (d3 * 1.772d)), 0, 255);
            }
            this.f27867c = true;
        }

        @Nullable
        public h60 d() {
            int iF;
            if (this.d == 0 || this.e == 0 || this.h == 0 || this.i == 0 || this.f27865a.g() == 0 || this.f27865a.f() != this.f27865a.g() || !this.f27867c) {
                return null;
            }
            this.f27865a.S(0);
            int i = this.h * this.i;
            int[] iArr = new int[i];
            int i2 = 0;
            while (i2 < i) {
                int iF2 = this.f27865a.F();
                if (iF2 != 0) {
                    iF = i2 + 1;
                    iArr[i2] = this.f27866b[iF2];
                } else {
                    int iF3 = this.f27865a.F();
                    if (iF3 != 0) {
                        iF = ((iF3 & 64) == 0 ? iF3 & 63 : ((iF3 & 63) << 8) | this.f27865a.F()) + i2;
                        Arrays.fill(iArr, i2, iF, (iF3 & 128) == 0 ? 0 : this.f27866b[this.f27865a.F()]);
                    }
                }
                i2 = iF;
            }
            return new h60.b().f(Bitmap.createBitmap(iArr, this.h, this.i, Bitmap.Config.ARGB_8888)).k(this.f / this.d).l(0).h(this.g / this.e, 0).i(0).n(this.h / this.d).g(this.i / this.e).a();
        }

        public void h() {
            this.d = 0;
            this.e = 0;
            this.f = 0;
            this.g = 0;
            this.h = 0;
            this.i = 0;
            this.f27865a.O(0);
            this.f27867c = false;
        }
    }

    public xt2() {
        super("PgsDecoder");
        this.o = new cq2();
        this.p = new cq2();
        this.q = new a();
    }

    private void B(cq2 cq2Var) {
        if (cq2Var.a() <= 0 || cq2Var.h() != 120) {
            return;
        }
        if (this.r == null) {
            this.r = new Inflater();
        }
        if (p54.s0(cq2Var, this.p, this.r)) {
            cq2Var.Q(this.p.e(), this.p.g());
        }
    }

    @Nullable
    private static h60 C(cq2 cq2Var, a aVar) {
        int iG = cq2Var.g();
        int iF = cq2Var.F();
        int iL = cq2Var.L();
        int iF2 = cq2Var.f() + iL;
        h60 h60VarD = null;
        if (iF2 > iG) {
            cq2Var.S(iG);
            return null;
        }
        if (iF != 128) {
            switch (iF) {
                case 20:
                    aVar.g(cq2Var, iL);
                    break;
                case 21:
                    aVar.e(cq2Var, iL);
                    break;
                case 22:
                    aVar.f(cq2Var, iL);
                    break;
            }
        } else {
            h60VarD = aVar.d();
            aVar.h();
        }
        cq2Var.S(iF2);
        return h60VarD;
    }

    @Override // defpackage.bm3
    protected uq3 z(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        this.o.Q(bArr, i);
        B(this.o);
        this.q.h();
        ArrayList arrayList = new ArrayList();
        while (this.o.a() >= 3) {
            h60 h60VarC = C(this.o, this.q);
            if (h60VarC != null) {
                arrayList.add(h60VarC);
            }
        }
        return new yt2(Collections.unmodifiableList(arrayList));
    }
}
