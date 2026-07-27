package io.sentry;

import anet.channel.strategy.dispatch.DispatchConstants;
import com.umeng.analytics.pro.bd;
import com.umeng.analytics.pro.ei;
import defpackage.kl2;
import defpackage.ld3;
import defpackage.m63;
import defpackage.mf1;
import defpackage.mg3;
import defpackage.ny;
import defpackage.pl2;
import defpackage.y44;
import io.sentry.c;
import io.sentry.exception.ExceptionMechanismException;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.c;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.ApiStatus;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes5.dex */
public abstract class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private mg3 f22690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Contexts f22691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ld3 f22692c;
    private m63 d;
    private Map<String, String> e;
    private String f;
    private String g;
    private String h;
    private y44 i;
    protected transient Throwable j;
    private String k;
    private String l;
    private List<c> m;
    private io.sentry.protocol.c n;
    private Map<String, Object> o;

    public static final class a {
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public boolean a(l0 l0Var, String str, kl2 kl2Var, mf1 mf1Var) throws Exception {
            str.hashCode();
            byte b2 = -1;
            switch (str.hashCode()) {
                case -1840434063:
                    if (str.equals("debug_meta")) {
                        b2 = 0;
                    }
                    break;
                case -758770169:
                    if (str.equals("server_name")) {
                        b2 = 1;
                    }
                    break;
                case -567312220:
                    if (str.equals("contexts")) {
                        b2 = 2;
                    }
                    break;
                case -85904877:
                    if (str.equals("environment")) {
                        b2 = 3;
                    }
                    break;
                case -51457840:
                    if (str.equals("breadcrumbs")) {
                        b2 = 4;
                    }
                    break;
                case 113722:
                    if (str.equals("sdk")) {
                        b2 = 5;
                    }
                    break;
                case 3083686:
                    if (str.equals("dist")) {
                        b2 = 6;
                    }
                    break;
                case 3552281:
                    if (str.equals("tags")) {
                        b2 = 7;
                    }
                    break;
                case 3599307:
                    if (str.equals(bd.m)) {
                        b2 = 8;
                    }
                    break;
                case 96965648:
                    if (str.equals("extra")) {
                        b2 = 9;
                    }
                    break;
                case 278118624:
                    if (str.equals("event_id")) {
                        b2 = 10;
                    }
                    break;
                case 1090594823:
                    if (str.equals("release")) {
                        b2 = 11;
                    }
                    break;
                case 1095692943:
                    if (str.equals(AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_REQUEST)) {
                        b2 = 12;
                    }
                    break;
                case 1874684019:
                    if (str.equals(DispatchConstants.PLATFORM)) {
                        b2 = ei.k;
                    }
                    break;
            }
            switch (b2) {
                case 0:
                    l0Var.n = (io.sentry.protocol.c) kl2Var.X(mf1Var, new c.a());
                    return true;
                case 1:
                    l0Var.k = kl2Var.f0();
                    return true;
                case 2:
                    l0Var.f22691b.putAll(new Contexts.a().a(kl2Var, mf1Var));
                    return true;
                case 3:
                    l0Var.g = kl2Var.f0();
                    return true;
                case 4:
                    l0Var.m = kl2Var.j0(mf1Var, new c.a());
                    return true;
                case 5:
                    l0Var.f22692c = (ld3) kl2Var.X(mf1Var, new ld3.a());
                    return true;
                case 6:
                    l0Var.l = kl2Var.f0();
                    return true;
                case 7:
                    l0Var.e = ny.c((Map) kl2Var.x0());
                    return true;
                case 8:
                    l0Var.i = (y44) kl2Var.X(mf1Var, new y44.a());
                    return true;
                case 9:
                    l0Var.o = ny.c((Map) kl2Var.x0());
                    return true;
                case 10:
                    l0Var.f22690a = (mg3) kl2Var.X(mf1Var, new mg3.a());
                    return true;
                case 11:
                    l0Var.f = kl2Var.f0();
                    return true;
                case 12:
                    l0Var.d = (m63) kl2Var.X(mf1Var, new m63.a());
                    return true;
                case 13:
                    l0Var.h = kl2Var.f0();
                    return true;
                default:
                    return false;
            }
        }
    }

    public static final class b {
        public void a(l0 l0Var, pl2 pl2Var, mf1 mf1Var) throws IOException {
            if (l0Var.f22690a != null) {
                pl2Var.f("event_id").d(mf1Var, l0Var.f22690a);
            }
            pl2Var.f("contexts").d(mf1Var, l0Var.f22691b);
            if (l0Var.f22692c != null) {
                pl2Var.f("sdk").d(mf1Var, l0Var.f22692c);
            }
            if (l0Var.d != null) {
                pl2Var.f(AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_REQUEST).d(mf1Var, l0Var.d);
            }
            if (l0Var.e != null && !l0Var.e.isEmpty()) {
                pl2Var.f("tags").d(mf1Var, l0Var.e);
            }
            if (l0Var.f != null) {
                pl2Var.f("release").h(l0Var.f);
            }
            if (l0Var.g != null) {
                pl2Var.f("environment").h(l0Var.g);
            }
            if (l0Var.h != null) {
                pl2Var.f(DispatchConstants.PLATFORM).h(l0Var.h);
            }
            if (l0Var.i != null) {
                pl2Var.f(bd.m).d(mf1Var, l0Var.i);
            }
            if (l0Var.k != null) {
                pl2Var.f("server_name").h(l0Var.k);
            }
            if (l0Var.l != null) {
                pl2Var.f("dist").h(l0Var.l);
            }
            if (l0Var.m != null && !l0Var.m.isEmpty()) {
                pl2Var.f("breadcrumbs").d(mf1Var, l0Var.m);
            }
            if (l0Var.n != null) {
                pl2Var.f("debug_meta").d(mf1Var, l0Var.n);
            }
            if (l0Var.o == null || l0Var.o.isEmpty()) {
                return;
            }
            pl2Var.f("extra").d(mf1Var, l0Var.o);
        }
    }

    protected l0(mg3 mg3Var) {
        this.f22691b = new Contexts();
        this.f22690a = mg3Var;
    }

    public List<c> B() {
        return this.m;
    }

    public Contexts C() {
        return this.f22691b;
    }

    public io.sentry.protocol.c D() {
        return this.n;
    }

    public String E() {
        return this.l;
    }

    public String F() {
        return this.g;
    }

    public mg3 G() {
        return this.f22690a;
    }

    public Map<String, Object> H() {
        return this.o;
    }

    public String I() {
        return this.h;
    }

    public String J() {
        return this.f;
    }

    public m63 K() {
        return this.d;
    }

    public ld3 L() {
        return this.f22692c;
    }

    public String M() {
        return this.k;
    }

    @ApiStatus.Internal
    public Map<String, String> N() {
        return this.e;
    }

    public Throwable O() {
        Throwable th = this.j;
        return th instanceof ExceptionMechanismException ? ((ExceptionMechanismException) th).getThrowable() : th;
    }

    @ApiStatus.Internal
    public Throwable P() {
        return this.j;
    }

    public y44 Q() {
        return this.i;
    }

    public void R(List<c> list) {
        this.m = ny.b(list);
    }

    public void S(io.sentry.protocol.c cVar) {
        this.n = cVar;
    }

    public void T(String str) {
        this.l = str;
    }

    public void U(String str) {
        this.g = str;
    }

    public void V(mg3 mg3Var) {
        this.f22690a = mg3Var;
    }

    public void W(String str, Object obj) {
        if (this.o == null) {
            this.o = new HashMap();
        }
        this.o.put(str, obj);
    }

    public void X(Map<String, Object> map) {
        this.o = ny.d(map);
    }

    public void Y(String str) {
        this.h = str;
    }

    public void Z(String str) {
        this.f = str;
    }

    public void a0(m63 m63Var) {
        this.d = m63Var;
    }

    public void b0(ld3 ld3Var) {
        this.f22692c = ld3Var;
    }

    public void c0(String str) {
        this.k = str;
    }

    public void d0(String str, String str2) {
        if (this.e == null) {
            this.e = new HashMap();
        }
        this.e.put(str, str2);
    }

    public void e0(Map<String, String> map) {
        this.e = ny.d(map);
    }

    public void f0(y44 y44Var) {
        this.i = y44Var;
    }

    protected l0() {
        this(new mg3());
    }
}
