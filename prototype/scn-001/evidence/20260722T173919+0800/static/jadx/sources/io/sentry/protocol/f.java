package io.sentry.protocol;

import defpackage.kl2;
import defpackage.mf1;
import defpackage.ny;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.xq1;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f22749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, String> f22750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f22751c;
    private Long d;
    private Object e;
    private Map<String, Object> f;

    public static final class a implements xq1<f> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public f a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            kl2Var.beginObject();
            f fVar = new f();
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "status_code":
                        fVar.f22751c = kl2Var.W();
                        break;
                    case "data":
                        fVar.e = kl2Var.x0();
                        break;
                    case "headers":
                        Map map = (Map) kl2Var.x0();
                        if (map == null) {
                            break;
                        } else {
                            fVar.f22750b = ny.c(map);
                            break;
                        }
                        break;
                    case "cookies":
                        fVar.f22749a = kl2Var.f0();
                        break;
                    case "body_size":
                        fVar.d = kl2Var.Y();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                        break;
                }
            }
            fVar.f(concurrentHashMap);
            kl2Var.endObject();
            return fVar;
        }
    }

    public f() {
    }

    public f(f fVar) {
        this.f22749a = fVar.f22749a;
        this.f22750b = ny.c(fVar.f22750b);
        this.f = ny.c(fVar.f);
        this.f22751c = fVar.f22751c;
        this.d = fVar.d;
        this.e = fVar.e;
    }

    public void f(Map<String, Object> map) {
        this.f = map;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        if (this.f22749a != null) {
            pl2Var.f("cookies").h(this.f22749a);
        }
        if (this.f22750b != null) {
            pl2Var.f("headers").d(mf1Var, this.f22750b);
        }
        if (this.f22751c != null) {
            pl2Var.f("status_code").d(mf1Var, this.f22751c);
        }
        if (this.d != null) {
            pl2Var.f("body_size").d(mf1Var, this.d);
        }
        if (this.e != null) {
            pl2Var.f("data").d(mf1Var, this.e);
        }
        Map<String, Object> map = this.f;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }
}
