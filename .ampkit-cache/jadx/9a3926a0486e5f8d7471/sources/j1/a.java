package j1;

import c1.x;
import c1.y;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.util.s0;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f11356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f11357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f11358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f11359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f11361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f11362g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f11363h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f11364i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f11365j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f11366k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f11367l;

    private final class b implements x {
        private b() {
        }

        @Override // c1.x
        public boolean f() {
            return true;
        }

        @Override // c1.x
        public x.a i(long j6) {
            return new x.a(new y(j6, s0.s((a.this.f11357b + ((a.this.f11359d.b(j6) * (a.this.f11358c - a.this.f11357b)) / a.this.f11361f)) - 30000, a.this.f11357b, a.this.f11358c - 1)));
        }

        @Override // c1.x
        public long j() {
            return a.this.f11359d.a(a.this.f11361f);
        }
    }

    public a(i iVar, long j6, long j7, long j8, long j9, boolean z5) {
        com.google.android.exoplayer2.util.a.a(j6 >= 0 && j7 > j6);
        this.f11359d = iVar;
        this.f11357b = j6;
        this.f11358c = j7;
        if (j8 == j7 - j6 || z5) {
            this.f11361f = j9;
            this.f11360e = 4;
        } else {
            this.f11360e = 0;
        }
        this.f11356a = new f();
    }

    private long i(c1.j jVar) throws IOException {
        if (this.f11364i == this.f11365j) {
            return -1L;
        }
        long jP = jVar.p();
        if (!this.f11356a.e(jVar, this.f11365j)) {
            long j6 = this.f11364i;
            if (j6 != jP) {
                return j6;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f11356a.b(jVar, false);
        jVar.g();
        long j7 = this.f11363h;
        f fVar = this.f11356a;
        long j8 = fVar.f11386c;
        long j9 = j7 - j8;
        int i6 = fVar.f11391h + fVar.f11392i;
        if (0 <= j9 && j9 < 72000) {
            return -1L;
        }
        if (j9 < 0) {
            this.f11365j = jP;
            this.f11367l = j8;
        } else {
            this.f11364i = jVar.p() + ((long) i6);
            this.f11366k = this.f11356a.f11386c;
        }
        long j10 = this.f11365j;
        long j11 = this.f11364i;
        if (j10 - j11 < 100000) {
            this.f11365j = j11;
            return j11;
        }
        long jP2 = jVar.p() - (((long) i6) * (j9 <= 0 ? 2L : 1L));
        long j12 = this.f11365j;
        long j13 = this.f11364i;
        return s0.s(jP2 + ((j9 * (j12 - j13)) / (this.f11367l - this.f11366k)), j13, j12 - 1);
    }

    private void k(c1.j jVar) throws f1 {
        while (true) {
            this.f11356a.d(jVar);
            this.f11356a.b(jVar, false);
            f fVar = this.f11356a;
            if (fVar.f11386c > this.f11363h) {
                jVar.g();
                return;
            } else {
                jVar.h(fVar.f11391h + fVar.f11392i);
                this.f11364i = jVar.p();
                this.f11366k = this.f11356a.f11386c;
            }
        }
    }

    @Override // j1.g
    public long b(c1.j jVar) throws IOException {
        int i6 = this.f11360e;
        if (i6 == 0) {
            long jP = jVar.p();
            this.f11362g = jP;
            this.f11360e = 1;
            long j6 = this.f11358c - 65307;
            if (j6 > jP) {
                return j6;
            }
        } else if (i6 != 1) {
            if (i6 == 2) {
                long jI = i(jVar);
                if (jI != -1) {
                    return jI;
                }
                this.f11360e = 3;
            } else if (i6 != 3) {
                if (i6 == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            k(jVar);
            this.f11360e = 4;
            return -(this.f11366k + 2);
        }
        this.f11361f = j(jVar);
        this.f11360e = 4;
        return this.f11362g;
    }

    @Override // j1.g
    public void c(long j6) {
        this.f11363h = s0.s(j6, 0L, this.f11361f - 1);
        this.f11360e = 2;
        this.f11364i = this.f11357b;
        this.f11365j = this.f11358c;
        this.f11366k = 0L;
        this.f11367l = this.f11361f;
    }

    @Override // j1.g
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public b a() {
        if (this.f11361f != 0) {
            return new b();
        }
        return null;
    }

    long j(c1.j jVar) throws f1, EOFException {
        this.f11356a.c();
        if (!this.f11356a.d(jVar)) {
            throw new EOFException();
        }
        do {
            this.f11356a.b(jVar, false);
            f fVar = this.f11356a;
            jVar.h(fVar.f11391h + fVar.f11392i);
            f fVar2 = this.f11356a;
            if ((fVar2.f11385b & 4) == 4 || !fVar2.d(jVar)) {
                break;
            }
        } while (jVar.p() < this.f11358c);
        return this.f11356a.f11386c;
    }
}
