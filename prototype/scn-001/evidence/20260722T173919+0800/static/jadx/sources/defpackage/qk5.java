package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.baidu.mapapi.SDKInitializer;
import com.ss.android.socialbase.downloader.jy.j;
import defpackage.ez4;
import defpackage.ll5;
import defpackage.ma5;
import defpackage.tk5;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class qk5 implements kl5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f25603b = "qk5";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile qk5 f25604c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ze5 f25605a = ze5.f(ij5.getContext());

    class a implements tk5.b<Dialog> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f25606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f25607b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f25608c;
        final /* synthetic */ dz4 d;
        final /* synthetic */ al5 e;
        final /* synthetic */ w95 f;
        final /* synthetic */ eg5 g;
        final /* synthetic */ int h;
        final /* synthetic */ boolean i;
        final /* synthetic */ v75 j;

        a(Context context, String str, boolean z, dz4 dz4Var, al5 al5Var, w95 w95Var, eg5 eg5Var, int i, boolean z2, v75 v75Var) {
            this.f25606a = context;
            this.f25607b = str;
            this.f25608c = z;
            this.d = dz4Var;
            this.e = al5Var;
            this.f = w95Var;
            this.g = eg5Var;
            this.h = i;
            this.i = z2;
            this.j = v75Var;
        }

        @Override // tk5.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Dialog xt() {
            return qk5.this.n(this.f25606a, this.f25607b, this.f25608c, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
        }
    }

    class b implements ez4.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ dz4 f25609a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ al5 f25610b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ w95 f25611c;

        b(dz4 dz4Var, al5 al5Var, w95 w95Var) {
            this.f25609a = dz4Var;
            this.f25610b = al5Var;
            this.f25611c = w95Var;
        }

        @Override // ez4.c
        public void cw(DialogInterface dialogInterface) {
            u95.a().k("landing_download_dialog_cancel", this.f25609a, this.f25610b, this.f25611c);
        }

        @Override // ez4.c
        public void j(DialogInterface dialogInterface) {
            qk5.this.f25605a.k(this.f25609a.j(), this.f25609a.r(), 2, this.f25610b, this.f25611c);
            u95.a().k("landing_download_dialog_confirm", this.f25609a, this.f25610b, this.f25611c);
            dialogInterface.dismiss();
        }

        @Override // ez4.c
        public void xt(DialogInterface dialogInterface) {
            u95.a().k("landing_download_dialog_cancel", this.f25609a, this.f25610b, this.f25611c);
            dialogInterface.dismiss();
        }
    }

    class c implements tk5.b<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f25612a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Uri f25613b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ dz4 f25614c;
        final /* synthetic */ al5 d;
        final /* synthetic */ w95 e;
        final /* synthetic */ v75 f;

        c(Context context, Uri uri, dz4 dz4Var, al5 al5Var, w95 w95Var, v75 v75Var) {
            this.f25612a = context;
            this.f25613b = uri;
            this.f25614c = dz4Var;
            this.d = al5Var;
            this.e = w95Var;
            this.f = v75Var;
        }

        @Override // tk5.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean xt() {
            return Boolean.valueOf(qk5.this.q(this.f25612a, this.f25613b, this.f25614c, this.d, this.e, this.f));
        }
    }

    private qk5() {
    }

    public static al5 f() {
        return new ll5.a().g("landing_h5_download_ad_button").p("landing_h5_download_ad_button").m("click_start_detail").o("click_pause_detail").k("click_continue_detail").a("click_install_detail").n("click_open_detail").d("storage_deny_detail").e(1).i(false).r(true).c(false).j();
    }

    public static w95 i(boolean z) {
        ma5.a aVarL = new ma5.a().e(0).h(true).c(false).l(false);
        if (z) {
            aVarL.o(2);
        } else {
            aVarL.o(0);
        }
        return aVarL.i();
    }

    public static qk5 k() {
        if (f25604c == null) {
            synchronized (qk5.class) {
                if (f25604c == null) {
                    f25604c = new qk5();
                }
            }
        }
        return f25604c;
    }

    public static w95 o() {
        return i(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean q(Context context, Uri uri, dz4 dz4Var, al5 al5Var, w95 w95Var, v75 v75Var) {
        w95 w95VarI = w95Var;
        if (!y95.b(uri) || ij5.f().optInt("disable_market") == 1) {
            return false;
        }
        Context context2 = context == null ? ij5.getContext() : context;
        String strC = y95.c(uri);
        if (dz4Var == null) {
            return t65.c(context2, strC).getType() == 5;
        }
        if (!TextUtils.isEmpty(strC) && (dz4Var instanceof jz4)) {
            ((jz4) dz4Var).z(strC);
        }
        if (w95VarI != null) {
            w95VarI.j(2);
        } else if ((dz4Var instanceof jz4) && TextUtils.isEmpty(dz4Var.j())) {
            ((jz4) dz4Var).v(uri.toString());
            w95VarI = i(true);
        } else {
            w95VarI = dz4Var.j().startsWith("market") ? i(true) : o();
        }
        ti5 ti5Var = new ti5(dz4Var.r(), dz4Var, (al5) wa5.n(al5Var, f()), w95VarI);
        lc5.e().k(ti5Var.f26510b);
        lc5.e().j(ti5Var.f26509a, ti5Var.f26511c);
        lc5.e().i(ti5Var.f26509a, ti5Var.d);
        if (wa5.y(dz4Var) && j.cw().xt("app_link_opt") == 1 && i95.h(ti5Var)) {
            return true;
        }
        JSONObject jSONObject = new JSONObject();
        wa5.u(jSONObject, "market_url", uri.toString());
        wa5.u(jSONObject, "download_scene", 1);
        u95.a().x("market_click_open", jSONObject, ti5Var);
        yq4 yq4VarE = t65.e(context2, ti5Var, strC);
        String strQ = wa5.q(yq4VarE.b(), "open_market");
        if (yq4VarE.getType() == 5) {
            i95.d(strQ, jSONObject, ti5Var, true);
            return true;
        }
        if (yq4VarE.getType() != 6) {
            return true;
        }
        wa5.u(jSONObject, SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, Integer.valueOf(yq4VarE.a()));
        u95.a().x("market_open_failed", jSONObject, ti5Var);
        if (r65.g(dz4Var, v75Var)) {
            v75Var.j();
        }
        return false;
    }

    @Override // defpackage.kl5
    public Dialog a(Context context, String str, boolean z, @NonNull dz4 dz4Var, al5 al5Var, w95 w95Var, eg5 eg5Var, int i) {
        return g(context, str, z, dz4Var, al5Var, w95Var, eg5Var, i, false);
    }

    @Override // defpackage.kl5
    public Dialog b(Context context, String str, boolean z, @NonNull dz4 dz4Var, al5 al5Var, w95 w95Var, eg5 eg5Var, int i, v75 v75Var) {
        return h(context, str, z, dz4Var, al5Var, w95Var, eg5Var, i, false, v75Var);
    }

    @Override // defpackage.kl5
    public boolean c(Context context, Uri uri, dz4 dz4Var, al5 al5Var, w95 w95Var) {
        return d(context, uri, dz4Var, al5Var, w95Var, null);
    }

    @Override // defpackage.kl5
    public boolean d(Context context, Uri uri, dz4 dz4Var, al5 al5Var, w95 w95Var, v75 v75Var) {
        return ((Boolean) tk5.a(new c(context, uri, dz4Var, al5Var, w95Var, v75Var))).booleanValue();
    }

    @Override // defpackage.kl5
    public boolean e(Context context, long j, String str, eg5 eg5Var, int i) {
        ml5 ml5VarQ = lc5.e().q(j);
        if (ml5VarQ != null) {
            this.f25605a.h(context, i, eg5Var, ml5VarQ.h0());
            return true;
        }
        dz4 dz4VarC = lc5.e().c(j);
        if (dz4VarC == null) {
            return false;
        }
        this.f25605a.h(context, i, eg5Var, dz4VarC);
        return true;
    }

    public Dialog g(Context context, String str, boolean z, @NonNull dz4 dz4Var, al5 al5Var, w95 w95Var, eg5 eg5Var, int i, boolean z2) {
        return h(context, str, z, dz4Var, al5Var, w95Var, eg5Var, i, z2, null);
    }

    public Dialog h(Context context, String str, boolean z, @NonNull dz4 dz4Var, al5 al5Var, w95 w95Var, eg5 eg5Var, int i, boolean z2, v75 v75Var) {
        return (Dialog) tk5.a(new a(context, str, z, dz4Var, al5Var, w95Var, eg5Var, i, z2, v75Var));
    }

    public void l(long j, al5 al5Var, w95 w95Var) {
        dz4 dz4VarC = lc5.e().c(j);
        ml5 ml5VarQ = lc5.e().q(j);
        if (dz4VarC == null && ml5VarQ != null) {
            dz4VarC = ml5VarQ.h0();
        }
        if (dz4VarC == null) {
            return;
        }
        if (al5Var == null || w95Var == null || (al5Var instanceof br4) || (w95Var instanceof ed5)) {
            p(j);
        } else {
            al5Var.j(1);
            this.f25605a.k(dz4VarC.j(), j, 2, al5Var, w95Var);
        }
    }

    public Dialog n(Context context, String str, boolean z, dz4 dz4Var, al5 al5Var, w95 w95Var, eg5 eg5Var, int i, boolean z2, v75 v75Var) {
        if (j(dz4Var.r())) {
            if (z2) {
                l(dz4Var.r(), al5Var, w95Var);
            } else {
                p(dz4Var.r());
            }
            return null;
        }
        if (context == null || TextUtils.isEmpty(dz4Var.j())) {
            return null;
        }
        this.f25605a.h(context, i, eg5Var, dz4Var);
        al5 al5Var2 = (al5) wa5.n(al5Var, f());
        w95 w95Var2 = (w95) wa5.n(w95Var, o());
        al5Var2.j(1);
        if ((w95Var2.vl() && com.ss.android.downloadlib.addownload.compliance.c.a().f(dz4Var)) ? true : (ij5.f().optInt("disable_lp_dialog", 0) == 1) | z) {
            this.f25605a.m(dz4Var.j(), dz4Var.r(), 2, al5Var2, w95Var2, v75Var);
            return null;
        }
        bf5.d(f25603b, "tryStartDownload show dialog appName:" + dz4Var.j(), null);
        Dialog dialogXt = ij5.d().xt(new ez4.b(context).h(dz4Var.tl()).p("确认要下载此应用吗？").b("确认").l("取消").g(new b(dz4Var, al5Var2, w95Var2)).e(0).j());
        u95.a().k("landing_download_dialog_show", dz4Var, al5Var2, w95Var2);
        return dialogXt;
    }

    public void p(long j) {
        dz4 dz4VarC = lc5.e().c(j);
        ml5 ml5VarQ = lc5.e().q(j);
        if (dz4VarC == null && ml5VarQ != null) {
            dz4VarC = ml5VarQ.h0();
        }
        if (dz4VarC == null) {
            return;
        }
        al5 al5VarT = lc5.e().t(j);
        w95 w95VarA = lc5.e().a(j);
        if (al5VarT instanceof br4) {
            al5VarT = null;
        }
        if (w95VarA instanceof ed5) {
            w95VarA = null;
        }
        if (ml5VarQ == null) {
            if (al5VarT == null) {
                al5VarT = f();
            }
            if (w95VarA == null) {
                w95VarA = o();
            }
        } else {
            if (al5VarT == null) {
                al5VarT = new ll5.a().g(ml5VarQ.oq()).l(ml5VarQ.g()).c(ml5VarQ.jy()).i(false).m("click_start_detail").o("click_pause_detail").k("click_continue_detail").a("click_install_detail").d("storage_deny_detail").j();
            }
            if (w95VarA == null) {
                w95VarA = ml5VarQ.P0();
            }
        }
        al5 al5Var = al5VarT;
        al5Var.j(1);
        this.f25605a.k(dz4VarC.j(), j, 2, al5Var, w95VarA);
    }

    @Override // defpackage.kl5
    public boolean j(long j, int i) {
        dz4 dz4VarC = lc5.e().c(j);
        if (dz4VarC == null) {
            return false;
        }
        this.f25605a.j(dz4VarC.j(), i);
        return true;
    }

    @Override // defpackage.kl5
    public boolean j(long j) {
        return (lc5.e().c(j) == null && lc5.e().q(j) == null) ? false : true;
    }
}
