package io.sentry;

import defpackage.kl2;
import defpackage.lg1;
import defpackage.mf1;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.tl2;
import defpackage.xq1;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class b0 implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f22614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f22615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f22616c;
    private Long d;
    private Long e;
    private Long f;
    private Long g;
    private Map<String, Object> h;

    public static final class a implements xq1<b0> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b0 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            kl2Var.beginObject();
            b0 b0Var = new b0();
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "relative_start_ns":
                        Long lY = kl2Var.Y();
                        if (lY == null) {
                            break;
                        } else {
                            b0Var.d = lY;
                            break;
                        }
                        break;
                    case "relative_end_ns":
                        Long lY2 = kl2Var.Y();
                        if (lY2 == null) {
                            break;
                        } else {
                            b0Var.e = lY2;
                            break;
                        }
                        break;
                    case "id":
                        String strF0 = kl2Var.f0();
                        if (strF0 == null) {
                            break;
                        } else {
                            b0Var.f22614a = strF0;
                            break;
                        }
                        break;
                    case "name":
                        String strF02 = kl2Var.f0();
                        if (strF02 == null) {
                            break;
                        } else {
                            b0Var.f22616c = strF02;
                            break;
                        }
                        break;
                    case "trace_id":
                        String strF03 = kl2Var.f0();
                        if (strF03 == null) {
                            break;
                        } else {
                            b0Var.f22615b = strF03;
                            break;
                        }
                        break;
                    case "relative_cpu_end_ms":
                        Long lY3 = kl2Var.Y();
                        if (lY3 == null) {
                            break;
                        } else {
                            b0Var.g = lY3;
                            break;
                        }
                        break;
                    case "relative_cpu_start_ms":
                        Long lY4 = kl2Var.Y();
                        if (lY4 == null) {
                            break;
                        } else {
                            b0Var.f = lY4;
                            break;
                        }
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                        break;
                }
            }
            b0Var.l(concurrentHashMap);
            kl2Var.endObject();
            return b0Var;
        }
    }

    public b0() {
        this(x.q(), 0L, 0L);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b0.class != obj.getClass()) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f22614a.equals(b0Var.f22614a) && this.f22615b.equals(b0Var.f22615b) && this.f22616c.equals(b0Var.f22616c) && this.d.equals(b0Var.d) && this.f.equals(b0Var.f) && tl2.a(this.g, b0Var.g) && tl2.a(this.e, b0Var.e) && tl2.a(this.h, b0Var.h);
    }

    public String h() {
        return this.f22614a;
    }

    public int hashCode() {
        return tl2.b(this.f22614a, this.f22615b, this.f22616c, this.d, this.e, this.f, this.g, this.h);
    }

    public String i() {
        return this.f22616c;
    }

    public String j() {
        return this.f22615b;
    }

    public void k(Long l, Long l2, Long l3, Long l4) {
        if (this.e == null) {
            this.e = Long.valueOf(l.longValue() - l2.longValue());
            this.d = Long.valueOf(this.d.longValue() - l2.longValue());
            this.g = Long.valueOf(l3.longValue() - l4.longValue());
            this.f = Long.valueOf(this.f.longValue() - l4.longValue());
        }
    }

    public void l(Map<String, Object> map) {
        this.h = map;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        pl2Var.f("id").d(mf1Var, this.f22614a);
        pl2Var.f("trace_id").d(mf1Var, this.f22615b);
        pl2Var.f("name").d(mf1Var, this.f22616c);
        pl2Var.f("relative_start_ns").d(mf1Var, this.d);
        pl2Var.f("relative_end_ns").d(mf1Var, this.e);
        pl2Var.f("relative_cpu_start_ms").d(mf1Var, this.f);
        pl2Var.f("relative_cpu_end_ms").d(mf1Var, this.g);
        Map<String, Object> map = this.h;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.h.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }

    public b0(lg1 lg1Var, Long l, Long l2) {
        this.f22614a = lg1Var.d().toString();
        this.f22615b = lg1Var.n().k().toString();
        this.f22616c = lg1Var.getName().isEmpty() ? "unknown" : lg1Var.getName();
        this.d = l;
        this.f = l2;
    }
}
