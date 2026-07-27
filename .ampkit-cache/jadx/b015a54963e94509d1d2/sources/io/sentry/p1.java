package io.sentry;

import com.bykv.vk.component.ttvideo.LiveConfigKey;
import defpackage.kl2;
import defpackage.mf1;
import defpackage.mg3;
import defpackage.ny;
import defpackage.oy3;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.tl2;
import defpackage.xq1;
import io.sentry.SpanStatus;
import io.sentry.r1;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
public class p1 implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final mg3 f22728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r1 f22729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r1 f22730c;
    private transient oy3 d;
    protected String e;
    protected String f;
    protected SpanStatus g;
    protected Map<String, String> h;
    protected String i;
    private Map<String, Object> j;

    public static final class a implements xq1<p1> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public p1 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            kl2Var.beginObject();
            String strNextString = null;
            mg3 mg3VarA = null;
            r1 r1VarB = null;
            r1 r1Var = null;
            ConcurrentHashMap concurrentHashMap = null;
            String strNextString2 = null;
            SpanStatus spanStatus = null;
            String strNextString3 = null;
            Map<String, String> mapC = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "span_id":
                        r1VarB = new r1.a().a(kl2Var, mf1Var);
                        break;
                    case "parent_span_id":
                        r1Var = (r1) kl2Var.X(mf1Var, new r1.a());
                        break;
                    case "description":
                        strNextString2 = kl2Var.nextString();
                        break;
                    case "origin":
                        strNextString3 = kl2Var.nextString();
                        break;
                    case "status":
                        spanStatus = (SpanStatus) kl2Var.X(mf1Var, new SpanStatus.a());
                        break;
                    case "op":
                        strNextString = kl2Var.nextString();
                        break;
                    case "tags":
                        mapC = ny.c((Map) kl2Var.x0());
                        break;
                    case "trace_id":
                        mg3VarA = new mg3.a().a(kl2Var, mf1Var);
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                        break;
                }
            }
            if (mg3VarA == null) {
                IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"trace_id\"");
                mf1Var.b(SentryLevel.ERROR, "Missing required field \"trace_id\"", illegalStateException);
                throw illegalStateException;
            }
            if (r1VarB == null) {
                IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"span_id\"");
                mf1Var.b(SentryLevel.ERROR, "Missing required field \"span_id\"", illegalStateException2);
                throw illegalStateException2;
            }
            p1 p1Var = new p1(mg3VarA, r1VarB, strNextString == null ? "" : strNextString, r1Var, null);
            p1Var.l(strNextString2);
            p1Var.o(spanStatus);
            p1Var.m(strNextString3);
            if (mapC != null) {
                p1Var.h = mapC;
            }
            p1Var.p(concurrentHashMap);
            kl2Var.endObject();
            return p1Var;
        }
    }

    public p1(String str) {
        this(new mg3(), new r1(), str, null, null);
    }

    public String a() {
        return this.f;
    }

    public String b() {
        return this.e;
    }

    public String c() {
        return this.i;
    }

    public r1 d() {
        return this.f22730c;
    }

    public Boolean e() {
        oy3 oy3Var = this.d;
        if (oy3Var == null) {
            return null;
        }
        return oy3Var.b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) obj;
        return this.f22728a.equals(p1Var.f22728a) && this.f22729b.equals(p1Var.f22729b) && tl2.a(this.f22730c, p1Var.f22730c) && this.e.equals(p1Var.e) && tl2.a(this.f, p1Var.f) && this.g == p1Var.g;
    }

    public Boolean f() {
        oy3 oy3Var = this.d;
        if (oy3Var == null) {
            return null;
        }
        return oy3Var.d();
    }

    public oy3 g() {
        return this.d;
    }

    public r1 h() {
        return this.f22729b;
    }

    public int hashCode() {
        return tl2.b(this.f22728a, this.f22729b, this.f22730c, this.e, this.f, this.g);
    }

    public SpanStatus i() {
        return this.g;
    }

    public Map<String, String> j() {
        return this.h;
    }

    public mg3 k() {
        return this.f22728a;
    }

    public void l(String str) {
        this.f = str;
    }

    public void m(String str) {
        this.i = str;
    }

    @ApiStatus.Internal
    public void n(oy3 oy3Var) {
        this.d = oy3Var;
    }

    public void o(SpanStatus spanStatus) {
        this.g = spanStatus;
    }

    public void p(Map<String, Object> map) {
        this.j = map;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        pl2Var.f("trace_id");
        this.f22728a.serialize(pl2Var, mf1Var);
        pl2Var.f("span_id");
        this.f22729b.serialize(pl2Var, mf1Var);
        if (this.f22730c != null) {
            pl2Var.f("parent_span_id");
            this.f22730c.serialize(pl2Var, mf1Var);
        }
        pl2Var.f("op").h(this.e);
        if (this.f != null) {
            pl2Var.f("description").h(this.f);
        }
        if (this.g != null) {
            pl2Var.f("status").d(mf1Var, this.g);
        }
        if (this.i != null) {
            pl2Var.f(LiveConfigKey.ORIGIN).d(mf1Var, this.i);
        }
        if (!this.h.isEmpty()) {
            pl2Var.f("tags").d(mf1Var, this.h);
        }
        Map<String, Object> map = this.j;
        if (map != null) {
            for (String str : map.keySet()) {
                pl2Var.f(str).d(mf1Var, this.j.get(str));
            }
        }
        pl2Var.endObject();
    }

    public p1(mg3 mg3Var, r1 r1Var, String str, r1 r1Var2, oy3 oy3Var) {
        this(mg3Var, r1Var, r1Var2, str, null, oy3Var, null, "manual");
    }

    @ApiStatus.Internal
    public p1(mg3 mg3Var, r1 r1Var, r1 r1Var2, String str, String str2, oy3 oy3Var, SpanStatus spanStatus, String str3) {
        this.h = new ConcurrentHashMap();
        this.i = "manual";
        this.f22728a = (mg3) tl2.c(mg3Var, "traceId is required");
        this.f22729b = (r1) tl2.c(r1Var, "spanId is required");
        this.e = (String) tl2.c(str, "operation is required");
        this.f22730c = r1Var2;
        this.d = oy3Var;
        this.f = str2;
        this.g = spanStatus;
        this.i = str3;
    }

    public p1(p1 p1Var) {
        this.h = new ConcurrentHashMap();
        this.i = "manual";
        this.f22728a = p1Var.f22728a;
        this.f22729b = p1Var.f22729b;
        this.f22730c = p1Var.f22730c;
        this.d = p1Var.d;
        this.e = p1Var.e;
        this.f = p1Var.f;
        this.g = p1Var.g;
        Map<String, String> mapC = ny.c(p1Var.h);
        if (mapC != null) {
            this.h = mapC;
        }
    }
}
