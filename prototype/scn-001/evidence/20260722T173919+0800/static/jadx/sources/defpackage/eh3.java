package defpackage;

import anet.channel.strategy.dispatch.DispatchConstants;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.ei;
import io.sentry.h1;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes5.dex */
public final class eh3 implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f20484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f20485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f20486c;
    private Integer d;
    private Integer e;
    private String f;
    private String g;
    private Boolean h;
    private String i;
    private Boolean j;
    private String k;
    private String l;
    private String m;
    private String n;
    private String o;
    private Map<String, Object> p;
    private String q;
    private h1 r;

    public static final class a implements xq1<eh3> {
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public eh3 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            eh3 eh3Var = new eh3();
            kl2Var.beginObject();
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                String strNextName = kl2Var.nextName();
                strNextName.hashCode();
                byte b2 = -1;
                switch (strNextName.hashCode()) {
                    case -1443345323:
                        if (strNextName.equals("image_addr")) {
                            b2 = 0;
                        }
                        break;
                    case -1184392185:
                        if (strNextName.equals("in_app")) {
                            b2 = 1;
                        }
                        break;
                    case -1113875953:
                        if (strNextName.equals("raw_function")) {
                            b2 = 2;
                        }
                        break;
                    case -1102671691:
                        if (strNextName.equals("lineno")) {
                            b2 = 3;
                        }
                        break;
                    case -1068784020:
                        if (strNextName.equals(bt.e)) {
                            b2 = 4;
                        }
                        break;
                    case -1052618729:
                        if (strNextName.equals(AMPSConstants.AdType.AD_TYPE_NATIVE)) {
                            b2 = 5;
                        }
                        break;
                    case -887523944:
                        if (strNextName.equals("symbol")) {
                            b2 = 6;
                        }
                        break;
                    case -807062458:
                        if (strNextName.equals("package")) {
                            b2 = 7;
                        }
                        break;
                    case -734768633:
                        if (strNextName.equals("filename")) {
                            b2 = 8;
                        }
                        break;
                    case -330260936:
                        if (strNextName.equals("symbol_addr")) {
                            b2 = 9;
                        }
                        break;
                    case 3327275:
                        if (strNextName.equals("lock")) {
                            b2 = 10;
                        }
                        break;
                    case 94842689:
                        if (strNextName.equals("colno")) {
                            b2 = 11;
                        }
                        break;
                    case 410194178:
                        if (strNextName.equals("instruction_addr")) {
                            b2 = 12;
                        }
                        break;
                    case 1116694660:
                        if (strNextName.equals("context_line")) {
                            b2 = ei.k;
                        }
                        break;
                    case 1380938712:
                        if (strNextName.equals("function")) {
                            b2 = ei.l;
                        }
                        break;
                    case 1713445842:
                        if (strNextName.equals("abs_path")) {
                            b2 = ei.m;
                        }
                        break;
                    case 1874684019:
                        if (strNextName.equals(DispatchConstants.PLATFORM)) {
                            b2 = 16;
                        }
                        break;
                }
                switch (b2) {
                    case 0:
                        eh3Var.l = kl2Var.f0();
                        break;
                    case 1:
                        eh3Var.h = kl2Var.y();
                        break;
                    case 2:
                        eh3Var.q = kl2Var.f0();
                        break;
                    case 3:
                        eh3Var.d = kl2Var.W();
                        break;
                    case 4:
                        eh3Var.f20486c = kl2Var.f0();
                        break;
                    case 5:
                        eh3Var.j = kl2Var.y();
                        break;
                    case 6:
                        eh3Var.o = kl2Var.f0();
                        break;
                    case 7:
                        eh3Var.i = kl2Var.f0();
                        break;
                    case 8:
                        eh3Var.f20484a = kl2Var.f0();
                        break;
                    case 9:
                        eh3Var.m = kl2Var.f0();
                        break;
                    case 10:
                        eh3Var.r = (h1) kl2Var.X(mf1Var, new h1.a());
                        break;
                    case 11:
                        eh3Var.e = kl2Var.W();
                        break;
                    case 12:
                        eh3Var.n = kl2Var.f0();
                        break;
                    case 13:
                        eh3Var.g = kl2Var.f0();
                        break;
                    case 14:
                        eh3Var.f20485b = kl2Var.f0();
                        break;
                    case 15:
                        eh3Var.f = kl2Var.f0();
                        break;
                    case 16:
                        eh3Var.k = kl2Var.f0();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                        break;
                }
            }
            eh3Var.A(concurrentHashMap);
            kl2Var.endObject();
            return eh3Var;
        }
    }

    public void A(Map<String, Object> map) {
        this.p = map;
    }

    public String r() {
        return this.f20486c;
    }

    public void s(String str) {
        this.f20484a = str;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        if (this.f20484a != null) {
            pl2Var.f("filename").h(this.f20484a);
        }
        if (this.f20485b != null) {
            pl2Var.f("function").h(this.f20485b);
        }
        if (this.f20486c != null) {
            pl2Var.f(bt.e).h(this.f20486c);
        }
        if (this.d != null) {
            pl2Var.f("lineno").j(this.d);
        }
        if (this.e != null) {
            pl2Var.f("colno").j(this.e);
        }
        if (this.f != null) {
            pl2Var.f("abs_path").h(this.f);
        }
        if (this.g != null) {
            pl2Var.f("context_line").h(this.g);
        }
        if (this.h != null) {
            pl2Var.f("in_app").k(this.h);
        }
        if (this.i != null) {
            pl2Var.f("package").h(this.i);
        }
        if (this.j != null) {
            pl2Var.f(AMPSConstants.AdType.AD_TYPE_NATIVE).k(this.j);
        }
        if (this.k != null) {
            pl2Var.f(DispatchConstants.PLATFORM).h(this.k);
        }
        if (this.l != null) {
            pl2Var.f("image_addr").h(this.l);
        }
        if (this.m != null) {
            pl2Var.f("symbol_addr").h(this.m);
        }
        if (this.n != null) {
            pl2Var.f("instruction_addr").h(this.n);
        }
        if (this.q != null) {
            pl2Var.f("raw_function").h(this.q);
        }
        if (this.o != null) {
            pl2Var.f("symbol").h(this.o);
        }
        if (this.r != null) {
            pl2Var.f("lock").d(mf1Var, this.r);
        }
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

    public void t(String str) {
        this.f20485b = str;
    }

    public void u(Boolean bool) {
        this.h = bool;
    }

    public void v(Integer num) {
        this.d = num;
    }

    public void w(h1 h1Var) {
        this.r = h1Var;
    }

    public void x(String str) {
        this.f20486c = str;
    }

    public void y(Boolean bool) {
        this.j = bool;
    }

    public void z(String str) {
        this.i = str;
    }
}
