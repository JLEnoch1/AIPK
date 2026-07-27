package io.sentry;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.bykv.vk.component.ttvideo.LiveConfigKey;
import com.umeng.analytics.pro.bd;
import defpackage.b90;
import defpackage.jl2;
import defpackage.kl2;
import defpackage.mf1;
import defpackage.ny;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.tl2;
import defpackage.xq1;
import io.sentry.SentryLevel;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Long f22618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Date f22619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f22620c;
    private String d;
    private Map<String, Object> e;
    private String f;
    private String g;
    private SentryLevel h;
    private Map<String, Object> i;

    public static final class a implements xq1<c> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            kl2Var.beginObject();
            Date dateC = b90.c();
            Map concurrentHashMap = new ConcurrentHashMap();
            String strF0 = null;
            String strF02 = null;
            String strF03 = null;
            String strF04 = null;
            SentryLevel sentryLevelA = null;
            ConcurrentHashMap concurrentHashMap2 = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "origin":
                        strF04 = kl2Var.f0();
                        break;
                    case "data":
                        Map mapC = ny.c((Map) kl2Var.x0());
                        if (mapC == null) {
                            break;
                        } else {
                            concurrentHashMap = mapC;
                            break;
                        }
                        break;
                    case "type":
                        strF02 = kl2Var.f0();
                        break;
                    case "category":
                        strF03 = kl2Var.f0();
                        break;
                    case "timestamp":
                        Date dateE0 = kl2Var.E0(mf1Var);
                        if (dateE0 == null) {
                            break;
                        } else {
                            dateC = dateE0;
                            break;
                        }
                        break;
                    case "level":
                        try {
                            sentryLevelA = new SentryLevel.a().a(kl2Var, mf1Var);
                            break;
                        } catch (Exception e) {
                            mf1Var.a(SentryLevel.ERROR, e, "Error when deserializing SentryLevel", new Object[0]);
                            break;
                        }
                        break;
                    case "message":
                        strF0 = kl2Var.f0();
                        break;
                    default:
                        if (concurrentHashMap2 == null) {
                            concurrentHashMap2 = new ConcurrentHashMap();
                        }
                        kl2Var.a0(mf1Var, concurrentHashMap2, strNextName);
                        break;
                }
            }
            c cVar = new c(dateC);
            cVar.f22620c = strF0;
            cVar.d = strF02;
            cVar.e = concurrentHashMap;
            cVar.f = strF03;
            cVar.g = strF04;
            cVar.h = sentryLevelA;
            cVar.r(concurrentHashMap2);
            kl2Var.endObject();
            return cVar;
        }
    }

    public c(Date date) {
        this.e = new ConcurrentHashMap();
        this.f22619b = date;
        this.f22618a = null;
    }

    public static c g(Map<String, Object> map, SentryOptions sentryOptions) {
        Object value;
        Date dateA;
        Date dateC = b90.c();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        SentryLevel sentryLevelValueOf = null;
        ConcurrentHashMap concurrentHashMap2 = null;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            value = entry.getValue();
            String key = entry.getKey();
            key.hashCode();
            switch (key) {
                case "origin":
                    if (!(value instanceof String)) {
                        str4 = null;
                        break;
                    } else {
                        str4 = (String) value;
                        break;
                    }
                    break;
                case "data":
                    Map map2 = value instanceof Map ? (Map) value : null;
                    if (map2 == null) {
                        break;
                    } else {
                        for (Map.Entry entry2 : map2.entrySet()) {
                            if (!(entry2.getKey() instanceof String) || entry2.getValue() == null) {
                                sentryOptions.getLogger().c(SentryLevel.WARNING, "Invalid key or null value in data map.", new Object[0]);
                            } else {
                                concurrentHashMap.put((String) entry2.getKey(), entry2.getValue());
                            }
                        }
                        break;
                    }
                    break;
                case "type":
                    if (!(value instanceof String)) {
                        str2 = null;
                        break;
                    } else {
                        str2 = (String) value;
                        break;
                    }
                    break;
                case "category":
                    if (!(value instanceof String)) {
                        str3 = null;
                        break;
                    } else {
                        str3 = (String) value;
                        break;
                    }
                    break;
                case "timestamp":
                    if ((value instanceof String) && (dateA = jl2.a((String) value, sentryOptions.getLogger())) != null) {
                        dateC = dateA;
                        break;
                    } else {
                        break;
                    }
                    break;
                case "level":
                    String str5 = value instanceof String ? (String) value : null;
                    if (str5 == null) {
                        break;
                    } else {
                        try {
                            sentryLevelValueOf = SentryLevel.valueOf(str5.toUpperCase(Locale.ROOT));
                        } catch (Exception unused) {
                        }
                        break;
                    }
                    break;
                case "message":
                    if (!(value instanceof String)) {
                        str = null;
                        break;
                    } else {
                        str = (String) value;
                        break;
                    }
                    break;
                default:
                    if (concurrentHashMap2 == null) {
                        concurrentHashMap2 = new ConcurrentHashMap();
                    }
                    concurrentHashMap2.put(entry.getKey(), entry.getValue());
                    break;
            }
        }
        c cVar = new c(dateC);
        cVar.f22620c = str;
        cVar.d = str2;
        cVar.e = concurrentHashMap;
        cVar.f = str3;
        cVar.g = str4;
        cVar.h = sentryLevelValueOf;
        cVar.r(concurrentHashMap2);
        return cVar;
    }

    public static c query(String str) {
        c cVar = new c();
        cVar.q("query");
        cVar.p(str);
        return cVar;
    }

    public static c s(String str, String str2, String str3, String str4, Map<String, Object> map) {
        c cVar = new c();
        cVar.q(bd.m);
        cVar.m("ui." + str);
        if (str2 != null) {
            cVar.n("view.id", str2);
        }
        if (str3 != null) {
            cVar.n("view.class", str3);
        }
        if (str4 != null) {
            cVar.n("view.tag", str4);
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            cVar.i().put(entry.getKey(), entry.getValue());
        }
        cVar.o(SentryLevel.INFO);
        return cVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return l().getTime() == cVar.l().getTime() && tl2.a(this.f22620c, cVar.f22620c) && tl2.a(this.d, cVar.d) && tl2.a(this.f, cVar.f) && tl2.a(this.g, cVar.g) && this.h == cVar.h;
    }

    public String getType() {
        return this.d;
    }

    public String h() {
        return this.f;
    }

    public int hashCode() {
        return tl2.b(this.f22619b, this.f22620c, this.d, this.f, this.g, this.h);
    }

    @ApiStatus.Internal
    public Map<String, Object> i() {
        return this.e;
    }

    public SentryLevel j() {
        return this.h;
    }

    public String k() {
        return this.f22620c;
    }

    public Date l() {
        Date date = this.f22619b;
        if (date != null) {
            return (Date) date.clone();
        }
        Long l = this.f22618a;
        if (l == null) {
            throw new IllegalStateException("No timestamp set for breadcrumb");
        }
        Date dateD = b90.d(l.longValue());
        this.f22619b = dateD;
        return dateD;
    }

    public void m(String str) {
        this.f = str;
    }

    public void n(String str, Object obj) {
        this.e.put(str, obj);
    }

    public void o(SentryLevel sentryLevel) {
        this.h = sentryLevel;
    }

    public void p(String str) {
        this.f22620c = str;
    }

    public void q(String str) {
        this.d = str;
    }

    public void r(Map<String, Object> map) {
        this.i = map;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        pl2Var.f("timestamp").d(mf1Var, l());
        if (this.f22620c != null) {
            pl2Var.f("message").h(this.f22620c);
        }
        if (this.d != null) {
            pl2Var.f("type").h(this.d);
        }
        pl2Var.f("data").d(mf1Var, this.e);
        if (this.f != null) {
            pl2Var.f("category").h(this.f);
        }
        if (this.g != null) {
            pl2Var.f(LiveConfigKey.ORIGIN).h(this.g);
        }
        if (this.h != null) {
            pl2Var.f(MapBundleKey.MapObjKey.OBJ_LEVEL).d(mf1Var, this.h);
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

    public c(long j) {
        this.e = new ConcurrentHashMap();
        this.f22618a = Long.valueOf(j);
        this.f22619b = null;
    }

    c(c cVar) {
        this.e = new ConcurrentHashMap();
        this.f22619b = cVar.f22619b;
        this.f22618a = cVar.f22618a;
        this.f22620c = cVar.f22620c;
        this.d = cVar.d;
        this.f = cVar.f;
        this.g = cVar.g;
        Map<String, Object> mapC = ny.c(cVar.e);
        if (mapC != null) {
            this.e = mapC;
        }
        this.i = ny.c(cVar.i);
        this.h = cVar.h;
    }

    public c() {
        this(System.currentTimeMillis());
    }
}
