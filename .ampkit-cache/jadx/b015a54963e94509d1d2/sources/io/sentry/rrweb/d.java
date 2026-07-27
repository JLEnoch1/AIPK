package io.sentry.rrweb;

import com.bykv.vk.component.ttvideo.player.MediaFormat;
import defpackage.kl2;
import defpackage.mf1;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.tl2;
import defpackage.xq1;
import io.sentry.rrweb.b;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends b implements pr1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f22775c;
    private int d;
    private int e;
    private Map<String, Object> f;
    private Map<String, Object> g;

    public static final class a implements xq1<d> {
        private void c(d dVar, kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            kl2Var.beginObject();
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "height":
                        Integer numW = kl2Var.W();
                        dVar.d = numW != null ? numW.intValue() : 0;
                        break;
                    case "href":
                        String strF0 = kl2Var.f0();
                        if (strF0 == null) {
                            strF0 = "";
                        }
                        dVar.f22775c = strF0;
                        break;
                    case "width":
                        Integer numW2 = kl2Var.W();
                        dVar.e = numW2 != null ? numW2.intValue() : 0;
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                        break;
                }
            }
            dVar.k(concurrentHashMap);
            kl2Var.endObject();
        }

        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            kl2Var.beginObject();
            d dVar = new d();
            b.a aVar = new b.a();
            HashMap map = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                String strNextName = kl2Var.nextName();
                strNextName.hashCode();
                if (strNextName.equals("data")) {
                    c(dVar, kl2Var, mf1Var);
                } else if (!aVar.a(dVar, strNextName, kl2Var, mf1Var)) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    kl2Var.a0(mf1Var, map, strNextName);
                }
            }
            dVar.m(map);
            kl2Var.endObject();
            return dVar;
        }
    }

    public d() {
        super(RRWebEventType.Meta);
        this.f22775c = "";
    }

    private void j(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        pl2Var.f("href").h(this.f22775c);
        pl2Var.f(MediaFormat.KEY_HEIGHT).a(this.d);
        pl2Var.f(MediaFormat.KEY_WIDTH).a(this.e);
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

    @Override // io.sentry.rrweb.b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        d dVar = (d) obj;
        return this.d == dVar.d && this.e == dVar.e && tl2.a(this.f22775c, dVar.f22775c);
    }

    @Override // io.sentry.rrweb.b
    public int hashCode() {
        return tl2.b(Integer.valueOf(super.hashCode()), this.f22775c, Integer.valueOf(this.d), Integer.valueOf(this.e));
    }

    public void k(Map<String, Object> map) {
        this.g = map;
    }

    public void l(int i) {
        this.d = i;
    }

    public void m(Map<String, Object> map) {
        this.f = map;
    }

    public void n(int i) {
        this.e = i;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        new b.C0696b().a(this, pl2Var, mf1Var);
        pl2Var.f("data");
        j(pl2Var, mf1Var);
        pl2Var.endObject();
    }
}
