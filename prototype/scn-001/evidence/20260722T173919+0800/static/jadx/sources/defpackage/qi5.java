package defpackage;

import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class qi5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f25582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f25583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f25584c;
    private int d;
    private int e = 15;
    private int f;
    private String g;
    private String h;
    private int i;
    private String j;
    private long k;
    private String l;
    private String m;
    private b n;
    private String o;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f25585a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f25586b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f25587c;
        private long d;
        private String e;
        private String f;
        private List<C0717a> g;
        private String h;
        private String i;
        private String j;
        private String k;
        private String l;

        /* JADX INFO: renamed from: qi5$a$a, reason: collision with other inner class name */
        public static class C0717a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private String f25588a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f25589b;

            public void b(String str) {
                this.f25588a = str;
            }

            public void d(String str) {
                this.f25589b = str;
            }
        }

        public void b(String str) {
            this.j = str;
        }

        public void d(String str) {
            this.e = str;
        }

        public void f(String str) {
            this.l = str;
        }

        public void h(long j) {
            this.f25587c = j;
        }

        public void i(String str) {
            this.f25585a = str;
        }

        public void j(List<C0717a> list) {
            this.g = list;
        }

        public void l(String str) {
            this.i = str;
        }

        public void p(String str) {
            this.f = str;
        }

        public void r(String str) {
            this.k = str;
        }

        public void t(String str) {
            this.h = str;
        }

        public void v(long j) {
            this.d = j;
        }

        public void w(String str) {
            this.f25586b = str;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f25590a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f25591b;

        public void b(int i) {
            this.f25590a = i;
        }

        public void c(String str) {
            this.f25591b = str;
        }
    }

    public static qi5 a(String str) {
        qi5 qi5Var = new qi5();
        try {
            JSONObject jSONObject = new JSONObject(str);
            a aVarG = g(jSONObject);
            b bVarW = w(jSONObject);
            qi5Var.l(aVarG);
            qi5Var.m(bVarW);
            qi5Var.n(jSONObject.optInt("show_auth", 0) == 1);
            qi5Var.h(jSONObject.optInt("download_permit"));
            qi5Var.x(jSONObject.optInt("appstore_permit"));
            qi5Var.c(jSONObject.optInt("market_online_status", 15));
            qi5Var.p(jSONObject.optInt("hijack_permit"));
            qi5Var.j(jSONObject.optString("package_name"));
            qi5Var.y(jSONObject.optString("hijack_url"));
            qi5Var.r(jSONObject.optInt("code"));
            qi5Var.d(jSONObject.optString("message"));
            qi5Var.i(jSONObject.optLong("request_duration", 0L));
            qi5Var.q(jSONObject.optString("back_web_url"));
            qi5Var.s(jSONObject.optString("hw_app_id"));
            qi5Var.o(jSONObject.optString("deep_link"));
        } catch (Exception e) {
            cz4.a().j(e, "ComplianceResult fromJson");
        }
        return qi5Var;
    }

    private static JSONArray b(a aVar) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        List<a.C0717a> list = aVar.g;
        if (list != null && list.size() > 0) {
            for (a.C0717a c0717a : list) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("permission_name", c0717a.f25588a);
                jSONObject.putOpt("permission_desc", c0717a.f25589b);
                jSONArray.put(jSONObject);
            }
        }
        return jSONArray;
    }

    public static String f(qi5 qi5Var) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("show_auth", Integer.valueOf(qi5Var.f25582a ? 1 : 0));
            jSONObject.putOpt("download_permit", Integer.valueOf(qi5Var.f25584c));
            jSONObject.putOpt("appstore_permit", Integer.valueOf(qi5Var.d));
            jSONObject.putOpt("market_online_status", Integer.valueOf(qi5Var.e));
            jSONObject.putOpt("hijack_permit", Integer.valueOf(qi5Var.f));
            jSONObject.putOpt("package_name", qi5Var.g);
            jSONObject.putOpt("hijack_url", qi5Var.h);
            jSONObject.putOpt("code", Integer.valueOf(qi5Var.i));
            jSONObject.putOpt("message", qi5Var.j);
            jSONObject.putOpt("request_duration", Long.valueOf(qi5Var.k));
            jSONObject.putOpt("auth_info", u(qi5Var.f25583b));
            jSONObject.putOpt("status", v(qi5Var.n));
            jSONObject.putOpt("back_web_url", qi5Var.o);
            jSONObject.putOpt("hw_app_id", qi5Var.l);
            jSONObject.putOpt("deep_link", qi5Var.m);
        } catch (JSONException e) {
            cz4.a().j(e, "ComplianceResult toJson");
        }
        return jSONObject.toString();
    }

    private static a g(JSONObject jSONObject) {
        a aVar = new a();
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("auth_info");
            if (jSONObjectOptJSONObject != null) {
                aVar.i(jSONObjectOptJSONObject.optString(NativeUnifiedADAppInfoImpl.Keys.APP_NAME));
                aVar.w(jSONObjectOptJSONObject.optString(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME));
                aVar.h(wa5.j(jSONObjectOptJSONObject, "update_time"));
                aVar.v(wa5.j(jSONObjectOptJSONObject, "size"));
                aVar.d(jSONObjectOptJSONObject.optString("developer_name"));
                aVar.p(jSONObjectOptJSONObject.optString("package_name"));
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("permissions");
                if (jSONArrayOptJSONArray != null) {
                    ArrayList arrayList = new ArrayList();
                    k(jSONArrayOptJSONArray, arrayList);
                    aVar.j(arrayList);
                }
                aVar.t(jSONObjectOptJSONObject.optString("permission_classify_url"));
                aVar.l(jSONObjectOptJSONObject.optString("policy_url"));
                aVar.b(jSONObjectOptJSONObject.optString("icon_url"));
                aVar.r(jSONObjectOptJSONObject.optString("download_url"));
                aVar.f(jSONObjectOptJSONObject.optString("desc_url"));
            }
        } catch (Exception e) {
            cz4.a().j(e, "ComplianceResult getAuthInfo");
        }
        return aVar;
    }

    private static void k(JSONArray jSONArray, List<a.C0717a> list) {
        if (jSONArray == null || list == null) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                a.C0717a c0717a = new a.C0717a();
                c0717a.b(jSONObjectOptJSONObject.optString("permission_name"));
                c0717a.d(jSONObjectOptJSONObject.optString("permission_desc"));
                list.add(c0717a);
            }
        }
    }

    private static JSONObject u(a aVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (aVar != null) {
            jSONObject.putOpt(NativeUnifiedADAppInfoImpl.Keys.APP_NAME, aVar.f25585a);
            jSONObject.putOpt(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME, aVar.f25586b);
            jSONObject.putOpt("update_time", Long.valueOf(aVar.f25587c));
            jSONObject.putOpt("size", Long.valueOf(aVar.d));
            jSONObject.putOpt("developer_name", aVar.e);
            jSONObject.putOpt("policy_url", aVar.i);
            jSONObject.putOpt("icon_url", aVar.j);
            jSONObject.putOpt("download_url", aVar.k);
            jSONObject.putOpt("permissions", b(aVar));
            jSONObject.putOpt("permission_classify_url", aVar.h);
            jSONObject.putOpt("desc_url", aVar.l);
        }
        return jSONObject;
    }

    private static JSONObject v(b bVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (bVar != null) {
            jSONObject.putOpt("status", Integer.valueOf(bVar.f25590a));
            jSONObject.putOpt("message", bVar.f25591b);
        }
        return jSONObject;
    }

    private static b w(JSONObject jSONObject) {
        b bVar = new b();
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("status");
            if (jSONObjectOptJSONObject != null) {
                bVar.b(jSONObjectOptJSONObject.optInt("status"));
                bVar.c(jSONObjectOptJSONObject.optString("message"));
            }
        } catch (Exception e) {
            cz4.a().j(e, "ComplianceResult getStatus");
        }
        return bVar;
    }

    public void c(int i) {
        this.e = i;
    }

    public void d(String str) {
        this.j = str;
    }

    public int e() {
        return this.i;
    }

    public void h(int i) {
        this.f25584c = i;
    }

    public void i(long j) {
        this.k = j;
    }

    public void j(String str) {
        this.g = str;
    }

    public void l(a aVar) {
        this.f25583b = aVar;
    }

    public void m(b bVar) {
        this.n = bVar;
    }

    public void n(boolean z) {
        this.f25582a = z;
    }

    public void o(String str) {
        this.m = str;
    }

    public void p(int i) {
        this.f = i;
    }

    public void q(String str) {
        this.o = str;
    }

    public void r(int i) {
        this.i = i;
    }

    public void s(String str) {
        this.l = str;
    }

    public String t() {
        return this.m;
    }

    public String toString() {
        return f(this);
    }

    public void x(int i) {
        this.d = i;
    }

    public void y(String str) {
        this.h = str;
    }
}
