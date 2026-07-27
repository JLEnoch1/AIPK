package com.secret.prettyhezi.Server;

import c.abc;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.j;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f7323a = g4.f.a().i("keyLastServer4", abc.c(1));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f7324b = abc.c(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f7325c = "v13/1";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f7326d = "comment/new";

    static class a implements Serializable {
        public long id;
        public String[] post_ids;
        public int type;

        a() {
        }
    }

    static class b extends f {
        public long id;
        public long post_id;
        public int type;

        b() {
        }
    }

    public static class c implements Serializable {
        public String op = com.secret.prettyhezi.Device.a.a();

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public String f7327p;

        public c(String str) {
            this.f7327p = str;
        }
    }

    public static class d extends f {
        public String password;
    }

    public static class e implements Serializable {
        public String name;
    }

    public static class f implements Serializable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public String f7328p;

        public f() {
            this.f7328p = com.secret.prettyhezi.Device.a.a();
        }

        public f(String str) {
            this.f7328p = str;
        }
    }

    public static class g extends f {
        public long id;

        public g(long j6) {
            this.id = j6;
        }
    }

    static class h implements Serializable {
        public long post_id;
        public int type;

        h() {
        }
    }

    public static void A(String str, j.e eVar) {
        com.secret.prettyhezi.j.s(f7323a + "user/edit/json?query=nickname", "{\"nickname\": \"" + str + "\"}", true, eVar);
    }

    public static void B(long j6, j.e eVar) {
        com.secret.prettyhezi.j.o(f7323a + "box/unfollow/json?id=" + j6, true, eVar);
    }

    public static void C(long j6, j.e eVar) {
        com.secret.prettyhezi.j.o(f7323a + "user/unfollow/json?id=" + j6, true, eVar);
    }

    public static String a() {
        return "box/new/json";
    }

    public static String b() {
        String strC = abc.c(2);
        if (strC.equals(f7324b)) {
            strC = abc.c(3);
        }
        f7324b = strC;
        return strC;
    }

    public static String c(long j6, int i6) {
        return "box/follows/json?id=" + j6 + "&page=" + i6;
    }

    public static String d(long j6) {
        return "box/info/json?id=" + j6;
    }

    public static String e(int i6) {
        return "box/json?page=" + i6;
    }

    public static String f(long j6, int i6) {
        return "user/follows/json?id=" + j6 + "&page=" + i6;
    }

    public static String g(int i6) {
        return "user/explore/json?page=" + i6;
    }

    public static String h(long j6, int i6) {
        return "user/follows/json?id=" + j6 + "&page=" + i6 + "&t=1";
    }

    public static String i(int i6, int i7) {
        return "box/top/json?page=" + i6 + "&by=" + i7;
    }

    public static String j(long j6, int i6) {
        return "user/fans/json?id=" + j6 + "&page=" + i6;
    }

    public static String k(long j6, int i6) {
        return "user/box/json?id=" + j6 + "&page=" + i6;
    }

    public static String l(long j6) {
        StringBuilder sb;
        String str;
        if (MainApplication.f6868r.r() != null) {
            sb = new StringBuilder();
            str = "user/uinfo/json?id=";
        } else {
            sb = new StringBuilder();
            str = "user/info/json?id=";
        }
        sb.append(str);
        sb.append(j6);
        return sb.toString();
    }

    public static void m(String str) {
        f7324b = str;
    }

    public static void n(String str) {
        g4.f.a().q("keyLastServer4", str);
        f7323a = str;
    }

    public static void o(String[] strArr, int i6, long j6, j.e eVar) {
        a aVar = new a();
        aVar.id = j6;
        aVar.post_ids = strArr;
        aVar.type = i6;
        com.secret.prettyhezi.j.s(f7323a + "box/collection/many/json", com.secret.prettyhezi.f.e(aVar), true, eVar);
    }

    public static void p(long j6, int i6, long j7, j.e eVar) {
        b bVar = new b();
        bVar.id = j7;
        bVar.post_id = j6;
        bVar.type = i6;
        com.secret.prettyhezi.j.s(f7323a + "box/collection/json", com.secret.prettyhezi.f.e(bVar), true, eVar);
    }

    public static void q(String str, j.e eVar) {
        com.secret.prettyhezi.j.s(f7323a + "user/edit/json?query=payment", com.secret.prettyhezi.f.e(new c(str)), true, eVar);
    }

    public static void r(String str, j.e eVar) {
        d dVar = new d();
        dVar.password = str;
        com.secret.prettyhezi.j.s(f7323a + "user/edit/json?query=password", com.secret.prettyhezi.f.e(dVar), true, eVar);
    }

    public static void s(long j6, j.e eVar) {
        com.secret.prettyhezi.j.r(f7323a + "box/delete/json?id=" + j6, new g(j6), true, eVar);
    }

    public static void t(long j6, String str, j.e eVar) {
        e eVar2 = new e();
        eVar2.name = str;
        com.secret.prettyhezi.j.s(f7323a + "box/edit/json?id=" + j6, com.secret.prettyhezi.f.e(eVar2), true, eVar);
    }

    public static void u(long j6, j.e eVar) {
        com.secret.prettyhezi.j.o(f7323a + "box/follow/json?id=" + j6, true, eVar);
    }

    public static void v(long j6, j.e eVar) {
        com.secret.prettyhezi.j.o(f7323a + "user/follow/json?id=" + j6, true, eVar);
    }

    public static void w(String str, j.e eVar) {
        com.secret.prettyhezi.j.n(f7323a + "user/reset/token/json", str, eVar);
    }

    public static void x(long j6, int i6, j.e eVar) {
        h hVar = new h();
        hVar.post_id = j6;
        hVar.type = i6;
        com.secret.prettyhezi.j.s(f7323a + "box/items/json", com.secret.prettyhezi.f.e(hVar), true, eVar);
    }

    public static void y(long j6, int i6, long j7, j.e eVar) {
        b bVar = new b();
        bVar.id = j7;
        bVar.post_id = j6;
        bVar.type = i6;
        com.secret.prettyhezi.j.s(f7323a + "box/uncollection/json", com.secret.prettyhezi.f.e(bVar), true, eVar);
    }

    public static void z(String[] strArr, int i6, long j6, j.e eVar) {
        a aVar = new a();
        aVar.id = j6;
        aVar.post_ids = strArr;
        aVar.type = i6;
        com.secret.prettyhezi.j.s(f7323a + "box/uncollection/many/json", com.secret.prettyhezi.f.e(aVar), true, eVar);
    }
}
