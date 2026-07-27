package io.sentry.rrweb;

import com.huawei.hms.push.constant.RemoteMessageConst;
import defpackage.kl2;
import defpackage.mf1;
import defpackage.ny;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.xq1;
import io.sentry.rrweb.b;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends b implements pr1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f22777c;
    private String d;
    private String e;
    private double f;
    private double g;
    private Map<String, Object> h;
    private Map<String, Object> i;
    private Map<String, Object> j;
    private Map<String, Object> k;

    public static final class a implements xq1<f> {
        private void c(f fVar, kl2 kl2Var, mf1 mf1Var) throws Exception {
            kl2Var.beginObject();
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                String strNextName = kl2Var.nextName();
                strNextName.hashCode();
                if (strNextName.equals("payload")) {
                    d(fVar, kl2Var, mf1Var);
                } else if (strNextName.equals(RemoteMessageConst.Notification.TAG)) {
                    String strF0 = kl2Var.f0();
                    if (strF0 == null) {
                        strF0 = "";
                    }
                    fVar.f22777c = strF0;
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                }
            }
            fVar.p(concurrentHashMap);
            kl2Var.endObject();
        }

        private void d(f fVar, kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            kl2Var.beginObject();
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "description":
                        fVar.e = kl2Var.f0();
                        break;
                    case "endTimestamp":
                        fVar.g = kl2Var.nextDouble();
                        break;
                    case "startTimestamp":
                        fVar.f = kl2Var.nextDouble();
                        break;
                    case "op":
                        fVar.d = kl2Var.f0();
                        break;
                    case "data":
                        Map mapC = ny.c((Map) kl2Var.x0());
                        if (mapC == null) {
                            break;
                        } else {
                            fVar.h = mapC;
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
            fVar.t(concurrentHashMap);
            kl2Var.endObject();
        }

        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public f a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            kl2Var.beginObject();
            f fVar = new f();
            b.a aVar = new b.a();
            HashMap map = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                String strNextName = kl2Var.nextName();
                strNextName.hashCode();
                if (strNextName.equals("data")) {
                    c(fVar, kl2Var, mf1Var);
                } else if (!aVar.a(fVar, strNextName, kl2Var, mf1Var)) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    kl2Var.a0(mf1Var, map, strNextName);
                }
            }
            fVar.v(map);
            kl2Var.endObject();
            return fVar;
        }
    }

    public f() {
        super(RRWebEventType.Custom);
        this.f22777c = "performanceSpan";
    }

    private void m(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        pl2Var.f(RemoteMessageConst.Notification.TAG).h(this.f22777c);
        pl2Var.f("payload");
        n(pl2Var, mf1Var);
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

    private void n(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        if (this.d != null) {
            pl2Var.f("op").h(this.d);
        }
        if (this.e != null) {
            pl2Var.f("description").h(this.e);
        }
        pl2Var.f("startTimestamp").d(mf1Var, BigDecimal.valueOf(this.f));
        pl2Var.f("endTimestamp").d(mf1Var, BigDecimal.valueOf(this.g));
        if (this.h != null) {
            pl2Var.f("data").d(mf1Var, this.h);
        }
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

    public void o(Map<String, Object> map) {
        this.h = map == null ? null : new ConcurrentHashMap(map);
    }

    public void p(Map<String, Object> map) {
        this.k = map;
    }

    public void q(String str) {
        this.e = str;
    }

    public void r(double d) {
        this.g = d;
    }

    public void s(String str) {
        this.d = str;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        new b.C0696b().a(this, pl2Var, mf1Var);
        pl2Var.f("data");
        m(pl2Var, mf1Var);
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

    public void t(Map<String, Object> map) {
        this.j = map;
    }

    public void u(double d) {
        this.f = d;
    }

    public void v(Map<String, Object> map) {
        this.i = map;
    }
}
