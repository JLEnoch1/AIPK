package defpackage;

import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class y72 implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f28317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f28318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f28319c;
    private Map<String, Object> d;

    public static final class a implements xq1<y72> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public y72 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            kl2Var.beginObject();
            y72 y72Var = new y72();
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "params":
                        List list = (List) kl2Var.x0();
                        if (list == null) {
                            break;
                        } else {
                            y72Var.f28319c = list;
                            break;
                        }
                        break;
                    case "message":
                        y72Var.f28318b = kl2Var.f0();
                        break;
                    case "formatted":
                        y72Var.f28317a = kl2Var.f0();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                        break;
                }
            }
            y72Var.e(concurrentHashMap);
            kl2Var.endObject();
            return y72Var;
        }
    }

    public void d(String str) {
        this.f28317a = str;
    }

    public void e(Map<String, Object> map) {
        this.d = map;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        if (this.f28317a != null) {
            pl2Var.f("formatted").h(this.f28317a);
        }
        if (this.f28318b != null) {
            pl2Var.f("message").h(this.f28318b);
        }
        List<String> list = this.f28319c;
        if (list != null && !list.isEmpty()) {
            pl2Var.f("params").d(mf1Var, this.f28319c);
        }
        Map<String, Object> map = this.d;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.d.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }
}
