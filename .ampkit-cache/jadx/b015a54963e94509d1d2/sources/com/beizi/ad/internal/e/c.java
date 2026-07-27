package com.beizi.ad.internal.e;

import android.os.CountDownTimer;
import android.text.TextUtils;
import com.beizi.ad.h;
import com.beizi.ad.i;
import com.beizi.ad.internal.k;

/* JADX INFO: loaded from: classes2.dex */
public class c extends com.beizi.ad.internal.f.a implements com.beizi.ad.internal.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.beizi.ad.internal.f.c f6511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h f6512b;
    private a d;
    private com.beizi.ad.internal.e e;
    private String f;
    private String g;
    private String h;
    private boolean i;
    private String j;
    private i k;
    private String l;
    private k m;
    private CountDownTimer n;
    private int o;
    private com.beizi.ad.internal.a.b p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f() {
        com.beizi.ad.internal.f.c cVarA;
        if (this.o <= 0 || this.q) {
            return false;
        }
        com.beizi.ad.internal.a.b bVarB = com.beizi.ad.internal.a.a.a().b(c());
        this.p = bVarB;
        if (bVarB == null || (cVarA = com.beizi.ad.internal.a.a.a().a(this.p, this.m)) == null) {
            return false;
        }
        if (this.q) {
            com.beizi.ad.internal.a.a.a().a(this.p, 1, this.o);
            return false;
        }
        a(false, null, cVarA);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        CountDownTimer countDownTimer = this.n;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.n = null;
        }
    }

    public com.beizi.ad.internal.c e() {
        return this.d;
    }

    @Override // com.beizi.ad.internal.a
    public k getMediaType() {
        return this.e.i();
    }

    @Override // com.beizi.ad.internal.a
    public boolean isReadyToStart() {
        return this.f6512b != null && this.e.j();
    }

    public String c() {
        return this.e.c();
    }

    com.beizi.ad.internal.e d() {
        return this.e;
    }

    public boolean b() {
        com.beizi.ad.internal.e eVar = this.e;
        if (eVar != null) {
            return eVar.l();
        }
        return true;
    }

    public void c(String str) {
        this.h = str;
    }

    public void d(String str) {
        this.j = str;
    }

    private void c(com.beizi.ad.internal.f.c cVar) {
        i iVarA = cVar.a();
        this.k = iVarA;
        if (iVarA == null) {
            h hVar = this.f6512b;
            if (hVar != null) {
                hVar.a(3);
                return;
            }
            return;
        }
        a(cVar.e());
        b(cVar.f());
        a(cVar.P());
        c(this.k.m());
        d(cVar.R());
        ((com.beizi.ad.internal.e.a) this.k).c(this.r);
        ((com.beizi.ad.internal.e.a) this.k).a(d().a());
        h hVar2 = this.f6512b;
        if (hVar2 != null) {
            hVar2.a(this.k);
        }
    }

    public boolean a() {
        return this.e.h();
    }

    public void a(String str) {
        this.f = str;
    }

    public void b(String str) {
        this.g = str;
    }

    public void a(boolean z) {
        this.i = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(boolean z, String str, com.beizi.ad.internal.f.c cVar) {
        if (this.s) {
            if (z) {
                a(cVar, str);
            } else if (this.q) {
                com.beizi.ad.internal.a.a.a().a(this.p, 1, this.o);
            }
            return;
        }
        this.s = true;
        this.f6511a = cVar;
        if (z) {
            this.q = true;
        } else {
            this.r = true;
            this.e.a(this.p.d());
            this.f6511a.c(true);
        }
        c(cVar);
    }

    private class a implements com.beizi.ad.internal.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f6513a;

        @Override // com.beizi.ad.internal.c
        public void a() {
        }

        @Override // com.beizi.ad.internal.c
        public void a(long j) {
        }

        @Override // com.beizi.ad.internal.c
        public void a(com.beizi.ad.internal.f.b bVar) {
            try {
                this.f6513a.g();
                if (this.f6513a.r) {
                    this.f6513a.a(bVar.j(), bVar.k());
                    return;
                }
                if (bVar.j() != null) {
                    this.f6513a.q = true;
                    this.f6513a.a(true, bVar.k(), bVar.j());
                } else {
                    if (this.f6513a.f()) {
                        return;
                    }
                    a(0);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.beizi.ad.internal.c
        public void a(String str) {
        }

        @Override // com.beizi.ad.internal.c
        public void a(String str, int i) {
        }

        @Override // com.beizi.ad.internal.c
        public void a(String str, String str2) {
        }

        @Override // com.beizi.ad.internal.c
        public void b() {
        }

        @Override // com.beizi.ad.internal.c
        public void c() {
        }

        @Override // com.beizi.ad.internal.c
        public void d() {
        }

        @Override // com.beizi.ad.internal.c
        public void e() {
        }

        @Override // com.beizi.ad.internal.c
        public void f() {
        }

        @Override // com.beizi.ad.internal.c
        public void a(int i) {
            this.f6513a.t = false;
            if (this.f6513a.r) {
                return;
            }
            this.f6513a.g();
            if (this.f6513a.f() || this.f6513a.f6512b == null) {
                return;
            }
            this.f6513a.f6512b.a(i);
        }
    }

    public void a(com.beizi.ad.internal.f.c cVar, String str) {
        if (cVar == null || !cVar.h() || TextUtils.isEmpty(str)) {
            return;
        }
        com.beizi.ad.internal.a.a.a().a(cVar, str, this.l, c(), this.m);
    }
}
