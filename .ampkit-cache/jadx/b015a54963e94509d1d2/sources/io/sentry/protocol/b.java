package io.sentry.protocol;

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
public final class b implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f22737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f22738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, Object> f22739c;

    public static final class a implements xq1<b> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            kl2Var.beginObject();
            b bVar = new b();
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                String strNextName = kl2Var.nextName();
                strNextName.hashCode();
                if (strNextName.equals("name")) {
                    bVar.f22737a = kl2Var.f0();
                } else if (strNextName.equals("version")) {
                    bVar.f22738b = kl2Var.f0();
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                }
            }
            bVar.c(concurrentHashMap);
            kl2Var.endObject();
            return bVar;
        }
    }

    public b() {
    }

    b(b bVar) {
        this.f22737a = bVar.f22737a;
        this.f22738b = bVar.f22738b;
        this.f22739c = ny.c(bVar.f22739c);
    }

    public void c(Map<String, Object> map) {
        this.f22739c = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return tl2.a(this.f22737a, bVar.f22737a) && tl2.a(this.f22738b, bVar.f22738b);
    }

    public int hashCode() {
        return tl2.b(this.f22737a, this.f22738b);
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        if (this.f22737a != null) {
            pl2Var.f("name").h(this.f22737a);
        }
        if (this.f22738b != null) {
            pl2Var.f("version").h(this.f22738b);
        }
        Map<String, Object> map = this.f22739c;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f22739c.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }
}
