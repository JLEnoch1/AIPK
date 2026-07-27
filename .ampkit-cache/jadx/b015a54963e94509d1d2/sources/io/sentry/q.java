package io.sentry;

import defpackage.gh3;
import defpackage.jd1;
import defpackage.js;
import defpackage.ld3;
import defpackage.lh3;
import defpackage.od1;
import defpackage.qf3;
import defpackage.rf3;
import defpackage.tl2;
import defpackage.y44;
import defpackage.yp0;
import io.sentry.protocol.DebugImage;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class q implements yp0, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SentryOptions f22758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j1 f22759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final rf3 f22760c;
    private volatile m d = null;

    public q(SentryOptions sentryOptions) {
        SentryOptions sentryOptions2 = (SentryOptions) tl2.c(sentryOptions, "The SentryOptions is required.");
        this.f22758a = sentryOptions2;
        gh3 gh3Var = new gh3(sentryOptions2);
        this.f22760c = new rf3(gh3Var);
        this.f22759b = new j1(gh3Var, sentryOptions2);
    }

    private void A(l0 l0Var) {
        ArrayList arrayList = new ArrayList();
        if (this.f22758a.getProguardUuid() != null) {
            DebugImage debugImage = new DebugImage();
            debugImage.setType(DebugImage.PROGUARD);
            debugImage.setUuid(this.f22758a.getProguardUuid());
            arrayList.add(debugImage);
        }
        for (String str : this.f22758a.getBundleIds()) {
            DebugImage debugImage2 = new DebugImage();
            debugImage2.setType(DebugImage.JVM);
            debugImage2.setDebugId(str);
            arrayList.add(debugImage2);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        io.sentry.protocol.c cVarD = l0Var.D();
        if (cVarD == null) {
            cVarD = new io.sentry.protocol.c();
        }
        if (cVarD.c() == null) {
            cVarD.d(arrayList);
        } else {
            cVarD.c().addAll(arrayList);
        }
        l0Var.S(cVarD);
    }

    private void D(l0 l0Var) {
        if (l0Var.E() == null) {
            l0Var.T(this.f22758a.getDist());
        }
    }

    private void E(l0 l0Var) {
        if (l0Var.F() == null) {
            l0Var.U(this.f22758a.getEnvironment());
        }
    }

    private void F(g1 g1Var) {
        Throwable thP = g1Var.P();
        if (thP != null) {
            g1Var.z0(this.f22760c.c(thP));
        }
    }

    private void H(g1 g1Var) {
        Map<String, String> mapA = this.f22758a.getModulesLoader().a();
        if (mapA == null) {
            return;
        }
        Map<String, String> mapS0 = g1Var.s0();
        if (mapS0 == null) {
            g1Var.D0(mapA);
        } else {
            mapS0.putAll(mapA);
        }
    }

    private void I(l0 l0Var) {
        if (l0Var.I() == null) {
            l0Var.Y("java");
        }
    }

    private void J(l0 l0Var) {
        if (l0Var.J() == null) {
            l0Var.Z(this.f22758a.getRelease());
        }
    }

    private void M(l0 l0Var) {
        if (l0Var.L() == null) {
            l0Var.b0(this.f22758a.getSdkVersion());
        }
    }

    private void P(l0 l0Var) {
        if (l0Var.M() == null) {
            l0Var.c0(this.f22758a.getServerName());
        }
        if (this.f22758a.isAttachServerName() && l0Var.M() == null) {
            h();
            if (this.d != null) {
                l0Var.c0(this.d.d());
            }
        }
    }

    private void S(l0 l0Var) {
        if (l0Var.N() == null) {
            l0Var.e0(new HashMap(this.f22758a.getTags()));
            return;
        }
        for (Map.Entry<String, String> entry : this.f22758a.getTags().entrySet()) {
            if (!l0Var.N().containsKey(entry.getKey())) {
                l0Var.d0(entry.getKey(), entry.getValue());
            }
        }
    }

    private void T(g1 g1Var, jd1 jd1Var) {
        if (g1Var.t0() == null) {
            List<qf3> listP0 = g1Var.p0();
            ArrayList arrayList = null;
            if (listP0 != null && !listP0.isEmpty()) {
                for (qf3 qf3Var : listP0) {
                    if (qf3Var.g() != null && qf3Var.j() != null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(qf3Var.j());
                    }
                }
            }
            if (this.f22758a.isAttachThreads() || od1.h(jd1Var, defpackage.o.class)) {
                Object objG = od1.g(jd1Var);
                g1Var.E0(this.f22759b.b(arrayList, objG instanceof defpackage.o ? ((defpackage.o) objG).f() : false));
            } else if (this.f22758a.isAttachStacktrace()) {
                if ((listP0 == null || listP0.isEmpty()) && !m(jd1Var)) {
                    g1Var.E0(this.f22759b.a());
                }
            }
        }
    }

    private boolean U(l0 l0Var, jd1 jd1Var) {
        if (od1.u(jd1Var)) {
            return true;
        }
        this.f22758a.getLogger().c(SentryLevel.DEBUG, "Event was cached so not applying data relevant to the current app execution/version: %s", l0Var.G());
        return false;
    }

    private void h() {
        if (this.d == null) {
            synchronized (this) {
                if (this.d == null) {
                    this.d = m.e();
                }
            }
        }
    }

    private boolean m(jd1 jd1Var) {
        return od1.h(jd1Var, js.class);
    }

    private void q(l0 l0Var) {
        y44 y44VarQ = l0Var.Q();
        if (y44VarQ == null) {
            y44VarQ = new y44();
            l0Var.f0(y44VarQ);
        }
        if (y44VarQ.n() == null && this.f22758a.isSendDefaultPii()) {
            y44VarQ.r("{{auto}}");
        }
    }

    private void r(l0 l0Var) {
        J(l0Var);
        E(l0Var);
        P(l0Var);
        D(l0Var);
        M(l0Var);
        S(l0Var);
        q(l0Var);
    }

    private void w(l0 l0Var) {
        I(l0Var);
    }

    @Override // defpackage.yp0
    public g1 b(g1 g1Var, jd1 jd1Var) {
        w(g1Var);
        F(g1Var);
        A(g1Var);
        H(g1Var);
        if (U(g1Var, jd1Var)) {
            r(g1Var);
            T(g1Var, jd1Var);
        }
        return g1Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.d != null) {
            this.d.c();
        }
    }

    @Override // defpackage.yp0
    public lh3 d(lh3 lh3Var, jd1 jd1Var) {
        w(lh3Var);
        A(lh3Var);
        if (U(lh3Var, jd1Var)) {
            r(lh3Var);
        }
        return lh3Var;
    }

    @Override // defpackage.yp0
    public SentryReplayEvent g(SentryReplayEvent sentryReplayEvent, jd1 jd1Var) {
        w(sentryReplayEvent);
        if (U(sentryReplayEvent, jd1Var)) {
            r(sentryReplayEvent);
            ld3 ld3VarI = this.f22758a.getSessionReplay().i();
            if (ld3VarI != null) {
                sentryReplayEvent.b0(ld3VarI);
            }
        }
        return sentryReplayEvent;
    }
}
