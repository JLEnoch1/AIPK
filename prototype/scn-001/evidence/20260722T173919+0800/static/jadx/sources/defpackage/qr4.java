package defpackage;

import com.bytedance.sdk.component.utils.vl;
import com.ss.android.downloadlib.activity.TTDelegateActivity;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.az.m;
import com.ss.android.socialbase.downloader.downloader.ae;
import com.ss.android.socialbase.downloader.impls.w;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class qr4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static yf5 f25684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static lz4 f25685b;

    static class a implements yf5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f25686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f25687b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ml5 f25688c;
        final /* synthetic */ mh5 d;

        a(int i, boolean z, ml5 ml5Var, mh5 mh5Var) {
            this.f25686a = i;
            this.f25687b = z;
            this.f25688c = ml5Var;
            this.d = mh5Var;
        }

        @Override // defpackage.yf5
        public void j() {
            qr4.c(null);
            cw cwVarTl = ae.xt(ij5.getContext()).tl(this.f25686a);
            if (cwVarTl != null) {
                cwVarTl.xq();
                w.j().j(cwVarTl);
                if (this.f25687b) {
                    u95.a().l("cancel_pause_reserve_wifi_confirm", this.f25688c);
                } else {
                    u95.a().w("pause_reserve_wifi_confirm", this.f25688c);
                }
            }
            this.d.a(this.f25688c);
        }

        @Override // defpackage.yf5
        public void xt() {
            qr4.c(null);
            cw cwVarTl = ae.xt(ij5.getContext()).tl(this.f25686a);
            if (cwVarTl != null) {
                cwVarTl.k();
            }
            if (this.f25687b) {
                u95.a().l("cancel_pause_reserve_wifi_cancel", this.f25688c);
            } else {
                u95.a().w("pause_reserve_wifi_cancel", this.f25688c);
            }
            this.d.a(this.f25688c);
        }
    }

    static class b implements lz4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ml5 f25689a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ lz4 f25690b;

        b(ml5 ml5Var, lz4 lz4Var) {
            this.f25689a = ml5Var;
            this.f25690b = lz4Var;
        }

        @Override // defpackage.lz4
        public void delete() {
            u95.a().l("cancel_pause_reserve_wifi_delete", this.f25689a);
            this.f25690b.delete();
        }
    }

    public static yf5 a() {
        return f25684a;
    }

    public static void b(lz4 lz4Var) {
        f25685b = lz4Var;
    }

    public static void c(yf5 yf5Var) {
        f25684a = yf5Var;
    }

    public static boolean d(int i) {
        return i == 1 || i == 2 || i == 3 || i == 4 || i == 5 || i == 7 || i == 8;
    }

    public static boolean e(ml5 ml5Var, cw cwVar, int i, mh5 mh5Var, boolean z, lz4 lz4Var) {
        if (ml5Var == null) {
            cz4.a().c("tryReverseWifi nativeModel null");
            return false;
        }
        if (cwVar == null) {
            cz4.a().c("tryReverseWifi info null");
            return false;
        }
        int iAe = cwVar.ae();
        boolean zF = z ? ui5.f(ml5Var) : ui5.A(ml5Var);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("switch_status", Integer.valueOf(zF ? 1 : 0));
        } catch (Exception e) {
            vl.j(e);
        }
        if (z) {
            u95.a().q("cancel_pause_reserve_wifi_switch_status", jSONObject, ml5Var);
        } else {
            u95.a().q("pause_reserve_wifi_switch_status", jSONObject, ml5Var);
        }
        if (!zF || !d(i) || m.xt(ij5.getContext())) {
            return false;
        }
        if (!z && cwVar.ya()) {
            return false;
        }
        c(new a(iAe, z, ml5Var, mh5Var));
        if (z && lz4Var != null) {
            b(new b(ml5Var, lz4Var));
        }
        if (z) {
            TTDelegateActivity.k(ml5Var, "删除");
        } else {
            TTDelegateActivity.v(ml5Var);
        }
        return true;
    }

    public static lz4 f() {
        return f25685b;
    }
}
