package defpackage;

import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class tz3 implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f26636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, Object> f26637b;

    public static final class a implements xq1<tz3> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public tz3 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            kl2Var.beginObject();
            String strF0 = null;
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                String strNextName = kl2Var.nextName();
                strNextName.hashCode();
                if (strNextName.equals("source")) {
                    strF0 = kl2Var.f0();
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                }
            }
            tz3 tz3Var = new tz3(strF0);
            tz3Var.a(concurrentHashMap);
            kl2Var.endObject();
            return tz3Var;
        }
    }

    public tz3(String str) {
        this.f26636a = str;
    }

    public void a(Map<String, Object> map) {
        this.f26637b = map;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        if (this.f26636a != null) {
            pl2Var.f("source").d(mf1Var, this.f26636a);
        }
        Map<String, Object> map = this.f26637b;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f26637b.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }
}
