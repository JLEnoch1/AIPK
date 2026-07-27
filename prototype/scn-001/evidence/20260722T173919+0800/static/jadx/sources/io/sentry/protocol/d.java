package io.sentry.protocol;

import defpackage.kl2;
import defpackage.mf1;
import defpackage.ny;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.tl2;
import defpackage.xq1;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f22743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f22744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f22745c;
    private String d;
    private Integer e;
    private String f;
    private Boolean g;
    private String h;
    private String i;
    private Map<String, Object> j;

    public static final class a implements xq1<d> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            kl2Var.beginObject();
            d dVar = new d();
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "npot_support":
                        dVar.i = kl2Var.f0();
                        break;
                    case "vendor_id":
                        dVar.f22745c = kl2Var.f0();
                        break;
                    case "multi_threaded_rendering":
                        dVar.g = kl2Var.y();
                        break;
                    case "id":
                        dVar.f22744b = kl2Var.W();
                        break;
                    case "name":
                        dVar.f22743a = kl2Var.f0();
                        break;
                    case "vendor_name":
                        dVar.d = kl2Var.f0();
                        break;
                    case "version":
                        dVar.h = kl2Var.f0();
                        break;
                    case "api_type":
                        dVar.f = kl2Var.f0();
                        break;
                    case "memory_size":
                        dVar.e = kl2Var.W();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                        break;
                }
            }
            dVar.j(concurrentHashMap);
            kl2Var.endObject();
            return dVar;
        }
    }

    public d() {
    }

    d(d dVar) {
        this.f22743a = dVar.f22743a;
        this.f22744b = dVar.f22744b;
        this.f22745c = dVar.f22745c;
        this.d = dVar.d;
        this.e = dVar.e;
        this.f = dVar.f;
        this.g = dVar.g;
        this.h = dVar.h;
        this.i = dVar.i;
        this.j = ny.c(dVar.j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return tl2.a(this.f22743a, dVar.f22743a) && tl2.a(this.f22744b, dVar.f22744b) && tl2.a(this.f22745c, dVar.f22745c) && tl2.a(this.d, dVar.d) && tl2.a(this.e, dVar.e) && tl2.a(this.f, dVar.f) && tl2.a(this.g, dVar.g) && tl2.a(this.h, dVar.h) && tl2.a(this.i, dVar.i);
    }

    public int hashCode() {
        return tl2.b(this.f22743a, this.f22744b, this.f22745c, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public void j(Map<String, Object> map) {
        this.j = map;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        if (this.f22743a != null) {
            pl2Var.f("name").h(this.f22743a);
        }
        if (this.f22744b != null) {
            pl2Var.f("id").j(this.f22744b);
        }
        if (this.f22745c != null) {
            pl2Var.f("vendor_id").h(this.f22745c);
        }
        if (this.d != null) {
            pl2Var.f("vendor_name").h(this.d);
        }
        if (this.e != null) {
            pl2Var.f("memory_size").j(this.e);
        }
        if (this.f != null) {
            pl2Var.f("api_type").h(this.f);
        }
        if (this.g != null) {
            pl2Var.f("multi_threaded_rendering").k(this.g);
        }
        if (this.h != null) {
            pl2Var.f("version").h(this.h);
        }
        if (this.i != null) {
            pl2Var.f("npot_support").h(this.i);
        }
        Map<String, Object> map = this.j;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.j.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }
}
