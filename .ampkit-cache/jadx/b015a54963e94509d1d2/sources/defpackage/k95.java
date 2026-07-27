package defpackage;

import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.baidu.mapapi.SDKInitializer;
import com.bykv.vk.component.ttvideo.LiveConfigKey;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.ats.cw;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import com.ss.android.socialbase.downloader.az.m;
import com.ss.android.socialbase.downloader.downloader.ae;
import com.ss.android.socialbase.downloader.j.j;
import com.ss.android.socialbase.downloader.notification.xt;
import com.ss.android.socialbase.downloader.r.uf;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.ag5;
import defpackage.uk5;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class k95 implements uk5.c, j.InterfaceC0618j, uf, la5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f23280c = "k95";
    private static volatile k95 d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f23281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f f23282b;

    class a implements ar4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ml5 f23283a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f23284b;

        a(ml5 ml5Var, String str) {
            this.f23283a = ml5Var;
            this.f23284b = str;
        }

        @Override // defpackage.ar4
        public void j(boolean z) {
            com.ss.android.socialbase.downloader.m.j.xt(k95.f23280c, "appBackForeground->".concat(String.valueOf(z)));
            if (!z) {
                if (i95.g(this.f23284b, this.f23283a) || this.f23283a.l() != 4) {
                    return;
                }
                d95.b().f(this.f23283a);
                return;
            }
            if (!(ic5.b(this.f23283a) ? i95.g(this.f23284b, this.f23283a) : false) && ic5.i(this.f23283a) && this.f23283a.l() == 4) {
                d95.b().f(this.f23283a);
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f23286a;

        b(long j) {
            this.f23286a = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            k95.e().h(this.f23286a);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f23288a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ml5 f23289b;

        c(String str, ml5 ml5Var) {
            this.f23288a = str;
            this.f23289b = ml5Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strC = f95.c(this.f23288a);
            if (TextUtils.isEmpty(strC)) {
                return;
            }
            cw.j(ij5.getContext(), "sp_ttdownloader_md5", 0).edit().putString(String.valueOf(this.f23289b.xt()), strC).apply();
        }
    }

    class d implements dg5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.ss.android.socialbase.downloader.ae.cw f23291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f23292b;

        d(com.ss.android.socialbase.downloader.ae.cw cwVar, JSONObject jSONObject) {
            this.f23291a = cwVar;
            this.f23292b = jSONObject;
        }

        @Override // defpackage.dg5
        public void j(boolean z) {
            if (!z) {
                Intent intent = (Intent) this.f23291a.vm().get("intent");
                if (intent != null) {
                    this.f23291a.vm().remove("intent");
                    wy4.j(ij5.getContext(), intent);
                    wa5.u(this.f23292b, LiveConfigKey.BACKUP, 1);
                } else {
                    wa5.u(this.f23292b, LiveConfigKey.BACKUP, 2);
                }
            }
            ml5 ml5VarG = lc5.e().g(this.f23291a);
            if (ml5VarG != null) {
                u95.a().q(z ? "installer_delay_success" : "installer_delay_failed", this.f23292b, ml5VarG);
            } else {
                cz4.a().f("ah nativeModel=null");
            }
            if (z) {
                ij5.C();
                ij5.getContext();
            }
        }
    }

    @WorkerThread
    private class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f23294a;

        public e(int i) {
            this.f23294a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                lc5.e().v();
                ConcurrentHashMap<Long, ml5> concurrentHashMapB = lc5.e().b();
                if (concurrentHashMapB == null || concurrentHashMapB.isEmpty()) {
                    return;
                }
                k95.this.q(concurrentHashMapB, this.f23294a);
            } catch (Exception e) {
                vl.j(e);
            }
        }
    }

    private static class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f23296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f23297b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f23298c;
        private int d;
        private long e;

        /* synthetic */ f(long j, int i, long j2, int i2, a aVar) {
            this(j, i, j2, i2);
        }

        private int a(boolean z, ml5 ml5Var, com.ss.android.socialbase.downloader.ae.cw cwVar, boolean z2, JSONObject jSONObject) {
            com.ss.android.socialbase.downloader.jy.j jVarJ = com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae());
            int i = 1;
            if (jVarJ.j("install_failed_check_ttmd5", 1) == 1) {
                int iLo = cwVar.lo();
                try {
                    jSONObject.put("ttmd5_status", iLo);
                } catch (Throwable unused) {
                }
                if (!m.j(iLo)) {
                    return 2005;
                }
            }
            int i2 = this.d;
            if (i2 != 2000) {
                return i2;
            }
            if (jVarJ.j("install_failed_check_signature", 1) == 1 && wa5.F(ij5.getContext(), ml5Var.up())) {
                if (!wa5.A(wa5.e(ij5.getContext(), cwVar.ws()), wa5.E(ij5.getContext(), ml5Var.up()))) {
                    return 2006;
                }
            }
            if (!z) {
                return 2002;
            }
            long j = this.e;
            long j2 = this.f23298c;
            if (j <= j2) {
                return 2000;
            }
            try {
                jSONObject.put("install_time", j - j2);
                if (ml5Var.g0() <= this.f23298c) {
                    i = 0;
                }
                jSONObject.put("install_again", i);
            } catch (Throwable unused2) {
            }
            return !z2 ? 2003 : 2004;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d() {
            this.e = System.currentTimeMillis();
        }

        /* JADX WARN: Can't wrap try/catch for region: R(21:12|(1:19)(20:16|(0)|21|52|22|23|54|24|(1:26)|27|(1:29)(1:30)|31|(1:34)|35|(1:37)(1:38)|39|(1:41)|42|49|50)|20|21|52|22|23|54|24|(0)|27|(0)(0)|31|(1:34)|35|(0)(0)|39|(0)|42|49|50) */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00ee, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00f0, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00f1, code lost:
        
            r3 = r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00f3, code lost:
        
            com.bytedance.sdk.component.utils.vl.j(r0);
         */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00ad A[Catch: Exception -> 0x00ee, TryCatch #1 {Exception -> 0x00ee, blocks: (B:24:0x008c, B:26:0x00ad, B:31:0x00bf, B:34:0x00cc, B:39:0x00da, B:42:0x00ea), top: B:54:0x008c }] */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00bc  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00be  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00d7  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00d9  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00e9  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        boolean c() {
            com.ss.android.socialbase.downloader.ae.cw cwVarTl;
            double d;
            JSONObject jSONObject;
            ml5 ml5VarQ = lc5.e().q(this.f23296a);
            boolean z = false;
            if (ml5VarQ == null || wa5.M(ml5VarQ) || ml5VarQ.N.get() || (cwVarTl = ae.xt(ij5.getContext()).tl(ml5VarQ.mi())) == null) {
                return false;
            }
            long jZ = ml5VarQ.Z();
            long jH = wa5.h(Environment.getDataDirectory());
            long jMin = Math.min(524288000L, jH / 10);
            long jKa = cwVarTl.ka();
            double d2 = jKa;
            double d3 = jMin + (2.5d * d2);
            if (jZ > -1 && jKa > -1) {
                d = d2;
                if (jZ >= d3) {
                }
                boolean zN = uk5.n(ij5.getContext());
                JSONObject jSONObject2 = new JSONObject();
                int iA = a(z, ml5VarQ, cwVarTl, zN, jSONObject2);
                this.d = iA;
                jSONObject = jSONObject2;
                jSONObject.putOpt("fail_status", Integer.valueOf(iA));
                jSONObject.putOpt("available_space", Long.valueOf(jZ / 1048576));
                jSONObject.putOpt("total_space", Long.valueOf(jH / 1048576));
                if (jKa > 0) {
                    jSONObject.putOpt(NativeUnifiedADAppInfoImpl.Keys.PACKAGE_SIZE, Long.valueOf(jKa / 1048576));
                }
                jSONObject.putOpt("space_enough", Integer.valueOf(!z ? 1 : 2));
                if (jZ > 0 && jKa > 0) {
                    jSONObject.put("available_space_ratio", jZ / d);
                }
                jSONObject.putOpt("permission_unknown_source_install", Integer.valueOf(!zN ? 1 : 2));
                jSONObject.put("is_update_download", ml5VarQ.i0() ? 1 : 2);
                u95.a().x("install_failed", jSONObject, ml5VarQ);
                return true;
            }
            d = d2;
            z = true;
            boolean zN2 = uk5.n(ij5.getContext());
            JSONObject jSONObject22 = new JSONObject();
            int iA2 = a(z, ml5VarQ, cwVarTl, zN2, jSONObject22);
            this.d = iA2;
            jSONObject = jSONObject22;
            jSONObject.putOpt("fail_status", Integer.valueOf(iA2));
            jSONObject.putOpt("available_space", Long.valueOf(jZ / 1048576));
            jSONObject.putOpt("total_space", Long.valueOf(jH / 1048576));
            if (jKa > 0) {
            }
            jSONObject.putOpt("space_enough", Integer.valueOf(!z ? 1 : 2));
            if (jZ > 0) {
                jSONObject.put("available_space_ratio", jZ / d);
            }
            jSONObject.putOpt("permission_unknown_source_install", Integer.valueOf(!zN2 ? 1 : 2));
            jSONObject.put("is_update_download", ml5VarQ.i0() ? 1 : 2);
            u95.a().x("install_failed", jSONObject, ml5VarQ);
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (c()) {
                    k95.e().i(this.f23296a, this.f23297b);
                }
            } catch (Throwable th) {
                vl.j(th);
            }
        }

        private f(long j, int i, long j2, int i2) {
            this.f23296a = j;
            this.f23297b = i;
            this.f23298c = j2;
            this.d = i2;
        }
    }

    private k95() {
        uk5.l(this);
        j.j().j(this);
    }

    public static String b(@NonNull com.ss.android.socialbase.downloader.ae.cw cwVar, @NonNull ml5 ml5Var) {
        File file = new File(cwVar.qv(), cwVar.tl());
        String str = null;
        if (file.exists()) {
            try {
                PackageInfo packageArchiveInfo = ij5.getContext().getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), wy4.e());
                if (packageArchiveInfo != null) {
                    str = packageArchiveInfo.packageName;
                }
            } catch (Exception e2) {
                vl.j(e2);
            }
        }
        if (TextUtils.isEmpty(str) || str.equals(cwVar.la())) {
            return cwVar.la();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("real_package_name", str);
            jSONObject.put("input_package_name", cwVar.la());
        } catch (JSONException e3) {
            vl.j(e3);
        }
        u95.a().o("embeded_ad", "package_name_error", jSONObject, ml5Var);
        return str;
    }

    private int c(ml5 ml5Var, com.ss.android.socialbase.downloader.ae.cw cwVar, String str, JSONObject jSONObject) {
        int iK = wy4.K(ij5.getContext(), cwVar);
        int iG = wa5.G(ij5.getContext(), str);
        if (iK > 0 && iG > 0 && iK != iG) {
            return iG > iK ? 3011 : 3010;
        }
        if (com.ss.android.socialbase.downloader.jy.j.j(ml5Var.mi()).j("install_finish_check_ttmd5", 1) != 1) {
            return 3001;
        }
        String string = cw.j(ij5.getContext(), "sp_ttdownloader_md5", 0).getString(String.valueOf(ml5Var.xt()), null);
        if (TextUtils.isEmpty(string) && cwVar != null) {
            string = f95.c(cwVar.ws());
        }
        int iB = f95.b(string, f95.f(str));
        try {
            jSONObject.put("ttmd5_status", iB);
        } catch (Throwable unused) {
        }
        if (iB == 0) {
            return 3000;
        }
        return iB == 1 ? 3002 : 3001;
    }

    private static com.ss.android.socialbase.downloader.ae.cw d(List<com.ss.android.socialbase.downloader.ae.cw> list, String str) {
        if (list != null && !list.isEmpty() && !TextUtils.isEmpty(str)) {
            for (com.ss.android.socialbase.downloader.ae.cw cwVar : list) {
                if (cwVar != null) {
                    if (str.equals(cwVar.la())) {
                        return cwVar;
                    }
                    if (wa5.x(ij5.getContext(), cwVar.ws(), str)) {
                        return cwVar;
                    }
                }
            }
        }
        return null;
    }

    public static k95 e() {
        if (d == null) {
            synchronized (k95.class) {
                if (d == null) {
                    d = new k95();
                }
            }
        }
        return d;
    }

    public static JSONObject f(JSONObject jSONObject, com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (jSONObject != null && cwVar != null) {
            int i = 1;
            if (com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae()).j("download_event_opt", 1) == 0) {
                return jSONObject;
            }
            try {
                jSONObject.put("download_id", cwVar.ae());
                jSONObject.put("name", cwVar.tl());
                jSONObject.put("cur_bytes", cwVar.uq());
                jSONObject.put("total_bytes", cwVar.ka());
                jSONObject.put("network_quality", cwVar.wo());
                jSONObject.put("current_network_quality", com.ss.android.socialbase.downloader.g.vl.j().xt().name());
                jSONObject.put("only_wifi", cwVar.x() ? 1 : 0);
                jSONObject.put("need_https_degrade", cwVar.d() ? 1 : 0);
                jSONObject.put("https_degrade_retry_used", cwVar.kt() ? 1 : 0);
                jSONObject.put("chunk_count", cwVar.kj());
                jSONObject.put("retry_count", cwVar.c());
                jSONObject.put("cur_retry_time", cwVar.fx());
                jSONObject.put("need_retry_delay", cwVar.wi() ? 1 : 0);
                jSONObject.put("backup_url_used", cwVar.hh() ? 1 : 0);
                jSONObject.put("head_connection_error_msg", cwVar.cw() != null ? cwVar.cw() : "");
                jSONObject.put("need_independent_process", cwVar.xp() ? 1 : 0);
                jSONObject.put("total_retry_count", cwVar.n());
                jSONObject.put("cur_retry_time_in_total", cwVar.nd());
                jSONObject.put("real_download_time", cwVar.lx());
                jSONObject.put("first_speed_time", cwVar.ch());
                jSONObject.put("all_connect_time", cwVar.l());
                jSONObject.put("download_prepare_time", cwVar.p());
                jSONObject.put("download_time", cwVar.lx() + cwVar.l() + cwVar.p());
                jSONObject.put("chunk_downgrade_retry_used", cwVar.qg() ? 1 : 0);
                jSONObject.put("need_chunk_downgrade_retry", cwVar.zs() ? 1 : 0);
                jSONObject.put("failed_resume_count", cwVar.pm());
                jSONObject.put("preconnect_level", cwVar.qf());
                jSONObject.put(FileAttachment.KEY_MD5, cwVar.rn());
                jSONObject.put("expect_file_length", cwVar.wq());
                jSONObject.put("retry_schedule_count", cwVar.b());
                jSONObject.put("rw_concurrent", cwVar.kc() ? 1 : 0);
                double dUq = cwVar.uq() / 1048576.0d;
                double dLx = cwVar.lx() / 1000.0d;
                if (dUq > 0.0d && dLx > 0.0d) {
                    double d2 = dUq / dLx;
                    try {
                        jSONObject.put("download_speed", d2);
                    } catch (Exception unused) {
                    }
                    com.ss.android.socialbase.downloader.m.j.xt(f23280c, "download speed : " + d2 + "MB/s");
                }
                try {
                    jSONObject.put("is_download_service_foreground", ae.xt(ij5.getContext()).jy(cwVar.ae()) ? 1 : 0);
                } catch (Exception e2) {
                    vl.j(e2);
                }
                if (cwVar.ja() != null) {
                    jSONObject.put("backup_url_count", cwVar.ja().size());
                    jSONObject.put("cur_backup_url_index", cwVar.mi());
                }
                jSONObject.put("clear_space_restart_times", wf5.b().g(cwVar.oq()));
                jSONObject.put("mime_type", cwVar.xw());
                if (!m.cw(ij5.getContext())) {
                    i = 2;
                }
                jSONObject.put("network_available", i);
                jSONObject.put("status_code", cwVar.ll());
                w(jSONObject, cwVar);
            } catch (Throwable th) {
                vl.j(th);
            }
        }
        return jSONObject;
    }

    private JSONObject g(ml5 ml5Var, String str, int i) {
        ca5 ca5VarA;
        JSONObject jSONObject = new JSONObject();
        try {
            com.ss.android.socialbase.downloader.ae.cw cwVarTl = ae.xt(ij5.getContext()).tl(ml5Var.mi());
            jSONObject.putOpt(com.umeng.ccg.a.j, Integer.valueOf(i));
            cd5.e(jSONObject, ml5Var.mi());
            cd5.f(ml5Var, jSONObject);
            jSONObject.put("is_update_download", ml5Var.i0() ? 1 : 2);
            jSONObject.put("install_after_back_app", ml5Var.x() ? 1 : 2);
            jSONObject.putOpt("clean_space_install_params", ml5Var.b1() ? "1" : "2");
            if (cwVarTl != null) {
                f(jSONObject, cwVarTl);
                try {
                    jSONObject.put("uninstall_resume_count", cwVarTl.lc());
                    if (ml5Var.g0() > 0) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - ml5Var.g0();
                        jSONObject.put("install_time", jCurrentTimeMillis);
                        if (jCurrentTimeMillis > com.ss.android.socialbase.downloader.jy.j.j(cwVarTl.ae()).j("check_install_finish_expired_duration", 86400000L)) {
                            jSONObject.put("install_expired", 1);
                        } else {
                            jSONObject.put("install_expired", 0);
                        }
                    }
                } catch (Throwable unused) {
                }
                String strJ = m.j(cwVarTl.vm().get("ah_attempt"), (String) null);
                if (!TextUtils.isEmpty(strJ) && (ca5VarA = ca5.a(strJ)) != null) {
                    ca5VarA.c(jSONObject);
                }
            }
            int iC = c(ml5Var, cwVarTl, str, jSONObject);
            jSONObject.put("fail_status", iC);
            if (iC == 3000) {
                jSONObject.put("hijack", 2);
            } else if (iC == 3001) {
                jSONObject.put("hijack", 0);
            } else {
                jSONObject.put("hijack", 1);
            }
        } catch (Throwable th) {
            vl.j(th);
        }
        return jSONObject;
    }

    @WorkerThread
    public static synchronized void l(com.ss.android.socialbase.downloader.ae.cw cwVar, ml5 ml5Var) {
        if (cwVar == null) {
            cz4.a().c("onDownloadFinish info null");
            return;
        }
        if (ml5Var == null) {
            cz4.a().c("onDownloadFinish nativeModel null");
            return;
        }
        if (ml5Var.u0() != 1) {
            return;
        }
        gh5.c().j(ml5Var);
        String strB = b(cwVar, ml5Var);
        lc5.e().w(cwVar.oq(), strB);
        Map<Long, ml5> mapD = lc5.e().d(cwVar.oq(), strB);
        ml5Var.V(System.currentTimeMillis());
        ml5Var.G0(2);
        ml5Var.Y0(strB);
        mapD.put(Long.valueOf(ml5Var.xt()), ml5Var);
        a65.c().d(mapD.values());
        r(ml5Var);
        ye5.b().h(ml5Var.tj(), cwVar);
        ml5Var.L0(System.currentTimeMillis());
        b65.c().j(cwVar, strB);
        if ("application/vnd.android.package-archive".equals(cwVar.xw())) {
            if (ui5.k(ml5Var).j("enable_app_install_receiver", 1) != 1 && ij5.f().optInt("enable_app_install_receiver", 1) != 1) {
                va5.a().c(ml5Var);
            }
            e().x(cwVar, ml5Var);
            if (ml5Var.D()) {
                d95.b().c(cwVar.ae(), ml5Var.xt(), ml5Var.vl(), strB, cwVar.g(), ml5Var.r(), cwVar.ws());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public void q(@NonNull ConcurrentHashMap<Long, ml5> concurrentHashMap, int i) {
        ArrayList arrayList = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (ml5 ml5Var : concurrentHashMap.values()) {
            if (ml5Var.N.get()) {
                if (jCurrentTimeMillis - ml5Var.Q0() >= com.ss.android.socialbase.downloader.jy.j.j(ml5Var.mi()).j("start_event_expire_hours", 168) * 60 * 60 * 1000) {
                    arrayList.add(Long.valueOf(ml5Var.xt()));
                }
            } else if (ml5Var.u0() == 1) {
                if (u(ml5Var) <= 0 && jCurrentTimeMillis - ml5Var.Q0() >= com.ss.android.socialbase.downloader.jy.j.j(ml5Var.mi()).j("start_event_expire_hours", 168) * 60 * 60 * 1000) {
                    arrayList.add(Long.valueOf(ml5Var.xt()));
                }
            } else if (ml5Var.u0() != 2) {
                arrayList.add(Long.valueOf(ml5Var.xt()));
            } else if (!ml5Var.y0()) {
                if (wa5.M(ml5Var)) {
                    if (ml5Var.l() == 4) {
                        i = ml5Var.l();
                        cf5 cf5VarE = ij5.e();
                        if (cf5VarE != null) {
                            cf5VarE.j(ml5Var.tj());
                        }
                    }
                    ml5Var.f0(false);
                    u95.a().r(g(ml5Var, ml5Var.up(), i), ml5Var);
                    arrayList.add(Long.valueOf(ml5Var.xt()));
                    wf5.f(ml5Var);
                } else if (ml5Var.y0() && ml5Var.l() == 4 && i == 1 && !wa5.M(ml5Var)) {
                    kj5.a().b(f23280c, "trySendAndRefreshAdEvent", "命中兜底逻辑,尝试对广播监听执行冷启兜底逻辑");
                    yd5.a().d(ml5Var);
                } else if (jCurrentTimeMillis - ml5Var.Q0() >= com.ss.android.socialbase.downloader.jy.j.j(ml5Var.mi()).j("finish_event_expire_hours", 168) * 60 * 60 * 1000) {
                    arrayList.add(Long.valueOf(ml5Var.xt()));
                } else if (TextUtils.isEmpty(ml5Var.up())) {
                    arrayList.add(Long.valueOf(ml5Var.xt()));
                }
            }
        }
        lc5.e().l(arrayList);
    }

    private static void r(ml5 ml5Var) {
        if (ml5Var == null) {
            return;
        }
        String strB0 = TextUtils.isEmpty(ml5Var.b0()) ? "" : ml5Var.b0();
        com.ss.android.socialbase.downloader.ae.cw cwVarTl = ae.xt(ij5.getContext()).tl(ml5Var.mi());
        ml5Var.M0("");
        a65.c().f(ml5Var);
        JSONObject jSONObjectF = f(new JSONObject(), cwVarTl);
        int i = 1;
        try {
            jSONObjectF.putOpt("finish_reason", strB0);
            jSONObjectF.putOpt("finish_from_reserve_wifi", Integer.valueOf(cwVarTl.e() ? 1 : 0));
        } catch (JSONException e2) {
            vl.j(e2);
        }
        ml5 ml5VarG = lc5.e().g(cwVarTl);
        cd5.e(jSONObjectF, cwVarTl.ae());
        try {
            jSONObjectF.put("download_failed_times", ml5VarG.T0());
            jSONObjectF.put("can_show_notification", if5.e() ? 1 : 2);
            if (cwVarTl.wq() > 0 && cwVarTl.ka() > 0) {
                jSONObjectF.put("file_length_gap", cwVarTl.wq() - cwVarTl.ka());
            }
            jSONObjectF.put("ttmd5_status", cwVarTl.a());
            jSONObjectF.put("has_send_download_failed_finally", ml5VarG.O.get() ? 1 : 2);
            if (!ml5VarG.i0()) {
                i = 2;
            }
            jSONObjectF.put("is_update_download", i);
            cd5.f(ml5VarG, jSONObjectF);
        } catch (Throwable th) {
            vl.j(th);
        }
        u95.a().x("download_finish", jSONObjectF, ml5Var);
    }

    private int u(ml5 ml5Var) {
        int iV;
        double dJ = com.ss.android.socialbase.downloader.jy.j.j(ml5Var.mi()).j("download_failed_finally_hours", 48.0d);
        if (dJ <= 0.0d) {
            return -1;
        }
        if (System.currentTimeMillis() - ml5Var.Q0() < dJ * 60.0d * 60.0d * 1000.0d) {
            return 1;
        }
        if (ml5Var.O.get()) {
            return 0;
        }
        com.ss.android.socialbase.downloader.ae.cw cwVarTl = ae.xt(ij5.getContext()).tl(ml5Var.mi());
        if (cwVarTl == null || (iV = cwVarTl.v()) == -3 || iV == -4) {
            return -1;
        }
        if (!com.ss.android.socialbase.downloader.xt.m.xt(iV) && ml5Var.O.compareAndSet(false, true)) {
            try {
                JSONObject jSONObject = new JSONObject();
                f(jSONObject, cwVarTl);
                jSONObject.putOpt("download_status", Integer.valueOf(iV));
                jSONObject.putOpt("fail_status", Integer.valueOf(ml5Var.T()));
                jSONObject.putOpt("fail_msg", ml5Var.C());
                jSONObject.put("download_failed_times", ml5Var.T0());
                if (cwVarTl.ka() > 0) {
                    jSONObject.put("download_percent", cwVarTl.uq() / cwVarTl.ka());
                }
                jSONObject.put("is_update_download", ml5Var.i0() ? 1 : 2);
                u95.a().o(ml5Var.oq(), "download_failed_finally", jSONObject, ml5Var);
                a65.c().f(ml5Var);
                return 0;
            } catch (Throwable th) {
                vl.j(th);
            }
        }
        return 1;
    }

    private JSONObject v(@NonNull com.ss.android.socialbase.downloader.ae.cw cwVar, ca5 ca5Var) {
        ml5 ml5VarG = lc5.e().g(cwVar);
        if (ml5VarG == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        ca5Var.c(jSONObject);
        try {
            jSONObject.put("download_id", cwVar.ae());
            jSONObject.put("name", cwVar.tl());
        } catch (Throwable th) {
            vl.j(th);
        }
        cd5.e(jSONObject, cwVar.ae());
        u95.a().o("embeded_ad", "ah_result", jSONObject, ml5VarG);
        return jSONObject;
    }

    public static JSONObject w(JSONObject jSONObject, com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (jSONObject == null || cwVar == null || com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae()).j("download_event_opt", 1) == 0) {
            return jSONObject;
        }
        try {
            long jH = wa5.H(0L);
            double d2 = jH;
            jSONObject.put("available_space", d2 / 1048576.0d);
            long jKa = cwVar.ka();
            double d3 = jKa;
            jSONObject.put("apk_size", d3 / 1048576.0d);
            if (jH > 0 && jKa > 0) {
                jSONObject.put("available_space_ratio", d2 / d3);
            }
        } catch (Throwable th) {
            vl.j(th);
        }
        return jSONObject;
    }

    @Override // uk5.c
    public void a(com.ss.android.socialbase.downloader.ae.cw cwVar, ca5 ca5Var) {
        JSONObject jSONObjectV;
        if (cwVar == null || ca5Var == null) {
            return;
        }
        JSONArray jSONArrayUp = com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae()).up("ah_report_config");
        if (ca5Var.f2449b != 0) {
            cwVar.vm().remove("intent");
        }
        if (jSONArrayUp == null || (jSONObjectV = v(cwVar, ca5Var)) == null) {
            return;
        }
        cwVar.vm().put("ah_ext_json", jSONObjectV);
    }

    @Override // com.ss.android.socialbase.downloader.j.j.InterfaceC0618j
    public void cw() {
        com.ss.android.socialbase.downloader.m.j.xt(f23280c, "onAppBackground()");
        j(6);
    }

    public void h(long j) {
        ag5.b bVarB;
        int iIntValue;
        try {
            ml5 ml5VarQ = lc5.e().q(j);
            if (ml5VarQ != null && !wa5.M(ml5VarQ) && !ml5VarQ.N.get()) {
                Pair<ag5.b, Integer> pairF = ag5.c().f(ml5VarQ);
                if (pairF != null) {
                    bVarB = (ag5.b) pairF.first;
                    iIntValue = ((Integer) pairF.second).intValue();
                } else {
                    bVarB = ag5.c().b(ml5VarQ);
                    iIntValue = -1;
                }
                if (bVarB == null) {
                    return;
                }
                ag5.c().h(bVarB.f1275a);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("installed_app_name", bVarB.d);
                jSONObject.put("installed_pkg_name", bVarB.f1275a);
                if (iIntValue == -1) {
                    u95.a().x("install_finish_may_hijack", jSONObject, ml5VarQ);
                    return;
                }
                jSONObject.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, iIntValue);
                cd5.e(jSONObject, ml5VarQ.mi());
                u95.a().x("install_finish_hijack", jSONObject, ml5VarQ);
            }
        } catch (Throwable th) {
            cz4.a().j(th, "trySendInstallFinishHijack");
        }
    }

    public void i(long j, int i) {
        long j2 = com.ss.android.socialbase.downloader.jy.j.j(i).j("check_install_finish_hijack_delay_time", 900000L);
        if (j2 < 0) {
            return;
        }
        mc5.c().e(new b(j), Math.max(j2, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL));
    }

    @Override // defpackage.la5
    public void j(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f23281a < 120000) {
            return;
        }
        mc5.c().e(new e(i), this.f23281a > 0 ? 2000L : 8000L);
        this.f23281a = jCurrentTimeMillis;
    }

    public void k(com.ss.android.socialbase.downloader.ae.cw cwVar, long j, long j2, long j3, long j4, long j5, boolean z) {
        ml5 ml5VarG = lc5.e().g(cwVar);
        if (ml5VarG == null) {
            cz4.a().c("trySendClearSpaceEvent nativeModel null");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("space_before", Double.valueOf(j / 1048576.0d));
            jSONObject.putOpt("space_cleaned", Double.valueOf((j2 - j) / 1048576.0d));
            jSONObject.putOpt("clean_up_time_cost", Long.valueOf(j4));
            jSONObject.putOpt("is_download_restarted", Integer.valueOf(z ? 1 : 0));
            jSONObject.putOpt("byte_required", Long.valueOf(j3));
            jSONObject.putOpt("byte_required_after", Double.valueOf((j3 - j2) / 1048576.0d));
            jSONObject.putOpt("clear_sleep_time", Long.valueOf(j5));
            cd5.a(cwVar, jSONObject);
            u95.a().q("cleanup", jSONObject, ml5VarG);
        } catch (Exception e2) {
            vl.j(e2);
        }
    }

    void m(com.ss.android.socialbase.downloader.ae.cw cwVar, ml5 ml5Var, int i) {
        long jMax;
        if (cwVar == null || ml5Var == null) {
            return;
        }
        s();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ml5Var.X0(jCurrentTimeMillis);
        ml5Var.c(wa5.i(Environment.getDataDirectory(), -1L));
        if (i != 2000) {
            jMax = 2000;
        } else {
            long j = com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae()).j("check_install_failed_delay_time", 120000L);
            if (j < 0) {
                return;
            } else {
                jMax = Math.max(j, 30000L);
            }
        }
        long j2 = jMax;
        f fVar = new f(ml5Var.xt(), cwVar.ae(), jCurrentTimeMillis, i, null);
        mc5.c().e(fVar, j2);
        this.f23282b = fVar;
        a65.c().f(ml5Var);
    }

    @WorkerThread
    public synchronized void o(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (wa5.J()) {
            throw new RuntimeException("handleAppInstalled in main thread.");
        }
        ml5 ml5VarH = lc5.e().h(str);
        if (ml5VarH == null) {
            ag5.c().d(str);
            return;
        }
        hi5 hi5VarE = b65.c().e(ml5VarH.j());
        if (hi5VarE != null) {
            hi5VarE.H();
        }
        if (ml5VarH.N.get()) {
            return;
        }
        if (com.ss.android.socialbase.downloader.jy.j.j(ml5VarH.mi()).xt("notification_opt_2") == 1) {
            xt.j().m(ml5VarH.mi());
        }
        new pk5().a(ml5VarH, new a(ml5VarH, str), ui5.k(ml5VarH).j("try_applink_delay_after_installed", 0));
        gh5.c().i(ml5VarH);
        p(str, ml5VarH);
        d95.b().j(str);
        com.ss.android.socialbase.downloader.ae.cw cwVarD = d(ae.xt(ij5.getContext()).xt("application/vnd.android.package-archive"), str);
        if (cwVarD == null) {
            b65.c().v(null, str);
            return;
        }
        if (com.ss.android.socialbase.downloader.jy.j.j(cwVarD.ae()).xt("no_hide_notification") != 1) {
            xt.j().j(cwVarD.ae());
        }
        b65.c().v(cwVarD, str);
        wf5.c(cwVarD);
    }

    public void p(String str, ml5 ml5Var) {
        if (ml5Var != null && wa5.M(ml5Var) && ml5Var.N.compareAndSet(false, true)) {
            int i = 4;
            if (ml5Var.l() == 4) {
                cf5 cf5VarE = ij5.e();
                if (cf5VarE != null) {
                    cf5VarE.j(ml5Var.tj());
                }
            } else {
                i = 3;
            }
            u95.a().o(ml5Var.oq(), "install_finish", g(ml5Var, str, i), ml5Var);
            a65.c().f(ml5Var);
        }
    }

    synchronized void s() {
        f fVar = this.f23282b;
        if (fVar != null) {
            fVar.d();
            this.f23282b = null;
        }
    }

    public void x(com.ss.android.socialbase.downloader.ae.cw cwVar, ml5 ml5Var) {
        if (cwVar == null || ml5Var == null || com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae()).j("install_finish_check_ttmd5", 1) == 0) {
            return;
        }
        String strWs = cwVar.ws();
        if (TextUtils.isEmpty(strWs)) {
            return;
        }
        mc5.c().k(new c(strWs, ml5Var));
    }

    @Override // com.ss.android.socialbase.downloader.j.j.InterfaceC0618j
    public void xt() {
        com.ss.android.socialbase.downloader.m.j.xt(f23280c, "onAppForeground()");
        s();
        j(5);
    }

    @Override // com.ss.android.socialbase.downloader.r.uf
    public void j(@Nullable com.ss.android.socialbase.downloader.ae.cw cwVar, @Nullable String str) {
        if (cwVar == null) {
            cz4.a().c("info is null");
        } else if ((com.ss.android.socialbase.downloader.jy.j.j(cwVar).xt("check_applink_mode") & 2) != 0) {
            gi5.b().e(new d(cwVar, (JSONObject) cwVar.vm().get("ah_ext_json")));
        }
    }
}
