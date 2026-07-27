package com.beizi.ad.model;

import com.beizi.ad.model.f;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.netease.nimlib.sdk.team.model.MuteMemberAttachment;
import com.qq.e.comm.constants.Constants;
import com.umeng.analytics.pro.cj;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private f.EnumC0151f f6980a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f6981b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<f> f6982c;

        public f.EnumC0151f a() {
            return this.f6980a;
        }

        public String b() {
            return this.f6981b;
        }

        public List<f> c() {
            return this.f6982c;
        }

        public int d() {
            List<f> list = this.f6982c;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        public void a(f.EnumC0151f enumC0151f) {
            this.f6980a = enumC0151f;
        }

        public void a(String str) {
            this.f6981b = str;
        }

        public void a(List<f> list) {
            this.f6982c = list;
        }
    }

    public static class b {
        private String A;
        private int B;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f6983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f6984b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f6985c;
        private String d;
        private String e;
        private String f;
        private String g;
        private String h;
        private String i;
        private boolean j;
        private int k;
        private j l;
        private C0147b m;
        private C0148c n;
        private List<j> o;
        private String p;
        private String q;
        private String r;
        private String s;
        private String t;
        private String u;
        private String v;
        private a w;
        private String x;
        private String y;
        private String z;

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f6986a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f6987b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f6988c;

            public int a() {
                return this.f6986a;
            }

            public int b() {
                return this.f6987b;
            }

            public int c() {
                return this.f6988c;
            }

            public void a(int i) {
                this.f6986a = i;
            }

            public void b(int i) {
                this.f6987b = i;
            }

            public void c(int i) {
                this.f6988c = i;
            }
        }

        /* JADX INFO: renamed from: com.beizi.ad.model.c$b$b, reason: collision with other inner class name */
        public static class C0147b implements Serializable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private List<String> f6989a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private List<String> f6990b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private List<String> f6991c;
            private List<String> d;
            private List<String> e;
            private List<String> f;
            private List<String> g;
            private List<String> h;
            private List<String> i;
            private List<String> j;
            private List<String> k;
            private List<String> l;
            private List<String> m;
            private List<String> n;
            private List<String> o;
            private List<String> p;
            private List<String> q;

            public List<String> a() {
                return this.f6989a;
            }

            public List<String> b() {
                return this.f6990b;
            }

            public List<String> c() {
                return this.f6991c;
            }

            public List<String> d() {
                return this.d;
            }

            public void e(List<String> list) {
                this.e = list;
            }

            public void f(List<String> list) {
                this.f = list;
            }

            public void g(List<String> list) {
                this.g = list;
            }

            public void h(List<String> list) {
                this.h = list;
            }

            public void i(List<String> list) {
                this.i = list;
            }

            public void j(List<String> list) {
                this.j = list;
            }

            public void k(List<String> list) {
                this.k = list;
            }

            public void l(List<String> list) {
                this.l = list;
            }

            public void m(List<String> list) {
                this.m = list;
            }

            public void n(List<String> list) {
                this.n = list;
            }

            public void o(List<String> list) {
                this.o = list;
            }

            public void p(List<String> list) {
                this.p = list;
            }

            public void q(List<String> list) {
                this.q = list;
            }

            public void a(List<String> list) {
                this.f6989a = list;
            }

            public void b(List<String> list) {
                this.f6990b = list;
            }

            public void c(List<String> list) {
                this.f6991c = list;
            }

            public void d(List<String> list) {
                this.d = list;
            }

            public List<String> e() {
                return this.l;
            }

            public List<String> f() {
                return this.m;
            }

            public List<String> g() {
                return this.n;
            }

            public List<String> h() {
                return this.o;
            }

            public List<String> i() {
                return this.p;
            }

            public List<String> j() {
                return this.q;
            }
        }

        /* JADX INFO: renamed from: com.beizi.ad.model.c$b$c, reason: collision with other inner class name */
        public static class C0148c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private List<String> f6992a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private List<String> f6993b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private List<String> f6994c;
            private List<String> d;
            private List<String> e;
            private List<a> f;

            /* JADX INFO: renamed from: com.beizi.ad.model.c$b$c$a */
            public static class a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private int f6995a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private List<String> f6996b;

                public void a(int i) {
                    this.f6995a = i;
                }

                public void a(List<String> list) {
                    this.f6996b = list;
                }
            }

            public void a(List<String> list) {
                this.f6992a = list;
            }

            public void b(List<String> list) {
                this.f6993b = list;
            }

            public void c(List<String> list) {
                this.f6994c = list;
            }

            public void d(List<String> list) {
                this.d = list;
            }

            public void e(List<String> list) {
                this.e = list;
            }

            public void f(List<a> list) {
                this.f = list;
            }
        }

        public String a() {
            return this.f6983a;
        }

        public String b() {
            return this.f6984b;
        }

        public int c() {
            return this.f6985c;
        }

        public String d() {
            return this.d;
        }

        public String e() {
            return this.e;
        }

        public String f() {
            return this.g;
        }

        public String g() {
            return this.h;
        }

        public String h() {
            return this.i;
        }

        public j i() {
            return this.l;
        }

        public C0147b j() {
            return this.m;
        }

        public C0148c k() {
            return this.n;
        }

        public List<j> l() {
            return this.o;
        }

        public String m() {
            return this.p;
        }

        public String n() {
            return this.q;
        }

        public String o() {
            return this.r;
        }

        public String p() {
            return this.s;
        }

        public String q() {
            return this.t;
        }

        public String r() {
            return this.u;
        }

        public String s() {
            return this.v;
        }

        public a t() {
            return this.w;
        }

        public String u() {
            return this.x;
        }

        public String v() {
            return this.y;
        }

        public String w() {
            return this.z;
        }

        public String x() {
            return this.A;
        }

        public int y() {
            return this.B;
        }

        public void a(String str) {
            this.f6983a = str;
        }

        public void b(String str) {
            this.f6984b = str;
        }

        public void c(String str) {
            this.d = str;
        }

        public void d(String str) {
            this.e = str;
        }

        public void e(String str) {
            this.f = str;
        }

        public void f(String str) {
            this.g = str;
        }

        public void g(String str) {
            this.h = str;
        }

        public void h(String str) {
            this.p = str;
        }

        public void i(String str) {
            this.q = str;
        }

        public void j(String str) {
            this.r = str;
        }

        public void k(String str) {
            this.s = str;
        }

        public void l(String str) {
            this.t = str;
        }

        public void m(String str) {
            this.u = str;
        }

        public void n(String str) {
            this.v = str;
        }

        public void o(String str) {
            this.x = str;
        }

        public void p(String str) {
            this.y = str;
        }

        public void q(String str) {
            this.z = str;
        }

        public void r(String str) {
            this.A = str;
        }

        public void a(int i) {
            this.f6985c = i;
        }

        public void b(int i) {
            this.k = i;
        }

        public void c(int i) {
            this.B = i;
        }

        public void a(boolean z) {
            this.j = z;
        }

        public void a(C0147b c0147b) {
            this.m = c0147b;
        }

        public void a(C0148c c0148c) {
            this.n = c0148c;
        }

        public void a(List<j> list) {
            this.o = list;
        }

        public void a(a aVar) {
            this.w = aVar;
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.model.c$c, reason: collision with other inner class name */
    public static class C0149c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f6997a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f6998b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f6999c;
        private String d;

        public String a() {
            return this.f6997a;
        }

        public String b() {
            return this.f6998b;
        }

        public String c() {
            return this.f6999c;
        }

        public String d() {
            return this.d;
        }

        public void a(String str) {
            this.f6997a = str;
        }

        public void b(String str) {
            this.f6998b = str;
        }

        public void c(String str) {
            this.f6999c = str;
        }

        public void d(String str) {
            this.d = str;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f7000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b f7001b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private C0149c f7002c;
        private List<a> d;
        private List<g> e;
        private String f;
        private String g;
        private e h;
        private String i;
        private int j;
        private k k;
        private String l;
        private String m;
        private String n;

        public String a() {
            return this.f7000a;
        }

        public String b() {
            return this.g;
        }

        public b c() {
            return this.f7001b;
        }

        public int d() {
            List<a> list = this.d;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        public C0149c e() {
            return this.f7002c;
        }

        public List<a> f() {
            return this.d;
        }

        public List<g> g() {
            return this.e;
        }

        public int h() {
            List<g> list = this.e;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        public String i() {
            return this.f;
        }

        public e j() {
            return this.h;
        }

        public String k() {
            return this.i;
        }

        public int l() {
            return this.j;
        }

        public k m() {
            return this.k;
        }

        public String n() {
            return this.l;
        }

        public String o() {
            return this.m;
        }

        public String p() {
            return this.n;
        }

        public void a(String str) {
            this.f7000a = str;
        }

        public void b(String str) {
            this.g = str;
        }

        public void c(String str) {
            this.f = str;
        }

        public void d(String str) {
            this.i = str;
        }

        public void e(String str) {
            this.l = str;
        }

        public void f(String str) {
            this.m = str;
        }

        public void g(String str) {
            this.n = str;
        }

        public void a(b bVar) {
            this.f7001b = bVar;
        }

        public void a(C0149c c0149c) {
            this.f7002c = c0149c;
        }

        public void a(List<a> list) {
            this.d = list;
        }

        public void a(e eVar) {
            this.h = eVar;
        }

        public void a(int i) {
            this.j = i;
        }

        public void a(k kVar) {
            this.k = kVar;
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f7003a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private double f7004b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private double f7005c;

        public boolean a() {
            return this.f7003a;
        }

        public double b() {
            return this.f7004b;
        }

        public double c() {
            return this.f7005c;
        }

        public void a(boolean z) {
            this.f7003a = z;
        }

        public void b(double d) {
            this.f7005c = d;
        }

        public void a(double d) {
            this.f7004b = d;
        }
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f7006a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f7007b;

        public String a() {
            return this.f7006a;
        }

        public String b() {
            return this.f7007b;
        }

        public void a(String str) {
            this.f7006a = str;
        }

        public void b(String str) {
            this.f7007b = str;
        }
    }

    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f7008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f7009b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f7010c;

        public String a() {
            return this.f7008a;
        }

        public String b() {
            return this.f7009b;
        }

        public String c() {
            return this.f7010c;
        }
    }

    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f7011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f7012b;

        public String a() {
            return this.f7011a;
        }

        public String b() {
            return this.f7012b;
        }

        public void a(String str) {
            this.f7011a = str;
        }

        public void b(String str) {
            this.f7012b = str;
        }
    }

    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7013a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f7014b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f7015c = -1;
        private int d = -1;
        private String e;
        private String f;
        private String g;

        public int a() {
            return this.f7013a;
        }

        public int b() {
            return this.f7014b;
        }

        public int c() {
            return this.f7015c;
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

        public void a(int i) {
            this.f7013a = i;
        }

        public void b(int i) {
            this.f7014b = i;
        }

        public void c(int i) {
            this.f7015c = i;
        }

        public void d(int i) {
            this.d = i;
        }

        public void a(String str) {
            this.e = str;
        }

        public void b(String str) {
            this.f = str;
        }

        public void c(String str) {
            this.g = str;
        }
    }

    public static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f7016a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f7017b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f7018c;
        private String d;
        private String e;
        private String f;
        private String g;
        private String h;
        private String i;
        private String j;

        public String a() {
            return this.f7016a;
        }

        public String b() {
            return this.f7017b;
        }

        public String c() {
            return this.f7018c;
        }

        public String d() {
            return this.d;
        }

        public String e() {
            return this.e;
        }

        public void f(String str) {
            this.f = str;
        }

        public void g(String str) {
            this.g = str;
        }

        public void h(String str) {
            this.h = str;
        }

        public void i(String str) {
            this.i = str;
        }

        public void j(String str) {
            this.j = str;
        }

        public void a(String str) {
            this.f7016a = str;
        }

        public void b(String str) {
            this.f7017b = str;
        }

        public void c(String str) {
            this.f7018c = str;
        }

        public void d(String str) {
            this.d = str;
        }

        public void e(String str) {
            this.e = str;
        }

        public String f() {
            return this.g;
        }

        public String g() {
            return this.h;
        }

        public String h() {
            return this.i;
        }

        public String i() {
            return this.j;
        }
    }

    public static class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7019a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f7020b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f7021c;
        private int d;

        public int a() {
            return this.f7019a;
        }

        public int b() {
            return this.f7020b;
        }

        public int c() {
            return this.f7021c;
        }

        public int d() {
            return this.d;
        }

        public void a(int i) {
            this.f7019a = i;
        }

        public void b(int i) {
            this.f7020b = i;
        }

        public void c(int i) {
            this.f7021c = i;
        }

        public void d(int i) {
            this.d = i;
        }
    }

    public static class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7022a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f7023b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f7024c;
        private long d;
        private List<m> e;

        public int a() {
            List<m> list = this.e;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        public int b() {
            return this.f7022a;
        }

        public List<m> c() {
            return this.e;
        }

        /* JADX WARN: Removed duplicated region for block: B:113:0x062e A[Catch: Exception -> 0x0639, TryCatch #21 {Exception -> 0x0639, blocks: (B:111:0x0628, B:113:0x062e, B:114:0x0635), top: B:297:0x0628 }] */
        /* JADX WARN: Removed duplicated region for block: B:125:0x064f  */
        /* JADX WARN: Removed duplicated region for block: B:140:0x06a6 A[Catch: JSONException -> 0x0875, TryCatch #6 {JSONException -> 0x0875, blocks: (B:9:0x00a0, B:11:0x00ad, B:14:0x018f, B:16:0x0195, B:18:0x019d, B:21:0x01ce, B:23:0x01d4, B:25:0x0203, B:26:0x020d, B:28:0x0213, B:30:0x0219, B:32:0x023c, B:33:0x0243, B:35:0x024f, B:36:0x0260, B:38:0x0278, B:40:0x0280, B:41:0x02ac, B:43:0x02bb, B:44:0x02c2, B:46:0x02cf, B:48:0x02db, B:49:0x02e1, B:51:0x02e7, B:53:0x02ed, B:54:0x034f, B:55:0x0352, B:56:0x0355, B:58:0x03fb, B:59:0x04db, B:61:0x04e8, B:64:0x053b, B:66:0x0541, B:68:0x0547, B:70:0x056a, B:71:0x056f, B:72:0x0572, B:90:0x05b5, B:89:0x05b2, B:138:0x069e, B:140:0x06a6, B:141:0x06ad, B:143:0x06dd, B:137:0x069b, B:144:0x06f0, B:239:0x0823, B:238:0x0820, B:73:0x0575, B:75:0x057b, B:77:0x0586, B:79:0x058c, B:80:0x0593, B:82:0x0599, B:83:0x05a0, B:85:0x05a6, B:86:0x05ad), top: B:267:0x00a0, inners: #4 }] */
        /* JADX WARN: Removed duplicated region for block: B:265:0x0617 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static l c(String str) throws JSONException {
            l lVar;
            JSONArray jSONArray;
            int i;
            String str2;
            String str3;
            ArrayList arrayList;
            String str4;
            String str5;
            String str6;
            String str7;
            String str8;
            String str9;
            String str10;
            String str11;
            String str12;
            String str13;
            String str14;
            String str15;
            m mVar;
            JSONObject jSONObject;
            JSONObject jSONObjectOptJSONObject;
            String str16;
            JSONArray jSONArray2;
            int i2;
            ArrayList arrayList2;
            String str17;
            String str18;
            String str19;
            String str20;
            String str21;
            String str22;
            String str23;
            String str24;
            String str25;
            ArrayList arrayList3;
            JSONObject jSONObjectOptJSONObject2;
            JSONArray jSONArray3;
            String str26;
            String str27;
            String str28;
            String str29;
            JSONArray jSONArray4;
            String str30 = "webDeepLink";
            String str31 = "isCloseConfirm";
            String str32 = "angle";
            String str33 = "maxAcc";
            String str34 = "forceUnreal";
            String str35 = "rewardedVideo";
            String str36 = "expireSec";
            String str37 = "customData";
            String str38 = "winPriceMax";
            String str39 = "winPriceMin";
            String str40 = "isLastLook";
            String str41 = "auctionType";
            String strB = com.beizi.ad.lance.a.a.b(com.beizi.ad.lance.a.l.a(), str);
            StringBuilder sb = new StringBuilder();
            String str42 = "effectRate";
            sb.append("decryptStr = ");
            sb.append(strB);
            com.beizi.ad.lance.a.m.d("ServerResponse", sb.toString());
            JSONObject jSONObject2 = new JSONObject(strB);
            l lVar2 = new l();
            try {
                lVar2.a(jSONObject2.optString("errcode"));
                lVar2.b(jSONObject2.optString("errmsg"));
                lVar2.a(jSONObject2.optInt("status"));
                String str43 = "raiseSortPrice";
                String str44 = "auctionStrategy";
                lVar2.a(jSONObject2.optLong("ts"));
                JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("spaceInfo");
                ArrayList arrayList4 = new ArrayList();
                if (!b(jSONArrayOptJSONArray)) {
                    return lVar2;
                }
                int i3 = 0;
                while (i3 < jSONArrayOptJSONArray.length()) {
                    l lVar3 = lVar2;
                    try {
                        m mVar2 = new m();
                        ArrayList arrayList5 = arrayList4;
                        JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i3);
                        if (jSONObjectOptJSONObject3 != null) {
                            mVar2.a(jSONObjectOptJSONObject3.optString("spaceID"));
                            mVar2.b(jSONObjectOptJSONObject3.optString("spaceParam"));
                            mVar2.a(f.a.a(jSONObjectOptJSONObject3.optInt("adpType")));
                            mVar2.a(jSONObjectOptJSONObject3.optInt("refreshInterval"));
                            mVar2.a(f.h.a(jSONObjectOptJSONObject3.optInt("screenDirection")));
                            mVar2.c(jSONObjectOptJSONObject3.optString(MediaFormat.KEY_WIDTH));
                            mVar2.d(jSONObjectOptJSONObject3.optString(MediaFormat.KEY_HEIGHT));
                            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("adpPosition");
                            jSONArray = jSONArrayOptJSONArray;
                            h hVar = new h();
                            i = i3;
                            hVar.a(jSONObjectOptJSONObject4.optString("x"));
                            hVar.b(jSONObjectOptJSONObject4.optString("y"));
                            mVar2.a(hVar);
                            mVar2.a(jSONObjectOptJSONObject3.optBoolean("autoClose"));
                            mVar2.b(jSONObjectOptJSONObject3.optInt("maxTime"));
                            mVar2.b(jSONObjectOptJSONObject3.optBoolean("manualClosable"));
                            mVar2.c(jSONObjectOptJSONObject3.optInt("minTime"));
                            mVar2.c(jSONObjectOptJSONObject3.optBoolean("wifiPreload"));
                            mVar2.d(jSONObjectOptJSONObject3.optBoolean(MuteMemberAttachment.TAG_MUTE));
                            mVar2.e(jSONObjectOptJSONObject3.optBoolean("fullScreen"));
                            mVar2.f(jSONObjectOptJSONObject3.optBoolean("autoPlay"));
                            mVar2.d(jSONObjectOptJSONObject3.optInt("orgID"));
                            mVar2.e(jSONObjectOptJSONObject3.optInt("contentType"));
                            mVar2.e(jSONObjectOptJSONObject3.optString("appID"));
                            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject3.optJSONArray("adResponse");
                            ArrayList arrayList6 = new ArrayList();
                            if (b(jSONArrayOptJSONArray2)) {
                                jSONObject = jSONObjectOptJSONObject3;
                                int i4 = 0;
                                while (i4 < jSONArrayOptJSONArray2.length()) {
                                    m mVar3 = mVar2;
                                    JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray2.optJSONObject(i4);
                                    if (jSONObjectOptJSONObject5 != null) {
                                        jSONArray2 = jSONArrayOptJSONArray2;
                                        d dVar = new d();
                                        dVar.a(jSONObjectOptJSONObject5.optString("extInfo"));
                                        dVar.b(jSONObjectOptJSONObject5.optString("adid"));
                                        JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject5.optJSONArray("contentInfo");
                                        i2 = i4;
                                        ArrayList arrayList7 = new ArrayList();
                                        if (b(jSONArrayOptJSONArray3)) {
                                            str25 = str36;
                                            arrayList3 = arrayList6;
                                            int i5 = 0;
                                            while (i5 < jSONArrayOptJSONArray3.length()) {
                                                JSONObject jSONObjectOptJSONObject6 = jSONArrayOptJSONArray3.optJSONObject(i5);
                                                JSONArray jSONArray5 = jSONArrayOptJSONArray3;
                                                a aVar = new a();
                                                String str45 = str35;
                                                aVar.a(jSONObjectOptJSONObject6.optString("template"));
                                                aVar.a(f.EnumC0151f.a(jSONObjectOptJSONObject6.optInt("renderType")));
                                                JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject6.optJSONArray("adcontentSlot");
                                                if (b(jSONArrayOptJSONArray4)) {
                                                    ArrayList arrayList8 = new ArrayList();
                                                    str26 = str32;
                                                    str27 = str33;
                                                    int i6 = 0;
                                                    while (i6 < jSONArrayOptJSONArray4.length()) {
                                                        JSONObject jSONObjectOptJSONObject7 = jSONArrayOptJSONArray4.optJSONObject(i6);
                                                        if (jSONObjectOptJSONObject7 != null) {
                                                            jSONArray4 = jSONArrayOptJSONArray4;
                                                            f fVar = new f();
                                                            str29 = str34;
                                                            fVar.a(jSONObjectOptJSONObject7.optString(FileAttachment.KEY_MD5));
                                                            fVar.b(jSONObjectOptJSONObject7.optString("content"));
                                                            arrayList8.add(fVar);
                                                        } else {
                                                            str29 = str34;
                                                            jSONArray4 = jSONArrayOptJSONArray4;
                                                        }
                                                        i6++;
                                                        jSONArrayOptJSONArray4 = jSONArray4;
                                                        str34 = str29;
                                                    }
                                                    str28 = str34;
                                                    aVar.a(arrayList8);
                                                } else {
                                                    str26 = str32;
                                                    str27 = str33;
                                                    str28 = str34;
                                                }
                                                arrayList7.add(aVar);
                                                i5++;
                                                jSONArrayOptJSONArray3 = jSONArray5;
                                                str35 = str45;
                                                str32 = str26;
                                                str33 = str27;
                                                str34 = str28;
                                            }
                                            str21 = str32;
                                            str22 = str33;
                                            str23 = str34;
                                            str24 = str35;
                                            dVar.a(arrayList7);
                                        } else {
                                            str21 = str32;
                                            str22 = str33;
                                            str23 = str34;
                                            str24 = str35;
                                            str25 = str36;
                                            arrayList3 = arrayList6;
                                        }
                                        JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject5.optJSONObject("adLogo");
                                        if (jSONObjectOptJSONObject8 != null) {
                                            C0149c c0149c = new C0149c();
                                            c0149c.b(jSONObjectOptJSONObject8.optString("adLabel"));
                                            c0149c.a(jSONObjectOptJSONObject8.optString("adLabelUrl"));
                                            c0149c.d(jSONObjectOptJSONObject8.optString("sourceLabel"));
                                            c0149c.c(jSONObjectOptJSONObject8.optString("sourceUrl"));
                                            dVar.a(c0149c);
                                        }
                                        dVar.c(jSONObjectOptJSONObject5.optString("price"));
                                        if (jSONObjectOptJSONObject5.has("secondPrice")) {
                                            dVar.d(jSONObjectOptJSONObject5.optString("secondPrice"));
                                        }
                                        b bVar = new b();
                                        JSONObject jSONObjectOptJSONObject9 = jSONObjectOptJSONObject5.optJSONObject("interactInfo");
                                        if (jSONObjectOptJSONObject9 != null) {
                                            JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject9.optJSONArray("thirdpartInfo");
                                            if (b(jSONArrayOptJSONArray5)) {
                                                ArrayList arrayList9 = new ArrayList();
                                                for (int i7 = 0; i7 < jSONArrayOptJSONArray5.length(); i7++) {
                                                    JSONObject jSONObjectOptJSONObject10 = jSONArrayOptJSONArray5.optJSONObject(i7);
                                                    if (jSONObjectOptJSONObject10 != null) {
                                                        j jVar = new j();
                                                        jVar.b(jSONObjectOptJSONObject10.optString(Constants.KEYS.EXPOSED_CLICK_URL_KEY));
                                                        jVar.a(jSONObjectOptJSONObject10.optString("viewUrl"));
                                                        jVar.c(jSONObjectOptJSONObject10.optString("convertUrl"));
                                                        jVar.g(jSONObjectOptJSONObject10.optString("onFinish"));
                                                        jVar.e(jSONObjectOptJSONObject10.optString("onPause"));
                                                        jVar.f(jSONObjectOptJSONObject10.optString("onRecover"));
                                                        jVar.d(jSONObjectOptJSONObject10.optString("onStart"));
                                                        jVar.h(jSONObjectOptJSONObject10.optString("percent25"));
                                                        jVar.i(jSONObjectOptJSONObject10.optString("percent50"));
                                                        jVar.j(jSONObjectOptJSONObject10.optString("percent75"));
                                                        arrayList9.add(jVar);
                                                    }
                                                }
                                                bVar.a(arrayList9);
                                            }
                                            bVar.c(jSONObjectOptJSONObject9.optString("apkName"));
                                            bVar.f(jSONObjectOptJSONObject9.optString("appDesc"));
                                            bVar.h(jSONObjectOptJSONObject9.optString("appVersion"));
                                            bVar.i(jSONObjectOptJSONObject9.optString("appDeveloper"));
                                            bVar.j(jSONObjectOptJSONObject9.optString("appPermissionsDesc"));
                                            bVar.k(jSONObjectOptJSONObject9.optString("appPermissionsUrl"));
                                            bVar.l(jSONObjectOptJSONObject9.optString("appPrivacyUrl"));
                                            bVar.m(jSONObjectOptJSONObject9.optString("appIconURL"));
                                            bVar.n(jSONObjectOptJSONObject9.optString("appintro"));
                                            bVar.g(jSONObjectOptJSONObject9.optString("appDownloadURL"));
                                            bVar.e(jSONObjectOptJSONObject9.optString("appStoreID"));
                                            bVar.a(jSONObjectOptJSONObject9.optString("landingPageUrl"));
                                            bVar.b(jSONObjectOptJSONObject9.optString("deeplinkUrl"));
                                            bVar.a(jSONObjectOptJSONObject9.optInt("interactType"));
                                            bVar.d(jSONObjectOptJSONObject9.optString(com.taobao.accs.common.Constants.KEY_PACKAGE_NAME));
                                            bVar.a(jSONObjectOptJSONObject9.optBoolean("useBuiltInBrow"));
                                            bVar.b(jSONObjectOptJSONObject9.optInt("openExternal"));
                                            JSONObject jSONObjectOptJSONObject11 = jSONObjectOptJSONObject9.optJSONObject("followTrackExt");
                                            b.C0147b c0147b = new b.C0147b();
                                            if (jSONObjectOptJSONObject11 != null) {
                                                c0147b.a(a(jSONObjectOptJSONObject11.optJSONArray("open")));
                                                c0147b.b(a(jSONObjectOptJSONObject11.optJSONArray("beginDownload")));
                                                c0147b.c(a(jSONObjectOptJSONObject11.optJSONArray("download")));
                                                c0147b.d(a(jSONObjectOptJSONObject11.optJSONArray("beginInstall")));
                                                c0147b.e(a(jSONObjectOptJSONObject11.optJSONArray("install")));
                                                c0147b.f(a(jSONObjectOptJSONObject11.optJSONArray("active")));
                                                c0147b.g(a(jSONObjectOptJSONObject11.optJSONArray("close")));
                                                c0147b.h(a(jSONObjectOptJSONObject11.optJSONArray("showSlide")));
                                                c0147b.j(a(jSONObjectOptJSONObject11.optJSONArray("pageClose")));
                                                c0147b.i(a(jSONObjectOptJSONObject11.optJSONArray("pageLoad")));
                                                c0147b.k(a(jSONObjectOptJSONObject11.optJSONArray("pageAction")));
                                                c0147b.l(a(jSONObjectOptJSONObject11.optJSONArray("deepLinkSuccess")));
                                                c0147b.m(a(jSONObjectOptJSONObject11.optJSONArray("realDeepLinkSuccess")));
                                                c0147b.n(a(jSONObjectOptJSONObject11.optJSONArray("deepLinkFail")));
                                                c0147b.o(a(jSONObjectOptJSONObject11.optJSONArray("dpAppInstalled")));
                                                c0147b.p(a(jSONObjectOptJSONObject11.optJSONArray("dpAppNotInstalled")));
                                                bVar.a(c0147b);
                                                c0147b.q(a(jSONObjectOptJSONObject11.optJSONArray("realDeepLinkFail")));
                                            }
                                            JSONObject jSONObjectOptJSONObject12 = jSONObjectOptJSONObject9.optJSONObject("videoTrackExt");
                                            b.C0148c c0148c = new b.C0148c();
                                            if (jSONObjectOptJSONObject12 != null) {
                                                c0148c.a(a(jSONObjectOptJSONObject12.optJSONArray(cj.r)));
                                                c0148c.b(a(jSONObjectOptJSONObject12.optJSONArray("pause")));
                                                c0148c.c(a(jSONObjectOptJSONObject12.optJSONArray("continue")));
                                                c0148c.d(a(jSONObjectOptJSONObject12.optJSONArray("exit")));
                                                c0148c.e(a(jSONObjectOptJSONObject12.optJSONArray("complete")));
                                                JSONArray jSONArrayOptJSONArray6 = jSONObjectOptJSONObject12.optJSONArray("showTrack");
                                                ArrayList arrayList10 = new ArrayList();
                                                if (b(jSONArrayOptJSONArray6)) {
                                                    int i8 = 0;
                                                    while (i8 < jSONArrayOptJSONArray6.length()) {
                                                        JSONObject jSONObjectOptJSONObject13 = jSONArrayOptJSONArray6.optJSONObject(i8);
                                                        if (jSONObjectOptJSONObject13 != null) {
                                                            b.C0148c.a aVar2 = new b.C0148c.a();
                                                            jSONArray3 = jSONArrayOptJSONArray6;
                                                            aVar2.a(jSONObjectOptJSONObject13.optInt("t"));
                                                            aVar2.a(a(jSONObjectOptJSONObject13.optJSONArray("url")));
                                                            arrayList10.add(aVar2);
                                                        } else {
                                                            jSONArray3 = jSONArrayOptJSONArray6;
                                                        }
                                                        i8++;
                                                        jSONArrayOptJSONArray6 = jSONArray3;
                                                    }
                                                    c0148c.f(arrayList10);
                                                }
                                                bVar.a(c0148c);
                                            }
                                            try {
                                                if (jSONObjectOptJSONObject9.has("ext")) {
                                                    JSONObject jSONObject3 = jSONObjectOptJSONObject9.getJSONObject("ext");
                                                    b.a aVar3 = new b.a();
                                                    if (jSONObject3 != null) {
                                                        if (jSONObject3.has("canJumpStore")) {
                                                            aVar3.a(jSONObject3.optInt("canJumpStore"));
                                                        }
                                                        if (jSONObject3.has(str31)) {
                                                            aVar3.b(jSONObject3.optInt(str31));
                                                        }
                                                        if (jSONObject3.has(str30)) {
                                                            aVar3.c(jSONObject3.optInt(str30));
                                                        }
                                                        bVar.a(aVar3);
                                                    }
                                                }
                                            } catch (JSONException e) {
                                                e.printStackTrace();
                                            }
                                            bVar.o(jSONObjectOptJSONObject9.optString("miniProgramId"));
                                            bVar.p(jSONObjectOptJSONObject9.optString("miniProgramPath"));
                                            bVar.q(jSONObjectOptJSONObject9.optString("miniProgramExt"));
                                            bVar.r(jSONObjectOptJSONObject9.optString("wechat_canvas"));
                                            bVar.c(jSONObjectOptJSONObject9.optInt("isMiniProgram"));
                                            dVar.a(bVar);
                                        }
                                        try {
                                        } catch (Exception e2) {
                                            e = e2;
                                            str18 = str24;
                                            str17 = str21;
                                            str19 = str22;
                                            str20 = str23;
                                        }
                                        if (jSONObjectOptJSONObject5.has("sensor")) {
                                            try {
                                                JSONObject jSONObjectOptJSONObject14 = jSONObjectOptJSONObject5.optJSONObject("sensor");
                                                if (jSONObjectOptJSONObject14 != null) {
                                                    e eVar = new e();
                                                    str20 = str23;
                                                    try {
                                                        if (jSONObjectOptJSONObject14.has(str20)) {
                                                            try {
                                                                eVar.a(jSONObjectOptJSONObject14.optBoolean(str20));
                                                                str19 = str22;
                                                                try {
                                                                    if (jSONObjectOptJSONObject14.has(str19)) {
                                                                        try {
                                                                            eVar.a(jSONObjectOptJSONObject14.optDouble(str19));
                                                                        } catch (Exception e3) {
                                                                            e = e3;
                                                                            str18 = str24;
                                                                            str17 = str21;
                                                                            e.printStackTrace();
                                                                            str36 = str25;
                                                                            if (jSONObjectOptJSONObject5.has(str36)) {
                                                                            }
                                                                            dVar.e(jSONObjectOptJSONObject5.optString("requestUUID"));
                                                                            dVar.f(jSONObjectOptJSONObject5.optString("orderId"));
                                                                            dVar.g(jSONObjectOptJSONObject5.optString("adxCrid"));
                                                                            arrayList2 = arrayList3;
                                                                            arrayList2.add(dVar);
                                                                            i4 = i2 + 1;
                                                                            arrayList6 = arrayList2;
                                                                            mVar2 = mVar3;
                                                                            jSONArrayOptJSONArray2 = jSONArray2;
                                                                            String str46 = str17;
                                                                            str35 = str18;
                                                                            str32 = str46;
                                                                            String str47 = str19;
                                                                            str34 = str20;
                                                                            str33 = str47;
                                                                        }
                                                                    }
                                                                    str17 = str21;
                                                                } catch (Exception e4) {
                                                                    e = e4;
                                                                    str17 = str21;
                                                                }
                                                                try {
                                                                    if (jSONObjectOptJSONObject14.has(str17)) {
                                                                        eVar.b(jSONObjectOptJSONObject14.optDouble(str17));
                                                                    }
                                                                    dVar.a(eVar);
                                                                } catch (Exception e5) {
                                                                    e = e5;
                                                                    str18 = str24;
                                                                    e.printStackTrace();
                                                                    str36 = str25;
                                                                    if (jSONObjectOptJSONObject5.has(str36)) {
                                                                    }
                                                                    dVar.e(jSONObjectOptJSONObject5.optString("requestUUID"));
                                                                    dVar.f(jSONObjectOptJSONObject5.optString("orderId"));
                                                                    dVar.g(jSONObjectOptJSONObject5.optString("adxCrid"));
                                                                    arrayList2 = arrayList3;
                                                                    arrayList2.add(dVar);
                                                                    i4 = i2 + 1;
                                                                    arrayList6 = arrayList2;
                                                                    mVar2 = mVar3;
                                                                    jSONArrayOptJSONArray2 = jSONArray2;
                                                                    String str462 = str17;
                                                                    str35 = str18;
                                                                    str32 = str462;
                                                                    String str472 = str19;
                                                                    str34 = str20;
                                                                    str33 = str472;
                                                                }
                                                            } catch (Exception e6) {
                                                                e = e6;
                                                                str18 = str24;
                                                                str17 = str21;
                                                                str19 = str22;
                                                                e.printStackTrace();
                                                                str36 = str25;
                                                                if (jSONObjectOptJSONObject5.has(str36)) {
                                                                }
                                                                dVar.e(jSONObjectOptJSONObject5.optString("requestUUID"));
                                                                dVar.f(jSONObjectOptJSONObject5.optString("orderId"));
                                                                dVar.g(jSONObjectOptJSONObject5.optString("adxCrid"));
                                                                arrayList2 = arrayList3;
                                                                arrayList2.add(dVar);
                                                                i4 = i2 + 1;
                                                                arrayList6 = arrayList2;
                                                                mVar2 = mVar3;
                                                                jSONArrayOptJSONArray2 = jSONArray2;
                                                                String str4622 = str17;
                                                                str35 = str18;
                                                                str32 = str4622;
                                                                String str4722 = str19;
                                                                str34 = str20;
                                                                str33 = str4722;
                                                            }
                                                        } else {
                                                            str19 = str22;
                                                            if (jSONObjectOptJSONObject14.has(str19)) {
                                                            }
                                                            str17 = str21;
                                                            if (jSONObjectOptJSONObject14.has(str17)) {
                                                            }
                                                            dVar.a(eVar);
                                                        }
                                                    } catch (Exception e7) {
                                                        e = e7;
                                                        str17 = str21;
                                                        str19 = str22;
                                                    }
                                                } else {
                                                    str17 = str21;
                                                    str19 = str22;
                                                    str20 = str23;
                                                }
                                                str18 = str24;
                                                try {
                                                    if (jSONObjectOptJSONObject5.has(str18) && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject5.optJSONObject(str18)) != null) {
                                                        k kVar = new k();
                                                        kVar.a(jSONObjectOptJSONObject2.optInt("optimizeType"));
                                                        kVar.b(jSONObjectOptJSONObject2.optInt("optimizeTime"));
                                                        kVar.c(jSONObjectOptJSONObject2.optInt("showTime"));
                                                        kVar.d(jSONObjectOptJSONObject2.optInt("awardTime"));
                                                        dVar.a(kVar);
                                                    }
                                                } catch (Exception e8) {
                                                    e = e8;
                                                    e.printStackTrace();
                                                }
                                            } catch (Exception e9) {
                                                e = e9;
                                                str17 = str21;
                                                str19 = str22;
                                                str20 = str23;
                                            }
                                            str36 = str25;
                                            if (jSONObjectOptJSONObject5.has(str36)) {
                                                dVar.a(jSONObjectOptJSONObject5.optInt(str36));
                                            }
                                            dVar.e(jSONObjectOptJSONObject5.optString("requestUUID"));
                                            dVar.f(jSONObjectOptJSONObject5.optString("orderId"));
                                            dVar.g(jSONObjectOptJSONObject5.optString("adxCrid"));
                                            arrayList2 = arrayList3;
                                            arrayList2.add(dVar);
                                        }
                                    } else {
                                        jSONArray2 = jSONArrayOptJSONArray2;
                                        i2 = i4;
                                        arrayList2 = arrayList6;
                                        String str48 = str35;
                                        str17 = str32;
                                        str18 = str48;
                                        String str49 = str34;
                                        str19 = str33;
                                        str20 = str49;
                                    }
                                    i4 = i2 + 1;
                                    arrayList6 = arrayList2;
                                    mVar2 = mVar3;
                                    jSONArrayOptJSONArray2 = jSONArray2;
                                    String str46222 = str17;
                                    str35 = str18;
                                    str32 = str46222;
                                    String str47222 = str19;
                                    str34 = str20;
                                    str33 = str47222;
                                }
                                mVar = mVar2;
                                String str50 = str35;
                                str12 = str32;
                                str13 = str50;
                                String str51 = str34;
                                str14 = str33;
                                str15 = str51;
                                mVar.a(arrayList6);
                            } else {
                                mVar = mVar2;
                                jSONObject = jSONObjectOptJSONObject3;
                                String str52 = str35;
                                str12 = str32;
                                str13 = str52;
                                String str53 = str34;
                                str14 = str33;
                                str15 = str53;
                            }
                            str3 = str44;
                            JSONObject jSONObject4 = jSONObject;
                            try {
                                if (!jSONObject4.has(str3) || (jSONObjectOptJSONObject = jSONObject4.optJSONObject(str3)) == null) {
                                    str2 = str43;
                                    str4 = str30;
                                    str5 = str38;
                                    str6 = str39;
                                    str7 = str40;
                                    str8 = str41;
                                    str9 = str42;
                                    str10 = str31;
                                    str11 = str37;
                                } else {
                                    i iVar = new i();
                                    str2 = str43;
                                    try {
                                        if (jSONObjectOptJSONObject.has(str2)) {
                                            str4 = str30;
                                            try {
                                                iVar.a(jSONObjectOptJSONObject.optInt(str2));
                                            } catch (Exception e10) {
                                                e = e10;
                                                str5 = str38;
                                                str6 = str39;
                                                str7 = str40;
                                                str8 = str41;
                                                str9 = str42;
                                                str10 = str31;
                                                str11 = str37;
                                                e.printStackTrace();
                                                arrayList = arrayList5;
                                                arrayList.add(mVar);
                                                str37 = str11;
                                                str44 = str3;
                                                str31 = str10;
                                                jSONArrayOptJSONArray = jSONArray;
                                                arrayList4 = arrayList;
                                                str42 = str9;
                                                lVar2 = lVar3;
                                                str41 = str8;
                                                str40 = str7;
                                                str39 = str6;
                                                str38 = str5;
                                                str30 = str4;
                                                str43 = str2;
                                                i3 = i + 1;
                                                String str54 = str12;
                                                str35 = str13;
                                                str32 = str54;
                                                String str55 = str14;
                                                str34 = str15;
                                                str33 = str55;
                                            }
                                        } else {
                                            str4 = str30;
                                        }
                                        String str56 = str42;
                                        try {
                                            if (jSONObjectOptJSONObject.has(str56)) {
                                                str10 = str31;
                                                try {
                                                    iVar.b(jSONObjectOptJSONObject.optInt(str56));
                                                } catch (Exception e11) {
                                                    e = e11;
                                                    str11 = str37;
                                                    String str57 = str41;
                                                    str9 = str56;
                                                    str5 = str38;
                                                    str6 = str39;
                                                    str7 = str40;
                                                    str8 = str57;
                                                    e.printStackTrace();
                                                    arrayList = arrayList5;
                                                    arrayList.add(mVar);
                                                    str37 = str11;
                                                    str44 = str3;
                                                    str31 = str10;
                                                    jSONArrayOptJSONArray = jSONArray;
                                                    arrayList4 = arrayList;
                                                    str42 = str9;
                                                    lVar2 = lVar3;
                                                    str41 = str8;
                                                    str40 = str7;
                                                    str39 = str6;
                                                    str38 = str5;
                                                    str30 = str4;
                                                    str43 = str2;
                                                    i3 = i + 1;
                                                    String str542 = str12;
                                                    str35 = str13;
                                                    str32 = str542;
                                                    String str552 = str14;
                                                    str34 = str15;
                                                    str33 = str552;
                                                }
                                            } else {
                                                str10 = str31;
                                            }
                                            String str58 = str41;
                                            try {
                                                if (jSONObjectOptJSONObject.has(str58)) {
                                                    str9 = str56;
                                                    try {
                                                        iVar.c(jSONObjectOptJSONObject.optInt(str58));
                                                    } catch (Exception e12) {
                                                        e = e12;
                                                        str5 = str38;
                                                        str6 = str39;
                                                        str7 = str40;
                                                        str8 = str58;
                                                        str11 = str37;
                                                        e.printStackTrace();
                                                        arrayList = arrayList5;
                                                        arrayList.add(mVar);
                                                        str37 = str11;
                                                        str44 = str3;
                                                        str31 = str10;
                                                        jSONArrayOptJSONArray = jSONArray;
                                                        arrayList4 = arrayList;
                                                        str42 = str9;
                                                        lVar2 = lVar3;
                                                        str41 = str8;
                                                        str40 = str7;
                                                        str39 = str6;
                                                        str38 = str5;
                                                        str30 = str4;
                                                        str43 = str2;
                                                        i3 = i + 1;
                                                        String str5422 = str12;
                                                        str35 = str13;
                                                        str32 = str5422;
                                                        String str5522 = str14;
                                                        str34 = str15;
                                                        str33 = str5522;
                                                    }
                                                } else {
                                                    str9 = str56;
                                                }
                                                String str59 = str40;
                                                try {
                                                    if (jSONObjectOptJSONObject.has(str59)) {
                                                        str8 = str58;
                                                        try {
                                                            iVar.d(jSONObjectOptJSONObject.optInt(str59));
                                                        } catch (Exception e13) {
                                                            e = e13;
                                                            str11 = str37;
                                                            String str60 = str39;
                                                            str7 = str59;
                                                            str5 = str38;
                                                            str6 = str60;
                                                            e.printStackTrace();
                                                            arrayList = arrayList5;
                                                            arrayList.add(mVar);
                                                            str37 = str11;
                                                            str44 = str3;
                                                            str31 = str10;
                                                            jSONArrayOptJSONArray = jSONArray;
                                                            arrayList4 = arrayList;
                                                            str42 = str9;
                                                            lVar2 = lVar3;
                                                            str41 = str8;
                                                            str40 = str7;
                                                            str39 = str6;
                                                            str38 = str5;
                                                            str30 = str4;
                                                            str43 = str2;
                                                            i3 = i + 1;
                                                            String str54222 = str12;
                                                            str35 = str13;
                                                            str32 = str54222;
                                                            String str55222 = str14;
                                                            str34 = str15;
                                                            str33 = str55222;
                                                        }
                                                    } else {
                                                        str8 = str58;
                                                    }
                                                    str16 = str39;
                                                    try {
                                                        if (jSONObjectOptJSONObject.has(str16)) {
                                                            str7 = str59;
                                                            try {
                                                                iVar.a(jSONObjectOptJSONObject.optString(str16));
                                                            } catch (Exception e14) {
                                                                e = e14;
                                                                str5 = str38;
                                                                str6 = str16;
                                                                str11 = str37;
                                                                e.printStackTrace();
                                                                arrayList = arrayList5;
                                                                arrayList.add(mVar);
                                                                str37 = str11;
                                                                str44 = str3;
                                                                str31 = str10;
                                                                jSONArrayOptJSONArray = jSONArray;
                                                                arrayList4 = arrayList;
                                                                str42 = str9;
                                                                lVar2 = lVar3;
                                                                str41 = str8;
                                                                str40 = str7;
                                                                str39 = str6;
                                                                str38 = str5;
                                                                str30 = str4;
                                                                str43 = str2;
                                                                i3 = i + 1;
                                                                String str542222 = str12;
                                                                str35 = str13;
                                                                str32 = str542222;
                                                                String str552222 = str14;
                                                                str34 = str15;
                                                                str33 = str552222;
                                                            }
                                                        } else {
                                                            str7 = str59;
                                                        }
                                                        str5 = str38;
                                                    } catch (Exception e15) {
                                                        e = e15;
                                                        str7 = str59;
                                                    }
                                                } catch (Exception e16) {
                                                    e = e16;
                                                    str8 = str58;
                                                }
                                            } catch (Exception e17) {
                                                e = e17;
                                                str9 = str56;
                                            }
                                        } catch (Exception e18) {
                                            e = e18;
                                            str10 = str31;
                                        }
                                    } catch (Exception e19) {
                                        e = e19;
                                        str4 = str30;
                                        str5 = str38;
                                        str6 = str39;
                                        str7 = str40;
                                        str8 = str41;
                                        str9 = str42;
                                        str10 = str31;
                                        str11 = str37;
                                        e.printStackTrace();
                                        arrayList = arrayList5;
                                        arrayList.add(mVar);
                                        str37 = str11;
                                        str44 = str3;
                                        str31 = str10;
                                        jSONArrayOptJSONArray = jSONArray;
                                        arrayList4 = arrayList;
                                        str42 = str9;
                                        lVar2 = lVar3;
                                        str41 = str8;
                                        str40 = str7;
                                        str39 = str6;
                                        str38 = str5;
                                        str30 = str4;
                                        str43 = str2;
                                        i3 = i + 1;
                                        String str5422222 = str12;
                                        str35 = str13;
                                        str32 = str5422222;
                                        String str5522222 = str14;
                                        str34 = str15;
                                        str33 = str5522222;
                                    }
                                    try {
                                        if (jSONObjectOptJSONObject.has(str5)) {
                                            str6 = str16;
                                            try {
                                                iVar.b(jSONObjectOptJSONObject.optString(str5));
                                            } catch (Exception e20) {
                                                e = e20;
                                                str11 = str37;
                                                e.printStackTrace();
                                                arrayList = arrayList5;
                                                arrayList.add(mVar);
                                                str37 = str11;
                                                str44 = str3;
                                                str31 = str10;
                                                jSONArrayOptJSONArray = jSONArray;
                                                arrayList4 = arrayList;
                                                str42 = str9;
                                                lVar2 = lVar3;
                                                str41 = str8;
                                                str40 = str7;
                                                str39 = str6;
                                                str38 = str5;
                                                str30 = str4;
                                                str43 = str2;
                                                i3 = i + 1;
                                                String str54222222 = str12;
                                                str35 = str13;
                                                str32 = str54222222;
                                                String str55222222 = str14;
                                                str34 = str15;
                                                str33 = str55222222;
                                            }
                                        } else {
                                            str6 = str16;
                                        }
                                        str11 = str37;
                                        try {
                                            if (jSONObjectOptJSONObject.has(str11)) {
                                                iVar.c(jSONObjectOptJSONObject.optString(str11));
                                            }
                                            mVar.a(iVar);
                                        } catch (Exception e21) {
                                            e = e21;
                                            e.printStackTrace();
                                        }
                                    } catch (Exception e22) {
                                        e = e22;
                                        str6 = str16;
                                        str11 = str37;
                                        e.printStackTrace();
                                        arrayList = arrayList5;
                                        arrayList.add(mVar);
                                        str37 = str11;
                                        str44 = str3;
                                        str31 = str10;
                                        jSONArrayOptJSONArray = jSONArray;
                                        arrayList4 = arrayList;
                                        str42 = str9;
                                        lVar2 = lVar3;
                                        str41 = str8;
                                        str40 = str7;
                                        str39 = str6;
                                        str38 = str5;
                                        str30 = str4;
                                        str43 = str2;
                                        i3 = i + 1;
                                        String str542222222 = str12;
                                        str35 = str13;
                                        str32 = str542222222;
                                        String str552222222 = str14;
                                        str34 = str15;
                                        str33 = str552222222;
                                    }
                                }
                            } catch (Exception e23) {
                                e = e23;
                                str2 = str43;
                            }
                            arrayList = arrayList5;
                            arrayList.add(mVar);
                        } else {
                            jSONArray = jSONArrayOptJSONArray;
                            i = i3;
                            str2 = str43;
                            str3 = str44;
                            arrayList = arrayList5;
                            str4 = str30;
                            str5 = str38;
                            str6 = str39;
                            str7 = str40;
                            str8 = str41;
                            str9 = str42;
                            str10 = str31;
                            str11 = str37;
                            String str61 = str35;
                            str12 = str32;
                            str13 = str61;
                            String str62 = str34;
                            str14 = str33;
                            str15 = str62;
                        }
                        str37 = str11;
                        str44 = str3;
                        str31 = str10;
                        jSONArrayOptJSONArray = jSONArray;
                        arrayList4 = arrayList;
                        str42 = str9;
                        lVar2 = lVar3;
                        str41 = str8;
                        str40 = str7;
                        str39 = str6;
                        str38 = str5;
                        str30 = str4;
                        str43 = str2;
                        i3 = i + 1;
                        String str5422222222 = str12;
                        str35 = str13;
                        str32 = str5422222222;
                        String str5522222222 = str14;
                        str34 = str15;
                        str33 = str5522222222;
                    } catch (JSONException e24) {
                        e = e24;
                        lVar = lVar3;
                    }
                }
                lVar = lVar2;
                try {
                    lVar.a(arrayList4);
                    return lVar;
                } catch (JSONException e25) {
                    e = e25;
                }
            } catch (JSONException e26) {
                e = e26;
                lVar = lVar2;
            }
            com.beizi.ad.lance.a.m.c("ServerResponse", "JSONException e = " + e.getMessage());
            return lVar;
        }

        public void a(int i) {
            this.f7022a = i;
        }

        public void b(String str) {
            this.f7024c = str;
        }

        private static boolean b(JSONArray jSONArray) {
            return jSONArray != null && jSONArray.length() > 0;
        }

        public void a(String str) {
            this.f7023b = str;
        }

        public void a(long j) {
            this.d = j;
        }

        public void a(List<m> list) {
            this.e = list;
        }

        public static l a(byte[] bArr) throws JSONException {
            if (bArr == null) {
                return null;
            }
            try {
                return c(new String(bArr, "UTF-8"));
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
                return null;
            }
        }

        public static String a(InputStream inputStream) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStream.read(bArr);
                if (i != -1) {
                    byteArrayOutputStream.write(bArr, 0, i);
                } else {
                    return byteArrayOutputStream.toString("UTF-8");
                }
            }
        }

        private static ArrayList<String> a(JSONArray jSONArray) throws JSONException {
            ArrayList<String> arrayList = new ArrayList<>();
            if (b(jSONArray)) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.getString(i));
                }
            }
            return arrayList;
        }
    }

    public static class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f7025a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f7026b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f.a f7027c;
        private int d;
        private f.h e;
        private String f;
        private String g;
        private h h;
        private boolean i;
        private int j;
        private boolean k;
        private int l;
        private boolean m;
        private boolean n;
        private boolean o;
        private boolean p;
        private boolean q;
        private int r;
        private int s;
        private String t;
        private List<d> u;
        private i v;

        public String a() {
            return this.f7025a;
        }

        public String b() {
            return this.f7026b;
        }

        public f.a c() {
            return this.f7027c;
        }

        public int d() {
            return this.d;
        }

        public f.h e() {
            return this.e;
        }

        public String f() {
            return this.f;
        }

        public String g() {
            return this.g;
        }

        public h h() {
            return this.h;
        }

        public boolean i() {
            return this.i;
        }

        public int j() {
            return this.j;
        }

        public boolean k() {
            return this.k;
        }

        public int l() {
            return this.l;
        }

        public boolean m() {
            return this.m;
        }

        public boolean n() {
            return this.n;
        }

        public boolean o() {
            return this.o;
        }

        public boolean p() {
            return this.p;
        }

        public boolean q() {
            return this.q;
        }

        public List<d> r() {
            return this.u;
        }

        public int s() {
            List<d> list = this.u;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        public i t() {
            return this.v;
        }

        public void a(String str) {
            this.f7025a = str;
        }

        public void b(String str) {
            this.f7026b = str;
        }

        public void c(String str) {
            this.f = str;
        }

        public void d(String str) {
            this.g = str;
        }

        public void e(boolean z) {
            this.o = z;
        }

        public void f(boolean z) {
            this.p = z;
        }

        public void a(f.a aVar) {
            this.f7027c = aVar;
        }

        public void b(int i) {
            this.j = i;
        }

        public void c(int i) {
            this.l = i;
        }

        public void d(boolean z) {
            this.n = z;
        }

        public void e(int i) {
            this.s = i;
        }

        public void a(int i) {
            this.d = i;
        }

        public void b(boolean z) {
            this.k = z;
        }

        public void c(boolean z) {
            this.m = z;
        }

        public void d(int i) {
            this.r = i;
        }

        public void e(String str) {
            this.t = str;
        }

        public void a(f.h hVar) {
            this.e = hVar;
        }

        public void a(h hVar) {
            this.h = hVar;
        }

        public void a(boolean z) {
            this.i = z;
        }

        public void a(List<d> list) {
            this.u = list;
        }

        public void a(i iVar) {
            this.v = iVar;
        }
    }
}
