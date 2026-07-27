package defpackage;

import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.appdownloader.DownloadHandlerService;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.downloader.ae;
import com.ss.android.socialbase.downloader.downloader.tl;
import com.ss.android.socialbase.downloader.j.j;
import com.ss.android.socialbase.downloader.notification.xt;
import com.ss.android.socialbase.downloader.r.wq;

/* JADX INFO: loaded from: classes5.dex */
class sq4 implements v95 {

    class a implements j.cw {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ el5 f26290a;

        a(el5 el5Var) {
            this.f26290a = el5Var;
        }
    }

    class b implements wq {
        b() {
        }

        private boolean a(cw cwVar) {
            ij5.y();
            return false;
        }

        @Override // com.ss.android.socialbase.downloader.r.wq
        public boolean cw(cw cwVar) {
            if (cwVar == null) {
                return false;
            }
            ml5 ml5VarG = lc5.e().g(cwVar);
            if (ml5VarG != null) {
                i95.e(ml5VarG);
            } else {
                t65.i(ij5.getContext(), cwVar.la());
            }
            xt.j().m(cwVar.ae());
            return true;
        }

        @Override // com.ss.android.socialbase.downloader.r.wq
        public boolean j(cw cwVar) {
            com.ss.android.socialbase.downloader.jy.j jVarJ = com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae());
            if (jVarJ.xt("notification_opt_2") != 1) {
                boolean zA = a(cwVar);
                if (jVarJ.j("disable_delete_dialog", 0) == 1) {
                    return true;
                }
                return zA;
            }
            if (cwVar.i() == -2) {
                DownloadHandlerService.d(ij5.getContext(), cwVar, com.ss.android.socialbase.appdownloader.a.L().d(), ae.xt(ij5.getContext()).g(cwVar.ae()));
            }
            return true;
        }

        @Override // com.ss.android.socialbase.downloader.r.wq
        public boolean xt(cw cwVar) {
            return false;
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            oi5.i("");
            if (oi5.c()) {
                com.ss.android.socialbase.downloader.downloader.cw.j(true);
            }
            if (com.ss.android.socialbase.downloader.jy.j.cw().j("disable_security_init", 1) == 1) {
                vc5.d(ij5.getContext());
            }
        }
    }

    sq4() {
    }

    @Override // defpackage.v95
    public v95 a(@NonNull v65 v65Var) {
        ij5.l(v65Var);
        return this;
    }

    @Override // defpackage.v95
    public v95 b(@NonNull cr4 cr4Var) {
        ij5.i(cr4Var);
        return this;
    }

    @Override // defpackage.v95
    public v95 c(@NonNull de5 de5Var) {
        ij5.q(de5Var);
        return this;
    }

    @Override // defpackage.v95
    public v95 d(gz4 gz4Var) {
        ij5.k(gz4Var);
        return this;
    }

    @Override // defpackage.v95
    public v95 e(tl tlVar) {
        if (tlVar.x() == null) {
            tlVar.j(new b());
        }
        tlVar.j(new oz4());
        ae.j(tlVar, true);
        return this;
    }

    @Override // defpackage.v95
    public v95 f(tq4 tq4Var) {
        com.ss.android.socialbase.appdownloader.a.L().r(tq4Var);
        return this;
    }

    @Override // defpackage.v95
    public v95 g(cf5 cf5Var) {
        ij5.r(cf5Var);
        return this;
    }

    @Override // defpackage.v95
    public v95 h(tb5 tb5Var) {
        ij5.p(tb5Var);
        return this;
    }

    @Override // defpackage.v95
    public v95 i(@NonNull aa5 aa5Var) {
        ij5.n(aa5Var);
        return this;
    }

    @Override // defpackage.v95
    public v95 j(String str) {
        ij5.o(str);
        return this;
    }

    @Override // defpackage.v95
    public v95 k(@NonNull xj5 xj5Var) {
        ij5.t(xj5Var);
        return this;
    }

    @Override // defpackage.v95
    public v95 l(@NonNull lj5 lj5Var) {
        ij5.s(lj5Var);
        return this;
    }

    @Override // defpackage.v95
    public v95 j(@NonNull el5 el5Var) {
        ij5.u(el5Var);
        j.j().j(new a(el5Var));
        return this;
    }

    @Override // defpackage.v95
    public void j() {
        if (!ij5.J()) {
            cz4.a().c("ttdownloader init error");
        }
        ij5.m(cz4.a());
        try {
            com.ss.android.socialbase.appdownloader.a.L().Z(ij5.F());
        } catch (Exception e) {
            vl.j(e);
        }
        com.ss.android.socialbase.appdownloader.a.L().A(k95.e());
        mc5.c().k(new c());
    }
}
