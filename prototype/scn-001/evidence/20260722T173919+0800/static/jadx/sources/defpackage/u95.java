package defpackage;

import android.os.Build;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.az.m;
import com.ss.android.socialbase.downloader.up.j;
import defpackage.of5;
import org.json.JSONException;
import org.json.JSONObject;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes5.dex */
public class u95 {

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static u95 f26732a = new u95();
    }

    public static u95 a() {
        return b.f26732a;
    }

    private JSONObject b(na5 na5Var) {
        JSONObject jSONObject = new JSONObject();
        try {
            wa5.s(na5Var.ae(), jSONObject);
            wa5.s(na5Var.av(), jSONObject);
            jSONObject.putOpt("download_url", na5Var.j());
            jSONObject.putOpt("package_name", na5Var.up());
            jSONObject.putOpt("android_int", Integer.valueOf(Build.VERSION.SDK_INT));
            jSONObject.putOpt("rom_name", oi5.q());
            jSONObject.putOpt("rom_version", oi5.f());
            jSONObject.putOpt("ttdownloader", 1);
            jSONObject.putOpt("funnel_type", Integer.valueOf(na5Var.tl()));
            if (na5Var.tl() == 2) {
                cd5.g(jSONObject, na5Var);
            }
            if (oi5.b()) {
                cd5.d(jSONObject);
            }
        } catch (Exception e) {
            ij5.w().j(e, "getBaseJson");
        }
        return jSONObject;
    }

    private void n(String str, String str2, JSONObject jSONObject, long j, int i, na5 na5Var) {
        if (na5Var == null) {
            cz4.a().c("onEvent data null");
            return;
        }
        if ((na5Var instanceof ti5) && ((ti5) na5Var).b()) {
            cz4.a().c("onEvent ModelBox notValid");
            return;
        }
        try {
            of5.a aVarE = new of5.a().k(wa5.q(str, na5Var.oq(), "embeded_ad")).B(str2).D(na5Var.cw()).i(na5Var.xt()).e(na5Var.r());
            if (j <= 0) {
                j = na5Var.vl();
            }
            of5.a aVarJ = aVarE.A(j).t(na5Var.g()).l(na5Var.ws()).m(wa5.t(b(na5Var), jSONObject)).C(na5Var.qv()).j(na5Var.az());
            if (i <= 0) {
                i = 2;
            }
            s(aVarJ.h(i).n(na5Var.jy()).o());
        } catch (Exception e) {
            cz4.a().j(e, "onEvent");
        }
    }

    private void s(of5 of5Var) {
        if (ij5.h() == null) {
            return;
        }
        if (of5Var.f()) {
            ij5.h().j(of5Var);
        } else {
            ij5.h().xt(of5Var);
        }
    }

    public void c(long j, int i) {
        ti5 ti5VarR = lc5.e().r(j);
        if (ti5VarR.b()) {
            cz4.a().c("sendClickEvent ModelBox notValid");
            return;
        }
        if (ti5VarR.f26511c.vl()) {
            int i2 = 1;
            al5 al5Var = ti5VarR.f26511c;
            String strCw = i == 1 ? al5Var.cw() : al5Var.xt();
            String strQ = wa5.q(ti5VarR.f26511c.r(), AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_CLICK);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("download_click_type", Integer.valueOf(i));
                jSONObject.putOpt("permission_notification", Integer.valueOf(if5.e() ? 1 : 2));
                if (!m.cw(ij5.getContext())) {
                    i2 = 2;
                }
                jSONObject.putOpt("network_available", Integer.valueOf(i2));
            } catch (JSONException e) {
                vl.j(e);
            }
            o(strCw, strQ, jSONObject, ti5VarR);
            if (!AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_CLICK.equals(strQ) || ti5VarR.f26510b == null) {
                return;
            }
            bz4.c().d(j, ti5VarR.f26510b.ch());
        }
    }

    public void d(long j, int i, cw cwVar) {
        String strQ;
        ti5 ti5VarR = lc5.e().r(j);
        if (ti5VarR.b()) {
            cz4.a().c("sendEvent ModelBox notValid");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        wa5.u(jSONObject, "download_scene", Integer.valueOf(ti5VarR.kt()));
        if (i == 1) {
            strQ = wa5.q(ti5VarR.f26511c.g(), "storage_deny");
        } else if (i == 2) {
            strQ = wa5.q(ti5VarR.f26511c.up(), "click_start");
            cd5.c(cwVar, jSONObject);
        } else if (i == 3) {
            strQ = wa5.q(ti5VarR.f26511c.m(), "click_pause");
            cd5.h(cwVar, jSONObject);
        } else if (i == 4) {
            strQ = wa5.q(ti5VarR.f26511c.ae(), "click_continue");
            cd5.a(cwVar, jSONObject);
        } else if (i != 5) {
            strQ = null;
        } else {
            if (cwVar != null) {
                try {
                    cd5.e(jSONObject, cwVar.ae());
                    k95.w(jSONObject, cwVar);
                } catch (Throwable unused) {
                }
            }
            strQ = wa5.q(ti5VarR.f26511c.tl(), "click_install");
        }
        n(null, strQ, jSONObject, 0L, 1, ti5VarR);
    }

    public void e(long j, j jVar) {
        ti5 ti5VarR = lc5.e().r(j);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("download_time", 0);
            if (jVar != null) {
                jSONObject.putOpt("fail_status", Integer.valueOf(jVar.j()));
                jSONObject.putOpt("fail_msg", jVar.xt());
            }
        } catch (JSONException e) {
            vl.j(e);
        }
        x("download_failed", jSONObject, ti5VarR);
    }

    public void f(long j, boolean z, int i) {
        ti5 ti5VarR = lc5.e().r(j);
        if (ti5VarR.b()) {
            cz4.a().c("sendQuickAppEvent ModelBox notValid");
            return;
        }
        if (ti5VarR.f26510b.gq() == null) {
            return;
        }
        dz4 dz4Var = ti5VarR.f26510b;
        if (dz4Var instanceof jz4) {
            ((jz4) dz4Var).e(3);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("download_click_type", Integer.valueOf(i));
        } catch (JSONException e) {
            vl.j(e);
        }
        x(z ? "deeplink_quickapp_success" : "deeplink_quickapp_failed", jSONObject, ti5VarR);
    }

    public void g(cw cwVar) {
        ml5 ml5VarG = lc5.e().g(cwVar);
        if (ml5VarG == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            cd5.a(cwVar, jSONObject);
            ml5VarG.J(System.currentTimeMillis());
            o(ml5VarG.oq(), "download_resume", jSONObject, ml5VarG);
            a65.c().f(ml5VarG);
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    public void h(cw cwVar, j jVar) {
        ml5 ml5VarG;
        if (cwVar == null || (ml5VarG = lc5.e().g(cwVar)) == null || ml5VarG.N.get()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            k95.f(jSONObject, cwVar);
            jSONObject.putOpt("fail_status", Integer.valueOf(ml5VarG.T()));
            jSONObject.putOpt("fail_msg", ml5VarG.C());
            jSONObject.put("download_failed_times", ml5VarG.T0());
            if (cwVar.ka() > 0) {
                jSONObject.put("download_percent", cwVar.uq() / cwVar.ka());
            }
            jSONObject.put("download_status", cwVar.v());
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (ml5VarG.Q0() > 0) {
                jSONObject.put("time_from_start_download", jCurrentTimeMillis - ml5VarG.Q0());
            }
            if (ml5VarG.S() > 0) {
                jSONObject.put("time_from_download_resume", jCurrentTimeMillis - ml5VarG.S());
            }
            int i = 1;
            jSONObject.put("is_update_download", ml5VarG.i0() ? 1 : 2);
            jSONObject.put("can_show_notification", if5.e() ? 1 : 2);
            if (!ml5VarG.O.get()) {
                i = 2;
            }
            jSONObject.put("has_send_download_failed_finally", i);
        } catch (JSONException e) {
            vl.j(e);
        }
        o(ml5VarG.oq(), "download_cancel", jSONObject, ml5VarG);
    }

    public void i(String str, int i, ti5 ti5Var) {
        n(null, str, null, i, 0, ti5Var);
    }

    public void j(String str, long j) {
        p(str, null, j);
    }

    public void k(String str, @NonNull dz4 dz4Var, @NonNull al5 al5Var, @NonNull w95 w95Var) {
        w(str, new ti5(dz4Var.r(), dz4Var, al5Var, w95Var));
    }

    public void l(String str, na5 na5Var) {
        q(str, null, na5Var);
    }

    public void m(String str, String str2, na5 na5Var) {
        o(str, str2, null, na5Var);
    }

    public void o(String str, String str2, JSONObject jSONObject, na5 na5Var) {
        n(str, str2, jSONObject, 0L, 0, na5Var);
    }

    public void p(String str, JSONObject jSONObject, long j) {
        na5 na5VarQ = lc5.e().q(j);
        if (na5VarQ != null) {
            q(str, jSONObject, na5VarQ);
            return;
        }
        ti5 ti5VarR = lc5.e().r(j);
        if (ti5VarR.b()) {
            cz4.a().c("sendUnityEvent ModelBox notValid");
        } else {
            q(str, jSONObject, ti5VarR);
        }
    }

    public void q(String str, JSONObject jSONObject, na5 na5Var) {
        JSONObject jSONObject2 = new JSONObject();
        wa5.u(jSONObject2, "unity_label", str);
        o("embeded_ad", "ttdownloader_unity", wa5.s(jSONObject, jSONObject2), na5Var);
    }

    public void r(JSONObject jSONObject, @NonNull ml5 ml5Var) {
        o(ml5Var.oq(), "install_finish", jSONObject, ml5Var);
    }

    public void t(long j, int i) {
        d(j, i, null);
    }

    public void u(cw cwVar, j jVar) {
        if (cwVar == null) {
            return;
        }
        ml5 ml5VarG = lc5.e().g(cwVar);
        if (ml5VarG == null) {
            cz4.a().c("sendDownloadFailedEvent nativeModel null");
            return;
        }
        if (ml5VarG.N.get()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            cd5.a(cwVar, jSONObject);
            k95.f(jSONObject, cwVar);
            if (jVar != null) {
                jSONObject.putOpt("fail_status", Integer.valueOf(jVar.j()));
                jSONObject.putOpt("fail_msg", jVar.xt());
                ml5VarG.p0(jVar.j());
                ml5VarG.K(jVar.xt());
            }
            ml5VarG.n();
            jSONObject.put("download_failed_times", ml5VarG.T0());
            if (cwVar.ka() > 0) {
                jSONObject.put("download_percent", cwVar.uq() / cwVar.ka());
            }
            int i = 1;
            jSONObject.put("has_send_download_failed_finally", ml5VarG.O.get() ? 1 : 2);
            cd5.f(ml5VarG, jSONObject);
            if (!ml5VarG.i0()) {
                i = 2;
            }
            jSONObject.put("is_update_download", i);
        } catch (JSONException e) {
            vl.j(e);
        }
        o(ml5VarG.oq(), "download_failed", jSONObject, ml5VarG);
        a65.c().f(ml5VarG);
    }

    public void v(String str, long j) {
        ml5 ml5VarQ = lc5.e().q(j);
        if (ml5VarQ != null) {
            w(str, ml5VarQ);
        } else {
            w(str, lc5.e().r(j));
        }
    }

    public void w(String str, na5 na5Var) {
        m(null, str, na5Var);
    }

    public void x(String str, JSONObject jSONObject, na5 na5Var) {
        o(null, str, jSONObject, na5Var);
    }

    private u95() {
    }
}
