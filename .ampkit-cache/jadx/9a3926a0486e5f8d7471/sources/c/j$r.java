package c;

import b.j;
import e.AbstractC0227j$a;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
final class j$r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d.j$k f3215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j$b f3216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3217c;

    j$r(final d.j$k j_k, j$b j_b) {
        j.d dVarB = j_b.b();
        if (dVarB != null) {
            j.d dVar = (j.d) j_k.c(d.j$j.d());
            final a.j$h j_h = (a.j$h) j_k.c(d.j$j.j());
            final a.j$d j_dH = null;
            dVarB = AbstractC0227j$a.x(dVarB, dVar) ? null : dVarB;
            AbstractC0227j$a.x(null, j_h);
            if (dVarB != null) {
                final j.d dVar2 = dVarB != null ? dVarB : dVar;
                if (dVarB != null) {
                    if (j_k.d(d.j$a.EPOCH_DAY)) {
                        ((j.e) dVar2).getClass();
                        j_dH = a.j$d.h(j_k);
                    } else if (dVarB != j.e.f2970a || dVar != null) {
                        for (d.j$a j_a : d.j$a.values()) {
                            if (j_a.e() && j_k.d(j_a)) {
                                throw new a.j$b("Unable to apply override chronology '" + dVarB + "' because the temporal object being formatted contains date fields but does not represent a whole date: " + j_k);
                            }
                        }
                    }
                }
                j_k = new d.j$k() { // from class: c.j$q
                    @Override // d.j$k
                    public final long a(d.j$l j_l) {
                        j.b bVar = j_dH;
                        return (bVar == null || !j_l.e()) ? j_k.a(j_l) : ((a.j$d) bVar).a(j_l);
                    }

                    @Override // d.j$k
                    public final d.j$q b(d.j$l j_l) {
                        j.b bVar = j_dH;
                        return (bVar == null || !j_l.e()) ? j_k.b(j_l) : ((a.j$d) bVar).b(j_l);
                    }

                    @Override // d.j$k
                    public final Object c(d.j$n j_n) {
                        return j_n == d.j$j.d() ? dVar2 : j_n == d.j$j.j() ? j_h : j_n == d.j$j.h() ? j_k.c(j_n) : j_n.a(this);
                    }

                    @Override // d.j$k
                    public final boolean d(d.j$l j_l) {
                        j.b bVar = j_dH;
                        return (bVar == null || !j_l.e()) ? j_k.d(j_l) : ((a.j$d) bVar).d(j_l);
                    }

                    @Override // d.j$k
                    public final /* synthetic */ int e(d.j$a j_a2) {
                        return d.j$j.a(this, j_a2);
                    }
                };
            }
        }
        this.f3215a = j_k;
        this.f3216b = j_b;
    }

    final void a() {
        this.f3217c--;
    }

    final j$t b() {
        return this.f3216b.c();
    }

    final Locale c() {
        return this.f3216b.d();
    }

    final d.j$k d() {
        return this.f3215a;
    }

    final Long e(d.j$l j_l) {
        try {
            return Long.valueOf(this.f3215a.a(j_l));
        } catch (a.j$b e6) {
            if (this.f3217c > 0) {
                return null;
            }
            throw e6;
        }
    }

    final Object f(d.j$n j_n) {
        Object objC = this.f3215a.c(j_n);
        if (objC != null || this.f3217c != 0) {
            return objC;
        }
        throw new a.j$b("Unable to extract value: " + this.f3215a.getClass());
    }

    final void g() {
        this.f3217c++;
    }

    public final String toString() {
        return this.f3215a.toString();
    }
}
