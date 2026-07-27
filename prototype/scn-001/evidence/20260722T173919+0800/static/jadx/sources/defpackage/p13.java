package defpackage;

import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class p13 implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, Object> f25105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f25106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f25107c;

    public static final class a implements xq1<p13> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public p13 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            kl2Var.beginObject();
            p13 p13Var = new p13();
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                String strNextName = kl2Var.nextName();
                strNextName.hashCode();
                if (strNextName.equals("elapsed_since_start_ns")) {
                    String strF0 = kl2Var.f0();
                    if (strF0 != null) {
                        p13Var.f25106b = strF0;
                    }
                } else if (strNextName.equals("value")) {
                    Double dV = kl2Var.v();
                    if (dV != null) {
                        p13Var.f25107c = dV.doubleValue();
                    }
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                }
            }
            p13Var.c(concurrentHashMap);
            kl2Var.endObject();
            return p13Var;
        }
    }

    public p13() {
        this(0L, 0);
    }

    public void c(Map<String, Object> map) {
        this.f25105a = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p13.class != obj.getClass()) {
            return false;
        }
        p13 p13Var = (p13) obj;
        return tl2.a(this.f25105a, p13Var.f25105a) && this.f25106b.equals(p13Var.f25106b) && this.f25107c == p13Var.f25107c;
    }

    public int hashCode() {
        return tl2.b(this.f25105a, this.f25106b, Double.valueOf(this.f25107c));
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        pl2Var.f("value").d(mf1Var, Double.valueOf(this.f25107c));
        pl2Var.f("elapsed_since_start_ns").d(mf1Var, this.f25106b);
        Map<String, Object> map = this.f25105a;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f25105a.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }

    public p13(Long l, Number number) {
        this.f25106b = l.toString();
        this.f25107c = number.doubleValue();
    }
}
