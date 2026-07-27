package com.beizi.ad.model;

import anet.channel.strategy.dispatch.DispatchConstants;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.beizi.ad.model.f;
import com.taobao.accs.common.Constants;
import java.util.HashSet;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    public static class a {
        private String A;
        private String B;
        private int C;
        private String D;
        private String E;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f7031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f7032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f7033c;
        private f.e d;
        private f.b e;
        private String f;
        private String g;
        private String h;
        private String i;
        private String j;
        private String k;
        private String l;
        private String m;
        private String n;
        private String o;
        private String p;
        private String q;
        private String r;
        private HashSet<String> s;
        private String t;
        private boolean u;
        private String v;
        private String w;
        private String x;
        private String y;
        private String z;

        /* JADX INFO: renamed from: com.beizi.ad.model.e$a$a, reason: collision with other inner class name */
        public static class C0150a {
            private String A;
            private String B;
            private int C;
            private String D;
            private String E;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private String f7034a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f7035b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private String f7036c;
            private f.e d;
            private f.b e;
            private String f;
            private String g;
            private String h;
            private String i;
            private String j;
            private String k;
            private String l;
            private String m;
            private String n;
            private String o;
            private String p;
            private String q;
            private String r;
            private HashSet<String> s;
            private String t;
            private boolean u;
            private String v;
            private String w;
            private String x;
            private String y;
            private String z;

            public C0150a a(String str) {
                this.f7034a = str;
                return this;
            }

            public C0150a b(String str) {
                this.f7035b = str;
                return this;
            }

            public C0150a c(String str) {
                this.f7036c = str;
                return this;
            }

            public C0150a d(String str) {
                this.f = str;
                return this;
            }

            public C0150a e(String str) {
                this.g = str;
                return this;
            }

            public C0150a f(String str) {
                this.h = str;
                return this;
            }

            public C0150a g(String str) {
                this.i = str;
                return this;
            }

            public C0150a h(String str) {
                this.j = str;
                return this;
            }

            public C0150a i(String str) {
                this.k = str;
                return this;
            }

            public C0150a j(String str) {
                this.l = str;
                return this;
            }

            public C0150a k(String str) {
                this.m = str;
                return this;
            }

            public C0150a l(String str) {
                this.n = str;
                return this;
            }

            public C0150a m(String str) {
                this.o = str;
                return this;
            }

            public C0150a n(String str) {
                this.r = str;
                return this;
            }

            public C0150a o(String str) {
                this.t = str;
                return this;
            }

            public C0150a p(String str) {
                this.v = str;
                return this;
            }

            public C0150a q(String str) {
                this.w = str;
                return this;
            }

            public C0150a r(String str) {
                this.x = str;
                return this;
            }

            public C0150a s(String str) {
                this.y = str;
                return this;
            }

            public C0150a t(String str) {
                this.z = str;
                return this;
            }

            public C0150a u(String str) {
                this.A = str;
                return this;
            }

            public C0150a v(String str) {
                this.B = str;
                return this;
            }

            public C0150a w(String str) {
                this.D = str;
                return this;
            }

            public C0150a x(String str) {
                this.E = str;
                return this;
            }

            public C0150a a(f.e eVar) {
                this.d = eVar;
                return this;
            }

            public C0150a a(f.b bVar) {
                this.e = bVar;
                return this;
            }

            public C0150a a(boolean z) {
                this.u = z;
                return this;
            }

            public C0150a a(int i) {
                this.C = i;
                return this;
            }

            public a a() {
                a aVar = new a();
                aVar.e = this.e;
                aVar.d = this.d;
                aVar.m = this.m;
                aVar.k = this.k;
                aVar.l = this.l;
                aVar.g = this.g;
                aVar.h = this.h;
                aVar.i = this.i;
                aVar.j = this.j;
                aVar.f7033c = this.f7036c;
                aVar.f7031a = this.f7034a;
                aVar.n = this.n;
                aVar.o = this.o;
                aVar.p = this.p;
                aVar.f7032b = this.f7035b;
                aVar.f = this.f;
                aVar.s = this.s;
                aVar.q = this.q;
                aVar.r = this.r;
                aVar.t = this.t;
                aVar.u = this.u;
                aVar.v = this.v;
                aVar.w = this.w;
                aVar.x = this.x;
                aVar.y = this.y;
                aVar.z = this.z;
                aVar.A = this.A;
                aVar.B = this.B;
                aVar.C = this.C;
                aVar.D = this.D;
                aVar.E = this.E;
                return aVar;
            }
        }

        private a() {
        }

        public JSONObject a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("sdkUID", this.f7031a);
                jSONObject.put("idfa", this.f7032b);
                jSONObject.put("os", this.f7033c);
                jSONObject.put(DispatchConstants.PLATFORM, this.d);
                jSONObject.put("devType", this.e);
                jSONObject.put("brand", this.f);
                jSONObject.put(Constants.KEY_MODEL, this.g);
                jSONObject.put("manufacturer", this.h);
                jSONObject.put("resolution", this.i);
                jSONObject.put("screenSize", this.j);
                jSONObject.put("language", this.k);
                jSONObject.put("density", this.l);
                jSONObject.put("root", this.m);
                jSONObject.put("oaid", this.n);
                jSONObject.put("honorOaid", this.o);
                jSONObject.put("gaid", this.p);
                jSONObject.put("bootMark", this.q);
                jSONObject.put("updateMark", this.r);
                jSONObject.put("ag_vercode", this.t);
                jSONObject.put("wx_installed", this.u);
                jSONObject.put("opensdk_ver", this.v);
                jSONObject.put("opensdk_appid", this.w);
                jSONObject.put("wx_api_ver", this.x);
                jSONObject.put("physicalMemory", this.y);
                jSONObject.put("harddiskSize", this.z);
                jSONObject.put("hmsCoreVersion", this.A);
                jSONObject.put("romVersion", this.B);
                jSONObject.put("dpStatus", this.C);
                jSONObject.put("androidId", this.D);
                jSONObject.put("storeVersion", this.E);
                return jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f7037a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f7038b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f7039c;
        private long d;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private String f7040a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f7041b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private String f7042c;
            private long d;

            public a a(String str) {
                this.f7040a = str;
                return this;
            }

            public a b(String str) {
                this.f7041b = str;
                return this;
            }

            public a c(String str) {
                this.f7042c = str;
                return this;
            }

            public a a(long j) {
                this.d = j;
                return this;
            }

            public b a() {
                b bVar = new b();
                bVar.f7037a = this.f7040a;
                bVar.f7038b = this.f7041b;
                bVar.f7039c = this.f7042c;
                bVar.d = this.d;
                return bVar;
            }
        }

        private b() {
        }

        public JSONObject a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("longitude", this.f7037a);
                jSONObject.put("latitude", this.f7038b);
                jSONObject.put("name", this.f7039c);
                jSONObject.put("timeStamp", this.d);
                return jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private f.d f7043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private f.c f7044b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b f7045c;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private f.d f7046a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private f.c f7047b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private b f7048c;

            public a a(f.d dVar) {
                this.f7046a = dVar;
                return this;
            }

            public a a(f.c cVar) {
                this.f7047b = cVar;
                return this;
            }

            public a a(b bVar) {
                this.f7048c = bVar;
                return this;
            }

            public c a() {
                c cVar = new c();
                cVar.f7045c = this.f7048c;
                cVar.f7043a = this.f7046a;
                cVar.f7044b = this.f7047b;
                return cVar;
            }
        }

        private c() {
        }

        public JSONObject a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("net", this.f7043a);
                jSONObject.put("isp", this.f7044b);
                b bVar = this.f7045c;
                if (bVar != null) {
                    jSONObject.put(MapBundleKey.MapObjKey.OBJ_GEO, bVar.a());
                }
                return jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        }
    }
}
