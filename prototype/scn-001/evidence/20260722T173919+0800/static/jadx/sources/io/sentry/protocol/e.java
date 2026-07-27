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
public final class e implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f22746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f22747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f22748c;
    private String d;
    private String e;
    private Boolean f;
    private Map<String, Object> g;

    public static final class a implements xq1<e> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public e a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            kl2Var.beginObject();
            e eVar = new e();
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "rooted":
                        eVar.f = kl2Var.y();
                        break;
                    case "raw_description":
                        eVar.f22748c = kl2Var.f0();
                        break;
                    case "name":
                        eVar.f22746a = kl2Var.f0();
                        break;
                    case "build":
                        eVar.d = kl2Var.f0();
                        break;
                    case "version":
                        eVar.f22747b = kl2Var.f0();
                        break;
                    case "kernel_version":
                        eVar.e = kl2Var.f0();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                        break;
                }
            }
            eVar.l(concurrentHashMap);
            kl2Var.endObject();
            return eVar;
        }
    }

    public e() {
    }

    e(e eVar) {
        this.f22746a = eVar.f22746a;
        this.f22747b = eVar.f22747b;
        this.f22748c = eVar.f22748c;
        this.d = eVar.d;
        this.e = eVar.e;
        this.f = eVar.f;
        this.g = ny.c(eVar.g);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return tl2.a(this.f22746a, eVar.f22746a) && tl2.a(this.f22747b, eVar.f22747b) && tl2.a(this.f22748c, eVar.f22748c) && tl2.a(this.d, eVar.d) && tl2.a(this.e, eVar.e) && tl2.a(this.f, eVar.f);
    }

    public String g() {
        return this.f22746a;
    }

    public void h(String str) {
        this.d = str;
    }

    public int hashCode() {
        return tl2.b(this.f22746a, this.f22747b, this.f22748c, this.d, this.e, this.f);
    }

    public void i(String str) {
        this.e = str;
    }

    public void j(String str) {
        this.f22746a = str;
    }

    public void k(Boolean bool) {
        this.f = bool;
    }

    public void l(Map<String, Object> map) {
        this.g = map;
    }

    public void m(String str) {
        this.f22747b = str;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        if (this.f22746a != null) {
            pl2Var.f("name").h(this.f22746a);
        }
        if (this.f22747b != null) {
            pl2Var.f("version").h(this.f22747b);
        }
        if (this.f22748c != null) {
            pl2Var.f("raw_description").h(this.f22748c);
        }
        if (this.d != null) {
            pl2Var.f("build").h(this.d);
        }
        if (this.e != null) {
            pl2Var.f("kernel_version").h(this.e);
        }
        if (this.f != null) {
            pl2Var.f("rooted").k(this.f);
        }
        Map<String, Object> map = this.g;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.g.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }
}
