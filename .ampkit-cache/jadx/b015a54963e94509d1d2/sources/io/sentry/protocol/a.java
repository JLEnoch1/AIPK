package io.sentry.protocol;

import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import defpackage.kl2;
import defpackage.mf1;
import defpackage.ny;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.tl2;
import defpackage.xq1;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f22734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Date f22735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f22736c;
    private String d;
    private String e;
    private String f;
    private String g;
    private Map<String, String> h;
    private List<String> i;
    private String j;
    private Boolean k;
    private Map<String, Object> l;

    /* JADX INFO: renamed from: io.sentry.protocol.a$a, reason: collision with other inner class name */
    public static final class C0694a implements xq1<a> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            kl2Var.beginObject();
            a aVar = new a();
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "device_app_hash":
                        aVar.f22736c = kl2Var.f0();
                        break;
                    case "start_type":
                        aVar.j = kl2Var.f0();
                        break;
                    case "view_names":
                        List<String> list = (List) kl2Var.x0();
                        if (list == null) {
                            break;
                        } else {
                            aVar.u(list);
                            break;
                        }
                        break;
                    case "app_version":
                        aVar.f = kl2Var.f0();
                        break;
                    case "in_foreground":
                        aVar.k = kl2Var.y();
                        break;
                    case "build_type":
                        aVar.d = kl2Var.f0();
                        break;
                    case "app_identifier":
                        aVar.f22734a = kl2Var.f0();
                        break;
                    case "app_start_time":
                        aVar.f22735b = kl2Var.E0(mf1Var);
                        break;
                    case "permissions":
                        aVar.h = ny.c((Map) kl2Var.x0());
                        break;
                    case "app_name":
                        aVar.e = kl2Var.f0();
                        break;
                    case "app_build":
                        aVar.g = kl2Var.f0();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                        break;
                }
            }
            aVar.t(concurrentHashMap);
            kl2Var.endObject();
            return aVar;
        }
    }

    public a() {
    }

    a(a aVar) {
        this.g = aVar.g;
        this.f22734a = aVar.f22734a;
        this.e = aVar.e;
        this.f22735b = aVar.f22735b;
        this.f = aVar.f;
        this.d = aVar.d;
        this.f22736c = aVar.f22736c;
        this.h = ny.c(aVar.h);
        this.k = aVar.k;
        this.i = ny.b(aVar.i);
        this.j = aVar.j;
        this.l = ny.c(aVar.l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return tl2.a(this.f22734a, aVar.f22734a) && tl2.a(this.f22735b, aVar.f22735b) && tl2.a(this.f22736c, aVar.f22736c) && tl2.a(this.d, aVar.d) && tl2.a(this.e, aVar.e) && tl2.a(this.f, aVar.f) && tl2.a(this.g, aVar.g) && tl2.a(this.h, aVar.h) && tl2.a(this.k, aVar.k) && tl2.a(this.i, aVar.i) && tl2.a(this.j, aVar.j);
    }

    public int hashCode() {
        return tl2.b(this.f22734a, this.f22735b, this.f22736c, this.d, this.e, this.f, this.g, this.h, this.k, this.i, this.j);
    }

    public Boolean k() {
        return this.k;
    }

    public void l(String str) {
        this.g = str;
    }

    public void m(String str) {
        this.f22734a = str;
    }

    public void n(String str) {
        this.e = str;
    }

    public void o(Date date) {
        this.f22735b = date;
    }

    public void p(String str) {
        this.f = str;
    }

    public void q(Boolean bool) {
        this.k = bool;
    }

    public void r(Map<String, String> map) {
        this.h = map;
    }

    public void s(String str) {
        this.j = str;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        if (this.f22734a != null) {
            pl2Var.f("app_identifier").h(this.f22734a);
        }
        if (this.f22735b != null) {
            pl2Var.f("app_start_time").d(mf1Var, this.f22735b);
        }
        if (this.f22736c != null) {
            pl2Var.f("device_app_hash").h(this.f22736c);
        }
        if (this.d != null) {
            pl2Var.f("build_type").h(this.d);
        }
        if (this.e != null) {
            pl2Var.f(NativeUnifiedADAppInfoImpl.Keys.APP_NAME).h(this.e);
        }
        if (this.f != null) {
            pl2Var.f("app_version").h(this.f);
        }
        if (this.g != null) {
            pl2Var.f("app_build").h(this.g);
        }
        Map<String, String> map = this.h;
        if (map != null && !map.isEmpty()) {
            pl2Var.f("permissions").d(mf1Var, this.h);
        }
        if (this.k != null) {
            pl2Var.f("in_foreground").k(this.k);
        }
        if (this.i != null) {
            pl2Var.f("view_names").d(mf1Var, this.i);
        }
        if (this.j != null) {
            pl2Var.f("start_type").h(this.j);
        }
        Map<String, Object> map2 = this.l;
        if (map2 != null) {
            for (String str : map2.keySet()) {
                pl2Var.f(str).d(mf1Var, this.l.get(str));
            }
        }
        pl2Var.endObject();
    }

    public void t(Map<String, Object> map) {
        this.l = map;
    }

    public void u(List<String> list) {
        this.i = list;
    }
}
