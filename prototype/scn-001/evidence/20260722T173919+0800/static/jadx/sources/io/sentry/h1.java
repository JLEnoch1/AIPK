package io.sentry;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import defpackage.kl2;
import defpackage.mf1;
import defpackage.ny;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.tl2;
import defpackage.xq1;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class h1 implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f22666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f22667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f22668c;
    private String d;
    private Long e;
    private Map<String, Object> f;

    public static final class a implements xq1<h1> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public h1 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            h1 h1Var = new h1();
            kl2Var.beginObject();
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "package_name":
                        h1Var.f22668c = kl2Var.f0();
                        break;
                    case "thread_id":
                        h1Var.e = kl2Var.Y();
                        break;
                    case "address":
                        h1Var.f22667b = kl2Var.f0();
                        break;
                    case "class_name":
                        h1Var.d = kl2Var.f0();
                        break;
                    case "type":
                        h1Var.f22666a = kl2Var.nextInt();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                        break;
                }
            }
            h1Var.l(concurrentHashMap);
            kl2Var.endObject();
            return h1Var;
        }
    }

    public h1() {
    }

    public h1(h1 h1Var) {
        this.f22666a = h1Var.f22666a;
        this.f22667b = h1Var.f22667b;
        this.f22668c = h1Var.f22668c;
        this.d = h1Var.d;
        this.e = h1Var.e;
        this.f = ny.c(h1Var.f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h1.class != obj.getClass()) {
            return false;
        }
        return tl2.a(this.f22667b, ((h1) obj).f22667b);
    }

    public String f() {
        return this.f22667b;
    }

    public void g(String str) {
        this.f22667b = str;
    }

    public int getType() {
        return this.f22666a;
    }

    public void h(String str) {
        this.d = str;
    }

    public int hashCode() {
        return tl2.b(this.f22667b);
    }

    public void i(String str) {
        this.f22668c = str;
    }

    public void j(Long l) {
        this.e = l;
    }

    public void k(int i) {
        this.f22666a = i;
    }

    public void l(Map<String, Object> map) {
        this.f = map;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        pl2Var.f("type").a(this.f22666a);
        if (this.f22667b != null) {
            pl2Var.f("address").h(this.f22667b);
        }
        if (this.f22668c != null) {
            pl2Var.f("package_name").h(this.f22668c);
        }
        if (this.d != null) {
            pl2Var.f("class_name").h(this.d);
        }
        if (this.e != null) {
            pl2Var.f(CrashHianalyticsData.THREAD_ID).j(this.e);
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
