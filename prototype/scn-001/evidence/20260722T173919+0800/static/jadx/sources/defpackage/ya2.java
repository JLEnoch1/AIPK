package defpackage;

import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class ya2 implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f28343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f28344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f28345c;
    private int d;
    private Map<String, String> e;
    private Map<String, Object> f;

    public static final class a implements xq1<ya2> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ya2 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            ya2 ya2Var = new ya2();
            kl2Var.beginObject();
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "max":
                        ya2Var.c(kl2Var.nextDouble());
                        break;
                    case "min":
                        ya2Var.d(kl2Var.nextDouble());
                        break;
                    case "sum":
                        ya2Var.e(kl2Var.nextDouble());
                        break;
                    case "tags":
                        ya2Var.e = ny.c((Map) kl2Var.x0());
                        break;
                    case "count":
                        ya2Var.b(kl2Var.nextInt());
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                        break;
                }
            }
            ya2Var.f(concurrentHashMap);
            kl2Var.endObject();
            return ya2Var;
        }
    }

    public ya2() {
    }

    public ya2(double d, double d2, double d3, int i, Map<String, String> map) {
        this.e = map;
        this.f28343a = d;
        this.f28344b = d2;
        this.d = i;
        this.f28345c = d3;
        this.f = null;
    }

    public void b(int i) {
        this.d = i;
    }

    public void c(double d) {
        this.f28344b = d;
    }

    public void d(double d) {
        this.f28343a = d;
    }

    public void e(double d) {
        this.f28345c = d;
    }

    public void f(Map<String, Object> map) {
        this.f = map;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        pl2Var.f("min").b(this.f28343a);
        pl2Var.f("max").b(this.f28344b);
        pl2Var.f("sum").b(this.f28345c);
        pl2Var.f("count").a(this.d);
        if (this.e != null) {
            pl2Var.f("tags");
            pl2Var.d(mf1Var, this.e);
        }
        pl2Var.endObject();
    }
}
