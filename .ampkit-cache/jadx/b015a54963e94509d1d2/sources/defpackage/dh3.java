package defpackage;

import com.bykv.vk.component.ttvideo.LiveConfigKey;
import defpackage.mg3;
import defpackage.y12;
import defpackage.ya2;
import io.sentry.SentryLevel;
import io.sentry.SpanStatus;
import io.sentry.o1;
import io.sentry.r1;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class dh3 implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Double f20171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Double f20172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final mg3 f20173c;
    private final r1 d;
    private final r1 e;
    private final String f;
    private final String g;
    private final SpanStatus h;
    private final String i;
    private final Map<String, String> j;
    private Map<String, Object> k;
    private final Map<String, y12> l;
    private final Map<String, List<ya2>> m;
    private Map<String, Object> n;

    public static final class a implements xq1<dh3> {
        private Exception c(String str, mf1 mf1Var) {
            String str2 = "Missing required field \"" + str + "\"";
            IllegalStateException illegalStateException = new IllegalStateException(str2);
            mf1Var.b(SentryLevel.ERROR, str2, illegalStateException);
            return illegalStateException;
        }

        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public dh3 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            kl2Var.beginObject();
            Map map = null;
            Double dValueOf = null;
            Double dValueOf2 = null;
            mg3 mg3VarA = null;
            r1 r1VarA = null;
            r1 r1Var = null;
            String strF0 = null;
            String strF02 = null;
            SpanStatus spanStatus = null;
            String strF03 = null;
            Map mapW0 = null;
            ConcurrentHashMap concurrentHashMap = null;
            Map mapR0 = null;
            Map map2 = null;
            while (true) {
                String str = strF03;
                SpanStatus spanStatus2 = spanStatus;
                String str2 = strF02;
                r1 r1Var2 = r1Var;
                if (kl2Var.peek() != JsonToken.NAME) {
                    if (dValueOf == null) {
                        throw c("start_timestamp", mf1Var);
                    }
                    if (mg3VarA == null) {
                        throw c("trace_id", mf1Var);
                    }
                    if (r1VarA == null) {
                        throw c("span_id", mf1Var);
                    }
                    if (strF0 == null) {
                        throw c("op", mf1Var);
                    }
                    Map map3 = map == null ? new HashMap() : map;
                    Map map4 = mapW0 == null ? new HashMap() : mapW0;
                    dh3 dh3Var = new dh3(dValueOf, dValueOf2, mg3VarA, r1VarA, r1Var2, strF0, str2, spanStatus2, str, map3, map4, mapR0, map2);
                    dh3Var.i(concurrentHashMap);
                    kl2Var.endObject();
                    return dh3Var;
                }
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "span_id":
                        r1VarA = new r1.a().a(kl2Var, mf1Var);
                        strF03 = str;
                        spanStatus = spanStatus2;
                        strF02 = str2;
                        r1Var = r1Var2;
                        break;
                    case "parent_span_id":
                        r1Var = (r1) kl2Var.X(mf1Var, new r1.a());
                        strF03 = str;
                        spanStatus = spanStatus2;
                        strF02 = str2;
                        break;
                    case "description":
                        strF02 = kl2Var.f0();
                        strF03 = str;
                        spanStatus = spanStatus2;
                        r1Var = r1Var2;
                        break;
                    case "start_timestamp":
                        try {
                            dValueOf = kl2Var.v();
                            break;
                        } catch (NumberFormatException unused) {
                            Date dateE0 = kl2Var.E0(mf1Var);
                            dValueOf = dateE0 != null ? Double.valueOf(b90.b(dateE0)) : null;
                        }
                        strF03 = str;
                        spanStatus = spanStatus2;
                        strF02 = str2;
                        r1Var = r1Var2;
                        break;
                    case "origin":
                        strF03 = kl2Var.f0();
                        spanStatus = spanStatus2;
                        strF02 = str2;
                        r1Var = r1Var2;
                        break;
                    case "status":
                        spanStatus = (SpanStatus) kl2Var.X(mf1Var, new SpanStatus.a());
                        strF03 = str;
                        strF02 = str2;
                        r1Var = r1Var2;
                        break;
                    case "_metrics_summary":
                        mapR0 = kl2Var.r0(mf1Var, new ya2.a());
                        strF03 = str;
                        spanStatus = spanStatus2;
                        strF02 = str2;
                        r1Var = r1Var2;
                        break;
                    case "measurements":
                        mapW0 = kl2Var.w0(mf1Var, new y12.a());
                        strF03 = str;
                        spanStatus = spanStatus2;
                        strF02 = str2;
                        r1Var = r1Var2;
                        break;
                    case "op":
                        strF0 = kl2Var.f0();
                        strF03 = str;
                        spanStatus = spanStatus2;
                        strF02 = str2;
                        r1Var = r1Var2;
                        break;
                    case "data":
                        map2 = (Map) kl2Var.x0();
                        strF03 = str;
                        spanStatus = spanStatus2;
                        strF02 = str2;
                        r1Var = r1Var2;
                        break;
                    case "tags":
                        map = (Map) kl2Var.x0();
                        strF03 = str;
                        spanStatus = spanStatus2;
                        strF02 = str2;
                        r1Var = r1Var2;
                        break;
                    case "timestamp":
                        try {
                            dValueOf2 = kl2Var.v();
                            break;
                        } catch (NumberFormatException unused2) {
                            Date dateE02 = kl2Var.E0(mf1Var);
                            dValueOf2 = dateE02 != null ? Double.valueOf(b90.b(dateE02)) : null;
                        }
                        strF03 = str;
                        spanStatus = spanStatus2;
                        strF02 = str2;
                        r1Var = r1Var2;
                        break;
                    case "trace_id":
                        mg3VarA = new mg3.a().a(kl2Var, mf1Var);
                        strF03 = str;
                        spanStatus = spanStatus2;
                        strF02 = str2;
                        r1Var = r1Var2;
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                        strF03 = str;
                        spanStatus = spanStatus2;
                        strF02 = str2;
                        r1Var = r1Var2;
                        break;
                }
            }
        }
    }

    public dh3(o1 o1Var) {
        this(o1Var, o1Var.r());
    }

    private BigDecimal a(Double d) {
        return BigDecimal.valueOf(d.doubleValue()).setScale(6, RoundingMode.DOWN);
    }

    public Map<String, Object> b() {
        return this.k;
    }

    public Map<String, y12> c() {
        return this.l;
    }

    public String d() {
        return this.f;
    }

    public r1 e() {
        return this.d;
    }

    public Double f() {
        return this.f20171a;
    }

    public Double g() {
        return this.f20172b;
    }

    public void h(Map<String, Object> map) {
        this.k = map;
    }

    public void i(Map<String, Object> map) {
        this.n = map;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        pl2Var.f("start_timestamp").d(mf1Var, a(this.f20171a));
        if (this.f20172b != null) {
            pl2Var.f("timestamp").d(mf1Var, a(this.f20172b));
        }
        pl2Var.f("trace_id").d(mf1Var, this.f20173c);
        pl2Var.f("span_id").d(mf1Var, this.d);
        if (this.e != null) {
            pl2Var.f("parent_span_id").d(mf1Var, this.e);
        }
        pl2Var.f("op").h(this.f);
        if (this.g != null) {
            pl2Var.f("description").h(this.g);
        }
        if (this.h != null) {
            pl2Var.f("status").d(mf1Var, this.h);
        }
        if (this.i != null) {
            pl2Var.f(LiveConfigKey.ORIGIN).d(mf1Var, this.i);
        }
        if (!this.j.isEmpty()) {
            pl2Var.f("tags").d(mf1Var, this.j);
        }
        if (this.k != null) {
            pl2Var.f("data").d(mf1Var, this.k);
        }
        if (!this.l.isEmpty()) {
            pl2Var.f("measurements").d(mf1Var, this.l);
        }
        Map<String, List<ya2>> map = this.m;
        if (map != null && !map.isEmpty()) {
            pl2Var.f("_metrics_summary").d(mf1Var, this.m);
        }
        Map<String, Object> map2 = this.n;
        if (map2 != null) {
            for (String str : map2.keySet()) {
                Object obj = this.n.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }

    @ApiStatus.Internal
    public dh3(o1 o1Var, Map<String, Object> map) {
        tl2.c(o1Var, "span is required");
        this.g = o1Var.getDescription();
        this.f = o1Var.v();
        this.d = o1Var.A();
        this.e = o1Var.x();
        this.f20173c = o1Var.C();
        this.h = o1Var.getStatus();
        this.i = o1Var.n().c();
        Map<String, String> mapC = ny.c(o1Var.B());
        this.j = mapC == null ? new ConcurrentHashMap<>() : mapC;
        Map<String, y12> mapC2 = ny.c(o1Var.u());
        this.l = mapC2 == null ? new ConcurrentHashMap<>() : mapC2;
        this.f20172b = o1Var.o() == null ? null : Double.valueOf(b90.l(o1Var.p().f(o1Var.o())));
        this.f20171a = Double.valueOf(b90.l(o1Var.p().g()));
        this.k = map;
        kw1 kw1VarT = o1Var.t();
        if (kw1VarT != null) {
            this.m = kw1VarT.a();
        } else {
            this.m = null;
        }
    }

    @ApiStatus.Internal
    public dh3(Double d, Double d2, mg3 mg3Var, r1 r1Var, r1 r1Var2, String str, String str2, SpanStatus spanStatus, String str3, Map<String, String> map, Map<String, y12> map2, Map<String, List<ya2>> map3, Map<String, Object> map4) {
        this.f20171a = d;
        this.f20172b = d2;
        this.f20173c = mg3Var;
        this.d = r1Var;
        this.e = r1Var2;
        this.f = str;
        this.g = str2;
        this.h = spanStatus;
        this.i = str3;
        this.j = map;
        this.l = map2;
        this.m = map3;
        this.k = map4;
    }
}
