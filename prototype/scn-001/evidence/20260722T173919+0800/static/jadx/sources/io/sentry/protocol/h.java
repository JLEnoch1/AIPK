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
public final class h implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f22755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f22756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f22757c;
    private Map<String, Object> d;

    public static final class a implements xq1<h> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public h a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            kl2Var.beginObject();
            h hVar = new h();
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "raw_description":
                        hVar.f22757c = kl2Var.f0();
                        break;
                    case "name":
                        hVar.f22755a = kl2Var.f0();
                        break;
                    case "version":
                        hVar.f22756b = kl2Var.f0();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                        break;
                }
            }
            hVar.g(concurrentHashMap);
            kl2Var.endObject();
            return hVar;
        }
    }

    public h() {
    }

    h(h hVar) {
        this.f22755a = hVar.f22755a;
        this.f22756b = hVar.f22756b;
        this.f22757c = hVar.f22757c;
        this.d = ny.c(hVar.d);
    }

    public String d() {
        return this.f22755a;
    }

    public String e() {
        return this.f22756b;
    }

    public void f(String str) {
        this.f22755a = str;
    }

    public void g(Map<String, Object> map) {
        this.d = map;
    }

    public void h(String str) {
        this.f22756b = str;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        if (this.f22755a != null) {
            pl2Var.f("name").h(this.f22755a);
        }
        if (this.f22756b != null) {
            pl2Var.f("version").h(this.f22756b);
        }
        if (this.f22757c != null) {
            pl2Var.f("raw_description").h(this.f22757c);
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
