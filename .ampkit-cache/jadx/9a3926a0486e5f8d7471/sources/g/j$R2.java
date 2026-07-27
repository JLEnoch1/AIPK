package g;

import e.AbstractC0227j$a;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
abstract class j$R2 implements e.j$J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f10284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AbstractC0350j$s0 f10285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f.j$V f10286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    e.j$J f10287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    InterfaceC0284j$b2 f10288e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    C0276j$a f10289f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    long f10290g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    AbstractC0293j$e f10291h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f10292i;

    j$R2(AbstractC0350j$s0 abstractC0350j$s0, e.j$J j_j, boolean z5) {
        this.f10285b = abstractC0350j$s0;
        this.f10286c = null;
        this.f10287d = j_j;
        this.f10284a = z5;
    }

    j$R2(AbstractC0350j$s0 abstractC0350j$s0, C0276j$a c0276j$a, boolean z5) {
        this.f10285b = abstractC0350j$s0;
        this.f10286c = c0276j$a;
        this.f10287d = null;
        this.f10284a = z5;
    }

    private boolean d() {
        boolean zR;
        while (this.f10291h.count() == 0) {
            if (!this.f10288e.o()) {
                C0276j$a c0276j$a = this.f10289f;
                int i6 = c0276j$a.f10317a;
                Object obj = c0276j$a.f10318b;
                switch (i6) {
                    case 4:
                        C0280j$a3 c0280j$a3 = (C0280j$a3) obj;
                        zR = c0280j$a3.f10287d.r(c0280j$a3.f10288e);
                        break;
                    case 5:
                        j$c3 j_c3 = (j$c3) obj;
                        zR = j_c3.f10287d.r(j_c3.f10288e);
                        break;
                    case 6:
                        j$e3 j_e3 = (j$e3) obj;
                        zR = j_e3.f10287d.r(j_e3.f10288e);
                        break;
                    default:
                        j$v3 j_v3 = (j$v3) obj;
                        zR = j_v3.f10287d.r(j_v3.f10288e);
                        break;
                }
                if (zR) {
                    continue;
                }
            }
            if (this.f10292i) {
                return false;
            }
            this.f10288e.h();
            this.f10292i = true;
        }
        return true;
    }

    final boolean a() {
        AbstractC0293j$e abstractC0293j$e = this.f10291h;
        if (abstractC0293j$e == null) {
            if (this.f10292i) {
                return false;
            }
            e();
            f();
            this.f10290g = 0L;
            this.f10288e.i(this.f10287d.getExactSizeIfKnown());
            return d();
        }
        long j6 = this.f10290g + 1;
        this.f10290g = j6;
        boolean z5 = j6 < abstractC0293j$e.count();
        if (z5) {
            return z5;
        }
        this.f10290g = 0L;
        this.f10291h.clear();
        return d();
    }

    @Override // e.j$J
    public final int characteristics() {
        e();
        int iG = j$P2.g(this.f10285b.c0()) & j$P2.f10257k;
        return (iG & 64) != 0 ? (iG & (-16449)) | (this.f10287d.characteristics() & 16448) : iG;
    }

    final void e() {
        if (this.f10287d == null) {
            this.f10287d = (e.j$J) this.f10286c.get();
            this.f10286c = null;
        }
    }

    @Override // e.j$J
    public final long estimateSize() {
        e();
        return this.f10287d.estimateSize();
    }

    abstract void f();

    @Override // e.j$J
    public final Comparator getComparator() {
        if (AbstractC0227j$a.i(this, 4)) {
            return null;
        }
        throw new IllegalStateException();
    }

    @Override // e.j$J
    public final long getExactSizeIfKnown() {
        e();
        if (j$P2.f10255i.d(this.f10285b.c0())) {
            return this.f10287d.getExactSizeIfKnown();
        }
        return -1L;
    }

    abstract j$R2 h(e.j$J j_j);

    @Override // e.j$J
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return AbstractC0227j$a.i(this, i6);
    }

    public final String toString() {
        return String.format("%s[%s]", getClass().getName(), this.f10287d);
    }

    @Override // e.j$J
    public e.j$J trySplit() {
        if (!this.f10284a || this.f10292i) {
            return null;
        }
        e();
        e.j$J j_jTrySplit = this.f10287d.trySplit();
        if (j_jTrySplit == null) {
            return null;
        }
        return h(j_jTrySplit);
    }
}
