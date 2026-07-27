package defpackage;

import io.sentry.SentryLevel;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class y12 implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Number f28264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, Object> f28266c;

    public static final class a implements xq1<y12> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public y12 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            kl2Var.beginObject();
            Number number = null;
            String strF0 = null;
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                String strNextName = kl2Var.nextName();
                strNextName.hashCode();
                if (strNextName.equals("unit")) {
                    strF0 = kl2Var.f0();
                } else if (strNextName.equals("value")) {
                    number = (Number) kl2Var.x0();
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                }
            }
            kl2Var.endObject();
            if (number != null) {
                y12 y12Var = new y12(number, strF0);
                y12Var.b(concurrentHashMap);
                return y12Var;
            }
            IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"value\"");
            mf1Var.b(SentryLevel.ERROR, "Missing required field \"value\"", illegalStateException);
            throw illegalStateException;
        }
    }

    public y12(Number number, String str) {
        this.f28264a = number;
        this.f28265b = str;
    }

    public Number a() {
        return this.f28264a;
    }

    public void b(Map<String, Object> map) {
        this.f28266c = map;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        pl2Var.f("value").j(this.f28264a);
        if (this.f28265b != null) {
            pl2Var.f("unit").h(this.f28265b);
        }
        Map<String, Object> map = this.f28266c;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f28266c.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }
}
