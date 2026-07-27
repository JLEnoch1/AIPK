package io.sentry;

import anet.channel.strategy.dispatch.DispatchConstants;
import com.huawei.hms.adapter.internal.CommonCode;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.ei;
import defpackage.b90;
import defpackage.kl2;
import defpackage.lg1;
import defpackage.mf1;
import defpackage.o13;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.xq1;
import io.sentry.a0;
import io.sentry.b0;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class a0 implements pr1 {
    private final Map<String, o13> A;
    private String B;
    private Map<String, Object> C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f22371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Callable<List<Integer>> f22372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22373c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private boolean j;
    private String k;
    private List<Integer> l;
    private String m;
    private String n;
    private String o;
    private List<b0> p;
    private String q;
    private String r;
    private String s;
    private String t;
    private String u;
    private String v;
    private String w;
    private String x;
    private String y;
    private Date z;

    public static final class b implements xq1<a0> {
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a0 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            kl2Var.beginObject();
            ConcurrentHashMap concurrentHashMap = null;
            a0 a0Var = new a0();
            while (kl2Var.peek() == JsonToken.NAME) {
                String strNextName = kl2Var.nextName();
                strNextName.hashCode();
                byte b2 = -1;
                switch (strNextName.hashCode()) {
                    case -2133529830:
                        if (strNextName.equals(bt.H)) {
                            b2 = 0;
                        }
                        break;
                    case -1981468849:
                        if (strNextName.equals("android_api_level")) {
                            b2 = 1;
                        }
                        break;
                    case -1430655860:
                        if (strNextName.equals("build_id")) {
                            b2 = 2;
                        }
                        break;
                    case -1172160413:
                        if (strNextName.equals("device_locale")) {
                            b2 = 3;
                        }
                        break;
                    case -1102636175:
                        if (strNextName.equals("profile_id")) {
                            b2 = 4;
                        }
                        break;
                    case -716656436:
                        if (strNextName.equals("device_os_build_number")) {
                            b2 = 5;
                        }
                        break;
                    case -591076352:
                        if (strNextName.equals("device_model")) {
                            b2 = 6;
                        }
                        break;
                    case -512511455:
                        if (strNextName.equals("device_is_emulator")) {
                            b2 = 7;
                        }
                        break;
                    case -478065584:
                        if (strNextName.equals("duration_ns")) {
                            b2 = 8;
                        }
                        break;
                    case -362243017:
                        if (strNextName.equals("measurements")) {
                            b2 = 9;
                        }
                        break;
                    case -332426004:
                        if (strNextName.equals("device_physical_memory_bytes")) {
                            b2 = 10;
                        }
                        break;
                    case -212264198:
                        if (strNextName.equals("device_cpu_frequencies")) {
                            b2 = 11;
                        }
                        break;
                    case -102985484:
                        if (strNextName.equals("version_code")) {
                            b2 = 12;
                        }
                        break;
                    case -102670958:
                        if (strNextName.equals(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME)) {
                            b2 = ei.k;
                        }
                        break;
                    case -85904877:
                        if (strNextName.equals("environment")) {
                            b2 = ei.l;
                        }
                        break;
                    case 55126294:
                        if (strNextName.equals("timestamp")) {
                            b2 = ei.m;
                        }
                        break;
                    case 508853068:
                        if (strNextName.equals("transaction_name")) {
                            b2 = 16;
                        }
                        break;
                    case 796476189:
                        if (strNextName.equals("device_os_name")) {
                            b2 = 17;
                        }
                        break;
                    case 839674195:
                        if (strNextName.equals("architecture")) {
                            b2 = 18;
                        }
                        break;
                    case 1010584092:
                        if (strNextName.equals(CommonCode.MapKey.TRANSACTION_ID)) {
                            b2 = 19;
                        }
                        break;
                    case 1052553990:
                        if (strNextName.equals("device_os_version")) {
                            b2 = 20;
                        }
                        break;
                    case 1163928186:
                        if (strNextName.equals("truncation_reason")) {
                            b2 = 21;
                        }
                        break;
                    case 1270300245:
                        if (strNextName.equals("trace_id")) {
                            b2 = 22;
                        }
                        break;
                    case 1874684019:
                        if (strNextName.equals(DispatchConstants.PLATFORM)) {
                            b2 = 23;
                        }
                        break;
                    case 1953158756:
                        if (strNextName.equals("sampled_profile")) {
                            b2 = 24;
                        }
                        break;
                    case 1954122069:
                        if (strNextName.equals("transactions")) {
                            b2 = 25;
                        }
                        break;
                }
                switch (b2) {
                    case 0:
                        String strF0 = kl2Var.f0();
                        if (strF0 != null) {
                            a0Var.e = strF0;
                        }
                        break;
                    case 1:
                        Integer numW = kl2Var.W();
                        if (numW != null) {
                            a0Var.f22373c = numW.intValue();
                        }
                        break;
                    case 2:
                        String strF02 = kl2Var.f0();
                        if (strF02 != null) {
                            a0Var.o = strF02;
                        }
                        break;
                    case 3:
                        String strF03 = kl2Var.f0();
                        if (strF03 != null) {
                            a0Var.d = strF03;
                        }
                        break;
                    case 4:
                        String strF04 = kl2Var.f0();
                        if (strF04 != null) {
                            a0Var.w = strF04;
                        }
                        break;
                    case 5:
                        String strF05 = kl2Var.f0();
                        if (strF05 != null) {
                            a0Var.g = strF05;
                        }
                        break;
                    case 6:
                        String strF06 = kl2Var.f0();
                        if (strF06 != null) {
                            a0Var.f = strF06;
                        }
                        break;
                    case 7:
                        Boolean boolY = kl2Var.y();
                        if (boolY != null) {
                            a0Var.j = boolY.booleanValue();
                        }
                        break;
                    case 8:
                        String strF07 = kl2Var.f0();
                        if (strF07 != null) {
                            a0Var.r = strF07;
                        }
                        break;
                    case 9:
                        Map mapW0 = kl2Var.w0(mf1Var, new o13.a());
                        if (mapW0 != null) {
                            a0Var.A.putAll(mapW0);
                        }
                        break;
                    case 10:
                        String strF08 = kl2Var.f0();
                        if (strF08 != null) {
                            a0Var.m = strF08;
                        }
                        break;
                    case 11:
                        List list = (List) kl2Var.x0();
                        if (list != null) {
                            a0Var.l = list;
                        }
                        break;
                    case 12:
                        String strF09 = kl2Var.f0();
                        if (strF09 != null) {
                            a0Var.s = strF09;
                        }
                        break;
                    case 13:
                        String strF010 = kl2Var.f0();
                        if (strF010 != null) {
                            a0Var.t = strF010;
                        }
                        break;
                    case 14:
                        String strF011 = kl2Var.f0();
                        if (strF011 != null) {
                            a0Var.x = strF011;
                        }
                        break;
                    case 15:
                        Date dateE0 = kl2Var.E0(mf1Var);
                        if (dateE0 != null) {
                            a0Var.z = dateE0;
                        }
                        break;
                    case 16:
                        String strF012 = kl2Var.f0();
                        if (strF012 != null) {
                            a0Var.q = strF012;
                        }
                        break;
                    case 17:
                        String strF013 = kl2Var.f0();
                        if (strF013 != null) {
                            a0Var.h = strF013;
                        }
                        break;
                    case 18:
                        String strF014 = kl2Var.f0();
                        if (strF014 != null) {
                            a0Var.k = strF014;
                        }
                        break;
                    case 19:
                        String strF015 = kl2Var.f0();
                        if (strF015 != null) {
                            a0Var.u = strF015;
                        }
                        break;
                    case 20:
                        String strF016 = kl2Var.f0();
                        if (strF016 != null) {
                            a0Var.i = strF016;
                        }
                        break;
                    case 21:
                        String strF017 = kl2Var.f0();
                        if (strF017 != null) {
                            a0Var.y = strF017;
                        }
                        break;
                    case 22:
                        String strF018 = kl2Var.f0();
                        if (strF018 != null) {
                            a0Var.v = strF018;
                        }
                        break;
                    case 23:
                        String strF019 = kl2Var.f0();
                        if (strF019 != null) {
                            a0Var.n = strF019;
                        }
                        break;
                    case 24:
                        String strF020 = kl2Var.f0();
                        if (strF020 != null) {
                            a0Var.B = strF020;
                        }
                        break;
                    case 25:
                        List listJ0 = kl2Var.j0(mf1Var, new b0.a());
                        if (listJ0 != null) {
                            a0Var.p.addAll(listJ0);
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
            a0Var.H(concurrentHashMap);
            kl2Var.endObject();
            return a0Var;
        }
    }

    private boolean D() {
        return this.y.equals("normal") || this.y.equals("timeout") || this.y.equals("backgrounded");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List E() throws Exception {
        return new ArrayList();
    }

    public String B() {
        return this.w;
    }

    public File C() {
        return this.f22371a;
    }

    public void F() {
        try {
            this.l = this.f22372b.call();
        } catch (Throwable unused) {
        }
    }

    public void G(String str) {
        this.B = str;
    }

    public void H(Map<String, Object> map) {
        this.C = map;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        pl2Var.f("android_api_level").d(mf1Var, Integer.valueOf(this.f22373c));
        pl2Var.f("device_locale").d(mf1Var, this.d);
        pl2Var.f(bt.H).h(this.e);
        pl2Var.f("device_model").h(this.f);
        pl2Var.f("device_os_build_number").h(this.g);
        pl2Var.f("device_os_name").h(this.h);
        pl2Var.f("device_os_version").h(this.i);
        pl2Var.f("device_is_emulator").c(this.j);
        pl2Var.f("architecture").d(mf1Var, this.k);
        pl2Var.f("device_cpu_frequencies").d(mf1Var, this.l);
        pl2Var.f("device_physical_memory_bytes").h(this.m);
        pl2Var.f(DispatchConstants.PLATFORM).h(this.n);
        pl2Var.f("build_id").h(this.o);
        pl2Var.f("transaction_name").h(this.q);
        pl2Var.f("duration_ns").h(this.r);
        pl2Var.f(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME).h(this.t);
        pl2Var.f("version_code").h(this.s);
        if (!this.p.isEmpty()) {
            pl2Var.f("transactions").d(mf1Var, this.p);
        }
        pl2Var.f(CommonCode.MapKey.TRANSACTION_ID).h(this.u);
        pl2Var.f("trace_id").h(this.v);
        pl2Var.f("profile_id").h(this.w);
        pl2Var.f("environment").h(this.x);
        pl2Var.f("truncation_reason").h(this.y);
        if (this.B != null) {
            pl2Var.f("sampled_profile").h(this.B);
        }
        pl2Var.f("measurements").d(mf1Var, this.A);
        pl2Var.f("timestamp").d(mf1Var, this.z);
        Map<String, Object> map = this.C;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.C.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }

    private a0() {
        this(new File("dummy"), x.q());
    }

    public a0(File file, lg1 lg1Var) {
        this(file, b90.c(), new ArrayList(), lg1Var.getName(), lg1Var.d().toString(), lg1Var.n().k().toString(), "0", 0, "", new Callable() { // from class: q13
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return a0.E();
            }
        }, null, null, null, null, null, null, null, null, "normal", new HashMap());
    }

    public a0(File file, Date date, List<b0> list, String str, String str2, String str3, String str4, int i, String str5, Callable<List<Integer>> callable, String str6, String str7, String str8, Boolean bool, String str9, String str10, String str11, String str12, String str13, Map<String, o13> map) {
        this.l = new ArrayList();
        this.B = null;
        this.f22371a = file;
        this.z = date;
        this.k = str5;
        this.f22372b = callable;
        this.f22373c = i;
        this.d = Locale.getDefault().toString();
        this.e = str6 != null ? str6 : "";
        this.f = str7 != null ? str7 : "";
        this.i = str8 != null ? str8 : "";
        this.j = bool != null ? bool.booleanValue() : false;
        this.m = str9 != null ? str9 : "0";
        this.g = "";
        this.h = "android";
        this.n = "android";
        this.o = str10 != null ? str10 : "";
        this.p = list;
        this.q = str.isEmpty() ? "unknown" : str;
        this.r = str4;
        this.s = "";
        this.t = str11 != null ? str11 : "";
        this.u = str2;
        this.v = str3;
        this.w = UUID.randomUUID().toString();
        this.x = str12 != null ? str12 : "production";
        this.y = str13;
        if (!D()) {
            this.y = "normal";
        }
        this.A = map;
    }
}
