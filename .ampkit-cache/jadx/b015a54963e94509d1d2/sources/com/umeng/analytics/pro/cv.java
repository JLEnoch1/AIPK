package com.umeng.analytics.pro;

import android.text.TextUtils;
import android.util.Base64;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class cv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f18380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f18381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f18382c;
    private int d;
    private a e;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f18383a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f18384b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f18385c;
        private String d;
        private List<b> e;

        public String a() {
            return this.f18383a;
        }

        public String b() {
            return this.f18384b;
        }

        public String c() {
            return this.f18385c;
        }

        public String d() {
            return this.d;
        }

        public List<b> e() {
            return this.e;
        }

        public void a(String str) {
            this.f18383a = str;
        }

        public void b(String str) {
            this.f18384b = str;
        }

        public void c(String str) {
            this.f18385c = str;
        }

        public void d(String str) {
            this.d = str;
        }

        public void a(List<b> list) {
            this.e = list;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<Integer> f18386a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f18387b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<Integer> f18388c;
        private int d;
        private String e;
        private String f;
        private String g;
        private String h;

        public List<Integer> a() {
            return this.f18386a;
        }

        public String b() {
            return this.f18387b;
        }

        public List<Integer> c() {
            return this.f18388c;
        }

        public int d() {
            return this.d;
        }

        public String e() {
            return this.e;
        }

        public String f() {
            return this.f;
        }

        public String g() {
            return this.g;
        }

        public String h() {
            return this.h;
        }

        public void a(List<Integer> list) {
            this.f18386a = list;
        }

        public void b(List<Integer> list) {
            this.f18388c = list;
        }

        public void c(String str) {
            this.f = str;
        }

        public void d(String str) {
            this.g = str;
        }

        public void e(String str) {
            this.h = str;
        }

        public void a(String str) {
            this.f18387b = str;
        }

        public void b(String str) {
            this.e = str;
        }

        public void a(int i) {
            this.d = i;
        }
    }

    public int a() {
        return this.f18380a;
    }

    public String b() {
        return this.f18381b;
    }

    public String c() {
        return this.f18382c;
    }

    public int d() {
        return this.d;
    }

    public a e() {
        return this.e;
    }

    public void a(int i) {
        this.f18380a = i;
    }

    public void b(String str) {
        this.f18382c = str;
    }

    public void a(String str) {
        this.f18381b = str;
    }

    public void b(int i) {
        this.d = i;
    }

    public void a(a aVar) {
        this.e = aVar;
    }

    public static cv a(JSONObject jSONObject) {
        cv cvVar = new cv();
        if (jSONObject != null) {
            try {
                cvVar.a(jSONObject.optInt("code"));
                cvVar.a(jSONObject.optString("msg"));
                cvVar.b(jSONObject.optString("version"));
                cvVar.b(jSONObject.optInt("status"));
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject != null) {
                    a aVar = new a();
                    aVar.a(jSONObjectOptJSONObject.optString(cj.f18352c));
                    aVar.b(jSONObjectOptJSONObject.optString(cj.k));
                    aVar.c(jSONObjectOptJSONObject.optString(cj.l));
                    aVar.d(jSONObjectOptJSONObject.optString(cj.j));
                    if (jSONObjectOptJSONObject.has(cj.o)) {
                        String strOptString = jSONObjectOptJSONObject.optString(cj.o);
                        if (!TextUtils.isEmpty(strOptString)) {
                            try {
                                JSONArray jSONArray = new JSONArray(new String(ax.a(Base64.decode(strOptString, 0), UMUtils.genSin())));
                                ArrayList arrayList = new ArrayList();
                                for (int i = 0; i < jSONArray.length(); i++) {
                                    JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(i);
                                    if (jSONObjectOptJSONObject2 != null) {
                                        b bVar = new b();
                                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray(cj.d);
                                        if (jSONArrayOptJSONArray != null) {
                                            ArrayList arrayList2 = new ArrayList();
                                            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                                arrayList2.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i2)));
                                            }
                                            bVar.a(arrayList2);
                                        }
                                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray(cj.e);
                                        if (jSONArrayOptJSONArray2 != null) {
                                            ArrayList arrayList3 = new ArrayList();
                                            for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                                                arrayList3.add(Integer.valueOf(jSONArrayOptJSONArray2.optInt(i3)));
                                            }
                                            bVar.b(arrayList3);
                                        }
                                        bVar.a(jSONObjectOptJSONObject2.optString("appName"));
                                        bVar.a(jSONObjectOptJSONObject2.optInt(cj.q));
                                        bVar.b(jSONObjectOptJSONObject2.optString(cj.r));
                                        bVar.c(jSONObjectOptJSONObject2.optString(cj.s));
                                        bVar.d(jSONObjectOptJSONObject2.optString("interval"));
                                        bVar.e(jSONObjectOptJSONObject2.optString(cj.t));
                                        arrayList.add(bVar);
                                    }
                                }
                                aVar.a(arrayList);
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        }
                    }
                    cvVar.a(aVar);
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return cvVar;
    }
}
