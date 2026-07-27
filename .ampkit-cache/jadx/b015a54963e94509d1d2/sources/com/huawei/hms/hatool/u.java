package com.huawei.hms.hatool;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f12395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12396c;
    public List<q> d;
    public String e;

    public u(String str, String str2, String str3, List<q> list, String str4) {
        this.f12394a = str;
        this.f12395b = str2;
        this.f12396c = str3;
        this.d = list;
        this.e = str4;
    }

    public final String a(String str, String str2) {
        String str3;
        String strF = c.f(str, str2);
        if (TextUtils.isEmpty(strF)) {
            y.a("hmsSdk", "No report address,TAG : %s,TYPE: %s ", str, str2);
            return "";
        }
        if ("oper".equals(str2)) {
            str3 = "{url}/common/hmshioperqrt";
        } else if ("maint".equals(str2)) {
            str3 = "{url}/common/hmshimaintqrt";
        } else {
            if (!"diffprivacy".equals(str2)) {
                return "";
            }
            str3 = "{url}/common/common2";
        }
        return str3.replace("{url}", strF);
    }

    public void a() {
        m0 l0Var;
        n0 n0VarB;
        String str;
        String strA = a(this.f12394a, this.f12395b);
        if (!TextUtils.isEmpty(strA) || "preins".equals(this.f12395b)) {
            if (!"_hms_config_tag".equals(this.f12394a) && !"_openness_config_tag".equals(this.f12394a)) {
                b();
            }
            C0758r c0758rD = d();
            if (c0758rD != null) {
                byte[] bArrA = a(c0758rD);
                if (bArrA.length == 0) {
                    str = "request body is empty";
                } else {
                    l0Var = new i0(bArrA, strA, this.f12394a, this.f12395b, this.e, this.d);
                    n0VarB = n0.a();
                }
            } else {
                l0Var = new l0(this.d, this.f12394a, this.e, this.f12395b);
                n0VarB = n0.b();
            }
            n0VarB.a(l0Var);
            return;
        }
        str = "collectUrl is empty";
        y.e("hmsSdk", str);
    }

    public final byte[] a(C0758r c0758r) {
        String str;
        try {
            JSONObject jSONObjectA = c0758r.a();
            if (jSONObjectA != null) {
                return r0.a(jSONObjectA.toString().getBytes("UTF-8"));
            }
            y.e("hmsSdk", "uploadEvents is null");
            return new byte[0];
        } catch (UnsupportedEncodingException unused) {
            str = "sendData(): getBytes - Unsupported coding format!!";
            y.e("hmsSdk", str);
            return new byte[0];
        } catch (JSONException unused2) {
            str = "uploadEvents to json error";
            y.e("hmsSdk", str);
            return new byte[0];
        }
    }

    public final void b() {
        if (p0.a(b.f(), "backup_event", 5242880)) {
            y.d("hmsSdk", "backup file reach max limited size, discard new event ");
            return;
        }
        JSONArray jSONArrayC = c();
        String strA = s0.a(this.f12394a, this.f12395b, this.e);
        y.c("hmsSdk", "Update data cached into backup,spKey: " + strA);
        g0.b(b.f(), "backup_event", strA, jSONArrayC.toString());
    }

    public final JSONArray c() {
        JSONArray jSONArray = new JSONArray();
        Iterator<q> it = this.d.iterator();
        while (it.hasNext()) {
            try {
                jSONArray.put(it.next().d());
            } catch (JSONException unused) {
                y.c("hmsSdk", "handleEvents: json error,Abandon this data");
            }
        }
        return jSONArray;
    }

    public final C0758r d() {
        return b1.a(this.d, this.f12394a, this.f12395b, this.e, this.f12396c);
    }
}
