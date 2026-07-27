package com.baidu.liantian.b;

import com.baidu.liantian.g.e;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f3879c;
    public String d;
    public String e;

    public static String a(a aVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("0", aVar.f3877a);
            jSONObject.put("1", aVar.f3879c);
            jSONObject.put("2", aVar.d);
            jSONObject.put("3", aVar.e);
            jSONObject.put("4", aVar.f3878b);
        } catch (Throwable unused) {
            e.a();
        }
        return jSONObject.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        String str = this.d;
        if (str == null) {
            if (aVar.d != null) {
                return false;
            }
        } else if (!str.equals(aVar.d)) {
            return false;
        }
        String str2 = this.e;
        if (str2 == null) {
            if (aVar.e != null) {
                return false;
            }
        } else if (!str2.equals(aVar.e)) {
            return false;
        }
        String str3 = this.f3878b;
        if (str3 == null) {
            if (aVar.f3878b != null) {
                return false;
            }
        } else if (!str3.equals(aVar.f3878b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        String str = this.d;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        String str2 = this.e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f3878b;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public static a a(String str) {
        a aVar = new a();
        try {
            JSONObject jSONObject = new JSONObject(str);
            aVar.f3877a = jSONObject.optString("0");
            aVar.f3879c = jSONObject.optString("1");
            aVar.d = jSONObject.optString("2");
            aVar.e = jSONObject.optString("3");
            aVar.f3878b = jSONObject.optString("4");
            return aVar;
        } catch (Exception unused) {
            e.a();
            return null;
        }
    }
}
