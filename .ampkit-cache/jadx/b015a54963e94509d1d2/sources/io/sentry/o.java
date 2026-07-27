package io.sentry;

import defpackage.ig1;
import defpackage.jd1;
import defpackage.lg1;
import defpackage.m63;
import defpackage.mg3;
import defpackage.w13;
import defpackage.y44;
import defpackage.yp0;
import io.sentry.e0;
import io.sentry.protocol.Contexts;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
public interface o {
    @ApiStatus.Internal
    mg3 A();

    @ApiStatus.Internal
    w13 B();

    @ApiStatus.Internal
    void C(String str);

    void D(lg1 lg1Var);

    List<a> E();

    @ApiStatus.Internal
    void F();

    @ApiStatus.Internal
    w13 G(e0.a aVar);

    @ApiStatus.Internal
    void H(e0.c cVar);

    List<yp0> I();

    void a(String str);

    void b(String str);

    void c(String str, String str2);

    void clear();

    /* JADX INFO: renamed from: clone */
    o m785clone();

    void d(String str, String str2);

    void e(y44 y44Var);

    @ApiStatus.Internal
    void f(mg3 mg3Var);

    m63 g();

    @ApiStatus.Internal
    Map<String, Object> getExtras();

    @ApiStatus.Internal
    Map<String, String> getTags();

    ig1 h();

    @ApiStatus.Internal
    Queue<c> i();

    Session j(e0.b bVar);

    Contexts k();

    void l(String str, Object obj);

    @ApiStatus.Internal
    String m();

    @ApiStatus.Internal
    List<String> n();

    y44 o();

    void p();

    lg1 q();

    String r();

    Session s();

    void t(c cVar, jd1 jd1Var);

    void u();

    e0.d v();

    @ApiStatus.Internal
    void w(w13 w13Var);

    void x(String str);

    @ApiStatus.Internal
    Session y();

    SentryLevel z();
}
