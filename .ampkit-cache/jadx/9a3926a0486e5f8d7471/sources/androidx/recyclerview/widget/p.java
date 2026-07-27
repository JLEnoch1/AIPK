package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final l.g f2526a = new l.g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final l.d f2527b = new l.d();

    static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static d0.f f2528d = new d0.g(20);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f2529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        RecyclerView.l.b f2530b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        RecyclerView.l.b f2531c;

        private a() {
        }

        static void a() {
            while (f2528d.b() != null) {
            }
        }

        static a b() {
            a aVar = (a) f2528d.b();
            return aVar == null ? new a() : aVar;
        }

        static void c(a aVar) {
            aVar.f2529a = 0;
            aVar.f2530b = null;
            aVar.f2531c = null;
            f2528d.a(aVar);
        }
    }

    interface b {
        void a(RecyclerView.c0 c0Var);

        void b(RecyclerView.c0 c0Var, RecyclerView.l.b bVar, RecyclerView.l.b bVar2);

        void c(RecyclerView.c0 c0Var, RecyclerView.l.b bVar, RecyclerView.l.b bVar2);

        void d(RecyclerView.c0 c0Var, RecyclerView.l.b bVar, RecyclerView.l.b bVar2);
    }

    p() {
    }

    private RecyclerView.l.b l(RecyclerView.c0 c0Var, int i6) {
        a aVar;
        RecyclerView.l.b bVar;
        int iF = this.f2526a.f(c0Var);
        if (iF >= 0 && (aVar = (a) this.f2526a.m(iF)) != null) {
            int i7 = aVar.f2529a;
            if ((i7 & i6) != 0) {
                int i8 = (~i6) & i7;
                aVar.f2529a = i8;
                if (i6 == 4) {
                    bVar = aVar.f2530b;
                } else {
                    if (i6 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    bVar = aVar.f2531c;
                }
                if ((i8 & 12) == 0) {
                    this.f2526a.k(iF);
                    a.c(aVar);
                }
                return bVar;
            }
        }
        return null;
    }

    void a(RecyclerView.c0 c0Var, RecyclerView.l.b bVar) {
        a aVarB = (a) this.f2526a.get(c0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f2526a.put(c0Var, aVarB);
        }
        aVarB.f2529a |= 2;
        aVarB.f2530b = bVar;
    }

    void b(RecyclerView.c0 c0Var) {
        a aVarB = (a) this.f2526a.get(c0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f2526a.put(c0Var, aVarB);
        }
        aVarB.f2529a |= 1;
    }

    void c(long j6, RecyclerView.c0 c0Var) {
        this.f2527b.i(j6, c0Var);
    }

    void d(RecyclerView.c0 c0Var, RecyclerView.l.b bVar) {
        a aVarB = (a) this.f2526a.get(c0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f2526a.put(c0Var, aVarB);
        }
        aVarB.f2531c = bVar;
        aVarB.f2529a |= 8;
    }

    void e(RecyclerView.c0 c0Var, RecyclerView.l.b bVar) {
        a aVarB = (a) this.f2526a.get(c0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f2526a.put(c0Var, aVarB);
        }
        aVarB.f2530b = bVar;
        aVarB.f2529a |= 4;
    }

    void f() {
        this.f2526a.clear();
        this.f2527b.b();
    }

    RecyclerView.c0 g(long j6) {
        return (RecyclerView.c0) this.f2527b.e(j6);
    }

    boolean h(RecyclerView.c0 c0Var) {
        a aVar = (a) this.f2526a.get(c0Var);
        return (aVar == null || (aVar.f2529a & 1) == 0) ? false : true;
    }

    boolean i(RecyclerView.c0 c0Var) {
        a aVar = (a) this.f2526a.get(c0Var);
        return (aVar == null || (aVar.f2529a & 4) == 0) ? false : true;
    }

    void j() {
        a.a();
    }

    public void k(RecyclerView.c0 c0Var) {
        p(c0Var);
    }

    RecyclerView.l.b m(RecyclerView.c0 c0Var) {
        return l(c0Var, 8);
    }

    RecyclerView.l.b n(RecyclerView.c0 c0Var) {
        return l(c0Var, 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void o(b bVar) {
        RecyclerView.l.b bVar2;
        RecyclerView.l.b bVar3;
        for (int size = this.f2526a.size() - 1; size >= 0; size--) {
            RecyclerView.c0 c0Var = (RecyclerView.c0) this.f2526a.i(size);
            a aVar = (a) this.f2526a.k(size);
            int i6 = aVar.f2529a;
            if ((i6 & 3) != 3) {
                if ((i6 & 1) != 0) {
                    bVar2 = aVar.f2530b;
                    bVar3 = bVar2 != null ? aVar.f2531c : null;
                    bVar.a(c0Var);
                } else if ((i6 & 14) != 14) {
                    if ((i6 & 12) == 12) {
                        bVar.d(c0Var, aVar.f2530b, aVar.f2531c);
                    } else if ((i6 & 4) != 0) {
                        bVar2 = aVar.f2530b;
                    } else if ((i6 & 8) != 0) {
                        bVar.b(c0Var, aVar.f2530b, aVar.f2531c);
                    }
                }
                bVar.c(c0Var, bVar2, bVar3);
            } else {
                bVar.a(c0Var);
            }
            a.c(aVar);
        }
    }

    void p(RecyclerView.c0 c0Var) {
        a aVar = (a) this.f2526a.get(c0Var);
        if (aVar == null) {
            return;
        }
        aVar.f2529a &= -2;
    }

    void q(RecyclerView.c0 c0Var) {
        int iL = this.f2527b.l() - 1;
        while (true) {
            if (iL < 0) {
                break;
            }
            if (c0Var == this.f2527b.m(iL)) {
                this.f2527b.k(iL);
                break;
            }
            iL--;
        }
        a aVar = (a) this.f2526a.remove(c0Var);
        if (aVar != null) {
            a.c(aVar);
        }
    }
}
