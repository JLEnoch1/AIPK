package defpackage;

import android.content.Context;
import android.os.Environment;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.ae.up;
import com.ss.android.socialbase.downloader.az.m;
import com.ss.android.socialbase.downloader.downloader.ae;
import com.ss.android.socialbase.downloader.notification.xt;
import com.ss.android.socialbase.downloader.r.j;
import defpackage.be5;
import defpackage.wj5;
import java.io.File;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class hh5 implements wj5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f21869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ti5 f21870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f21871c = false;
    private hi5 d;
    private e e;

    class a implements ej5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ej5 f21872a;

        a(ej5 ej5Var) {
            this.f21872a = ej5Var;
        }

        @Override // defpackage.ej5
        public void j() {
            this.f21872a.j();
        }

        @Override // defpackage.ej5
        public void j(String str) {
            ij5.d().j(1, ij5.getContext(), hh5.this.f21870b.f26510b, "您已禁止使用存储权限，请授权后再下载", null, 1);
            u95.a().t(hh5.this.f21869a, 1);
            this.f21872a.j(str);
        }
    }

    class c implements e {
        c() {
        }

        @Override // hh5.e
        public void j(cw cwVar) {
            u95.a().d(hh5.this.f21869a, 2, cwVar);
        }
    }

    static class d extends j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private wj5 f21877a;

        d(wj5 wj5Var) {
            this.f21877a = wj5Var;
        }

        private void a(cw cwVar, int i) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 3;
            messageObtain.obj = cwVar;
            messageObtain.arg1 = i;
            this.f21877a.sendMessage(messageObtain);
        }

        @Override // com.ss.android.socialbase.downloader.r.j, com.ss.android.socialbase.downloader.r.kt
        public void ae(cw cwVar) {
            a(cwVar, 11);
        }

        @Override // com.ss.android.socialbase.downloader.r.cw, com.ss.android.socialbase.downloader.r.a
        public void cw(cw cwVar) {
            a(cwVar, 4);
        }

        @Override // com.ss.android.socialbase.downloader.r.cw, com.ss.android.socialbase.downloader.r.a
        public void j(cw cwVar) {
            a(cwVar, 1);
        }

        @Override // com.ss.android.socialbase.downloader.r.cw, com.ss.android.socialbase.downloader.r.a
        public void m(cw cwVar) {
            a(cwVar, -4);
        }

        @Override // com.ss.android.socialbase.downloader.r.cw, com.ss.android.socialbase.downloader.r.a
        public void r(cw cwVar) {
            a(cwVar, -2);
        }

        @Override // com.ss.android.socialbase.downloader.r.cw, com.ss.android.socialbase.downloader.r.a
        public void up(cw cwVar) {
            a(cwVar, -3);
        }

        @Override // com.ss.android.socialbase.downloader.r.cw, com.ss.android.socialbase.downloader.r.a
        public void xt(cw cwVar) {
            a(cwVar, 2);
        }

        @Override // com.ss.android.socialbase.downloader.r.cw, com.ss.android.socialbase.downloader.r.a
        public void j(cw cwVar, com.ss.android.socialbase.downloader.up.j jVar) {
            a(cwVar, -1);
        }
    }

    public interface e {
        void j(cw cwVar);
    }

    public hh5(hi5 hi5Var) {
        this.d = hi5Var;
    }

    @NonNull
    public static List<ii5> A(Map<Integer, Object> map) {
        ArrayList arrayList = new ArrayList();
        if (map != null && !map.isEmpty()) {
            for (Object obj : map.values()) {
                if (obj instanceof ii5) {
                    arrayList.add((ii5) obj);
                } else {
                    if (obj instanceof SoftReference) {
                        SoftReference softReference = (SoftReference) obj;
                        if (softReference.get() instanceof ii5) {
                            arrayList.add((ii5) softReference.get());
                        }
                    }
                    if (obj instanceof WeakReference) {
                        WeakReference weakReference = (WeakReference) obj;
                        if (weakReference.get() instanceof ii5) {
                            arrayList.add((ii5) weakReference.get());
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private void C(ej5 ej5Var) {
        String str;
        if (be5.f("android.permission.WRITE_EXTERNAL_STORAGE")) {
            if (ej5Var != null) {
                ej5Var.j();
                return;
            }
            return;
        }
        if (wa5.v()) {
            str = "android.permission.READ_MEDIA_IMAGES";
            if (be5.f("android.permission.READ_MEDIA_IMAGES") || be5.f("android.permission.READ_MEDIA_AUDIO") || be5.f("android.permission.READ_MEDIA_VIDEO")) {
                if (ej5Var != null) {
                    ej5Var.j();
                    return;
                }
                return;
            }
        } else {
            str = "android.permission.READ_EXTERNAL_STORAGE";
        }
        be5.e(new String[]{str}, new b(ej5Var));
    }

    private boolean b() {
        return v() && x();
    }

    private up e(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return new up("clickid", new JSONObject(str).optString("clickid"));
        } catch (JSONException e2) {
            ij5.w().j(e2, "parseLogExtra Error");
            return null;
        }
    }

    private String f(com.ss.android.socialbase.downloader.jy.j jVar) {
        String strL;
        if (!TextUtils.isEmpty(this.f21870b.f26510b.az())) {
            return this.f21870b.f26510b.az();
        }
        cw cwVarJ = com.ss.android.socialbase.appdownloader.a.L().j(ij5.getContext(), this.f21870b.f26510b.j());
        boolean zF = !wa5.v() ? be5.f("android.permission.WRITE_EXTERNAL_STORAGE") : be5.f("android.permission.READ_MEDIA_IMAGES") || be5.f("android.permission.READ_MEDIA_AUDIO") || be5.f("android.permission.READ_MEDIA_VIDEO");
        String strZ = z();
        if (cwVarJ != null && !TextUtils.isEmpty(cwVarJ.qv())) {
            String strQv = cwVarJ.qv();
            if (zF || strQv.startsWith(Environment.getDataDirectory().getAbsolutePath())) {
                return strQv;
            }
            try {
                if (!TextUtils.isEmpty(strZ)) {
                    if (strQv.startsWith(strZ)) {
                        return strQv;
                    }
                }
            } catch (Exception e2) {
                vl.j(e2);
            }
            ae.xt(com.ss.android.socialbase.downloader.downloader.cw.nd()).xt(cwVarJ.ae());
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("ttdownloader_code", Integer.valueOf(zF ? 1 : 2));
        } catch (JSONException e3) {
            vl.j(e3);
        }
        u95.a().q("label_external_permission", jSONObject, this.f21870b);
        try {
            strL = wy4.L();
        } catch (Exception unused) {
            strL = null;
        }
        int i = ui5.i(jVar);
        if (i != 0) {
            if (i == 4 || (!zF && i == 2)) {
                File filesDir = ij5.getContext().getFilesDir();
                if (!filesDir.exists()) {
                    filesDir.mkdirs();
                }
                if (filesDir.exists()) {
                    return filesDir.getAbsolutePath();
                }
            } else if ((i == 3 || (!zF && i == 1)) && !TextUtils.isEmpty(strZ)) {
                return strZ;
            }
        }
        return strL;
    }

    @NonNull
    public static List<eg5> g(Map<Integer, Object> map) {
        ArrayList arrayList = new ArrayList();
        if (map != null && !map.isEmpty()) {
            for (Object obj : map.values()) {
                if (obj instanceof eg5) {
                    arrayList.add((eg5) obj);
                } else {
                    if (obj instanceof SoftReference) {
                        SoftReference softReference = (SoftReference) obj;
                        if (softReference.get() instanceof eg5) {
                            arrayList.add((eg5) softReference.get());
                        }
                    }
                    if (obj instanceof WeakReference) {
                        WeakReference weakReference = (WeakReference) obj;
                        if (weakReference.get() instanceof eg5) {
                            arrayList.add((eg5) weakReference.get());
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private boolean t() {
        return wa5.y(this.f21870b.f26510b) && r65.e(this.f21870b.d.j());
    }

    private boolean u(cw cwVar) {
        return cwVar != null && cwVar.i() == -3 && m.r(cwVar.qv(), cwVar.tl());
    }

    private boolean v() {
        dz4 dz4Var = this.f21870b.f26510b;
        return (dz4Var == null || TextUtils.isEmpty(dz4Var.s()) || TextUtils.isEmpty(this.f21870b.f26510b.j())) ? false : true;
    }

    private boolean x() {
        return this.f21870b.d.r();
    }

    private boolean y(cw cwVar) {
        return !wa5.y(this.f21870b.f26510b) && u(cwVar);
    }

    public void B(@Nullable cw cwVar) {
        e eVar = this.e;
        if (eVar != null) {
            eVar.j(cwVar);
            this.e = null;
        }
    }

    void a(cw cwVar) {
        if (!r65.f(this.f21870b.f26510b) || this.f21871c) {
            return;
        }
        u95.a().i("file_status", (cwVar == null || !wa5.L(cwVar.ws())) ? 2 : 1, this.f21870b);
        this.f21871c = true;
    }

    int c(Context context, com.ss.android.socialbase.downloader.r.a aVar) {
        ta5 ta5Var;
        up upVarE;
        if (context == null) {
            return 0;
        }
        Map<String, String> mapOq = this.f21870b.f26510b.oq();
        ArrayList arrayList = new ArrayList();
        if (ij5.f().optInt("enable_send_click_id_in_apk", 1) == 1 && !TextUtils.isEmpty(this.f21870b.f26510b.ch()) && (upVarE = e(this.f21870b.f26510b.ch())) != null) {
            arrayList.add(upVarE);
        }
        if (mapOq != null) {
            for (Map.Entry<String, String> entry : mapOq.entrySet()) {
                if (entry != null) {
                    arrayList.add(new up(entry.getKey(), entry.getValue()));
                }
            }
        }
        String strA = bg5.a(String.valueOf(this.f21870b.f26510b.r()), this.f21870b.f26510b.cw(), this.f21870b.f26510b.qv(), String.valueOf(this.f21870b.f26510b.la()));
        com.ss.android.socialbase.downloader.jy.j jVarX = ui5.x(this.f21870b.f26510b);
        JSONObject jSONObjectM = ui5.m(this.f21870b.f26510b);
        if (!this.f21870b.d.az()) {
            jSONObjectM = wa5.r(jSONObjectM);
            wa5.u(jSONObjectM, "ah_plans", new JSONArray());
        }
        int iEd = this.f21870b.f26510b.ed();
        if (this.f21870b.f26510b.x() || r65.k(this.f21870b.f26510b)) {
            iEd = 4;
        }
        String strF = f(jVarX);
        cw cwVarTl = ae.xt(ij5.getContext()).tl(com.ss.android.socialbase.downloader.downloader.cw.j(this.f21870b.f26510b.j(), strF));
        if (cwVarTl != null && 3 == this.f21870b.f26510b.la()) {
            cwVarTl.g(true);
        }
        sc5 sc5VarH = new sc5(context, this.f21870b.f26510b.j()).Q0(this.f21870b.f26510b.xt()).J(this.f21870b.f26510b.tl()).B0(strA).K(arrayList).M(this.f21870b.f26510b.vl()).o(this.f21870b.f26510b.jy()).P0(this.f21870b.f26510b.av()).n(strF).k0(this.f21870b.f26510b.a()).w0(this.f21870b.f26510b.up()).e0(this.f21870b.f26510b.n()).D(this.f21870b.f26510b.m()).E(aVar).G0(this.f21870b.f26510b.tj() || jVarX.j("need_independent_process", 0) == 1).G(this.f21870b.f26510b.wq()).R0(this.f21870b.f26510b.rn()).b(this.f21870b.f26510b.s()).n0(1000).A0(100).L(jSONObjectM).v(true).f0(true).O0(jVarX.j("retry_count", 5)).m(jVarX.j("backup_url_retry_count", 0)).f0(true).O(jVarX.j("need_head_connection", 0) == 1).p0(jVarX.j("need_https_to_http_retry", 0) == 1).x0(jVarX.j("need_chunk_downgrade_retry", 1) == 1).c(jVarX.j("need_retry_delay", 0) == 1).u(jVarX.cw("retry_delay_time_array")).l0(jVarX.j("need_reuse_runnable", 0) == 1).V(iEd).f(this.f21870b.f26510b.nd()).h(this.f21870b.f26510b.rh());
        if (TextUtils.isEmpty(this.f21870b.f26510b.g())) {
            sc5VarH.W("application/vnd.android.package-archive");
        } else {
            sc5VarH.W(this.f21870b.f26510b.g());
        }
        if (jVarX.j("notification_opt_2", 0) == 1) {
            sc5VarH.M(false);
            sc5VarH.R0(true);
        }
        if (jVarX.j("clear_space_use_disk_handler", 0) == 1) {
            ta5Var = new ta5();
            sc5VarH.F(ta5Var);
        } else {
            ta5Var = null;
        }
        dz4 dz4Var = this.f21870b.f26510b;
        if ((dz4Var instanceof jz4) && !TextUtils.isEmpty(((jz4) dz4Var).k())) {
            sc5VarH.o0(((jz4) this.f21870b.f26510b).k());
        }
        int iC = r65.c(this.f21870b, b(), sc5VarH);
        if (ta5Var != null) {
            ta5Var.b(iC);
        }
        return iC;
    }

    void h() {
        if (this.e == null) {
            this.e = new c();
        }
    }

    public void i(long j) {
        this.f21869a = j;
        ti5 ti5VarR = lc5.e().r(j);
        this.f21870b = ti5VarR;
        if (ti5VarR.b()) {
            cz4.a().c("setAdId ModelBox notValid");
        }
    }

    @Override // wj5.a
    public void j(Message message) {
    }

    void k(Message message, ji5 ji5Var, Map<Integer, Object> map) {
        e eVar;
        if (message == null || message.what != 3) {
            return;
        }
        cw cwVar = (cw) message.obj;
        int i = message.arg1;
        if (i != 1 && i != 6 && i == 2) {
            if (cwVar.fp()) {
                b65 b65VarC = b65.c();
                ti5 ti5Var = this.f21870b;
                b65VarC.k(ti5Var.f26510b, ti5Var.d, ti5Var.f26511c);
                cwVar.g(false);
            }
            u95.a().g(cwVar);
        }
        ji5Var.a(cwVar);
        zd5.c(ji5Var);
        int iF = wy4.f(cwVar.i());
        long jKa = cwVar.ka();
        int iUq = jKa > 0 ? (int) ((cwVar.uq() * 100) / jKa) : 0;
        if ((jKa > 0 || com.ss.android.socialbase.downloader.jy.j.cw().j("fix_click_start")) && (eVar = this.e) != null) {
            eVar.j(cwVar);
            this.e = null;
        }
        for (eg5 eg5Var : g(map)) {
            if (iF != 1) {
                if (iF == 2) {
                    eg5Var.onDownloadPaused(ji5Var, zd5.a(cwVar.ae(), iUq));
                } else if (iF == 3) {
                    if (cwVar.i() == -4) {
                        eg5Var.j();
                    } else if (cwVar.i() == -1) {
                        eg5Var.onDownloadFailed(ji5Var);
                    } else if (cwVar.i() == -3) {
                        if (wa5.y(this.f21870b.f26510b)) {
                            eg5Var.onInstalled(ji5Var);
                        } else {
                            eg5Var.onDownloadFinished(ji5Var);
                        }
                    }
                }
            } else if (cwVar.i() != 11) {
                eg5Var.onDownloadActive(ji5Var, zd5.a(cwVar.ae(), iUq));
            } else {
                Iterator<ii5> it = A(map).iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        }
    }

    public void l(cw cwVar) {
        this.f21871c = false;
        B(cwVar);
    }

    void m(cw cwVar, ji5 ji5Var, List<eg5> list, boolean z) {
        if (list.isEmpty()) {
            return;
        }
        if (cwVar == null || ji5Var == null) {
            Iterator<eg5> it = list.iterator();
            while (it.hasNext()) {
                it.next().j();
            }
            return;
        }
        try {
        } catch (Exception e2) {
            vl.j(e2);
        }
        int iUq = cwVar.ka() > 0 ? (int) ((cwVar.uq() * 100) / cwVar.ka()) : 0;
        int i = iUq >= 0 ? iUq : 0;
        ji5Var.a(cwVar);
        zd5.c(ji5Var);
        for (eg5 eg5Var : list) {
            switch (cwVar.i()) {
                case -4:
                case 0:
                    if (wa5.y(this.f21870b.f26510b)) {
                        ji5Var.f23089b = -3;
                        eg5Var.onInstalled(ji5Var);
                    } else {
                        eg5Var.j();
                    }
                    break;
                case -3:
                    if (z) {
                        eg5Var.onInstalled(ji5Var);
                    } else {
                        eg5Var.onDownloadFinished(ji5Var);
                    }
                    break;
                case -2:
                    eg5Var.onDownloadPaused(ji5Var, zd5.a(cwVar.ae(), i));
                    break;
                case -1:
                    eg5Var.onDownloadFailed(ji5Var);
                    break;
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 7:
                case 8:
                    eg5Var.onDownloadActive(ji5Var, zd5.a(cwVar.ae(), i));
                    break;
                case 11:
                    if (!(eg5Var instanceof ii5)) {
                        eg5Var.onDownloadActive(ji5Var, zd5.a(cwVar.ae(), i));
                    }
                    break;
            }
        }
    }

    void n(cw cwVar, boolean z) {
        if (this.f21870b.f26510b == null || cwVar == null || cwVar.ae() == 0) {
            return;
        }
        int i = cwVar.i();
        if (i == -1 || i == -4 || r65.f(this.f21870b.f26510b) || (z && bz4.c().b() && (i == -2 || i == -3))) {
            u95.a().c(this.f21869a, 2);
        }
        switch (i) {
            case -4:
            case -1:
                h();
                lc5 lc5VarE = lc5.e();
                ti5 ti5Var = this.f21870b;
                lc5VarE.m(new ml5(ti5Var.f26510b, ti5Var.f26511c, ti5Var.d, cwVar.ae()));
                break;
            case -3:
                if (!wa5.y(this.f21870b.f26510b)) {
                    u95.a().d(this.f21869a, 5, cwVar);
                    if (z && bz4.c().e() && !bz4.c().f(this.f21869a, this.f21870b.f26510b.ch())) {
                        u95.a().c(this.f21869a, 2);
                        break;
                    }
                } else {
                    cz4.a().f("SUCCESSED isInstalledApp");
                    break;
                }
                break;
            case -2:
                u95.a().d(this.f21869a, 4, cwVar);
                if (z && bz4.c().e() && !bz4.c().f(this.f21869a, this.f21870b.f26510b.ch())) {
                    u95.a().c(this.f21869a, 2);
                    break;
                }
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
            case 8:
                u95.a().d(this.f21869a, 3, cwVar);
                break;
        }
    }

    void o(@NonNull ej5 ej5Var) {
        if (!TextUtils.isEmpty(this.f21870b.f26510b.az())) {
            String strAz = this.f21870b.f26510b.az();
            if (strAz.startsWith(Environment.getDataDirectory().getAbsolutePath())) {
                ej5Var.j();
                return;
            }
            try {
                String parent = ij5.getContext().getExternalCacheDir().getParent();
                if (parent.endsWith("/cache")) {
                    parent = parent.substring(0, parent.indexOf("/cache"));
                }
                if (strAz.startsWith(parent)) {
                    ej5Var.j();
                    return;
                }
            } catch (Exception unused) {
            }
        }
        C(new a(ej5Var));
    }

    public boolean p(int i) {
        if (this.f21870b.d.xt() == 2 && i == 2) {
            return true;
        }
        return this.f21870b.d.xt() == 2 && i == 1 && ij5.f().optInt("disable_lp_if_market", 0) == 1;
    }

    public boolean q(int i, dz4 dz4Var) {
        return oi5.e() && p(i) && !wa5.y(dz4Var);
    }

    boolean r(Context context, int i, boolean z) {
        if (wa5.y(this.f21870b.f26510b)) {
            ml5 ml5VarQ = lc5.e().q(this.f21870b.f26509a);
            if (ml5VarQ != null) {
                xt.j().m(ml5VarQ.mi());
            }
            return i95.h(this.f21870b);
        }
        if (p(i) && !TextUtils.isEmpty(this.f21870b.f26510b.s()) && ij5.f().optInt("disable_market") != 1) {
            if (i95.i(this.f21870b, i)) {
                return true;
            }
            return this.d.q() && this.d.N(true);
        }
        if (!z || this.f21870b.d.xt() != 4 || this.d.S()) {
            return false;
        }
        this.d.n(true);
        return true;
    }

    boolean s(boolean z) {
        return !z && this.f21870b.d.xt() == 1;
    }

    boolean w(cw cwVar) {
        return t() || y(cwVar);
    }

    @Nullable
    public String z() {
        File externalFilesDir = ij5.getContext().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
        if (externalFilesDir == null) {
            return null;
        }
        if (!externalFilesDir.exists()) {
            externalFilesDir.mkdirs();
        }
        if (externalFilesDir.exists()) {
            return externalFilesDir.getAbsolutePath();
        }
        return null;
    }

    class b implements be5.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ej5 f21874a;

        b(ej5 ej5Var) {
            this.f21874a = ej5Var;
        }

        @Override // be5.a
        public void j() {
            ej5 ej5Var = this.f21874a;
            if (ej5Var != null) {
                ej5Var.j();
            }
        }

        @Override // be5.a
        public void j(String str) {
            ej5 ej5Var = this.f21874a;
            if (ej5Var != null) {
                ej5Var.j(str);
            }
        }
    }
}
