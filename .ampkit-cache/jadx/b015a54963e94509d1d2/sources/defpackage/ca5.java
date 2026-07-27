package defpackage;

import android.text.TextUtils;
import com.baidu.mapapi.SDKInitializer;
import com.bytedance.sdk.component.utils.vl;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class ca5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2449b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2450c;
    public String d;
    public String e;

    public static ca5 a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ca5 ca5Var = new ca5();
        try {
            JSONObject jSONObject = new JSONObject(str);
            ca5Var.e = jSONObject.optString("device_plans", null);
            ca5Var.d = jSONObject.optString("real_device_plan", null);
            ca5Var.f2450c = jSONObject.optString("error_msg", null);
            ca5Var.f2448a = jSONObject.optString("ah_plan_type", null);
            String strOptString = jSONObject.optString(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE);
            if (TextUtils.isEmpty(strOptString)) {
                ca5Var.f2449b = -1;
            } else {
                ca5Var.f2449b = Integer.parseInt(strOptString);
            }
        } catch (Throwable th) {
            vl.j(th);
        }
        return ca5Var;
    }

    public String b() {
        return d().toString();
    }

    public void c(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("ah_plan_type", this.f2448a);
            jSONObject.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, String.valueOf(this.f2449b));
            jSONObject.put("error_msg", this.f2450c);
            jSONObject.put("real_device_plan", this.d);
            jSONObject.put("device_plans", this.e);
        } catch (Throwable unused) {
        }
    }

    public JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        c(jSONObject);
        return jSONObject;
    }
}
