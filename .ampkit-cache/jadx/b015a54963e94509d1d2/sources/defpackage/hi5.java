package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.oq.r.xt;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.appdownloader.DownloadHandlerService;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.az.m;
import com.ss.android.socialbase.downloader.downloader.ae;
import com.ss.android.socialbase.downloader.downloader.r;
import defpackage.br4;
import defpackage.hh5;
import defpackage.wj5;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class hi5 implements wq4, wj5.a {
    private static final String u = "hi5";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final wj5 f21883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private hh5 f21884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private jf5 f21885c;
    private WeakReference<Context> d;
    private final Map<Integer, Object> e;
    private ji5 f;
    private cw g;
    private j h;
    private final com.ss.android.socialbase.downloader.r.a i;
    private boolean j;
    private long k;
    private String l;
    private long m;
    private dz4 n;
    private al5 o;
    private w95 p;
    private SoftReference<ly4> q;
    private boolean r;
    private final boolean s;
    private SoftReference<v75> t;

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator<eg5> it = hh5.g(hi5.this.e).iterator();
            while (it.hasNext()) {
                it.next().onInstalled(hi5.this.s());
            }
        }
    }

    class c implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f21889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f21890b;

        c(int i, int i2) {
            this.f21889a = i;
            this.f21890b = i2;
        }

        @Override // hi5.k
        public void j() {
            if (hi5.this.f21885c.o()) {
                return;
            }
            hi5 hi5Var = hi5.this;
            hi5Var.A(this.f21889a, this.f21890b, hi5Var.g);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ij5.d().j(13, ij5.getContext(), hi5.this.n, "已恢复下载", null, 0);
        }
    }

    class e implements lz4 {
        e() {
        }

        @Override // defpackage.lz4
        public void delete() {
            hi5.this.j(true);
        }
    }

    class f implements mh5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f21894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f21895b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ml5 f21896c;
        final /* synthetic */ int d;

        f(int i, boolean z, ml5 ml5Var, int i2) {
            this.f21894a = i;
            this.f21895b = z;
            this.f21896c = ml5Var;
            this.d = i2;
        }

        @Override // defpackage.mh5
        public void a(ml5 ml5Var) {
            if (hi5.this.g == null && com.ss.android.socialbase.downloader.jy.j.cw().j("fix_handle_pause")) {
                hi5.this.g = ae.xt(ij5.getContext()).tl(this.f21894a);
            }
            hi5.this.f21884b.n(hi5.this.g, this.f21895b);
            if (hi5.this.g != null && m.xt(ij5.getContext()) && hi5.this.g.qb()) {
                hi5.this.g.k();
                u95.a().l("cancel_pause_reserve_wifi_cancel_on_wifi", this.f21896c);
            } else {
                ye5.b().c(hi5.this.n, hi5.this.g);
                ml5Var.m0(System.currentTimeMillis());
                hi5 hi5Var = hi5.this;
                hi5Var.A(this.f21894a, this.d, hi5Var.g);
            }
        }
    }

    class g implements mh5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f21897a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f21898b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ml5 f21899c;
        final /* synthetic */ int d;

        g(int i, boolean z, ml5 ml5Var, int i2) {
            this.f21897a = i;
            this.f21898b = z;
            this.f21899c = ml5Var;
            this.d = i2;
        }

        @Override // defpackage.mh5
        public void a(ml5 ml5Var) {
            if (hi5.this.g == null && com.ss.android.socialbase.downloader.jy.j.cw().j("fix_handle_pause")) {
                hi5.this.g = ae.xt(ij5.getContext()).tl(this.f21897a);
            }
            hi5.this.f21884b.n(hi5.this.g, this.f21898b);
            if (hi5.this.g != null && m.xt(ij5.getContext()) && hi5.this.g.qb()) {
                hi5.this.g.k();
                u95.a().w("pause_reserve_wifi_cancel_on_wifi", this.f21899c);
            } else {
                ye5.b().c(hi5.this.n, hi5.this.g);
                ml5Var.m0(System.currentTimeMillis());
                hi5 hi5Var = hi5.this;
                hi5Var.A(this.f21897a, this.d, hi5Var.g);
            }
        }
    }

    class i implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f21902a;

        i(boolean z) {
            this.f21902a = z;
        }

        @Override // hi5.k
        public void j() {
            if (hi5.this.f21885c.o()) {
                return;
            }
            hi5.this.P(this.f21902a);
        }
    }

    private class j extends xt<String, Void, cw> {
        private j() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public cw doInBackground(String... strArr) {
            cw cwVarTl = null;
            if (strArr == null) {
                return null;
            }
            if (strArr.length > 0 && TextUtils.isEmpty(strArr[0])) {
                return null;
            }
            String str = (strArr.length < 3 || TextUtils.isEmpty(strArr[2])) ? "" : strArr[2];
            String str2 = strArr[0];
            if (hi5.this.n != null && !TextUtils.isEmpty(hi5.this.n.az())) {
                cwVarTl = !TextUtils.isEmpty(str) ? ae.xt(ij5.getContext()).tl(ae.xt(ij5.getContext()).j(str, hi5.this.n.az())) : ae.xt(ij5.getContext()).xt(str2, hi5.this.n.az());
            }
            return cwVarTl == null ? !TextUtils.isEmpty(str) ? com.ss.android.socialbase.appdownloader.a.L().j(ij5.getContext(), str) : com.ss.android.socialbase.appdownloader.a.L().j(ij5.getContext(), str2) : cwVarTl;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(cw cwVar) {
            super.onPostExecute(cwVar);
            if (isCancelled() || hi5.this.n == null) {
                return;
            }
            try {
                mz4 mz4VarM = wa5.m(hi5.this.n.s(), hi5.this.n.f(), hi5.this.n.v());
                nh5.a().b(hi5.this.n.f(), mz4VarM.c(), lc5.e().g(cwVar));
                boolean zB = mz4VarM.b();
                if (cwVar == null || cwVar.ae() == 0 || (!zB && ae.xt(ij5.getContext()).j(cwVar))) {
                    if (cwVar != null && ae.xt(ij5.getContext()).j(cwVar)) {
                        com.ss.android.socialbase.downloader.notification.xt.j().m(cwVar.ae());
                        hi5.this.g = null;
                    }
                    if (hi5.this.g != null) {
                        ae.xt(ij5.getContext()).qv(hi5.this.g.ae());
                        if (hi5.this.s) {
                            ae.xt(hi5.this.getContext()).j(hi5.this.g.ae(), hi5.this.i, false);
                        } else {
                            ae.xt(hi5.this.getContext()).j(hi5.this.g.ae(), hi5.this.i);
                        }
                    }
                    if (zB) {
                        hi5 hi5Var = hi5.this;
                        hi5Var.g = new cw.j(hi5Var.n.j()).j();
                        hi5.this.g.r(-3);
                        hi5.this.f21884b.m(hi5.this.g, hi5.this.s(), hh5.g(hi5.this.e), zB);
                    } else {
                        Iterator<eg5> it = hh5.g(hi5.this.e).iterator();
                        while (it.hasNext()) {
                            it.next().j();
                        }
                        hi5.this.g = null;
                    }
                } else {
                    ae.xt(ij5.getContext()).qv(cwVar.ae());
                    if (hi5.this.g == null || hi5.this.g.i() != -4) {
                        hi5.this.g = cwVar;
                        if (hi5.this.s) {
                            ae.xt(ij5.getContext()).j(hi5.this.g.ae(), hi5.this.i, false);
                        } else {
                            ae.xt(ij5.getContext()).j(hi5.this.g.ae(), hi5.this.i);
                        }
                    } else {
                        hi5.this.g = null;
                    }
                    hi5.this.f21884b.m(hi5.this.g, hi5.this.s(), hh5.g(hi5.this.e), zB);
                }
                hi5.this.f21884b.a(hi5.this.g);
            } catch (Exception e) {
                vl.j(e);
            }
        }

        /* synthetic */ j(hi5 hi5Var, a aVar) {
            this();
        }
    }

    interface k {
        void j();
    }

    interface l {
        void j(long j);
    }

    public hi5() {
        wj5 wj5Var = new wj5(Looper.getMainLooper(), this);
        this.f21883a = wj5Var;
        this.e = new ConcurrentHashMap();
        this.i = new hh5.d(wj5Var);
        this.m = -1L;
        this.n = null;
        this.o = null;
        this.p = null;
        this.f21884b = new hh5(this);
        this.f21885c = new jf5(wj5Var);
        this.s = com.ss.android.socialbase.downloader.jy.j.cw().j("ttdownloader_callback_twice");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(int i2, int i3, @NonNull cw cwVar) {
        if (!com.ss.android.socialbase.downloader.jy.j.cw().j("fix_click_start")) {
            com.ss.android.socialbase.appdownloader.a.L().s(ij5.getContext(), i2, i3);
        } else if (i3 == -3 || r.j().up(i2)) {
            com.ss.android.socialbase.appdownloader.a.L().s(ij5.getContext(), i2, i3);
        } else {
            E(false, false);
        }
    }

    private void B(cw cwVar) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 3;
        messageObtain.obj = cwVar;
        this.f21883a.sendMessage(messageObtain);
    }

    @NonNull
    private w95 F() {
        if (this.p == null) {
            this.p = new ed5();
        }
        return this.p;
    }

    private void I(boolean z) {
        dz4 dz4Var;
        w95 w95Var;
        w95 w95Var2;
        String str = u;
        bf5.d(str, "pBCD", null);
        if (l()) {
            ti5 ti5VarR = lc5.e().r(this.m);
            if (this.r) {
                if (!q()) {
                    E(z, true);
                    return;
                } else {
                    if (N(false) && (w95Var2 = ti5VarR.d) != null && w95Var2.jy()) {
                        E(z, true);
                        return;
                    }
                    return;
                }
            }
            if (this.n.x() && (w95Var = ti5VarR.d) != null && w95Var.vl() && ti5VarR.f26510b != null && com.ss.android.downloadlib.addownload.compliance.c.a().f(ti5VarR.f26510b) && com.ss.android.downloadlib.addownload.compliance.c.a().g(ti5VarR)) {
                return;
            }
            E(z, true);
            return;
        }
        bf5.d(str, "pBCD continue download, status:" + this.g.i(), null);
        cw cwVar = this.g;
        if (cwVar != null && (dz4Var = this.n) != null) {
            cwVar.r(dz4Var.jy());
        }
        int i2 = this.g.i();
        int iAe = this.g.ae();
        ml5 ml5VarG = lc5.e().g(this.g);
        if (i2 == -2 || i2 == -1) {
            this.f21884b.n(this.g, z);
            if (ml5VarG != null) {
                ml5VarG.C0(System.currentTimeMillis());
                ml5VarG.z(this.g.uq());
            }
            this.g.up(false);
            this.f21885c.k(new ti5(this.m, this.n, T(), F()));
            this.f21885c.g(iAe, this.g.uq(), this.g.ka(), new c(iAe, i2));
            if (i2 == -2 && ui5.k(ml5VarG).j("show_pause_continue_toast", 0) == 1) {
                b65.c().s().postDelayed(new d(), 500L);
                return;
            }
            return;
        }
        if (!qr4.d(i2)) {
            this.f21884b.n(this.g, z);
            A(iAe, i2, this.g);
        } else if (this.n.b()) {
            this.f21885c.n(true);
            gh5.c().l(lc5.e().q(this.m));
            if (ui5.k(ml5VarG).j("cancel_pause_optimise_switch", 0) == 1) {
                zf5.a().b(ml5VarG, i2, new f(iAe, z, ml5VarG, i2), new e());
            } else {
                af5.a().b(ml5VarG, i2, new g(iAe, z, ml5VarG, i2));
            }
        }
    }

    private void L() {
        SoftReference<ly4> softReference = this.q;
        if (softReference != null && softReference.get() != null) {
            this.q.get().onItemClick(this.n, T(), F());
            this.q = null;
        } else {
            ij5.K();
            getContext();
            F();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(boolean z) {
        Iterator<eg5> it = hh5.g(this.e).iterator();
        while (it.hasNext()) {
            it.next().onDownloadStart(this.n, F());
        }
        int iC = this.f21884b.c(ij5.getContext(), this.i);
        String str = u;
        bf5.d(str, "beginDown id:" + iC, null);
        if (iC == 0) {
            cw cwVarJ = new cw.j(this.n.j()).j();
            cwVarJ.r(-1);
            B(cwVarJ);
            u95.a().e(this.m, new com.ss.android.socialbase.downloader.up.j(2, "start download failed, id=0"));
            cz4.a().f("beginDown");
        } else if (this.g != null && !com.ss.android.socialbase.downloader.jy.j.cw().j("fix_click_start")) {
            this.f21884b.n(this.g, false);
        } else if (z) {
            this.f21884b.h();
        }
        if (this.f21884b.s(o())) {
            bf5.d(str, "beginDown IC id:" + iC, null);
            L();
        }
    }

    private void R(boolean z) {
        if (ui5.x(this.n).xt("notification_opt_2") == 1 && this.g != null) {
            com.ss.android.socialbase.downloader.notification.xt.j().m(this.g.ae());
        }
        I(z);
    }

    @NonNull
    private al5 T() {
        al5 al5Var = this.o;
        return al5Var == null ? new br4.b().g() : al5Var;
    }

    private void U() {
        String str = u;
        bf5.d(str, "pICD", null);
        if (this.f21884b.w(this.g)) {
            bf5.d(str, "pICD BC", null);
            I(false);
        } else {
            bf5.d(str, "pICD IC", null);
            L();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context getContext() {
        WeakReference<Context> weakReference = this.d;
        return (weakReference == null || weakReference.get() == null) ? ij5.getContext() : this.d.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(boolean z) {
        this.f21885c.k(new ti5(this.m, this.n, T(), F()));
        this.f21885c.g(0, 0L, 0L, new i(z));
    }

    private void k() {
        j jVar = this.h;
        if (jVar != null && jVar.getStatus() != AsyncTask.Status.FINISHED) {
            this.h.cancel(true);
        }
        this.h = new j(this, null);
        if (TextUtils.isEmpty(this.l)) {
            ql5.a(this.h, this.n.j(), this.n.s());
        } else {
            ql5.a(this.h, this.n.j(), this.n.s(), this.l);
        }
    }

    private boolean l() {
        if (!com.ss.android.socialbase.downloader.jy.j.cw().j("fix_click_start")) {
            cw cwVar = this.g;
            if (cwVar == null) {
                return true;
            }
            return !(cwVar.i() == -3 || ae.xt(ij5.getContext()).r(this.g.ae())) || this.g.i() == 0;
        }
        cw cwVar2 = this.g;
        if (cwVar2 == null) {
            return true;
        }
        if ((cwVar2.i() == -3 && this.g.uq() <= 0) || this.g.i() == 0 || this.g.i() == -4) {
            return true;
        }
        return m.j(this.g.i(), this.g.qv(), this.g.tl());
    }

    private boolean p(int i2) {
        if (!S()) {
            return false;
        }
        String strA = this.n.gq().a();
        int i3 = i2 != 1 ? i2 != 2 ? -1 : 4 : 5;
        dz4 dz4Var = this.n;
        if (dz4Var instanceof jz4) {
            ((jz4) dz4Var).e(3);
        }
        boolean zA = t65.a(ij5.getContext(), strA);
        if (zA) {
            u95.a().c(this.m, i2);
            Message messageObtain = Message.obtain();
            messageObtain.what = i3;
            messageObtain.obj = Long.valueOf(this.n.r());
            sy4.a().c(this, i3, this.n);
        } else {
            u95.a().f(this.m, false, 0);
        }
        return zA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ji5 s() {
        if (this.f == null) {
            this.f = new ji5();
        }
        return this.f;
    }

    public void E(boolean z, boolean z2) {
        if (z) {
            u95.a().c(this.m, 2);
        }
        if (wa5.v()) {
            if (!be5.f("android.permission.READ_MEDIA_IMAGES") && !be5.f("android.permission.READ_MEDIA_AUDIO") && !be5.f("android.permission.READ_MEDIA_VIDEO") && !F().ws()) {
                this.n.j(this.f21884b.z());
            }
        } else if (!be5.f("android.permission.WRITE_EXTERNAL_STORAGE") && !F().ws()) {
            this.n.j(this.f21884b.z());
        }
        if (ui5.c(this.n) != 0) {
            i(z2);
        } else {
            bf5.d(u, "pBCD not start", null);
            this.f21884b.o(new h(z2));
        }
    }

    public void H() {
        this.f21883a.post(new b());
    }

    public boolean N(boolean z) {
        SoftReference<v75> softReference = this.t;
        if (softReference == null || softReference.get() == null) {
            cz4.a().f("mDownloadButtonClickListener has recycled");
            return false;
        }
        try {
            if (z) {
                this.t.get().j();
            } else {
                this.t.get().j(true);
            }
            this.t = null;
            return true;
        } catch (Exception unused) {
            cz4.a().f("mDownloadButtonClickListener has recycled");
            return false;
        }
    }

    public boolean S() {
        return ij5.f().optInt("quick_app_enable_switch", 0) == 0 && this.n.gq() != null && !TextUtils.isEmpty(this.n.gq().a()) && sy4.e(this.g) && wa5.w(getContext(), new Intent("android.intent.action.VIEW", Uri.parse(this.n.gq().a())));
    }

    public void X(boolean z) {
        R(z);
    }

    @Override // defpackage.wq4
    public wq4 a(v75 v75Var) {
        if (v75Var == null) {
            this.t = null;
        } else {
            this.t = new SoftReference<>(v75Var);
        }
        return this;
    }

    @Override // defpackage.wq4
    public wq4 c(ly4 ly4Var) {
        if (ly4Var == null) {
            this.q = null;
        } else {
            this.q = new SoftReference<>(ly4Var);
        }
        return this;
    }

    public void h() {
        if (this.e.size() == 0) {
            return;
        }
        Iterator<eg5> it = hh5.g(this.e).iterator();
        while (it.hasNext()) {
            it.next().j();
        }
        cw cwVar = this.g;
        if (cwVar != null) {
            cwVar.r(-4);
        }
    }

    @Override // defpackage.wq4
    public void j() {
        this.j = true;
        lc5.e().j(this.m, T());
        lc5.e().i(this.m, F());
        this.f21884b.i(this.m);
        k();
        if (ij5.f().optInt("enable_empty_listener", 1) == 1 && this.e.get(Integer.MIN_VALUE) == null) {
            b(Integer.MIN_VALUE, new ba5());
        }
    }

    public void n(boolean z) {
        if (z) {
            u95.a().c(this.m, 1);
        }
        U();
    }

    public boolean o() {
        cw cwVar = this.g;
        return (cwVar == null || cwVar.i() == 0) ? false : true;
    }

    public boolean q() {
        SoftReference<v75> softReference = this.t;
        if (softReference == null) {
            return false;
        }
        return r65.g(this.n, softReference.get());
    }

    @Override // defpackage.wq4
    public void tl() {
        lc5.e().p(this.m);
    }

    @Override // defpackage.wq4
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public hi5 b(int i2, eg5 eg5Var) {
        if (eg5Var != null) {
            if (ij5.f().optInt("back_use_softref_listener") == 1) {
                this.e.put(Integer.valueOf(i2), eg5Var);
            } else if (ij5.f().optInt("use_weakref_listener") == 1) {
                this.e.put(Integer.valueOf(i2), new WeakReference(eg5Var));
            } else {
                this.e.put(Integer.valueOf(i2), new SoftReference(eg5Var));
            }
        }
        return this;
    }

    @Override // defpackage.wq4
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public hi5 xt(Context context) {
        if (context != null) {
            this.d = new WeakReference<>(context);
        }
        ij5.L(context);
        return this;
    }

    @Override // defpackage.wq4
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public hi5 d(dz4 dz4Var) {
        if (dz4Var != null) {
            if (dz4Var.x()) {
                if (dz4Var.r() <= 0 || TextUtils.isEmpty(dz4Var.ch())) {
                    cz4.a().c("setDownloadModel ad error");
                }
            } else if (dz4Var.r() == 0 && (dz4Var instanceof jz4)) {
                cz4.a().d(false, "setDownloadModel id=0");
                if (com.ss.android.socialbase.downloader.jy.j.cw().j("fix_model_id")) {
                    ((jz4) dz4Var).f(dz4Var.j().hashCode());
                }
            }
            lc5.e().k(dz4Var);
            this.m = dz4Var.r();
            this.n = dz4Var;
            if (r65.f(dz4Var)) {
                ((jz4) dz4Var).G(3L);
                ml5 ml5VarQ = lc5.e().q(this.m);
                if (ml5VarQ != null && ml5VarQ.vl() != 3) {
                    ml5VarQ.H0(3L);
                    a65.c().f(ml5VarQ);
                }
            }
        }
        return this;
    }

    @Override // defpackage.wq4
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public hi5 f(w95 w95Var) {
        JSONObject jSONObjectH;
        this.p = w95Var;
        if (ui5.x(this.n).xt("force_auto_open") == 1) {
            F().xt(1);
        }
        if (com.ss.android.socialbase.downloader.jy.j.cw().j("fix_show_dialog") && (jSONObjectH = this.n.h()) != null && jSONObjectH.optInt("subprocess") > 0) {
            F().xt(false);
        }
        lc5.e().i(this.m, F());
        return this;
    }

    @Override // defpackage.wq4
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public hi5 e(al5 al5Var) {
        this.o = al5Var;
        this.r = T().qv() == 0;
        lc5.e().j(this.m, T());
        return this;
    }

    class h implements ej5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f21900a;

        h(boolean z) {
            this.f21900a = z;
        }

        @Override // defpackage.ej5
        public void j() {
            bf5.d(hi5.u, "pBCD start download", null);
            hi5.this.i(this.f21900a);
        }

        @Override // defpackage.ej5
        public void j(String str) {
            bf5.d(hi5.u, "pBCD onDenied", null);
        }
    }

    @Override // defpackage.wq4
    public long r() {
        return this.k;
    }

    @Override // defpackage.wq4
    public boolean xt() {
        return this.j;
    }

    @Override // defpackage.wq4
    public void xt(int i2) {
        if (i2 != 1 && i2 != 2) {
            throw new IllegalArgumentException("error actionType");
        }
        this.f21884b.i(this.m);
        if (!lc5.e().r(this.m).a()) {
            cz4.a().c("handleDownload ModelBox !isStrictValid");
        }
        if (this.f21884b.q(i2, this.n)) {
            jc5.b().j(this.f21884b.f21870b, new a(i2));
            return;
        }
        if (this.f21884b.r(getContext(), i2, this.r)) {
            return;
        }
        boolean zP = p(i2);
        if (i2 == 1) {
            if (zP) {
                return;
            }
            bf5.d(u, "handleDownload id:" + this.m + ",pIC:", null);
            n(true);
            return;
        }
        if (i2 == 2 && !zP) {
            bf5.d(u, "handleDownload id:" + this.m + ",pBC:", null);
            X(true);
        }
    }

    @Override // defpackage.wq4
    public boolean j(int i2) {
        if (i2 == 0) {
            this.e.clear();
        } else {
            this.e.remove(Integer.valueOf(i2));
        }
        if (this.e.isEmpty()) {
            this.j = false;
            this.k = System.currentTimeMillis();
            if (this.g != null) {
                ae.xt(ij5.getContext()).qv(this.g.ae());
            }
            j jVar = this.h;
            if (jVar != null && jVar.getStatus() != AsyncTask.Status.FINISHED) {
                this.h.cancel(true);
            }
            this.f21884b.l(this.g);
            String str = u;
            StringBuilder sb = new StringBuilder("onUnbind removeCallbacksAndMessages, downloadUrl:");
            cw cwVar = this.g;
            sb.append(cwVar == null ? "" : cwVar.oq());
            bf5.d(str, sb.toString(), null);
            this.f21883a.removeCallbacksAndMessages(null);
            this.f = null;
            this.g = null;
            return true;
        }
        if (this.e.size() == 1 && this.e.containsKey(Integer.MIN_VALUE)) {
            this.f21884b.B(this.g);
        }
        return false;
    }

    class a implements lh5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f21886a;

        a(int i) {
            this.f21886a = i;
        }

        @Override // defpackage.lh5
        public void j(String str) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("download_miui_new_market", 1);
                jSONObject.putOpt("download_miui_market_deeplink", str);
                if (fh5.B(hi5.this.getContext(), hi5.this.f21884b.f21870b, str, jSONObject, true, this.f21886a)) {
                    jSONObject.putOpt("download_miui_jump_market_success", 1);
                    jc5.b().d(0, hi5.this.f21884b.f21870b, jSONObject);
                    return;
                }
                jSONObject.putOpt("download_miui_jump_market_success", 0);
                jc5.b().d(1, hi5.this.f21884b.f21870b, jSONObject);
                int i = this.f21886a;
                if (i == 1) {
                    com.ss.android.socialbase.downloader.m.j.j(hi5.u, "miui new rollback fail: handleDownload id:" + hi5.this.m + ",tryPerformButtonClick:", null);
                    hi5.this.n(true);
                    return;
                }
                if (i != 2) {
                    return;
                }
                com.ss.android.socialbase.downloader.m.j.j(hi5.u, "miui new rollback fail: handleDownload id:" + hi5.this.m + ",tryPerformButtonClick:", null);
                hi5.this.X(true);
            } catch (Exception e) {
                cz4.a().j(e, "generate miui new market param error");
            }
        }

        @Override // defpackage.lh5
        public void j() {
            int i = this.f21886a;
            if (i == 1) {
                com.ss.android.socialbase.downloader.m.j.j(hi5.u, "miui new get miui deeplink fail: handleDownload id:" + hi5.this.m + ",tryPerformButtonClick:", null);
                hi5.this.n(true);
                return;
            }
            if (i != 2) {
                return;
            }
            com.ss.android.socialbase.downloader.m.j.j(hi5.u, "miui new get miui deeplink fail: handleDownload id:" + hi5.this.m + ",tryPerformButtonClick:", null);
            hi5.this.X(true);
        }
    }

    @Override // defpackage.wq4
    public void j(boolean z) {
        if (this.g != null) {
            if (z) {
                mi5 mi5VarD = com.ss.android.socialbase.appdownloader.a.L().d();
                if (mi5VarD != null) {
                    mi5VarD.j(this.g);
                }
                ae.xt(com.ss.android.socialbase.downloader.downloader.cw.nd()).j(this.g.ae(), true);
                return;
            }
            Intent intent = new Intent(ij5.getContext(), (Class<?>) DownloadHandlerService.class);
            intent.setAction("android.ss.intent.action.DOWNLOAD_DELETE");
            intent.putExtra("extra_click_download_ids", this.g.ae());
            ij5.getContext().startService(intent);
        }
    }

    @Override // defpackage.wq4
    public wq4 j(long j2) {
        if (j2 != 0) {
            dz4 dz4VarC = lc5.e().c(j2);
            if (dz4VarC != null) {
                this.n = dz4VarC;
                this.m = j2;
                this.f21884b.i(j2);
            }
        } else {
            cz4.a().d(false, "setModelId");
        }
        return this;
    }

    @Override // wj5.a
    public void j(Message message) {
        if (message != null && this.j && message.what == 3) {
            this.g = (cw) message.obj;
            this.f21884b.k(message, s(), this.e);
        }
    }

    @Override // defpackage.wq4
    public wq4 j(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.l = str;
        }
        return this;
    }
}
