package h2;

import android.graphics.Bitmap;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.y;
import e2.b;
import e2.d;
import e2.f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public final class a extends d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final y f10840o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final y f10841p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C0172a f10842q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Inflater f10843r;

    /* JADX INFO: renamed from: h2.a$a, reason: collision with other inner class name */
    private static final class C0172a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final y f10844a = new y();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f10845b = new int[256];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f10846c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f10847d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f10848e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f10849f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f10850g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f10851h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f10852i;

        /* JADX INFO: Access modifiers changed from: private */
        public void e(y yVar, int i6) {
            int iD;
            if (i6 < 4) {
                return;
            }
            yVar.N(3);
            int i7 = i6 - 4;
            if ((yVar.A() & 128) != 0) {
                if (i7 < 7 || (iD = yVar.D()) < 4) {
                    return;
                }
                this.f10851h = yVar.G();
                this.f10852i = yVar.G();
                this.f10844a.I(iD - 4);
                i7 -= 7;
            }
            int iD2 = this.f10844a.d();
            int iE = this.f10844a.e();
            if (iD2 >= iE || i7 <= 0) {
                return;
            }
            int iMin = Math.min(i7, iE - iD2);
            yVar.i(this.f10844a.c(), iD2, iMin);
            this.f10844a.M(iD2 + iMin);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(y yVar, int i6) {
            if (i6 < 19) {
                return;
            }
            this.f10847d = yVar.G();
            this.f10848e = yVar.G();
            yVar.N(11);
            this.f10849f = yVar.G();
            this.f10850g = yVar.G();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(y yVar, int i6) {
            if (i6 % 5 != 2) {
                return;
            }
            yVar.N(2);
            Arrays.fill(this.f10845b, 0);
            int i7 = i6 / 5;
            for (int i8 = 0; i8 < i7; i8++) {
                int iA = yVar.A();
                int iA2 = yVar.A();
                int iA3 = yVar.A();
                int iA4 = yVar.A();
                double d6 = iA2;
                double d7 = iA3 - 128;
                double d8 = iA4 - 128;
                this.f10845b[iA] = (s0.r((int) ((d6 - (0.34414d * d8)) - (d7 * 0.71414d)), 0, 255) << 8) | (yVar.A() << 24) | (s0.r((int) ((1.402d * d7) + d6), 0, 255) << 16) | s0.r((int) (d6 + (d8 * 1.772d)), 0, 255);
            }
            this.f10846c = true;
        }

        public e2.b d() {
            int iA;
            if (this.f10847d == 0 || this.f10848e == 0 || this.f10851h == 0 || this.f10852i == 0 || this.f10844a.e() == 0 || this.f10844a.d() != this.f10844a.e() || !this.f10846c) {
                return null;
            }
            this.f10844a.M(0);
            int i6 = this.f10851h * this.f10852i;
            int[] iArr = new int[i6];
            int i7 = 0;
            while (i7 < i6) {
                int iA2 = this.f10844a.A();
                if (iA2 != 0) {
                    iA = i7 + 1;
                    iArr[i7] = this.f10845b[iA2];
                } else {
                    int iA3 = this.f10844a.A();
                    if (iA3 != 0) {
                        iA = ((iA3 & 64) == 0 ? iA3 & 63 : ((iA3 & 63) << 8) | this.f10844a.A()) + i7;
                        Arrays.fill(iArr, i7, iA, (iA3 & 128) == 0 ? 0 : this.f10845b[this.f10844a.A()]);
                    }
                }
                i7 = iA;
            }
            return new b.C0158b().f(Bitmap.createBitmap(iArr, this.f10851h, this.f10852i, Bitmap.Config.ARGB_8888)).j(this.f10849f / this.f10847d).k(0).h(this.f10850g / this.f10848e, 0).i(0).l(this.f10851h / this.f10847d).g(this.f10852i / this.f10848e).a();
        }

        public void h() {
            this.f10847d = 0;
            this.f10848e = 0;
            this.f10849f = 0;
            this.f10850g = 0;
            this.f10851h = 0;
            this.f10852i = 0;
            this.f10844a.I(0);
            this.f10846c = false;
        }
    }

    public a() {
        super("PgsDecoder");
        this.f10840o = new y();
        this.f10841p = new y();
        this.f10842q = new C0172a();
    }

    private void C(y yVar) {
        if (yVar.a() <= 0 || yVar.g() != 120) {
            return;
        }
        if (this.f10843r == null) {
            this.f10843r = new Inflater();
        }
        if (s0.l0(yVar, this.f10841p, this.f10843r)) {
            yVar.K(this.f10841p.c(), this.f10841p.e());
        }
    }

    private static e2.b D(y yVar, C0172a c0172a) {
        int iE = yVar.e();
        int iA = yVar.A();
        int iG = yVar.G();
        int iD = yVar.d() + iG;
        e2.b bVarD = null;
        if (iD > iE) {
            yVar.M(iE);
            return null;
        }
        if (iA != 128) {
            switch (iA) {
                case 20:
                    c0172a.g(yVar, iG);
                    break;
                case 21:
                    c0172a.e(yVar, iG);
                    break;
                case 22:
                    c0172a.f(yVar, iG);
                    break;
            }
        } else {
            bVarD = c0172a.d();
            c0172a.h();
        }
        yVar.M(iD);
        return bVarD;
    }

    @Override // e2.d
    protected f A(byte[] bArr, int i6, boolean z5) {
        this.f10840o.K(bArr, i6);
        C(this.f10840o);
        this.f10842q.h();
        ArrayList arrayList = new ArrayList();
        while (this.f10840o.a() >= 3) {
            e2.b bVarD = D(this.f10840o, this.f10842q);
            if (bVarD != null) {
                arrayList.add(bVarD);
            }
        }
        return new b(Collections.unmodifiableList(arrayList));
    }
}
