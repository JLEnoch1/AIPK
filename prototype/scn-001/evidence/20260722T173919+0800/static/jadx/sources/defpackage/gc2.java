package defpackage;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.v0;
import defpackage.ih1;
import defpackage.nc2;
import defpackage.vd3;
import java.io.EOFException;
import java.io.IOException;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class gc2 implements ns0 {
    public static final ts0 u = new ts0() { // from class: ec2
        @Override // defpackage.ts0
        public /* synthetic */ ns0[] a(Uri uri, Map map) {
            return ss0.a(this, uri, map);
        }

        @Override // defpackage.ts0
        public final ns0[] b() {
            return gc2.o();
        }
    };
    private static final ih1.a v = new ih1.a() { // from class: fc2
        @Override // ih1.a
        public final boolean a(int i, int i2, int i3, int i4, int i5) {
            return gc2.p(i, i2, i3, i4, i5);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f21524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f21525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final cq2 f21526c;
    private final nc2.a d;
    private final o41 e;
    private final jh1 f;
    private final cz3 g;
    private ps0 h;
    private cz3 i;
    private cz3 j;
    private int k;

    @Nullable
    private Metadata l;
    private long m;
    private long n;
    private long o;
    private int p;
    private vd3 q;
    private boolean r;
    private boolean s;
    private long t;

    public gc2() {
        this(0);
    }

    @EnsuresNonNull({"extractorOutput", "realTrackOutput"})
    private void g() {
        mf.i(this.i);
        p54.j(this.h);
    }

    private vd3 h(os0 os0Var) throws IOException {
        long jL;
        long jG;
        vd3 vd3VarR = r(os0Var);
        jb2 jb2VarQ = q(this.l, os0Var.getPosition());
        if (this.r) {
            return new vd3.a();
        }
        if ((this.f21524a & 4) != 0) {
            if (jb2VarQ != null) {
                jL = jb2VarQ.i();
                jG = jb2VarQ.g();
            } else if (vd3VarR != null) {
                jL = vd3VarR.i();
                jG = vd3VarR.g();
            } else {
                jL = l(this.l);
                jG = -1;
            }
            vd3VarR = new tk1(jL, os0Var.getPosition(), jG);
        } else if (jb2VarQ != null) {
            vd3VarR = jb2VarQ;
        } else if (vd3VarR == null) {
            vd3VarR = null;
        }
        if (vd3VarR == null || !(vd3VarR.h() || (this.f21524a & 1) == 0)) {
            return k(os0Var, (this.f21524a & 2) != 0);
        }
        return vd3VarR;
    }

    private long i(long j) {
        return this.m + ((j * C.MICROS_PER_SECOND) / ((long) this.d.d));
    }

    private vd3 k(os0 os0Var, boolean z) throws IOException {
        os0Var.o(this.f21526c.e(), 0, 4);
        this.f21526c.S(0);
        this.d.a(this.f21526c.o());
        return new s20(os0Var.getLength(), os0Var.getPosition(), this.d, z);
    }

    private static long l(@Nullable Metadata metadata) {
        if (metadata == null) {
            return -9223372036854775807L;
        }
        int iE = metadata.e();
        for (int i = 0; i < iE; i++) {
            Metadata.Entry entryD = metadata.d(i);
            if (entryD instanceof TextInformationFrame) {
                TextInformationFrame textInformationFrame = (TextInformationFrame) entryD;
                if (textInformationFrame.f9592a.equals("TLEN")) {
                    return p54.E0(Long.parseLong(textInformationFrame.d.get(0)));
                }
            }
        }
        return -9223372036854775807L;
    }

    private static int m(cq2 cq2Var, int i) {
        if (cq2Var.g() >= i + 4) {
            cq2Var.S(i);
            int iO = cq2Var.o();
            if (iO == 1483304551 || iO == 1231971951) {
                return iO;
            }
        }
        if (cq2Var.g() < 40) {
            return 0;
        }
        cq2Var.S(36);
        return cq2Var.o() == 1447187017 ? 1447187017 : 0;
    }

    private static boolean n(int i, long j) {
        return ((long) (i & (-128000))) == (j & (-128000));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ns0[] o() {
        return new ns0[]{new gc2()};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean p(int i, int i2, int i3, int i4, int i5) {
        return (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) || (i2 == 77 && i3 == 76 && i4 == 76 && (i5 == 84 || i == 2));
    }

    @Nullable
    private static jb2 q(@Nullable Metadata metadata, long j) {
        if (metadata == null) {
            return null;
        }
        int iE = metadata.e();
        for (int i = 0; i < iE; i++) {
            Metadata.Entry entryD = metadata.d(i);
            if (entryD instanceof MlltFrame) {
                return jb2.a(j, (MlltFrame) entryD, l(metadata));
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private defpackage.vd3 r(defpackage.os0 r11) throws java.io.IOException {
        /*
            r10 = this;
            cq2 r5 = new cq2
            nc2$a r0 = r10.d
            int r0 = r0.f24543c
            r5.<init>(r0)
            byte[] r0 = r5.e()
            nc2$a r1 = r10.d
            int r1 = r1.f24543c
            r6 = 0
            r11.o(r0, r6, r1)
            nc2$a r0 = r10.d
            int r1 = r0.f24541a
            r2 = 1
            r1 = r1 & r2
            r3 = 21
            if (r1 == 0) goto L28
            int r0 = r0.e
            if (r0 == r2) goto L2c
            r3 = 36
            r7 = 36
            goto L33
        L28:
            int r0 = r0.e
            if (r0 == r2) goto L2f
        L2c:
            r7 = 21
            goto L33
        L2f:
            r3 = 13
            r7 = 13
        L33:
            int r8 = m(r5, r7)
            r0 = 1483304551(0x58696e67, float:1.02664153E15)
            r9 = 1231971951(0x496e666f, float:976486.94)
            if (r8 == r0) goto L62
            if (r8 != r9) goto L42
            goto L62
        L42:
            r0 = 1447187017(0x56425249, float:5.3414667E13)
            if (r8 != r0) goto L5d
            long r0 = r11.getLength()
            long r2 = r11.getPosition()
            nc2$a r4 = r10.d
            j64 r0 = defpackage.j64.a(r0, r2, r4, r5)
            nc2$a r1 = r10.d
            int r1 = r1.f24543c
            r11.m(r1)
            goto Lb2
        L5d:
            r11.e()
            r0 = 0
            goto Lb2
        L62:
            long r0 = r11.getLength()
            long r2 = r11.getPosition()
            nc2$a r4 = r10.d
            yg4 r0 = defpackage.yg4.a(r0, r2, r4, r5)
            if (r0 == 0) goto L9c
            o41 r1 = r10.e
            boolean r1 = r1.a()
            if (r1 != 0) goto L9c
            r11.e()
            int r7 = r7 + 141
            r11.k(r7)
            cq2 r1 = r10.f21526c
            byte[] r1 = r1.e()
            r2 = 3
            r11.o(r1, r6, r2)
            cq2 r1 = r10.f21526c
            r1.S(r6)
            o41 r1 = r10.e
            cq2 r2 = r10.f21526c
            int r2 = r2.I()
            r1.d(r2)
        L9c:
            nc2$a r1 = r10.d
            int r1 = r1.f24543c
            r11.m(r1)
            if (r0 == 0) goto Lb2
            boolean r1 = r0.h()
            if (r1 != 0) goto Lb2
            if (r8 != r9) goto Lb2
            vd3 r11 = r10.k(r11, r6)
            return r11
        Lb2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gc2.r(os0):vd3");
    }

    private boolean s(os0 os0Var) throws IOException {
        vd3 vd3Var = this.q;
        if (vd3Var != null) {
            long jG = vd3Var.g();
            if (jG != -1 && os0Var.i() > jG - 4) {
                return true;
            }
        }
        try {
            return !os0Var.c(this.f21526c.e(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    @RequiresNonNull({"extractorOutput", "realTrackOutput"})
    private int t(os0 os0Var) throws IOException {
        if (this.k == 0) {
            try {
                v(os0Var, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.q == null) {
            vd3 vd3VarH = h(os0Var);
            this.q = vd3VarH;
            this.h.p(vd3VarH);
            this.j.d(new v0.b().g0(this.d.f24542b).Y(4096).J(this.d.e).h0(this.d.d).P(this.e.f24725a).Q(this.e.f24726b).Z((this.f21524a & 8) != 0 ? null : this.l).G());
            this.o = os0Var.getPosition();
        } else if (this.o != 0) {
            long position = os0Var.getPosition();
            long j = this.o;
            if (position < j) {
                os0Var.m((int) (j - position));
            }
        }
        return u(os0Var);
    }

    @RequiresNonNull({"realTrackOutput", "seeker"})
    private int u(os0 os0Var) throws IOException {
        if (this.p == 0) {
            os0Var.e();
            if (s(os0Var)) {
                return -1;
            }
            this.f21526c.S(0);
            int iO = this.f21526c.o();
            if (!n(iO, this.k) || nc2.j(iO) == -1) {
                os0Var.m(1);
                this.k = 0;
                return 0;
            }
            this.d.a(iO);
            if (this.m == -9223372036854775807L) {
                this.m = this.q.b(os0Var.getPosition());
                if (this.f21525b != -9223372036854775807L) {
                    this.m += this.f21525b - this.q.b(0L);
                }
            }
            nc2.a aVar = this.d;
            this.p = aVar.f24543c;
            vd3 vd3Var = this.q;
            if (vd3Var instanceof tk1) {
                tk1 tk1Var = (tk1) vd3Var;
                tk1Var.c(i(this.n + ((long) aVar.g)), os0Var.getPosition() + ((long) this.d.f24543c));
                if (this.s && tk1Var.a(this.t)) {
                    this.s = false;
                    this.j = this.i;
                }
            }
        }
        int iE = this.j.e(os0Var, this.p, true);
        if (iE == -1) {
            return -1;
        }
        int i = this.p - iE;
        this.p = i;
        if (i > 0) {
            return 0;
        }
        this.j.b(i(this.n), 1, this.d.f24543c, 0, null);
        this.n += (long) this.d.g;
        this.p = 0;
        return 0;
    }

    private boolean v(os0 os0Var, boolean z) throws IOException {
        int i;
        int i2;
        int iJ;
        int i3 = z ? 32768 : 131072;
        os0Var.e();
        if (os0Var.getPosition() == 0) {
            Metadata metadataA = this.f.a(os0Var, (this.f21524a & 8) == 0 ? null : v);
            this.l = metadataA;
            if (metadataA != null) {
                this.e.c(metadataA);
            }
            i2 = (int) os0Var.i();
            if (!z) {
                os0Var.m(i2);
            }
            i = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (!s(os0Var)) {
                this.f21526c.S(0);
                int iO = this.f21526c.o();
                if ((i == 0 || n(iO, i)) && (iJ = nc2.j(iO)) != -1) {
                    i4++;
                    if (i4 != 1) {
                        if (i4 == 4) {
                            break;
                        }
                    } else {
                        this.d.a(iO);
                        i = iO;
                    }
                    os0Var.k(iJ - 4);
                } else {
                    int i6 = i5 + 1;
                    if (i5 == i3) {
                        if (z) {
                            return false;
                        }
                        throw ParserException.createForMalformedContainer("Searched too many bytes.", null);
                    }
                    if (z) {
                        os0Var.e();
                        os0Var.k(i2 + i6);
                    } else {
                        os0Var.m(1);
                    }
                    i5 = i6;
                    i = 0;
                    i4 = 0;
                }
            } else if (i4 <= 0) {
                throw new EOFException();
            }
        }
        if (z) {
            os0Var.m(i2 + i5);
        } else {
            os0Var.e();
        }
        this.k = i;
        return true;
    }

    @Override // defpackage.ns0
    public void a(long j, long j2) {
        this.k = 0;
        this.m = -9223372036854775807L;
        this.n = 0L;
        this.p = 0;
        this.t = j2;
        vd3 vd3Var = this.q;
        if (!(vd3Var instanceof tk1) || ((tk1) vd3Var).a(j2)) {
            return;
        }
        this.s = true;
        this.j = this.g;
    }

    @Override // defpackage.ns0
    public void c(ps0 ps0Var) {
        this.h = ps0Var;
        cz3 cz3VarF = ps0Var.f(0, 1);
        this.i = cz3VarF;
        this.j = cz3VarF;
        this.h.s();
    }

    @Override // defpackage.ns0
    public int d(os0 os0Var, my2 my2Var) throws IOException {
        g();
        int iT = t(os0Var);
        if (iT == -1 && (this.q instanceof tk1)) {
            long jI = i(this.n);
            if (this.q.i() != jI) {
                ((tk1) this.q).d(jI);
                this.h.p(this.q);
            }
        }
        return iT;
    }

    @Override // defpackage.ns0
    public boolean e(os0 os0Var) throws IOException {
        return v(os0Var, true);
    }

    public void j() {
        this.r = true;
    }

    @Override // defpackage.ns0
    public void release() {
    }

    public gc2(int i) {
        this(i, -9223372036854775807L);
    }

    public gc2(int i, long j) {
        this.f21524a = (i & 2) != 0 ? i | 1 : i;
        this.f21525b = j;
        this.f21526c = new cq2(10);
        this.d = new nc2.a();
        this.e = new o41();
        this.m = -9223372036854775807L;
        this.f = new jh1();
        pm0 pm0Var = new pm0();
        this.g = pm0Var;
        this.j = pm0Var;
    }
}
