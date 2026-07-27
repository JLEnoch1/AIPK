package io.sentry.rrweb;

import com.beizi.fusion.widget.ScrollClickView;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.huawei.hms.push.constant.RemoteMessageConst;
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
public final class g extends b implements pr1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f22778c;
    private int d;
    private long e;
    private long f;
    private String g;
    private String h;
    private int i;
    private int j;
    private int k;
    private String l;
    private int m;
    private int n;
    private int o;
    private Map<String, Object> p;
    private Map<String, Object> q;
    private Map<String, Object> r;

    public static final class a implements xq1<g> {
        private void c(g gVar, kl2 kl2Var, mf1 mf1Var) throws Exception {
            kl2Var.beginObject();
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                String strNextName = kl2Var.nextName();
                strNextName.hashCode();
                if (strNextName.equals("payload")) {
                    d(gVar, kl2Var, mf1Var);
                } else if (strNextName.equals(RemoteMessageConst.Notification.TAG)) {
                    String strF0 = kl2Var.f0();
                    if (strF0 == null) {
                        strF0 = "";
                    }
                    gVar.f22778c = strF0;
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                }
            }
            gVar.v(concurrentHashMap);
            kl2Var.endObject();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        private void d(g gVar, kl2 kl2Var, mf1 mf1Var) throws Exception {
            kl2Var.beginObject();
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                String strNextName = kl2Var.nextName();
                strNextName.hashCode();
                byte b2 = -1;
                switch (strNextName.hashCode()) {
                    case -1992012396:
                        if (strNextName.equals("duration")) {
                            b2 = 0;
                        }
                        break;
                    case -1627805778:
                        if (strNextName.equals("segmentId")) {
                            b2 = 1;
                        }
                        break;
                    case -1221029593:
                        if (strNextName.equals(MediaFormat.KEY_HEIGHT)) {
                            b2 = 2;
                        }
                        break;
                    case -410956671:
                        if (strNextName.equals("container")) {
                            b2 = 3;
                        }
                        break;
                    case -296512606:
                        if (strNextName.equals("frameCount")) {
                            b2 = 4;
                        }
                        break;
                    case 115029:
                        if (strNextName.equals("top")) {
                            b2 = 5;
                        }
                        break;
                    case 3317767:
                        if (strNextName.equals(ScrollClickView.DIR_LEFT)) {
                            b2 = 6;
                        }
                        break;
                    case 3530753:
                        if (strNextName.equals("size")) {
                            b2 = 7;
                        }
                        break;
                    case 113126854:
                        if (strNextName.equals(MediaFormat.KEY_WIDTH)) {
                            b2 = 8;
                        }
                        break;
                    case 545057773:
                        if (strNextName.equals("frameRate")) {
                            b2 = 9;
                        }
                        break;
                    case 1711222099:
                        if (strNextName.equals("encoding")) {
                            b2 = 10;
                        }
                        break;
                    case 2135109831:
                        if (strNextName.equals("frameRateType")) {
                            b2 = 11;
                        }
                        break;
                }
                switch (b2) {
                    case 0:
                        gVar.f = kl2Var.nextLong();
                        break;
                    case 1:
                        gVar.d = kl2Var.nextInt();
                        break;
                    case 2:
                        Integer numW = kl2Var.W();
                        gVar.i = numW != null ? numW.intValue() : 0;
                        break;
                    case 3:
                        String strF0 = kl2Var.f0();
                        gVar.h = strF0 != null ? strF0 : "";
                        break;
                    case 4:
                        Integer numW2 = kl2Var.W();
                        gVar.k = numW2 != null ? numW2.intValue() : 0;
                        break;
                    case 5:
                        Integer numW3 = kl2Var.W();
                        gVar.o = numW3 != null ? numW3.intValue() : 0;
                        break;
                    case 6:
                        Integer numW4 = kl2Var.W();
                        gVar.n = numW4 != null ? numW4.intValue() : 0;
                        break;
                    case 7:
                        Long lY = kl2Var.Y();
                        gVar.e = lY == null ? 0L : lY.longValue();
                        break;
                    case 8:
                        Integer numW5 = kl2Var.W();
                        gVar.j = numW5 != null ? numW5.intValue() : 0;
                        break;
                    case 9:
                        Integer numW6 = kl2Var.W();
                        gVar.m = numW6 != null ? numW6.intValue() : 0;
                        break;
                    case 10:
                        String strF02 = kl2Var.f0();
                        gVar.g = strF02 != null ? strF02 : "";
                        break;
                    case 11:
                        String strF03 = kl2Var.f0();
                        gVar.l = strF03 != null ? strF03 : "";
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                        break;
                }
            }
            gVar.B(concurrentHashMap);
            kl2Var.endObject();
        }

        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public g a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            kl2Var.beginObject();
            g gVar = new g();
            b.a aVar = new b.a();
            HashMap map = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                String strNextName = kl2Var.nextName();
                strNextName.hashCode();
                if (strNextName.equals("data")) {
                    c(gVar, kl2Var, mf1Var);
                } else if (!aVar.a(gVar, strNextName, kl2Var, mf1Var)) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    kl2Var.a0(mf1Var, map, strNextName);
                }
            }
            gVar.F(map);
            kl2Var.endObject();
            return gVar;
        }
    }

    public g() {
        super(RRWebEventType.Custom);
        this.g = "h264";
        this.h = "mp4";
        this.l = "constant";
        this.f22778c = "video";
    }

    private void t(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        pl2Var.f(RemoteMessageConst.Notification.TAG).h(this.f22778c);
        pl2Var.f("payload");
        u(pl2Var, mf1Var);
        Map<String, Object> map = this.r;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.r.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }

    private void u(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        pl2Var.f("segmentId").a(this.d);
        pl2Var.f("size").a(this.e);
        pl2Var.f("duration").a(this.f);
        pl2Var.f("encoding").h(this.g);
        pl2Var.f("container").h(this.h);
        pl2Var.f(MediaFormat.KEY_HEIGHT).a(this.i);
        pl2Var.f(MediaFormat.KEY_WIDTH).a(this.j);
        pl2Var.f("frameCount").a(this.k);
        pl2Var.f("frameRate").a(this.m);
        pl2Var.f("frameRateType").h(this.l);
        pl2Var.f(ScrollClickView.DIR_LEFT).a(this.n);
        pl2Var.f("top").a(this.o);
        Map<String, Object> map = this.q;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.q.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }

    public void A(int i) {
        this.n = i;
    }

    public void B(Map<String, Object> map) {
        this.q = map;
    }

    public void C(int i) {
        this.d = i;
    }

    public void D(long j) {
        this.e = j;
    }

    public void E(int i) {
        this.o = i;
    }

    public void F(Map<String, Object> map) {
        this.p = map;
    }

    public void G(int i) {
        this.j = i;
    }

    @Override // io.sentry.rrweb.b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        g gVar = (g) obj;
        return this.d == gVar.d && this.e == gVar.e && this.f == gVar.f && this.i == gVar.i && this.j == gVar.j && this.k == gVar.k && this.m == gVar.m && this.n == gVar.n && this.o == gVar.o && tl2.a(this.f22778c, gVar.f22778c) && tl2.a(this.g, gVar.g) && tl2.a(this.h, gVar.h) && tl2.a(this.l, gVar.l);
    }

    @Override // io.sentry.rrweb.b
    public int hashCode() {
        return tl2.b(Integer.valueOf(super.hashCode()), this.f22778c, Integer.valueOf(this.d), Long.valueOf(this.e), Long.valueOf(this.f), this.g, this.h, Integer.valueOf(this.i), Integer.valueOf(this.j), Integer.valueOf(this.k), this.l, Integer.valueOf(this.m), Integer.valueOf(this.n), Integer.valueOf(this.o));
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        new b.C0696b().a(this, pl2Var, mf1Var);
        pl2Var.f("data");
        t(pl2Var, mf1Var);
        Map<String, Object> map = this.p;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.p.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }

    public void v(Map<String, Object> map) {
        this.r = map;
    }

    public void w(long j) {
        this.f = j;
    }

    public void x(int i) {
        this.k = i;
    }

    public void y(int i) {
        this.m = i;
    }

    public void z(int i) {
        this.i = i;
    }
}
