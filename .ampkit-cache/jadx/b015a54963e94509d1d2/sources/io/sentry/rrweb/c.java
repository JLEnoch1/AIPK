package io.sentry.rrweb;

import defpackage.kl2;
import defpackage.mf1;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.xq1;
import io.sentry.rrweb.RRWebIncrementalSnapshotEvent;
import io.sentry.rrweb.b;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends RRWebIncrementalSnapshotEvent implements pr1 {
    private int d;
    private List<b> e;
    private Map<String, Object> f;
    private Map<String, Object> g;

    public static final class a implements xq1<c> {
        private void c(c cVar, kl2 kl2Var, mf1 mf1Var) throws Exception {
            RRWebIncrementalSnapshotEvent.a aVar = new RRWebIncrementalSnapshotEvent.a();
            kl2Var.beginObject();
            HashMap map = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                String strNextName = kl2Var.nextName();
                strNextName.hashCode();
                if (strNextName.equals("pointerId")) {
                    cVar.d = kl2Var.nextInt();
                } else if (strNextName.equals("positions")) {
                    cVar.e = kl2Var.j0(mf1Var, new b.a());
                } else if (!aVar.a(cVar, strNextName, kl2Var, mf1Var)) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    kl2Var.a0(mf1Var, map, strNextName);
                }
            }
            cVar.l(map);
            kl2Var.endObject();
        }

        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            kl2Var.beginObject();
            c cVar = new c();
            b.a aVar = new b.a();
            HashMap map = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                String strNextName = kl2Var.nextName();
                strNextName.hashCode();
                if (strNextName.equals("data")) {
                    c(cVar, kl2Var, mf1Var);
                } else if (!aVar.a(cVar, strNextName, kl2Var, mf1Var)) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    kl2Var.a0(mf1Var, map, strNextName);
                }
            }
            cVar.o(map);
            kl2Var.endObject();
            return cVar;
        }
    }

    public static final class b implements pr1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f22772a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f22773b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f22774c;
        private long d;
        private Map<String, Object> e;

        public static final class a implements xq1<b> {
            @Override // defpackage.xq1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b a(kl2 kl2Var, mf1 mf1Var) throws Exception {
                String strNextName;
                kl2Var.beginObject();
                b bVar = new b();
                HashMap map = null;
                while (kl2Var.peek() == JsonToken.NAME) {
                    strNextName = kl2Var.nextName();
                    strNextName.hashCode();
                    switch (strNextName) {
                        case "x":
                            bVar.f22773b = kl2Var.e0();
                            break;
                        case "y":
                            bVar.f22774c = kl2Var.e0();
                            break;
                        case "id":
                            bVar.f22772a = kl2Var.nextInt();
                            break;
                        case "timeOffset":
                            bVar.d = kl2Var.nextLong();
                            break;
                        default:
                            if (map == null) {
                                map = new HashMap();
                            }
                            kl2Var.a0(mf1Var, map, strNextName);
                            break;
                    }
                }
                bVar.h(map);
                kl2Var.endObject();
                return bVar;
            }
        }

        public long e() {
            return this.d;
        }

        public void f(int i) {
            this.f22772a = i;
        }

        public void g(long j) {
            this.d = j;
        }

        public void h(Map<String, Object> map) {
            this.e = map;
        }

        public void i(float f) {
            this.f22773b = f;
        }

        public void j(float f) {
            this.f22774c = f;
        }

        @Override // defpackage.pr1
        public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
            pl2Var.beginObject();
            pl2Var.f("id").a(this.f22772a);
            pl2Var.f("x").b(this.f22773b);
            pl2Var.f("y").b(this.f22774c);
            pl2Var.f("timeOffset").a(this.d);
            Map<String, Object> map = this.e;
            if (map != null) {
                for (String str : map.keySet()) {
                    Object obj = this.e.get(str);
                    pl2Var.f(str);
                    pl2Var.d(mf1Var, obj);
                }
            }
            pl2Var.endObject();
        }
    }

    public c() {
        super(RRWebIncrementalSnapshotEvent.IncrementalSource.TouchMove);
    }

    private void k(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        new RRWebIncrementalSnapshotEvent.b().a(this, pl2Var, mf1Var);
        List<b> list = this.e;
        if (list != null && !list.isEmpty()) {
            pl2Var.f("positions").d(mf1Var, this.e);
        }
        pl2Var.f("pointerId").a(this.d);
        Map<String, Object> map = this.g;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.g.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }

    public void l(Map<String, Object> map) {
        this.g = map;
    }

    public void m(int i) {
        this.d = i;
    }

    public void n(List<b> list) {
        this.e = list;
    }

    public void o(Map<String, Object> map) {
        this.f = map;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        new b.C0696b().a(this, pl2Var, mf1Var);
        pl2Var.f("data");
        k(pl2Var, mf1Var);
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
