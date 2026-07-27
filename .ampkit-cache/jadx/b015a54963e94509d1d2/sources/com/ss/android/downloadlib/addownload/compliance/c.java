package com.ss.android.downloadlib.addownload.compliance;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.vl;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import com.ss.android.downloadlib.activity.TTDelegateActivity;
import defpackage.b65;
import defpackage.cz4;
import defpackage.dz4;
import defpackage.eh5;
import defpackage.hi5;
import defpackage.ij5;
import defpackage.lc5;
import defpackage.nz4;
import defpackage.pl5;
import defpackage.ti5;
import defpackage.wa5;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SoftReference<Activity> f17762a;

    class a implements nz4.a<Boolean, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f17763a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f17764b;

        a(long j, long j2) {
            this.f17763a = j;
            this.f17764b = j2;
        }

        @Override // nz4.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object j(Boolean bool) {
            if (!bool.booleanValue()) {
                c.this.i(this.f17764b);
                return null;
            }
            c.this.b(pl5.b(this.f17763a, this.f17764b));
            com.ss.android.downloadlib.addownload.compliance.a.f("lp_app_dialog_try_show", this.f17764b);
            return null;
        }
    }

    class b implements nz4.a<String, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f17766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f17767b;

        class a implements eh5 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ boolean[] f17769a;

            a(boolean[] zArr) {
                this.f17769a = zArr;
            }

            @Override // defpackage.eh5
            public void j(String str) {
                boolean[] zArr = this.f17769a;
                b bVar = b.this;
                zArr[0] = c.this.d(bVar.f17766a, bVar.f17767b, str);
            }

            @Override // defpackage.eh5
            public void j(Throwable th) {
                com.ss.android.downloadlib.addownload.compliance.a.a(2, b.this.f17767b);
                this.f17769a[0] = false;
            }
        }

        b(long j, long j2) {
            this.f17766a = j;
            this.f17767b = j2;
        }

        @Override // nz4.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean j(String str) {
            boolean[] zArr = {false};
            ij5.B().j("GET", str, new HashMap(), new a(zArr));
            return Boolean.valueOf(zArr[0]);
        }
    }

    /* JADX INFO: renamed from: com.ss.android.downloadlib.addownload.compliance.c$c, reason: collision with other inner class name */
    private static class C0602c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static c f17771a = new c(null);
    }

    /* synthetic */ c(a aVar) {
        this();
    }

    public static c a() {
        return C0602c.f17771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d(long j, long j2, String str) {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("package");
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() != 0) {
                pl5 pl5Var = new pl5();
                pl5Var.f25277a = j;
                pl5Var.f25278b = j2;
                pl5Var.d = jSONObjectOptJSONObject.optString("icon_url");
                pl5Var.e = jSONObjectOptJSONObject.optString(NativeUnifiedADAppInfoImpl.Keys.APP_NAME);
                pl5Var.f25279c = jSONObjectOptJSONObject.optString("package_name");
                pl5Var.f = jSONObjectOptJSONObject.optString(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME);
                pl5Var.g = jSONObjectOptJSONObject.optString("developer_name");
                pl5Var.i = jSONObjectOptJSONObject.optString("policy_url");
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("permissions");
                if (jSONArrayOptJSONArray != null) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        JSONObject jSONObject = (JSONObject) jSONArrayOptJSONArray.get(i);
                        pl5Var.h.add(new Pair<>(jSONObject.optString("permission_name"), jSONObject.optString("permission_desc")));
                    }
                }
                cw.j().j(pl5Var);
                r.j().j(pl5Var.a(), j2, pl5Var.d);
                return true;
            }
            com.ss.android.downloadlib.addownload.compliance.a.a(7, j2);
            return false;
        } catch (Exception e) {
            cz4.a().j(e, "AdLpComplianceManager parseResponse");
            com.ss.android.downloadlib.addownload.compliance.a.a(7, j2);
            return false;
        }
    }

    public void b(long j) {
        TTDelegateActivity.e(j);
    }

    public void c(Activity activity) {
        this.f17762a = new SoftReference<>(activity);
    }

    public boolean f(dz4 dz4Var) {
        if (!dz4Var.x() || ij5.f().optInt("ad_lp_show_app_dialog") == 0) {
            return false;
        }
        String strB = dz4Var.l() == null ? null : dz4Var.l().b();
        return (TextUtils.isEmpty(strB) || Pattern.compile(ij5.f().optString("ad_allow_web_url_regex", ".+(www.chengzijianzhan.com|www.toutiaopage.com/tetris/page|ad.toutiao.com/tetris/page).+")).matcher(strB).matches()) ? false : true;
    }

    public boolean g(@NonNull ti5 ti5Var) {
        long j;
        long j2;
        if (TextUtils.isEmpty(ti5Var.f26510b.ch())) {
            com.ss.android.downloadlib.addownload.compliance.a.b(9, ti5Var);
            cz4.a().c("requestAppInfo getLogExtra null");
            j2 = 0;
        } else {
            try {
                j = wa5.j(new JSONObject(ti5Var.f26510b.ch()), "convert_id");
            } catch (Exception e) {
                vl.j(e);
                j = 0;
            }
            if (j <= 0) {
                com.ss.android.downloadlib.addownload.compliance.a.b(3, ti5Var);
            }
            j2 = j;
        }
        long j3 = ti5Var.f26509a;
        pl5 pl5VarJ = cw.j().j(j2, j3);
        if (pl5VarJ != null) {
            r.j().j(pl5VarJ.a(), j3, pl5VarJ.d);
            b(pl5VarJ.a());
            com.ss.android.downloadlib.addownload.compliance.a.e("lp_app_dialog_try_show", ti5Var);
            return true;
        }
        StringBuilder sb = new StringBuilder();
        if (j2 > 0) {
            sb.append("convert_id=");
            sb.append(j2);
        }
        if (!TextUtils.isEmpty(ti5Var.f26510b.s())) {
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append("package_name=");
            sb.append(ti5Var.f26510b.s());
        }
        if (sb.length() <= 0) {
            com.ss.android.downloadlib.addownload.compliance.a.b(6, ti5Var);
            return false;
        }
        long j4 = j2;
        nz4.c(new b(j4, j3), "https://apps.oceanengine.com/customer/api/app/pkg_info?" + sb.toString()).b(new a(j4, j3)).d();
        return true;
    }

    public Activity h() {
        Activity activity = this.f17762a.get();
        this.f17762a = null;
        return activity;
    }

    public void i(long j) {
        hi5 hi5VarE = b65.c().e(lc5.e().r(j).f26510b.j());
        if (hi5VarE != null) {
            hi5VarE.E(true, true);
        } else {
            com.ss.android.downloadlib.addownload.compliance.a.a(11, j);
            cz4.a().f("startDownload handler null");
        }
    }

    private c() {
    }
}
