package io.sentry;

import defpackage.mf1;
import defpackage.y13;
import io.sentry.SentryOptions;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
public final class j {
    private List<String> A;
    private Boolean B;
    private Boolean C;
    private SentryOptions.g D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f22675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f22676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f22677c;
    private String d;
    private String e;
    private Boolean f;
    private Boolean g;
    private Boolean h;
    private Boolean i;
    private Double j;
    private Double k;
    private SentryOptions.RequestSize l;
    private SentryOptions.i n;
    private String s;
    private Long t;
    private Boolean v;
    private Boolean w;
    private Boolean y;
    private Boolean z;
    private final Map<String, String> m = new ConcurrentHashMap();
    private final List<String> o = new CopyOnWriteArrayList();
    private final List<String> p = new CopyOnWriteArrayList();
    private List<String> q = null;
    private final List<String> r = new CopyOnWriteArrayList();
    private final Set<Class<? extends Throwable>> u = new CopyOnWriteArraySet();
    private Set<String> x = new CopyOnWriteArraySet();

    /* JADX WARN: Multi-variable type inference failed */
    public static j g(y13 y13Var, mf1 mf1Var) {
        j jVar = new j();
        jVar.N(y13Var.getProperty("dsn"));
        jVar.U(y13Var.getProperty("environment"));
        jVar.c0(y13Var.getProperty("release"));
        jVar.M(y13Var.getProperty("dist"));
        jVar.f0(y13Var.getProperty("servername"));
        jVar.S(y13Var.f("uncaught.handler.enabled"));
        jVar.Y(y13Var.f("uncaught.handler.print-stacktrace"));
        jVar.R(y13Var.f("enable-tracing"));
        jVar.h0(y13Var.c("traces-sample-rate"));
        jVar.Z(y13Var.c("profiles-sample-rate"));
        jVar.L(y13Var.f("debug"));
        jVar.P(y13Var.f("enable-deduplication"));
        jVar.d0(y13Var.f("send-client-reports"));
        String property = y13Var.getProperty("max-request-body-size");
        if (property != null) {
            jVar.X(SentryOptions.RequestSize.valueOf(property.toUpperCase(Locale.ROOT)));
        }
        for (Map.Entry<String, String> entry : y13Var.a("tags").entrySet()) {
            jVar.g0(entry.getKey(), entry.getValue());
        }
        String property2 = y13Var.getProperty("proxy.host");
        String property3 = y13Var.getProperty("proxy.user");
        String property4 = y13Var.getProperty("proxy.pass");
        String strD = y13Var.d("proxy.port", "80");
        if (property2 != null) {
            jVar.b0(new SentryOptions.i(property2, strD, property3, property4));
        }
        Iterator<String> it = y13Var.e("in-app-includes").iterator();
        while (it.hasNext()) {
            jVar.e(it.next());
        }
        Iterator<String> it2 = y13Var.e("in-app-excludes").iterator();
        while (it2.hasNext()) {
            jVar.d(it2.next());
        }
        List<String> listE = y13Var.getProperty("trace-propagation-targets") != null ? y13Var.e("trace-propagation-targets") : null;
        if (listE == null && y13Var.getProperty("tracing-origins") != null) {
            listE = y13Var.e("tracing-origins");
        }
        if (listE != null) {
            Iterator<String> it3 = listE.iterator();
            while (it3.hasNext()) {
                jVar.f(it3.next());
            }
        }
        Iterator<String> it4 = y13Var.e("context-tags").iterator();
        while (it4.hasNext()) {
            jVar.b(it4.next());
        }
        jVar.a0(y13Var.getProperty("proguard-uuid"));
        Iterator<String> it5 = y13Var.e("bundle-ids").iterator();
        while (it5.hasNext()) {
            jVar.a(it5.next());
        }
        jVar.V(y13Var.b("idle-timeout"));
        jVar.T(y13Var.f("enabled"));
        jVar.Q(y13Var.f("enable-pretty-serialization-output"));
        jVar.e0(y13Var.f("send-modules"));
        jVar.W(y13Var.e("ignored-checkins"));
        jVar.O(y13Var.f("enable-backpressure-handling"));
        for (String str : y13Var.e("ignored-exceptions-for-type")) {
            try {
                Class<?> cls = Class.forName(str);
                if (Throwable.class.isAssignableFrom(cls)) {
                    jVar.c(cls);
                } else {
                    mf1Var.c(SentryLevel.WARNING, "Skipping setting %s as ignored-exception-for-type. Reason: %s does not extend Throwable", str, str);
                }
            } catch (ClassNotFoundException unused) {
                mf1Var.c(SentryLevel.WARNING, "Skipping setting %s as ignored-exception-for-type. Reason: %s class is not found", str, str);
            }
        }
        Long lB = y13Var.b("cron.default-checkin-margin");
        Long lB2 = y13Var.b("cron.default-max-runtime");
        String property5 = y13Var.getProperty("cron.default-timezone");
        Long lB3 = y13Var.b("cron.default-failure-issue-threshold");
        Long lB4 = y13Var.b("cron.default-recovery-threshold");
        if (lB != null || lB2 != null || property5 != null || lB3 != null || lB4 != null) {
            SentryOptions.g gVar = new SentryOptions.g();
            gVar.f(lB);
            gVar.h(lB2);
            gVar.j(property5);
            gVar.g(lB3);
            gVar.i(lB4);
            jVar.K(gVar);
        }
        return jVar;
    }

    public String A() {
        return this.f22677c;
    }

    public Boolean B() {
        return this.w;
    }

    public String C() {
        return this.e;
    }

    public Map<String, String> D() {
        return this.m;
    }

    public List<String> E() {
        return this.q;
    }

    public Double F() {
        return this.j;
    }

    @ApiStatus.Experimental
    public Boolean G() {
        return this.C;
    }

    public Boolean H() {
        return this.z;
    }

    public Boolean I() {
        return this.y;
    }

    public Boolean J() {
        return this.B;
    }

    @ApiStatus.Experimental
    public void K(SentryOptions.g gVar) {
        this.D = gVar;
    }

    public void L(Boolean bool) {
        this.g = bool;
    }

    public void M(String str) {
        this.d = str;
    }

    public void N(String str) {
        this.f22675a = str;
    }

    @ApiStatus.Experimental
    public void O(Boolean bool) {
        this.C = bool;
    }

    public void P(Boolean bool) {
        this.h = bool;
    }

    public void Q(Boolean bool) {
        this.z = bool;
    }

    public void R(Boolean bool) {
        this.i = bool;
    }

    public void S(Boolean bool) {
        this.f = bool;
    }

    public void T(Boolean bool) {
        this.y = bool;
    }

    public void U(String str) {
        this.f22676b = str;
    }

    public void V(Long l) {
        this.t = l;
    }

    @ApiStatus.Experimental
    public void W(List<String> list) {
        this.A = list;
    }

    public void X(SentryOptions.RequestSize requestSize) {
        this.l = requestSize;
    }

    public void Y(Boolean bool) {
        this.v = bool;
    }

    public void Z(Double d) {
        this.k = d;
    }

    public void a(String str) {
        this.x.add(str);
    }

    public void a0(String str) {
        this.s = str;
    }

    public void b(String str) {
        this.r.add(str);
    }

    public void b0(SentryOptions.i iVar) {
        this.n = iVar;
    }

    public void c(Class<? extends Throwable> cls) {
        this.u.add(cls);
    }

    public void c0(String str) {
        this.f22677c = str;
    }

    public void d(String str) {
        this.o.add(str);
    }

    public void d0(Boolean bool) {
        this.w = bool;
    }

    public void e(String str) {
        this.p.add(str);
    }

    public void e0(Boolean bool) {
        this.B = bool;
    }

    public void f(String str) {
        if (this.q == null) {
            this.q = new CopyOnWriteArrayList();
        }
        if (str.isEmpty()) {
            return;
        }
        this.q.add(str);
    }

    public void f0(String str) {
        this.e = str;
    }

    public void g0(String str, String str2) {
        this.m.put(str, str2);
    }

    public Set<String> h() {
        return this.x;
    }

    public void h0(Double d) {
        this.j = d;
    }

    public List<String> i() {
        return this.r;
    }

    @ApiStatus.Experimental
    public SentryOptions.g j() {
        return this.D;
    }

    public Boolean k() {
        return this.g;
    }

    public String l() {
        return this.d;
    }

    public String m() {
        return this.f22675a;
    }

    public Boolean n() {
        return this.h;
    }

    public Boolean o() {
        return this.i;
    }

    public Boolean p() {
        return this.f;
    }

    public String q() {
        return this.f22676b;
    }

    public Long r() {
        return this.t;
    }

    @ApiStatus.Experimental
    public List<String> s() {
        return this.A;
    }

    public Set<Class<? extends Throwable>> t() {
        return this.u;
    }

    public List<String> u() {
        return this.o;
    }

    public List<String> v() {
        return this.p;
    }

    public Boolean w() {
        return this.v;
    }

    public Double x() {
        return this.k;
    }

    public String y() {
        return this.s;
    }

    public SentryOptions.i z() {
        return this.n;
    }
}
