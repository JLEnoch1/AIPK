package com.ss.android.downloadlib.addownload.compliance;

import com.baidu.mapapi.SDKInitializer;
import com.bytedance.sdk.component.utils.vl;
import defpackage.lc5;
import defpackage.ti5;
import defpackage.u95;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
class a {
    public static void a(int i, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, Integer.valueOf(i));
        } catch (Exception e) {
            vl.j(e);
        }
        u95.a().x("lp_compliance_error", jSONObject, lc5.e().r(j));
    }

    public static void b(int i, ti5 ti5Var) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, Integer.valueOf(i));
        } catch (Exception e) {
            vl.j(e);
        }
        u95.a().x("lp_compliance_error", jSONObject, ti5Var);
    }

    public static void c(String str, long j) {
        ti5 ti5VarR = lc5.e().r(j);
        if (ti5VarR.b()) {
            return;
        }
        ti5VarR.f26511c.j(str);
        u95.a().w("lp_app_dialog_click", ti5VarR);
    }

    public static void d(String str, JSONObject jSONObject, long j) {
        u95.a().x(str, jSONObject, lc5.e().r(j));
    }

    public static void e(String str, ti5 ti5Var) {
        u95.a().w(str, ti5Var);
    }

    public static void f(String str, long j) {
        d(str, null, j);
    }
}
