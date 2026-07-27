package com.beizi.ad.model;

import com.beizi.ad.model.f;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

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
            To view partially-correct add '--show-bad-code' argument
        */
        public static com.beizi.ad.model.c.l c(java.lang.String r42) throws org.json.JSONException {
            /*
                Method dump skipped, instruction units count: 2208
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.beizi.ad.model.c.l.c(java.lang.String):com.beizi.ad.model.c$l");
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
