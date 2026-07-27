package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.downloader.ae;
import java.util.Calendar;

/* JADX INFO: loaded from: classes5.dex */
public class ye5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile cw f28396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile cw f28397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile cw f28398c;
    private volatile cw d;
    private volatile boolean e;
    private volatile boolean f;
    private volatile boolean g;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ye5.this.a();
            } catch (Exception e) {
                cz4.a().e(false, e, "读取sp出错");
            }
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static ye5 f28400a = new ye5(null);
    }

    /* synthetic */ ye5(a aVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (this.e) {
            return;
        }
        String strValueOf = String.valueOf(g());
        if (TextUtils.isEmpty(strValueOf)) {
            return;
        }
        SharedPreferences sharedPreferencesJ = com.bytedance.sdk.openadsdk.ats.cw.j(ij5.getContext(), "sp_download_retain", 0);
        if (strValueOf.equals(sharedPreferencesJ.getString("unfinished_pushed_update_time", "0"))) {
            String string = sharedPreferencesJ.getString("unfinished_pushed_id", "0");
            if (string == null) {
                string = "0";
            }
            this.f28396a = ae.xt(ij5.getContext()).tl(Integer.parseInt(string));
        }
        if (strValueOf.equals(sharedPreferencesJ.getString("uninstalled_pushed_update_time", "0"))) {
            String string2 = sharedPreferencesJ.getString("uninstalled_pushed_id", "0");
            if (string2 == null) {
                string2 = "0";
            }
            this.f28397b = ae.xt(ij5.getContext()).tl(Integer.parseInt(string2));
        }
        if (strValueOf.equals(sharedPreferencesJ.getString("unfinished_pop_up_update_time", "0"))) {
            String string3 = sharedPreferencesJ.getString("unfinished_pop_up_id", "0");
            if (string3 == null) {
                string3 = "0";
            }
            this.f28398c = ae.xt(ij5.getContext()).tl(Integer.parseInt(string3));
        }
        if (strValueOf.equals(sharedPreferencesJ.getString("uninstalled_pop_up_update_time", "0"))) {
            String string4 = sharedPreferencesJ.getString("uninstalled_pop_up_id", "0");
            this.d = ae.xt(ij5.getContext()).tl(Integer.parseInt(string4 != null ? string4 : "0"));
        }
        this.e = true;
    }

    public static ye5 b() {
        return b.f28400a;
    }

    private boolean e(cw cwVar) {
        return cwVar != null && cwVar.i() == -2;
    }

    private boolean f(cw cwVar, dz4 dz4Var) {
        return (cwVar == null || dz4Var == null || wa5.y(dz4Var)) ? false : true;
    }

    public void c(dz4 dz4Var, cw cwVar) {
        if (e(cwVar) && ij5.e() != null && ij5.e().j(dz4Var, cwVar)) {
            u95.a().j("download_unfinished_push_retain", dz4Var.r());
        }
    }

    public long g() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public void h(dz4 dz4Var, cw cwVar) {
        if (f(cwVar, dz4Var) && ij5.e() != null && ij5.e().xt(dz4Var, cwVar)) {
            u95.a().j("download_uninstalled_push_retain", dz4Var.r());
        }
    }

    private ye5() {
        this.f28396a = null;
        this.f28397b = null;
        this.f28398c = null;
        this.d = null;
        this.e = false;
        this.f = false;
        this.g = false;
        mc5.c().k(new a());
    }
}
