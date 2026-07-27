package defpackage;

import com.umeng.analytics.pro.bd;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class m63 implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f24111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f24113c;
    private Object d;
    private String e;
    private Map<String, String> f;
    private Map<String, String> g;
    private Long h;
    private Map<String, String> i;
    private String j;
    private String k;
    private Map<String, Object> l;

    public static final class a implements xq1<m63> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public m63 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            kl2Var.beginObject();
            m63 m63Var = new m63();
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "fragment":
                        m63Var.j = kl2Var.f0();
                        break;
                    case "method":
                        m63Var.f24112b = kl2Var.f0();
                        break;
                    case "env":
                        Map map = (Map) kl2Var.x0();
                        if (map == null) {
                            break;
                        } else {
                            m63Var.g = ny.c(map);
                            break;
                        }
                        break;
                    case "url":
                        m63Var.f24111a = kl2Var.f0();
                        break;
                    case "data":
                        m63Var.d = kl2Var.x0();
                        break;
                    case "other":
                        Map map2 = (Map) kl2Var.x0();
                        if (map2 == null) {
                            break;
                        } else {
                            m63Var.i = ny.c(map2);
                            break;
                        }
                        break;
                    case "headers":
                        Map map3 = (Map) kl2Var.x0();
                        if (map3 == null) {
                            break;
                        } else {
                            m63Var.f = ny.c(map3);
                            break;
                        }
                        break;
                    case "cookies":
                        m63Var.e = kl2Var.f0();
                        break;
                    case "body_size":
                        m63Var.h = kl2Var.Y();
                        break;
                    case "query_string":
                        m63Var.f24113c = kl2Var.f0();
                        break;
                    case "api_target":
                        m63Var.k = kl2Var.f0();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                        break;
                }
            }
            m63Var.m(concurrentHashMap);
            kl2Var.endObject();
            return m63Var;
        }
    }

    public m63() {
    }

    public m63(m63 m63Var) {
        this.f24111a = m63Var.f24111a;
        this.e = m63Var.e;
        this.f24112b = m63Var.f24112b;
        this.f24113c = m63Var.f24113c;
        this.f = ny.c(m63Var.f);
        this.g = ny.c(m63Var.g);
        this.i = ny.c(m63Var.i);
        this.l = ny.c(m63Var.l);
        this.d = m63Var.d;
        this.j = m63Var.j;
        this.h = m63Var.h;
        this.k = m63Var.k;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m63.class != obj.getClass()) {
            return false;
        }
        m63 m63Var = (m63) obj;
        return tl2.a(this.f24111a, m63Var.f24111a) && tl2.a(this.f24112b, m63Var.f24112b) && tl2.a(this.f24113c, m63Var.f24113c) && tl2.a(this.e, m63Var.e) && tl2.a(this.f, m63Var.f) && tl2.a(this.g, m63Var.g) && tl2.a(this.h, m63Var.h) && tl2.a(this.j, m63Var.j) && tl2.a(this.k, m63Var.k);
    }

    public int hashCode() {
        return tl2.b(this.f24111a, this.f24112b, this.f24113c, this.e, this.f, this.g, this.h, this.j, this.k);
    }

    public Map<String, String> l() {
        return this.f;
    }

    public void m(Map<String, Object> map) {
        this.l = map;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        if (this.f24111a != null) {
            pl2Var.f("url").h(this.f24111a);
        }
        if (this.f24112b != null) {
            pl2Var.f("method").h(this.f24112b);
        }
        if (this.f24113c != null) {
            pl2Var.f("query_string").h(this.f24113c);
        }
        if (this.d != null) {
            pl2Var.f("data").d(mf1Var, this.d);
        }
        if (this.e != null) {
            pl2Var.f("cookies").h(this.e);
        }
        if (this.f != null) {
            pl2Var.f("headers").d(mf1Var, this.f);
        }
        if (this.g != null) {
            pl2Var.f(bd.f18270a).d(mf1Var, this.g);
        }
        if (this.i != null) {
            pl2Var.f("other").d(mf1Var, this.i);
        }
        if (this.j != null) {
            pl2Var.f("fragment").d(mf1Var, this.j);
        }
        if (this.h != null) {
            pl2Var.f("body_size").d(mf1Var, this.h);
        }
        if (this.k != null) {
            pl2Var.f("api_target").d(mf1Var, this.k);
        }
        Map<String, Object> map = this.l;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.l.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }
}
