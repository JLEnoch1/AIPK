package io.sentry.rrweb;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.huawei.hms.push.constant.RemoteMessageConst;
import defpackage.kl2;
import defpackage.mf1;
import defpackage.ny;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.xq1;
import io.sentry.SentryLevel;
import io.sentry.rrweb.b;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends b implements pr1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f22769c;
    private double d;
    private String e;
    private String f;
    private String g;
    private SentryLevel h;
    private Map<String, Object> i;
    private Map<String, Object> j;
    private Map<String, Object> k;
    private Map<String, Object> l;

    /* JADX INFO: renamed from: io.sentry.rrweb.a$a, reason: collision with other inner class name */
    public static final class C0695a implements xq1<a> {
        private void c(a aVar, kl2 kl2Var, mf1 mf1Var) throws Exception {
            kl2Var.beginObject();
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                String strNextName = kl2Var.nextName();
                strNextName.hashCode();
                if (strNextName.equals("payload")) {
                    d(aVar, kl2Var, mf1Var);
                } else if (strNextName.equals(RemoteMessageConst.Notification.TAG)) {
                    String strF0 = kl2Var.f0();
                    if (strF0 == null) {
                        strF0 = "";
                    }
                    aVar.f22769c = strF0;
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                }
            }
            aVar.v(concurrentHashMap);
            kl2Var.endObject();
        }

        private void d(a aVar, kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            kl2Var.beginObject();
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "data":
                        Map mapC = ny.c((Map) kl2Var.x0());
                        if (mapC == null) {
                            break;
                        } else {
                            aVar.i = mapC;
                            break;
                        }
                        break;
                    case "type":
                        aVar.e = kl2Var.f0();
                        break;
                    case "category":
                        aVar.f = kl2Var.f0();
                        break;
                    case "timestamp":
                        aVar.d = kl2Var.nextDouble();
                        break;
                    case "level":
                        try {
                            aVar.h = new SentryLevel.a().a(kl2Var, mf1Var);
                            break;
                        } catch (Exception e) {
                            mf1Var.a(SentryLevel.DEBUG, e, "Error when deserializing SentryLevel", new Object[0]);
                            break;
                        }
                        break;
                    case "message":
                        aVar.g = kl2Var.f0();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                        break;
                }
            }
            aVar.y(concurrentHashMap);
            kl2Var.endObject();
        }

        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            kl2Var.beginObject();
            a aVar = new a();
            b.a aVar2 = new b.a();
            HashMap map = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                String strNextName = kl2Var.nextName();
                strNextName.hashCode();
                if (strNextName.equals("data")) {
                    c(aVar, kl2Var, mf1Var);
                } else if (!aVar2.a(aVar, strNextName, kl2Var, mf1Var)) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    kl2Var.a0(mf1Var, map, strNextName);
                }
            }
            aVar.z(map);
            kl2Var.endObject();
            return aVar;
        }
    }

    public a() {
        super(RRWebEventType.Custom);
        this.f22769c = "breadcrumb";
    }

    private void p(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        pl2Var.f(RemoteMessageConst.Notification.TAG).h(this.f22769c);
        pl2Var.f("payload");
        q(pl2Var, mf1Var);
        Map<String, Object> map = this.l;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.l.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }

    private void q(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        if (this.e != null) {
            pl2Var.f("type").h(this.e);
        }
        pl2Var.f("timestamp").d(mf1Var, BigDecimal.valueOf(this.d));
        if (this.f != null) {
            pl2Var.f("category").h(this.f);
        }
        if (this.g != null) {
            pl2Var.f("message").h(this.g);
        }
        if (this.h != null) {
            pl2Var.f(MapBundleKey.MapObjKey.OBJ_LEVEL).d(mf1Var, this.h);
        }
        if (this.i != null) {
            pl2Var.f("data").d(mf1Var, this.i);
        }
        Map<String, Object> map = this.k;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.k.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }

    public String n() {
        return this.f;
    }

    public Map<String, Object> o() {
        return this.i;
    }

    public void r(double d) {
        this.d = d;
    }

    public void s(String str) {
        this.e = str;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        new b.C0696b().a(this, pl2Var, mf1Var);
        pl2Var.f("data");
        p(pl2Var, mf1Var);
        Map<String, Object> map = this.j;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.j.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }

    public void t(String str) {
        this.f = str;
    }

    public void u(Map<String, Object> map) {
        this.i = map == null ? null : new ConcurrentHashMap(map);
    }

    public void v(Map<String, Object> map) {
        this.l = map;
    }

    public void w(SentryLevel sentryLevel) {
        this.h = sentryLevel;
    }

    public void x(String str) {
        this.g = str;
    }

    public void y(Map<String, Object> map) {
        this.k = map;
    }

    public void z(Map<String, Object> map) {
        this.j = map;
    }
}
