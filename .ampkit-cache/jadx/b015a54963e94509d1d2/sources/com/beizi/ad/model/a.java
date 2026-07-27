package com.beizi.ad.model;

import com.beizi.ad.model.e;
import com.beizi.ad.model.f;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: com.beizi.ad.model.a$a, reason: collision with other inner class name */
    public static class C0144a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f6965a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f6966b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f6967c;
        private long d;
        private String e;
        private int f;
        private List<String> g;

        /* JADX INFO: renamed from: com.beizi.ad.model.a$a$a, reason: collision with other inner class name */
        public static final class C0145a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private String f6968a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f6969b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private String f6970c;
            private long d;
            private String e;
            private int f;
            private List<String> g;

            public C0145a a(String str) {
                this.f6968a = str;
                return this;
            }

            public C0145a b(String str) {
                this.f6969b = str;
                return this;
            }

            public C0145a c(String str) {
                this.f6970c = str;
                return this;
            }

            public C0145a a(int i) {
                this.f = i;
                return this;
            }

            public C0145a a(List<String> list) {
                this.g = list;
                return this;
            }

            public C0144a a() {
                C0144a c0144a = new C0144a();
                c0144a.d = this.d;
                c0144a.f6967c = this.f6970c;
                c0144a.e = this.e;
                c0144a.f6966b = this.f6969b;
                c0144a.f6965a = this.f6968a;
                c0144a.f = this.f;
                c0144a.g = this.g;
                return c0144a;
            }
        }

        private C0144a() {
        }

        public JSONObject a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("spaceID", this.f6965a);
                jSONObject.put("spaceParam", this.f6966b);
                jSONObject.put("requestUUID", this.f6967c);
                jSONObject.put("channelReserveTs", this.d);
                jSONObject.put("sdkExtInfo", this.e);
                jSONObject.put("isCache", this.f);
                List<String> list = this.g;
                if (list != null && list.size() > 0) {
                    JSONArray jSONArray = new JSONArray();
                    for (int i = 0; i < this.g.size(); i++) {
                        jSONArray.put(this.g.get(i));
                    }
                    jSONObject.put("orderList", jSONArray);
                }
                return jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f6971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private f.i f6972b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f.g f6973c;
        private long d;
        private String e;
        private String f;
        private String g;
        private long h;
        private long i;
        private e.a j;
        private e.c k;
        private ArrayList<C0144a> l;

        /* JADX INFO: renamed from: com.beizi.ad.model.a$b$a, reason: collision with other inner class name */
        public static final class C0146a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private String f6974a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private f.i f6975b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private f.g f6976c;
            private long d;
            private String e;
            private String f;
            private String g;
            private long h;
            private long i;
            private e.a j;
            private e.c k;
            private ArrayList<C0144a> l = new ArrayList<>();

            public C0146a a(String str) {
                this.f6974a = str;
                return this;
            }

            public C0146a b(String str) {
                this.e = str;
                return this;
            }

            public C0146a c(String str) {
                this.f = str;
                return this;
            }

            public C0146a d(String str) {
                this.g = str;
                return this;
            }

            public C0146a a(f.i iVar) {
                this.f6975b = iVar;
                return this;
            }

            public C0146a b(long j) {
                this.h = j;
                return this;
            }

            public C0146a c(long j) {
                this.i = j;
                return this;
            }

            public C0146a a(f.g gVar) {
                this.f6976c = gVar;
                return this;
            }

            public C0146a a(long j) {
                this.d = j;
                return this;
            }

            public C0146a a(e.a aVar) {
                this.j = aVar;
                return this;
            }

            public C0146a a(e.c cVar) {
                this.k = cVar;
                return this;
            }

            public b a() {
                b bVar = new b();
                bVar.e = this.e;
                bVar.j = this.j;
                bVar.f6973c = this.f6976c;
                bVar.h = this.h;
                bVar.f6972b = this.f6975b;
                bVar.d = this.d;
                bVar.g = this.g;
                bVar.i = this.i;
                bVar.k = this.k;
                bVar.l = this.l;
                bVar.f = this.f;
                bVar.f6971a = this.f6974a;
                return bVar;
            }

            public void a(C0144a c0144a) {
                this.l.add(c0144a);
            }
        }

        public String toString() {
            return a();
        }

        private b() {
        }

        private String a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("version", this.f6971a);
                jSONObject.put("srcType", this.f6972b);
                jSONObject.put("reqType", this.f6973c);
                jSONObject.put("timeStamp", this.d);
                jSONObject.put("appid", this.e);
                jSONObject.put("appVersion", this.f);
                jSONObject.put("apkName", this.g);
                jSONObject.put("appInstallTime", this.h);
                jSONObject.put("appUpdateTime", this.i);
                e.a aVar = this.j;
                if (aVar != null) {
                    jSONObject.put("devInfo", aVar.a());
                }
                e.c cVar = this.k;
                if (cVar != null) {
                    jSONObject.put("envInfo", cVar.a());
                }
                ArrayList<C0144a> arrayList = this.l;
                if (arrayList != null && arrayList.size() > 0) {
                    JSONArray jSONArray = new JSONArray();
                    for (int i = 0; i < this.l.size(); i++) {
                        jSONArray.put(this.l.get(i).a());
                    }
                    jSONObject.put("adReqInfo", jSONArray);
                }
                return jSONObject.toString();
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        }
    }
}
