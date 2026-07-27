package q;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class k {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f12903h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    m f12906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    m f12907d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f12909f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f12910g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12904a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f12905b = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList f12908e = new ArrayList();

    public k(m mVar, int i6) {
        this.f12906c = null;
        this.f12907d = null;
        int i7 = f12903h;
        this.f12909f = i7;
        f12903h = i7 + 1;
        this.f12906c = mVar;
        this.f12907d = mVar;
        this.f12910g = i6;
    }

    private long c(f fVar, long j6) {
        m mVar = fVar.f12891d;
        if (mVar instanceof i) {
            return j6;
        }
        int size = fVar.f12898k.size();
        long jMin = j6;
        for (int i6 = 0; i6 < size; i6++) {
            d dVar = (d) fVar.f12898k.get(i6);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f12891d != mVar) {
                    jMin = Math.min(jMin, c(fVar2, ((long) fVar2.f12893f) + j6));
                }
            }
        }
        if (fVar != mVar.f12922i) {
            return jMin;
        }
        long j7 = j6 - mVar.j();
        return Math.min(Math.min(jMin, c(mVar.f12921h, j7)), j7 - ((long) mVar.f12921h.f12893f));
    }

    private long d(f fVar, long j6) {
        m mVar = fVar.f12891d;
        if (mVar instanceof i) {
            return j6;
        }
        int size = fVar.f12898k.size();
        long jMax = j6;
        for (int i6 = 0; i6 < size; i6++) {
            d dVar = (d) fVar.f12898k.get(i6);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f12891d != mVar) {
                    jMax = Math.max(jMax, d(fVar2, ((long) fVar2.f12893f) + j6));
                }
            }
        }
        if (fVar != mVar.f12921h) {
            return jMax;
        }
        long j7 = j6 + mVar.j();
        return Math.max(Math.max(jMax, d(mVar.f12922i, j7)), j7 - ((long) mVar.f12922i.f12893f));
    }

    public void a(m mVar) {
        this.f12908e.add(mVar);
        this.f12907d = mVar;
    }

    public long b(p.f fVar, int i6) {
        long j6;
        m mVar;
        long j7;
        long jD;
        m mVar2 = this.f12906c;
        if (mVar2 instanceof c) {
            if (((c) mVar2).f12919f != i6) {
                return 0L;
            }
        } else if (i6 == 0) {
            if (!(mVar2 instanceof j)) {
                return 0L;
            }
        } else if (!(mVar2 instanceof l)) {
            return 0L;
        }
        f fVar2 = (i6 == 0 ? fVar.f12762e : fVar.f12764f).f12921h;
        f fVar3 = (i6 == 0 ? fVar.f12762e : fVar.f12764f).f12922i;
        boolean zContains = mVar2.f12921h.f12899l.contains(fVar2);
        boolean zContains2 = this.f12906c.f12922i.f12899l.contains(fVar3);
        long j8 = this.f12906c.j();
        if (!zContains || !zContains2) {
            if (zContains) {
                jD = d(this.f12906c.f12921h, r13.f12893f);
                j7 = ((long) this.f12906c.f12921h.f12893f) + j8;
            } else if (zContains2) {
                long jC = c(this.f12906c.f12922i, r13.f12893f);
                j7 = ((long) (-this.f12906c.f12922i.f12893f)) + j8;
                jD = -jC;
            } else {
                m mVar3 = this.f12906c;
                j6 = ((long) mVar3.f12921h.f12893f) + mVar3.j();
                mVar = this.f12906c;
            }
            return Math.max(jD, j7);
        }
        long jD2 = d(this.f12906c.f12921h, 0L);
        long jC2 = c(this.f12906c.f12922i, 0L);
        long j9 = jD2 - j8;
        m mVar4 = this.f12906c;
        int i7 = mVar4.f12922i.f12893f;
        if (j9 >= (-i7)) {
            j9 += (long) i7;
        }
        int i8 = mVar4.f12921h.f12893f;
        long j10 = ((-jC2) - j8) - ((long) i8);
        if (j10 >= i8) {
            j10 -= (long) i8;
        }
        float fM = mVar4.f12915b.m(i6);
        float f6 = fM > 0.0f ? (long) ((j10 / fM) + (j9 / (1.0f - fM))) : 0L;
        long j11 = ((long) ((f6 * fM) + 0.5f)) + j8 + ((long) ((f6 * (1.0f - fM)) + 0.5f));
        mVar = this.f12906c;
        j6 = ((long) mVar.f12921h.f12893f) + j11;
        return j6 - ((long) mVar.f12922i.f12893f);
    }
}
