package defpackage;

import defpackage.dh3;
import defpackage.tz3;
import defpackage.y12;
import defpackage.ya2;
import io.sentry.l0;
import io.sentry.m1;
import io.sentry.o1;
import io.sentry.p1;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.TransactionNameSource;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class lh3 extends l0 implements pr1 {
    private String p;
    private Double q;
    private Double r;
    private final List<dh3> s;
    private final String t;
    private final Map<String, y12> u;
    private Map<String, List<ya2>> v;
    private tz3 w;
    private Map<String, Object> x;

    public static final class a implements xq1<lh3> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public lh3 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            kl2Var.beginObject();
            lh3 lh3Var = new lh3("", Double.valueOf(0.0d), null, new ArrayList(), new HashMap(), null, new tz3(TransactionNameSource.CUSTOM.apiName()));
            l0.a aVar = new l0.a();
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "start_timestamp":
                        try {
                            Double dV = kl2Var.v();
                            if (dV != null) {
                                lh3Var.q = dV;
                            }
                            break;
                        } catch (NumberFormatException unused) {
                            Date dateE0 = kl2Var.E0(mf1Var);
                            if (dateE0 != null) {
                                lh3Var.q = Double.valueOf(b90.b(dateE0));
                            }
                            break;
                        }
                        break;
                    case "_metrics_summary":
                        lh3Var.v = kl2Var.r0(mf1Var, new ya2.a());
                        break;
                    case "measurements":
                        Map mapW0 = kl2Var.w0(mf1Var, new y12.a());
                        if (mapW0 != null) {
                            lh3Var.u.putAll(mapW0);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "type":
                        kl2Var.nextString();
                        break;
                    case "timestamp":
                        try {
                            Double dV2 = kl2Var.v();
                            if (dV2 != null) {
                                lh3Var.r = dV2;
                            }
                            break;
                        } catch (NumberFormatException unused2) {
                            Date dateE02 = kl2Var.E0(mf1Var);
                            if (dateE02 != null) {
                                lh3Var.r = Double.valueOf(b90.b(dateE02));
                            }
                            break;
                        }
                        break;
                    case "spans":
                        List listJ0 = kl2Var.j0(mf1Var, new dh3.a());
                        if (listJ0 != null) {
                            lh3Var.s.addAll(listJ0);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "transaction_info":
                        lh3Var.w = new tz3.a().a(kl2Var, mf1Var);
                        break;
                    case "transaction":
                        lh3Var.p = kl2Var.f0();
                        break;
                    default:
                        if (aVar.a(lh3Var, strNextName, kl2Var, mf1Var)) {
                            break;
                        } else {
                            if (concurrentHashMap == null) {
                                concurrentHashMap = new ConcurrentHashMap();
                            }
                            kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                            break;
                        }
                        break;
                }
            }
            lh3Var.t0(concurrentHashMap);
            kl2Var.endObject();
            return lh3Var;
        }
    }

    public lh3(m1 m1Var) {
        super(m1Var.d());
        this.s = new ArrayList();
        this.t = "transaction";
        this.u = new HashMap();
        tl2.c(m1Var, "sentryTracer is required");
        this.q = Double.valueOf(b90.l(m1Var.p().g()));
        this.r = Double.valueOf(b90.l(m1Var.p().f(m1Var.o())));
        this.p = m1Var.getName();
        for (o1 o1Var : m1Var.C()) {
            if (Boolean.TRUE.equals(o1Var.E())) {
                this.s.add(new dh3(o1Var));
            }
        }
        Contexts contextsC = C();
        contextsC.putAll(m1Var.D());
        p1 p1VarN = m1Var.n();
        contextsC.setTrace(new p1(p1VarN.k(), p1VarN.h(), p1VarN.d(), p1VarN.b(), p1VarN.a(), p1VarN.g(), p1VarN.i(), p1VarN.c()));
        for (Map.Entry<String, String> entry : p1VarN.j().entrySet()) {
            d0(entry.getKey(), entry.getValue());
        }
        Map<String, Object> mapE = m1Var.E();
        if (mapE != null) {
            for (Map.Entry<String, Object> entry2 : mapE.entrySet()) {
                W(entry2.getKey(), entry2.getValue());
            }
        }
        this.w = new tz3(m1Var.f().apiName());
        kw1 kw1VarF = m1Var.F();
        if (kw1VarF != null) {
            this.v = kw1VarF.a();
        } else {
            this.v = null;
        }
    }

    private BigDecimal n0(Double d) {
        return BigDecimal.valueOf(d.doubleValue()).setScale(6, RoundingMode.DOWN);
    }

    public String getType() {
        return "transaction";
    }

    public Map<String, y12> o0() {
        return this.u;
    }

    public oy3 p0() {
        p1 trace = C().getTrace();
        if (trace == null) {
            return null;
        }
        return trace.g();
    }

    public List<dh3> q0() {
        return this.s;
    }

    public boolean r0() {
        return this.r != null;
    }

    public boolean s0() {
        oy3 oy3VarP0 = p0();
        if (oy3VarP0 == null) {
            return false;
        }
        return oy3VarP0.d().booleanValue();
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        if (this.p != null) {
            pl2Var.f("transaction").h(this.p);
        }
        pl2Var.f("start_timestamp").d(mf1Var, n0(this.q));
        if (this.r != null) {
            pl2Var.f("timestamp").d(mf1Var, n0(this.r));
        }
        if (!this.s.isEmpty()) {
            pl2Var.f("spans").d(mf1Var, this.s);
        }
        pl2Var.f("type").h("transaction");
        if (!this.u.isEmpty()) {
            pl2Var.f("measurements").d(mf1Var, this.u);
        }
        Map<String, List<ya2>> map = this.v;
        if (map != null && !map.isEmpty()) {
            pl2Var.f("_metrics_summary").d(mf1Var, this.v);
        }
        pl2Var.f("transaction_info").d(mf1Var, this.w);
        new l0.b().a(this, pl2Var, mf1Var);
        Map<String, Object> map2 = this.x;
        if (map2 != null) {
            for (String str : map2.keySet()) {
                Object obj = this.x.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }

    public void t0(Map<String, Object> map) {
        this.x = map;
    }

    @ApiStatus.Internal
    public lh3(String str, Double d, Double d2, List<dh3> list, Map<String, y12> map, Map<String, List<ya2>> map2, tz3 tz3Var) {
        ArrayList arrayList = new ArrayList();
        this.s = arrayList;
        this.t = "transaction";
        HashMap map3 = new HashMap();
        this.u = map3;
        this.p = str;
        this.q = d;
        this.r = d2;
        arrayList.addAll(list);
        map3.putAll(map);
        Iterator<dh3> it = list.iterator();
        while (it.hasNext()) {
            this.u.putAll(it.next().c());
        }
        this.w = tz3Var;
        this.v = map2;
    }
}
