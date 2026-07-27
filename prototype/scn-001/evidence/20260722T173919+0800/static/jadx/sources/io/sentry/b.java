package io.sentry;

import defpackage.kq3;
import defpackage.lg1;
import defpackage.mb3;
import defpackage.mf1;
import defpackage.mg3;
import defpackage.oy3;
import defpackage.w13;
import defpackage.y44;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.TransactionNameSource;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Experimental
public final class b {
    static final Integer e = 8192;
    static final Integer f = 64;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map<String, String> f22610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f22611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22612c;
    final mf1 d;

    @ApiStatus.Internal
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final List<String> f22613a = Arrays.asList("sentry-trace_id", "sentry-public_key", "sentry-release", "sentry-user_id", "sentry-environment", "sentry-user_segment", "sentry-transaction", "sentry-sample_rate", "sentry-sampled", "sentry-replay_id");
    }

    @ApiStatus.Internal
    public b(mf1 mf1Var) {
        this(new HashMap(), null, true, mf1Var);
    }

    @ApiStatus.Internal
    public static b b(g1 g1Var, SentryOptions sentryOptions) {
        b bVar = new b(sentryOptions.getLogger());
        p1 trace = g1Var.C().getTrace();
        bVar.C(trace != null ? trace.k().toString() : null);
        bVar.x(sentryOptions.retrieveParsedDsn().a());
        bVar.y(g1Var.J());
        bVar.w(g1Var.F());
        y44 y44VarQ = g1Var.Q();
        bVar.E(y44VarQ != null ? k(y44VarQ) : null);
        bVar.D(g1Var.v0());
        bVar.A(null);
        bVar.B(null);
        Object obj = g1Var.C().get(Contexts.REPLAY_ID);
        if (obj != null && !obj.toString().equals(mg3.f24224b.toString())) {
            bVar.z(obj.toString());
            g1Var.C().remove(Contexts.REPLAY_ID);
        }
        bVar.a();
        return bVar;
    }

    @Deprecated
    private static String k(y44 y44Var) {
        if (y44Var.o() != null) {
            return y44Var.o();
        }
        Map<String, String> mapK = y44Var.k();
        if (mapK != null) {
            return mapK.get("segment");
        }
        return null;
    }

    private static boolean q(TransactionNameSource transactionNameSource) {
        return (transactionNameSource == null || TransactionNameSource.URL.equals(transactionNameSource)) ? false : true;
    }

    private static Double s(oy3 oy3Var) {
        if (oy3Var == null) {
            return null;
        }
        return oy3Var.c();
    }

    private static String t(Double d) {
        if (mb3.e(d, false)) {
            return new DecimalFormat("#.################", DecimalFormatSymbols.getInstance(Locale.ROOT)).format(d);
        }
        return null;
    }

    private static Boolean u(oy3 oy3Var) {
        if (oy3Var == null) {
            return null;
        }
        return oy3Var.d();
    }

    @ApiStatus.Internal
    public void A(String str) {
        v("sentry-sample_rate", str);
    }

    @ApiStatus.Internal
    public void B(String str) {
        v("sentry-sampled", str);
    }

    @ApiStatus.Internal
    public void C(String str) {
        v("sentry-trace_id", str);
    }

    @ApiStatus.Internal
    public void D(String str) {
        v("sentry-transaction", str);
    }

    @ApiStatus.Internal
    @Deprecated
    public void E(String str) {
        v("sentry-user_segment", str);
    }

    @ApiStatus.Internal
    public void F(o oVar, SentryOptions sentryOptions) {
        w13 w13VarB = oVar.B();
        y44 y44VarO = oVar.o();
        mg3 mg3VarA = oVar.A();
        C(w13VarB.e().toString());
        x(sentryOptions.retrieveParsedDsn().a());
        y(sentryOptions.getRelease());
        w(sentryOptions.getEnvironment());
        if (!mg3.f24224b.equals(mg3VarA)) {
            z(mg3VarA.toString());
        }
        E(y44VarO != null ? k(y44VarO) : null);
        D(null);
        A(null);
        B(null);
    }

    @ApiStatus.Internal
    public void G(lg1 lg1Var, y44 y44Var, mg3 mg3Var, SentryOptions sentryOptions, oy3 oy3Var) {
        C(lg1Var.n().k().toString());
        x(sentryOptions.retrieveParsedDsn().a());
        y(sentryOptions.getRelease());
        w(sentryOptions.getEnvironment());
        E(y44Var != null ? k(y44Var) : null);
        D(q(lg1Var.f()) ? lg1Var.getName() : null);
        if (mg3Var != null && !mg3.f24224b.equals(mg3Var)) {
            z(mg3Var.toString());
        }
        A(t(s(oy3Var)));
        B(kq3.g(u(oy3Var)));
    }

    @ApiStatus.Internal
    public t1 H() {
        String strL = l();
        String strG = g();
        String strE = e();
        if (strL == null || strE == null) {
            return null;
        }
        t1 t1Var = new t1(new mg3(strL), strE, f(), d(), o(), p(), m(), h(), j(), strG == null ? null : new mg3(strG));
        t1Var.b(n());
        return t1Var;
    }

    @ApiStatus.Internal
    public void a() {
        this.f22612c = false;
    }

    @ApiStatus.Internal
    public String c(String str) {
        if (str == null) {
            return null;
        }
        return this.f22610a.get(str);
    }

    @ApiStatus.Internal
    public String d() {
        return c("sentry-environment");
    }

    @ApiStatus.Internal
    public String e() {
        return c("sentry-public_key");
    }

    @ApiStatus.Internal
    public String f() {
        return c("sentry-release");
    }

    @ApiStatus.Internal
    public String g() {
        return c("sentry-replay_id");
    }

    @ApiStatus.Internal
    public String h() {
        return c("sentry-sample_rate");
    }

    @ApiStatus.Internal
    public Double i() {
        String strH = h();
        if (strH != null) {
            try {
                double d = Double.parseDouble(strH);
                if (mb3.e(Double.valueOf(d), false)) {
                    return Double.valueOf(d);
                }
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    @ApiStatus.Internal
    public String j() {
        return c("sentry-sampled");
    }

    @ApiStatus.Internal
    public String l() {
        return c("sentry-trace_id");
    }

    @ApiStatus.Internal
    public String m() {
        return c("sentry-transaction");
    }

    @ApiStatus.Internal
    public Map<String, Object> n() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (Map.Entry<String, String> entry : this.f22610a.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!a.f22613a.contains(key) && value != null) {
                concurrentHashMap.put(key.replaceFirst("sentry-", ""), value);
            }
        }
        return concurrentHashMap;
    }

    @ApiStatus.Internal
    public String o() {
        return c("sentry-user_id");
    }

    @ApiStatus.Internal
    @Deprecated
    public String p() {
        return c("sentry-user_segment");
    }

    @ApiStatus.Internal
    public boolean r() {
        return this.f22612c;
    }

    @ApiStatus.Internal
    public void v(String str, String str2) {
        if (this.f22612c) {
            this.f22610a.put(str, str2);
        }
    }

    @ApiStatus.Internal
    public void w(String str) {
        v("sentry-environment", str);
    }

    @ApiStatus.Internal
    public void x(String str) {
        v("sentry-public_key", str);
    }

    @ApiStatus.Internal
    public void y(String str) {
        v("sentry-release", str);
    }

    @ApiStatus.Internal
    public void z(String str) {
        v("sentry-replay_id", str);
    }

    @ApiStatus.Internal
    public b(b bVar) {
        this(bVar.f22610a, bVar.f22611b, bVar.f22612c, bVar.d);
    }

    @ApiStatus.Internal
    public b(Map<String, String> map, String str, boolean z, mf1 mf1Var) {
        this.f22610a = map;
        this.d = mf1Var;
        this.f22612c = z;
        this.f22611b = str;
    }
}
