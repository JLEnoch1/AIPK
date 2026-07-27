package defpackage;

import androidx.core.app.NotificationCompat;
import com.baidu.platform.comapi.map.MapBundleKey;
import defpackage.p91;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class y44 implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f28292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f28293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f28294c;

    @Deprecated
    private String d;
    private String e;
    private String f;
    private p91 g;
    private Map<String, String> h;
    private Map<String, Object> i;

    public static final class a implements xq1<y44> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public y44 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            kl2Var.beginObject();
            y44 y44Var = new y44();
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "username":
                        y44Var.f28294c = kl2Var.f0();
                        break;
                    case "id":
                        y44Var.f28293b = kl2Var.f0();
                        break;
                    case "geo":
                        y44Var.g = new p91.a().a(kl2Var, mf1Var);
                        break;
                    case "data":
                        y44Var.h = ny.c((Map) kl2Var.x0());
                        break;
                    case "name":
                        y44Var.f = kl2Var.f0();
                        break;
                    case "email":
                        y44Var.f28292a = kl2Var.f0();
                        break;
                    case "other":
                        if (y44Var.h != null && !y44Var.h.isEmpty()) {
                            break;
                        } else {
                            y44Var.h = ny.c((Map) kl2Var.x0());
                            break;
                        }
                        break;
                    case "ip_address":
                        y44Var.e = kl2Var.f0();
                        break;
                    case "segment":
                        y44Var.d = kl2Var.f0();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                        break;
                }
            }
            y44Var.s(concurrentHashMap);
            kl2Var.endObject();
            return y44Var;
        }
    }

    public y44() {
    }

    public y44(y44 y44Var) {
        this.f28292a = y44Var.f28292a;
        this.f28294c = y44Var.f28294c;
        this.f28293b = y44Var.f28293b;
        this.e = y44Var.e;
        this.d = y44Var.d;
        this.f = y44Var.f;
        this.g = y44Var.g;
        this.h = ny.c(y44Var.h);
        this.i = ny.c(y44Var.i);
    }

    public static y44 j(Map<String, Object> map, SentryOptions sentryOptions) {
        Object value;
        Map<String, String> map2;
        y44 y44Var = new y44();
        ConcurrentHashMap concurrentHashMap = null;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            value = entry.getValue();
            String key = entry.getKey();
            key.hashCode();
            switch (key) {
                case "username":
                    y44Var.f28294c = value instanceof String ? (String) value : null;
                    break;
                case "id":
                    y44Var.f28293b = value instanceof String ? (String) value : null;
                    break;
                case "geo":
                    Map map3 = value instanceof Map ? (Map) value : null;
                    if (map3 != null) {
                        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
                        for (Map.Entry entry2 : map3.entrySet()) {
                            if (!(entry2.getKey() instanceof String) || entry2.getValue() == null) {
                                sentryOptions.getLogger().c(SentryLevel.WARNING, "Invalid key type in gep map.", new Object[0]);
                            } else {
                                concurrentHashMap2.put((String) entry2.getKey(), entry2.getValue());
                            }
                        }
                        y44Var.g = p91.d(concurrentHashMap2);
                        break;
                    } else {
                        break;
                    }
                    break;
                case "data":
                    Map map4 = value instanceof Map ? (Map) value : null;
                    if (map4 != null) {
                        ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
                        for (Map.Entry entry3 : map4.entrySet()) {
                            if (!(entry3.getKey() instanceof String) || entry3.getValue() == null) {
                                sentryOptions.getLogger().c(SentryLevel.WARNING, "Invalid key or null value in data map.", new Object[0]);
                            } else {
                                concurrentHashMap3.put((String) entry3.getKey(), entry3.getValue().toString());
                            }
                        }
                        y44Var.h = concurrentHashMap3;
                        break;
                    } else {
                        break;
                    }
                    break;
                case "name":
                    y44Var.f = value instanceof String ? (String) value : null;
                    break;
                case "email":
                    y44Var.f28292a = value instanceof String ? (String) value : null;
                    break;
                case "other":
                    Map map5 = value instanceof Map ? (Map) value : null;
                    if (map5 == null || ((map2 = y44Var.h) != null && !map2.isEmpty())) {
                        break;
                    } else {
                        ConcurrentHashMap concurrentHashMap4 = new ConcurrentHashMap();
                        for (Map.Entry entry4 : map5.entrySet()) {
                            if (!(entry4.getKey() instanceof String) || entry4.getValue() == null) {
                                sentryOptions.getLogger().c(SentryLevel.WARNING, "Invalid key or null value in other map.", new Object[0]);
                            } else {
                                concurrentHashMap4.put((String) entry4.getKey(), entry4.getValue().toString());
                            }
                        }
                        y44Var.h = concurrentHashMap4;
                        break;
                    }
                    break;
                case "ip_address":
                    y44Var.e = value instanceof String ? (String) value : null;
                    break;
                case "segment":
                    y44Var.d = value instanceof String ? (String) value : null;
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    concurrentHashMap.put(entry.getKey(), entry.getValue());
                    break;
            }
        }
        y44Var.i = concurrentHashMap;
        return y44Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y44.class != obj.getClass()) {
            return false;
        }
        y44 y44Var = (y44) obj;
        return tl2.a(this.f28292a, y44Var.f28292a) && tl2.a(this.f28293b, y44Var.f28293b) && tl2.a(this.f28294c, y44Var.f28294c) && tl2.a(this.d, y44Var.d) && tl2.a(this.e, y44Var.e);
    }

    public int hashCode() {
        return tl2.b(this.f28292a, this.f28293b, this.f28294c, this.d, this.e);
    }

    public Map<String, String> k() {
        return this.h;
    }

    public String l() {
        return this.f28292a;
    }

    public String m() {
        return this.f28293b;
    }

    public String n() {
        return this.e;
    }

    @Deprecated
    public String o() {
        return this.d;
    }

    public String p() {
        return this.f28294c;
    }

    public void q(String str) {
        this.f28293b = str;
    }

    public void r(String str) {
        this.e = str;
    }

    public void s(Map<String, Object> map) {
        this.i = map;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        if (this.f28292a != null) {
            pl2Var.f(NotificationCompat.CATEGORY_EMAIL).h(this.f28292a);
        }
        if (this.f28293b != null) {
            pl2Var.f("id").h(this.f28293b);
        }
        if (this.f28294c != null) {
            pl2Var.f("username").h(this.f28294c);
        }
        if (this.d != null) {
            pl2Var.f("segment").h(this.d);
        }
        if (this.e != null) {
            pl2Var.f("ip_address").h(this.e);
        }
        if (this.f != null) {
            pl2Var.f("name").h(this.f);
        }
        if (this.g != null) {
            pl2Var.f(MapBundleKey.MapObjKey.OBJ_GEO);
            this.g.serialize(pl2Var, mf1Var);
        }
        if (this.h != null) {
            pl2Var.f("data").d(mf1Var, this.h);
        }
        Map<String, Object> map = this.i;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.i.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }
}
