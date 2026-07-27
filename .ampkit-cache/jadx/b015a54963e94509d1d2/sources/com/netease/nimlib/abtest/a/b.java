package com.netease.nimlib.abtest.a;

import android.text.TextUtils;
import com.netease.nimlib.o.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f14202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14204c;
    private String d;
    private List<c> e;

    public long a() {
        return this.f14202a;
    }

    public String b() {
        return this.f14203b;
    }

    public String c() {
        return this.f14204c;
    }

    public List<c> d() {
        return this.e;
    }

    public String e() {
        if (this.e == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<c> it = this.e.iterator();
        while (it.hasNext()) {
            jSONArray.put(c.a(it.next()));
        }
        return jSONArray.toString();
    }

    public String toString() {
        return a(this);
    }

    public void a(long j) {
        this.f14202a = j;
    }

    public void b(String str) {
        this.f14204c = str;
    }

    public void c(String str) {
        this.d = str;
    }

    public void d(String str) {
        if (TextUtils.isEmpty(str)) {
            this.e = null;
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            this.e = new ArrayList(jSONArray.length());
            for (int i = 0; i < jSONArray.length(); i++) {
                this.e.add(c.a(jSONArray.optJSONObject(i)));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static JSONObject b(b bVar) {
        if (bVar == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            String str = bVar.f14203b;
            if (str != null) {
                jSONObject.put("experimentKey", str);
            }
            String str2 = bVar.f14204c;
            if (str2 != null) {
                jSONObject.put("schemeKey", str2);
            }
            String str3 = bVar.d;
            if (str3 != null) {
                jSONObject.put("extend", str3);
            }
            if (bVar.e != null) {
                JSONArray jSONArray = new JSONArray();
                Iterator<c> it = bVar.e.iterator();
                while (it.hasNext()) {
                    jSONArray.put(c.a(it.next()));
                }
                jSONObject.put("variates", jSONArray);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    public void a(String str) {
        this.f14203b = str;
    }

    public void a(List<c> list) {
        this.e = list;
    }

    public static String a(b bVar) {
        JSONObject jSONObjectB = b(bVar);
        if (jSONObjectB == null) {
            return null;
        }
        return jSONObjectB.toString();
    }

    public static b a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            b bVar = new b();
            if (jSONObject.has("experimentKey")) {
                bVar.a(jSONObject.optString("experimentKey"));
            }
            if (jSONObject.has("schemeKey")) {
                bVar.b(jSONObject.optString("schemeKey"));
            }
            if (jSONObject.has("extend")) {
                bVar.c(jSONObject.optString("extend"));
            }
            if (jSONObject.has("variates")) {
                JSONArray jSONArray = jSONObject.getJSONArray("variates");
                ArrayList arrayList = new ArrayList(jSONArray.length());
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(c.a(jSONArray.optJSONObject(i)));
                }
                bVar.a(arrayList);
            }
            bVar.a(y.a());
            return bVar;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
