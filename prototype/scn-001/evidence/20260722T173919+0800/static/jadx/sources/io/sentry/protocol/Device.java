package io.sentry.protocol;

import anetwork.channel.util.RequestConstant;
import com.facebook.stetho.dumpapp.Framer;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.ei;
import defpackage.kl2;
import defpackage.mf1;
import defpackage.ny;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.tl2;
import defpackage.xq1;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class Device implements pr1 {
    private String A;

    @Deprecated
    private String B;
    private String C;
    private String D;
    private Float E;
    private Integer F;
    private Double G;
    private String H;
    private Map<String, Object> I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f22731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f22732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f22733c;
    private String d;
    private String e;
    private String f;
    private String[] g;
    private Float h;
    private Boolean i;
    private Boolean j;
    private DeviceOrientation k;
    private Boolean l;
    private Long m;
    private Long n;
    private Long o;
    private Boolean p;
    private Long q;
    private Long r;
    private Long s;
    private Long t;
    private Integer u;
    private Integer v;
    private Float w;
    private Integer x;
    private Date y;
    private TimeZone z;

    public enum DeviceOrientation implements pr1 {
        PORTRAIT,
        LANDSCAPE;

        public static final class a implements xq1<DeviceOrientation> {
            @Override // defpackage.xq1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public DeviceOrientation a(kl2 kl2Var, mf1 mf1Var) throws Exception {
                return DeviceOrientation.valueOf(kl2Var.nextString().toUpperCase(Locale.ROOT));
            }
        }

        @Override // defpackage.pr1
        public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
            pl2Var.h(toString().toLowerCase(Locale.ROOT));
        }
    }

    public static final class a implements xq1<Device> {
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Device a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            kl2Var.beginObject();
            Device device = new Device();
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                String strNextName = kl2Var.nextName();
                strNextName.hashCode();
                byte b2 = -1;
                switch (strNextName.hashCode()) {
                    case -2076227591:
                        if (strNextName.equals(bt.M)) {
                            b2 = 0;
                        }
                        break;
                    case -2012489734:
                        if (strNextName.equals("boot_time")) {
                            b2 = 1;
                        }
                        break;
                    case -1981332476:
                        if (strNextName.equals("simulator")) {
                            b2 = 2;
                        }
                        break;
                    case -1969347631:
                        if (strNextName.equals("manufacturer")) {
                            b2 = 3;
                        }
                        break;
                    case -1613589672:
                        if (strNextName.equals("language")) {
                            b2 = 4;
                        }
                        break;
                    case -1608004830:
                        if (strNextName.equals("processor_count")) {
                            b2 = 5;
                        }
                        break;
                    case -1439500848:
                        if (strNextName.equals("orientation")) {
                            b2 = 6;
                        }
                        break;
                    case -1410521534:
                        if (strNextName.equals("battery_temperature")) {
                            b2 = 7;
                        }
                        break;
                    case -1281860764:
                        if (strNextName.equals("family")) {
                            b2 = 8;
                        }
                        break;
                    case -1097462182:
                        if (strNextName.equals("locale")) {
                            b2 = 9;
                        }
                        break;
                    case -1012222381:
                        if (strNextName.equals(RequestConstant.ENV_ONLINE)) {
                            b2 = 10;
                        }
                        break;
                    case -877252910:
                        if (strNextName.equals("battery_level")) {
                            b2 = 11;
                        }
                        break;
                    case -619038223:
                        if (strNextName.equals("model_id")) {
                            b2 = 12;
                        }
                        break;
                    case -568274923:
                        if (strNextName.equals("screen_density")) {
                            b2 = ei.k;
                        }
                        break;
                    case -417046774:
                        if (strNextName.equals("screen_dpi")) {
                            b2 = ei.l;
                        }
                        break;
                    case -136523212:
                        if (strNextName.equals("free_memory")) {
                            b2 = ei.m;
                        }
                        break;
                    case 3355:
                        if (strNextName.equals("id")) {
                            b2 = 16;
                        }
                        break;
                    case 3373707:
                        if (strNextName.equals("name")) {
                            b2 = 17;
                        }
                        break;
                    case 59142220:
                        if (strNextName.equals("low_memory")) {
                            b2 = 18;
                        }
                        break;
                    case 93076189:
                        if (strNextName.equals("archs")) {
                            b2 = 19;
                        }
                        break;
                    case 93997959:
                        if (strNextName.equals("brand")) {
                            b2 = 20;
                        }
                        break;
                    case 104069929:
                        if (strNextName.equals(Constants.KEY_MODEL)) {
                            b2 = 21;
                        }
                        break;
                    case 115746789:
                        if (strNextName.equals("cpu_description")) {
                            b2 = 22;
                        }
                        break;
                    case 244497903:
                        if (strNextName.equals("processor_frequency")) {
                            b2 = 23;
                        }
                        break;
                    case 731866107:
                        if (strNextName.equals("connection_type")) {
                            b2 = 24;
                        }
                        break;
                    case 817830969:
                        if (strNextName.equals("screen_width_pixels")) {
                            b2 = 25;
                        }
                        break;
                    case 823882553:
                        if (strNextName.equals("external_storage_size")) {
                            b2 = 26;
                        }
                        break;
                    case 897428293:
                        if (strNextName.equals("storage_size")) {
                            b2 = 27;
                        }
                        break;
                    case 1331465768:
                        if (strNextName.equals("usable_memory")) {
                            b2 = 28;
                        }
                        break;
                    case 1418777727:
                        if (strNextName.equals("memory_size")) {
                            b2 = 29;
                        }
                        break;
                    case 1436115569:
                        if (strNextName.equals("charging")) {
                            b2 = 30;
                        }
                        break;
                    case 1450613660:
                        if (strNextName.equals("external_free_storage")) {
                            b2 = 31;
                        }
                        break;
                    case 1524159400:
                        if (strNextName.equals("free_storage")) {
                            b2 = 32;
                        }
                        break;
                    case 1556284978:
                        if (strNextName.equals("screen_height_pixels")) {
                            b2 = Framer.ENTER_FRAME_PREFIX;
                        }
                        break;
                }
                switch (b2) {
                    case 0:
                        device.z = kl2Var.B0(mf1Var);
                        break;
                    case 1:
                        if (kl2Var.peek() == JsonToken.STRING) {
                            device.y = kl2Var.E0(mf1Var);
                        }
                        break;
                    case 2:
                        device.l = kl2Var.y();
                        break;
                    case 3:
                        device.f22732b = kl2Var.f0();
                        break;
                    case 4:
                        device.B = kl2Var.f0();
                        break;
                    case 5:
                        device.F = kl2Var.W();
                        break;
                    case 6:
                        device.k = (DeviceOrientation) kl2Var.X(mf1Var, new DeviceOrientation.a());
                        break;
                    case 7:
                        device.E = kl2Var.s0();
                        break;
                    case 8:
                        device.d = kl2Var.f0();
                        break;
                    case 9:
                        device.C = kl2Var.f0();
                        break;
                    case 10:
                        device.j = kl2Var.y();
                        break;
                    case 11:
                        device.h = kl2Var.s0();
                        break;
                    case 12:
                        device.f = kl2Var.f0();
                        break;
                    case 13:
                        device.w = kl2Var.s0();
                        break;
                    case 14:
                        device.x = kl2Var.W();
                        break;
                    case 15:
                        device.n = kl2Var.Y();
                        break;
                    case 16:
                        device.A = kl2Var.f0();
                        break;
                    case 17:
                        device.f22731a = kl2Var.f0();
                        break;
                    case 18:
                        device.p = kl2Var.y();
                        break;
                    case 19:
                        List list = (List) kl2Var.x0();
                        if (list != null) {
                            String[] strArr = new String[list.size()];
                            list.toArray(strArr);
                            device.g = strArr;
                        }
                        break;
                    case 20:
                        device.f22733c = kl2Var.f0();
                        break;
                    case 21:
                        device.e = kl2Var.f0();
                        break;
                    case 22:
                        device.H = kl2Var.f0();
                        break;
                    case 23:
                        device.G = kl2Var.v();
                        break;
                    case 24:
                        device.D = kl2Var.f0();
                        break;
                    case 25:
                        device.u = kl2Var.W();
                        break;
                    case 26:
                        device.s = kl2Var.Y();
                        break;
                    case 27:
                        device.q = kl2Var.Y();
                        break;
                    case 28:
                        device.o = kl2Var.Y();
                        break;
                    case 29:
                        device.m = kl2Var.Y();
                        break;
                    case 30:
                        device.i = kl2Var.y();
                        break;
                    case 31:
                        device.t = kl2Var.Y();
                        break;
                    case 32:
                        device.r = kl2Var.Y();
                        break;
                    case 33:
                        device.v = kl2Var.W();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                        break;
                }
            }
            device.s0(concurrentHashMap);
            kl2Var.endObject();
            return device;
        }
    }

    public Device() {
    }

    Device(Device device) {
        this.f22731a = device.f22731a;
        this.f22732b = device.f22732b;
        this.f22733c = device.f22733c;
        this.d = device.d;
        this.e = device.e;
        this.f = device.f;
        this.i = device.i;
        this.j = device.j;
        this.k = device.k;
        this.l = device.l;
        this.m = device.m;
        this.n = device.n;
        this.o = device.o;
        this.p = device.p;
        this.q = device.q;
        this.r = device.r;
        this.s = device.s;
        this.t = device.t;
        this.u = device.u;
        this.v = device.v;
        this.w = device.w;
        this.x = device.x;
        this.y = device.y;
        this.A = device.A;
        this.B = device.B;
        this.D = device.D;
        this.E = device.E;
        this.h = device.h;
        String[] strArr = device.g;
        this.g = strArr != null ? (String[]) strArr.clone() : null;
        this.C = device.C;
        TimeZone timeZone = device.z;
        this.z = timeZone != null ? (TimeZone) timeZone.clone() : null;
        this.F = device.F;
        this.G = device.G;
        this.H = device.H;
        this.I = ny.c(device.I);
    }

    public String I() {
        return this.D;
    }

    public String J() {
        return this.A;
    }

    public String K() {
        return this.B;
    }

    public String L() {
        return this.C;
    }

    public void M(String[] strArr) {
        this.g = strArr;
    }

    public void N(Float f) {
        this.h = f;
    }

    public void O(Float f) {
        this.E = f;
    }

    public void P(Date date) {
        this.y = date;
    }

    public void Q(String str) {
        this.f22733c = str;
    }

    public void R(Boolean bool) {
        this.i = bool;
    }

    public void S(String str) {
        this.D = str;
    }

    public void T(Long l) {
        this.t = l;
    }

    public void U(Long l) {
        this.s = l;
    }

    public void V(String str) {
        this.d = str;
    }

    public void W(Long l) {
        this.n = l;
    }

    public void X(Long l) {
        this.r = l;
    }

    public void Y(String str) {
        this.A = str;
    }

    public void Z(String str) {
        this.B = str;
    }

    public void a0(String str) {
        this.C = str;
    }

    public void b0(Boolean bool) {
        this.p = bool;
    }

    public void c0(String str) {
        this.f22732b = str;
    }

    public void d0(Long l) {
        this.m = l;
    }

    public void e0(String str) {
        this.e = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Device.class != obj.getClass()) {
            return false;
        }
        Device device = (Device) obj;
        return tl2.a(this.f22731a, device.f22731a) && tl2.a(this.f22732b, device.f22732b) && tl2.a(this.f22733c, device.f22733c) && tl2.a(this.d, device.d) && tl2.a(this.e, device.e) && tl2.a(this.f, device.f) && Arrays.equals(this.g, device.g) && tl2.a(this.h, device.h) && tl2.a(this.i, device.i) && tl2.a(this.j, device.j) && this.k == device.k && tl2.a(this.l, device.l) && tl2.a(this.m, device.m) && tl2.a(this.n, device.n) && tl2.a(this.o, device.o) && tl2.a(this.p, device.p) && tl2.a(this.q, device.q) && tl2.a(this.r, device.r) && tl2.a(this.s, device.s) && tl2.a(this.t, device.t) && tl2.a(this.u, device.u) && tl2.a(this.v, device.v) && tl2.a(this.w, device.w) && tl2.a(this.x, device.x) && tl2.a(this.y, device.y) && tl2.a(this.A, device.A) && tl2.a(this.B, device.B) && tl2.a(this.C, device.C) && tl2.a(this.D, device.D) && tl2.a(this.E, device.E) && tl2.a(this.F, device.F) && tl2.a(this.G, device.G) && tl2.a(this.H, device.H);
    }

    public void f0(String str) {
        this.f = str;
    }

    public void g0(String str) {
        this.f22731a = str;
    }

    public void h0(Boolean bool) {
        this.j = bool;
    }

    public int hashCode() {
        return (tl2.b(this.f22731a, this.f22732b, this.f22733c, this.d, this.e, this.f, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H) * 31) + Arrays.hashCode(this.g);
    }

    public void i0(DeviceOrientation deviceOrientation) {
        this.k = deviceOrientation;
    }

    public void j0(Integer num) {
        this.F = num;
    }

    public void k0(Double d) {
        this.G = d;
    }

    public void l0(Float f) {
        this.w = f;
    }

    public void m0(Integer num) {
        this.x = num;
    }

    public void n0(Integer num) {
        this.v = num;
    }

    public void o0(Integer num) {
        this.u = num;
    }

    public void p0(Boolean bool) {
        this.l = bool;
    }

    public void q0(Long l) {
        this.q = l;
    }

    public void r0(TimeZone timeZone) {
        this.z = timeZone;
    }

    public void s0(Map<String, Object> map) {
        this.I = map;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        if (this.f22731a != null) {
            pl2Var.f("name").h(this.f22731a);
        }
        if (this.f22732b != null) {
            pl2Var.f("manufacturer").h(this.f22732b);
        }
        if (this.f22733c != null) {
            pl2Var.f("brand").h(this.f22733c);
        }
        if (this.d != null) {
            pl2Var.f("family").h(this.d);
        }
        if (this.e != null) {
            pl2Var.f(Constants.KEY_MODEL).h(this.e);
        }
        if (this.f != null) {
            pl2Var.f("model_id").h(this.f);
        }
        if (this.g != null) {
            pl2Var.f("archs").d(mf1Var, this.g);
        }
        if (this.h != null) {
            pl2Var.f("battery_level").j(this.h);
        }
        if (this.i != null) {
            pl2Var.f("charging").k(this.i);
        }
        if (this.j != null) {
            pl2Var.f(RequestConstant.ENV_ONLINE).k(this.j);
        }
        if (this.k != null) {
            pl2Var.f("orientation").d(mf1Var, this.k);
        }
        if (this.l != null) {
            pl2Var.f("simulator").k(this.l);
        }
        if (this.m != null) {
            pl2Var.f("memory_size").j(this.m);
        }
        if (this.n != null) {
            pl2Var.f("free_memory").j(this.n);
        }
        if (this.o != null) {
            pl2Var.f("usable_memory").j(this.o);
        }
        if (this.p != null) {
            pl2Var.f("low_memory").k(this.p);
        }
        if (this.q != null) {
            pl2Var.f("storage_size").j(this.q);
        }
        if (this.r != null) {
            pl2Var.f("free_storage").j(this.r);
        }
        if (this.s != null) {
            pl2Var.f("external_storage_size").j(this.s);
        }
        if (this.t != null) {
            pl2Var.f("external_free_storage").j(this.t);
        }
        if (this.u != null) {
            pl2Var.f("screen_width_pixels").j(this.u);
        }
        if (this.v != null) {
            pl2Var.f("screen_height_pixels").j(this.v);
        }
        if (this.w != null) {
            pl2Var.f("screen_density").j(this.w);
        }
        if (this.x != null) {
            pl2Var.f("screen_dpi").j(this.x);
        }
        if (this.y != null) {
            pl2Var.f("boot_time").d(mf1Var, this.y);
        }
        if (this.z != null) {
            pl2Var.f(bt.M).d(mf1Var, this.z);
        }
        if (this.A != null) {
            pl2Var.f("id").h(this.A);
        }
        if (this.B != null) {
            pl2Var.f("language").h(this.B);
        }
        if (this.D != null) {
            pl2Var.f("connection_type").h(this.D);
        }
        if (this.E != null) {
            pl2Var.f("battery_temperature").j(this.E);
        }
        if (this.C != null) {
            pl2Var.f("locale").h(this.C);
        }
        if (this.F != null) {
            pl2Var.f("processor_count").j(this.F);
        }
        if (this.G != null) {
            pl2Var.f("processor_frequency").j(this.G);
        }
        if (this.H != null) {
            pl2Var.f("cpu_description").h(this.H);
        }
        Map<String, Object> map = this.I;
        if (map != null) {
            for (String str : map.keySet()) {
                pl2Var.f(str).d(mf1Var, this.I.get(str));
            }
        }
        pl2Var.endObject();
    }
}
