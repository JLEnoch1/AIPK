package io.sentry;

import com.baidu.platform.comapi.map.MapBundleKey;
import defpackage.b90;
import defpackage.hh3;
import defpackage.kl2;
import defpackage.mf1;
import defpackage.mg3;
import defpackage.ny;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.qf3;
import defpackage.xq1;
import defpackage.y72;
import io.sentry.SentryLevel;
import io.sentry.l0;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class g1 extends l0 implements pr1 {
    private Date p;
    private y72 q;
    private String r;
    private n1<hh3> s;
    private n1<qf3> t;
    private SentryLevel u;
    private String v;
    private List<String> w;
    private Map<String, Object> x;
    private Map<String, String> y;

    public static final class a implements xq1<g1> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public g1 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            kl2Var.beginObject();
            g1 g1Var = new g1();
            l0.a aVar = new l0.a();
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "fingerprint":
                        List list = (List) kl2Var.x0();
                        if (list == null) {
                            break;
                        } else {
                            g1Var.w = list;
                            break;
                        }
                        break;
                    case "threads":
                        kl2Var.beginObject();
                        kl2Var.nextName();
                        g1Var.s = new n1(kl2Var.j0(mf1Var, new hh3.a()));
                        kl2Var.endObject();
                        break;
                    case "logger":
                        g1Var.r = kl2Var.f0();
                        break;
                    case "timestamp":
                        Date dateE0 = kl2Var.E0(mf1Var);
                        if (dateE0 == null) {
                            break;
                        } else {
                            g1Var.p = dateE0;
                            break;
                        }
                        break;
                    case "level":
                        g1Var.u = (SentryLevel) kl2Var.X(mf1Var, new SentryLevel.a());
                        break;
                    case "message":
                        g1Var.q = (y72) kl2Var.X(mf1Var, new y72.a());
                        break;
                    case "modules":
                        g1Var.y = ny.c((Map) kl2Var.x0());
                        break;
                    case "exception":
                        kl2Var.beginObject();
                        kl2Var.nextName();
                        g1Var.t = new n1(kl2Var.j0(mf1Var, new qf3.a()));
                        kl2Var.endObject();
                        break;
                    case "transaction":
                        g1Var.v = kl2Var.f0();
                        break;
                    default:
                        if (!aVar.a(g1Var, strNextName, kl2Var, mf1Var)) {
                            if (concurrentHashMap == null) {
                                concurrentHashMap = new ConcurrentHashMap();
                            }
                            kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                            break;
                        } else {
                            break;
                        }
                        break;
                }
            }
            g1Var.H0(concurrentHashMap);
            kl2Var.endObject();
            return g1Var;
        }
    }

    g1(mg3 mg3Var, Date date) {
        super(mg3Var);
        this.p = date;
    }

    public void A0(List<String> list) {
        this.w = list != null ? new ArrayList(list) : null;
    }

    public void B0(SentryLevel sentryLevel) {
        this.u = sentryLevel;
    }

    public void C0(y72 y72Var) {
        this.q = y72Var;
    }

    public void D0(Map<String, String> map) {
        this.y = ny.d(map);
    }

    public void E0(List<hh3> list) {
        this.s = new n1<>(list);
    }

    public void F0(Date date) {
        this.p = date;
    }

    public void G0(String str) {
        this.v = str;
    }

    public void H0(Map<String, Object> map) {
        this.x = map;
    }

    public List<qf3> p0() {
        n1<qf3> n1Var = this.t;
        if (n1Var == null) {
            return null;
        }
        return n1Var.a();
    }

    public List<String> q0() {
        return this.w;
    }

    public SentryLevel r0() {
        return this.u;
    }

    Map<String, String> s0() {
        return this.y;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        pl2Var.f("timestamp").d(mf1Var, this.p);
        if (this.q != null) {
            pl2Var.f("message").d(mf1Var, this.q);
        }
        if (this.r != null) {
            pl2Var.f("logger").h(this.r);
        }
        n1<hh3> n1Var = this.s;
        if (n1Var != null && !n1Var.a().isEmpty()) {
            pl2Var.f("threads");
            pl2Var.beginObject();
            pl2Var.f("values").d(mf1Var, this.s.a());
            pl2Var.endObject();
        }
        n1<qf3> n1Var2 = this.t;
        if (n1Var2 != null && !n1Var2.a().isEmpty()) {
            pl2Var.f("exception");
            pl2Var.beginObject();
            pl2Var.f("values").d(mf1Var, this.t.a());
            pl2Var.endObject();
        }
        if (this.u != null) {
            pl2Var.f(MapBundleKey.MapObjKey.OBJ_LEVEL).d(mf1Var, this.u);
        }
        if (this.v != null) {
            pl2Var.f("transaction").h(this.v);
        }
        if (this.w != null) {
            pl2Var.f("fingerprint").d(mf1Var, this.w);
        }
        if (this.y != null) {
            pl2Var.f("modules").d(mf1Var, this.y);
        }
        new l0.b().a(this, pl2Var, mf1Var);
        Map<String, Object> map = this.x;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.x.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }

    public List<hh3> t0() {
        n1<hh3> n1Var = this.s;
        if (n1Var != null) {
            return n1Var.a();
        }
        return null;
    }

    public Date u0() {
        return (Date) this.p.clone();
    }

    public String v0() {
        return this.v;
    }

    public qf3 w0() {
        n1<qf3> n1Var = this.t;
        if (n1Var == null) {
            return null;
        }
        for (qf3 qf3Var : n1Var.a()) {
            if (qf3Var.g() != null && qf3Var.g().h() != null && !qf3Var.g().h().booleanValue()) {
                return qf3Var;
            }
        }
        return null;
    }

    public boolean x0() {
        return w0() != null;
    }

    public boolean y0() {
        n1<qf3> n1Var = this.t;
        return (n1Var == null || n1Var.a().isEmpty()) ? false : true;
    }

    public void z0(List<qf3> list) {
        this.t = new n1<>(list);
    }

    public g1(Throwable th) {
        this();
        this.j = th;
    }

    public g1() {
        this(new mg3(), b90.c());
    }
}
