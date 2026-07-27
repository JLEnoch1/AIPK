package g1;

import c1.j;
import com.google.android.exoplayer2.f1;
import java.util.ArrayDeque;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f10536a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque f10537b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f10538c = new g();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g1.b f10539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f10541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f10542g;

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f10543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f10544b;

        private b(int i6, long j6) {
            this.f10543a = i6;
            this.f10544b = j6;
        }
    }

    private long d(j jVar) {
        jVar.g();
        while (true) {
            jVar.n(this.f10536a, 0, 4);
            int iC = g.c(this.f10536a[0]);
            if (iC != -1 && iC <= 4) {
                int iA = (int) g.a(this.f10536a, iC, false);
                if (this.f10539d.d(iA)) {
                    jVar.h(iC);
                    return iA;
                }
            }
            jVar.h(1);
        }
    }

    private double e(j jVar, int i6) {
        return i6 == 4 ? Float.intBitsToFloat((int) r0) : Double.longBitsToDouble(f(jVar, i6));
    }

    private long f(j jVar, int i6) {
        jVar.readFully(this.f10536a, 0, i6);
        long j6 = 0;
        for (int i7 = 0; i7 < i6; i7++) {
            j6 = (j6 << 8) | ((long) (this.f10536a[i7] & 255));
        }
        return j6;
    }

    private static String g(j jVar, int i6) {
        if (i6 == 0) {
            return HttpUrl.FRAGMENT_ENCODE_SET;
        }
        byte[] bArr = new byte[i6];
        jVar.readFully(bArr, 0, i6);
        while (i6 > 0 && bArr[i6 - 1] == 0) {
            i6--;
        }
        return new String(bArr, 0, i6);
    }

    @Override // g1.c
    public void a(g1.b bVar) {
        this.f10539d = bVar;
    }

    @Override // g1.c
    public boolean b(j jVar) throws f1 {
        com.google.android.exoplayer2.util.a.i(this.f10539d);
        while (true) {
            b bVar = (b) this.f10537b.peek();
            if (bVar != null && jVar.p() >= bVar.f10544b) {
                this.f10539d.a(((b) this.f10537b.pop()).f10543a);
                return true;
            }
            if (this.f10540e == 0) {
                long jD = this.f10538c.d(jVar, true, false, 4);
                if (jD == -2) {
                    jD = d(jVar);
                }
                if (jD == -1) {
                    return false;
                }
                this.f10541f = (int) jD;
                this.f10540e = 1;
            }
            if (this.f10540e == 1) {
                this.f10542g = this.f10538c.d(jVar, false, true, 8);
                this.f10540e = 2;
            }
            int iB = this.f10539d.b(this.f10541f);
            if (iB != 0) {
                if (iB == 1) {
                    long jP = jVar.p();
                    this.f10537b.push(new b(this.f10541f, this.f10542g + jP));
                    this.f10539d.g(this.f10541f, jP, this.f10542g);
                    this.f10540e = 0;
                    return true;
                }
                if (iB == 2) {
                    long j6 = this.f10542g;
                    if (j6 <= 8) {
                        this.f10539d.h(this.f10541f, f(jVar, (int) j6));
                        this.f10540e = 0;
                        return true;
                    }
                    long j7 = this.f10542g;
                    StringBuilder sb = new StringBuilder(42);
                    sb.append("Invalid integer size: ");
                    sb.append(j7);
                    throw new f1(sb.toString());
                }
                if (iB == 3) {
                    long j8 = this.f10542g;
                    if (j8 <= 2147483647L) {
                        this.f10539d.f(this.f10541f, g(jVar, (int) j8));
                        this.f10540e = 0;
                        return true;
                    }
                    long j9 = this.f10542g;
                    StringBuilder sb2 = new StringBuilder(41);
                    sb2.append("String element size: ");
                    sb2.append(j9);
                    throw new f1(sb2.toString());
                }
                if (iB == 4) {
                    this.f10539d.e(this.f10541f, (int) this.f10542g, jVar);
                    this.f10540e = 0;
                    return true;
                }
                if (iB != 5) {
                    StringBuilder sb3 = new StringBuilder(32);
                    sb3.append("Invalid element type ");
                    sb3.append(iB);
                    throw new f1(sb3.toString());
                }
                long j10 = this.f10542g;
                if (j10 == 4 || j10 == 8) {
                    this.f10539d.c(this.f10541f, e(jVar, (int) j10));
                    this.f10540e = 0;
                    return true;
                }
                long j11 = this.f10542g;
                StringBuilder sb4 = new StringBuilder(40);
                sb4.append("Invalid float size: ");
                sb4.append(j11);
                throw new f1(sb4.toString());
            }
            jVar.h((int) this.f10542g);
            this.f10540e = 0;
        }
    }

    @Override // g1.c
    public void c() {
        this.f10540e = 0;
        this.f10537b.clear();
        this.f10538c.e();
    }
}
