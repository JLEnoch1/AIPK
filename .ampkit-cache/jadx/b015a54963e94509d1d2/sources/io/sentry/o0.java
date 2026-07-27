package io.sentry;

import defpackage.c43;
import defpackage.ch3;
import defpackage.eg1;
import defpackage.fg1;
import defpackage.if3;
import defpackage.ig1;
import defpackage.jd1;
import defpackage.jg;
import defpackage.kf2;
import defpackage.lg1;
import defpackage.lh3;
import defpackage.lo0;
import defpackage.mf1;
import defpackage.mg3;
import defpackage.od1;
import defpackage.og1;
import defpackage.pg1;
import defpackage.qf1;
import defpackage.qz3;
import defpackage.rf1;
import defpackage.rj;
import defpackage.rz3;
import defpackage.sj;
import defpackage.sy3;
import defpackage.tf2;
import defpackage.ti0;
import defpackage.tl2;
import defpackage.ye1;
import defpackage.yp0;
import io.sentry.SentryOptions;
import io.sentry.Session;
import io.sentry.clientreport.DiscardReason;
import io.sentry.e0;
import io.sentry.exception.SentryEnvelopeException;
import io.sentry.protocol.Contexts;
import io.sentry.util.Random;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
public final class o0 implements fg1, rf1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SentryOptions f22717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final og1 f22718c;
    private final qf1 e;
    private final b d = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f22716a = true;

    private static final class b implements Comparator<c> {
        private b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            return cVar.l().compareTo(cVar2.l());
        }
    }

    o0(SentryOptions sentryOptions) {
        this.f22717b = (SentryOptions) tl2.c(sentryOptions, "SentryOptions is required.");
        pg1 transportFactory = sentryOptions.getTransportFactory();
        if (transportFactory instanceof kf2) {
            transportFactory = new jg();
            sentryOptions.setTransportFactory(transportFactory);
        }
        this.f22718c = transportFactory.a(sentryOptions, new d0(sentryOptions).a());
        this.e = sentryOptions.isEnableMetrics() ? new r(sentryOptions, this) : tf2.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(g1 g1Var, jd1 jd1Var, Session session) {
        if (session == null) {
            this.f22717b.getLogger().c(SentryLevel.INFO, "Session is null on scope.withSession", new Object[0]);
            return;
        }
        String strH = null;
        Session.State state = g1Var.x0() ? Session.State.Crashed : null;
        boolean z = Session.State.Crashed == state || g1Var.y0();
        String str = (g1Var.K() == null || g1Var.K().l() == null || !g1Var.K().l().containsKey("user-agent")) ? null : g1Var.K().l().get("user-agent");
        Object objG = od1.g(jd1Var);
        if (objG instanceof defpackage.o) {
            strH = ((defpackage.o) objG).h();
            state = Session.State.Abnormal;
        }
        if (session.update(state, str, z, strH) && session.m()) {
            session.c();
        }
    }

    private g1 B(g1 g1Var, jd1 jd1Var, List<yp0> list) {
        Iterator<yp0> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            yp0 next = it.next();
            try {
                boolean z = next instanceof sj;
                boolean zH = od1.h(jd1Var, rj.class);
                if (zH && z) {
                    g1Var = next.b(g1Var, jd1Var);
                } else if (!zH && !z) {
                    g1Var = next.b(g1Var, jd1Var);
                }
            } catch (Throwable th) {
                this.f22717b.getLogger().a(SentryLevel.ERROR, th, "An exception occurred while processing event by processor: %s", next.getClass().getName());
            }
            if (g1Var == null) {
                this.f22717b.getLogger().c(SentryLevel.DEBUG, "Event was dropped by a processor: %s", next.getClass().getName());
                this.f22717b.getClientReportRecorder().a(DiscardReason.EVENT_PROCESSOR, DataCategory.Error);
                break;
            }
        }
        return g1Var;
    }

    private SentryReplayEvent C(SentryReplayEvent sentryReplayEvent, jd1 jd1Var, List<yp0> list) {
        Iterator<yp0> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            yp0 next = it.next();
            try {
                sentryReplayEvent = next.g(sentryReplayEvent, jd1Var);
            } catch (Throwable th) {
                this.f22717b.getLogger().a(SentryLevel.ERROR, th, "An exception occurred while processing replay event by processor: %s", next.getClass().getName());
            }
            if (sentryReplayEvent == null) {
                this.f22717b.getLogger().c(SentryLevel.DEBUG, "Replay event was dropped by a processor: %s", next.getClass().getName());
                this.f22717b.getClientReportRecorder().a(DiscardReason.EVENT_PROCESSOR, DataCategory.Replay);
                break;
            }
        }
        return sentryReplayEvent;
    }

    private lh3 D(lh3 lh3Var, jd1 jd1Var, List<yp0> list) {
        Iterator<yp0> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            yp0 next = it.next();
            int size = lh3Var.q0().size();
            try {
                lh3Var = next.d(lh3Var, jd1Var);
            } catch (Throwable th) {
                this.f22717b.getLogger().a(SentryLevel.ERROR, th, "An exception occurred while processing transaction by processor: %s", next.getClass().getName());
            }
            int size2 = lh3Var == null ? 0 : lh3Var.q0().size();
            if (lh3Var == null) {
                this.f22717b.getLogger().c(SentryLevel.DEBUG, "Transaction was dropped by a processor: %s", next.getClass().getName());
                ye1 clientReportRecorder = this.f22717b.getClientReportRecorder();
                DiscardReason discardReason = DiscardReason.EVENT_PROCESSOR;
                clientReportRecorder.a(discardReason, DataCategory.Transaction);
                this.f22717b.getClientReportRecorder().b(discardReason, DataCategory.Span, size + 1);
                break;
            }
            if (size2 < size) {
                int i = size - size2;
                this.f22717b.getLogger().c(SentryLevel.DEBUG, "%d spans were dropped by a processor: %s", Integer.valueOf(i), next.getClass().getName());
                this.f22717b.getClientReportRecorder().b(DiscardReason.EVENT_PROCESSOR, DataCategory.Span, i);
            }
        }
        return lh3Var;
    }

    private boolean E() {
        Random randomA = this.f22717b.getSampleRate() == null ? null : ch3.a();
        return this.f22717b.getSampleRate() == null || randomA == null || this.f22717b.getSampleRate().doubleValue() >= randomA.nextDouble();
    }

    private mg3 F(if3 if3Var, jd1 jd1Var) throws IOException {
        SentryOptions.c beforeEnvelopeCallback = this.f22717b.getBeforeEnvelopeCallback();
        if (beforeEnvelopeCallback != null) {
            try {
                beforeEnvelopeCallback.b(if3Var, jd1Var);
            } catch (Throwable th) {
                this.f22717b.getLogger().b(SentryLevel.ERROR, "The BeforeEnvelope callback threw an exception.", th);
            }
        }
        if (jd1Var == null) {
            this.f22718c.Q(if3Var);
        } else {
            this.f22718c.z(if3Var, jd1Var);
        }
        mg3 mg3VarA = if3Var.b().a();
        return mg3VarA != null ? mg3VarA : mg3.f24224b;
    }

    private boolean G(l0 l0Var, jd1 jd1Var) {
        if (od1.u(jd1Var)) {
            return true;
        }
        this.f22717b.getLogger().c(SentryLevel.DEBUG, "Event was cached so not applying scope: %s", l0Var.G());
        return false;
    }

    private boolean H(Session session, Session session2) {
        if (session2 == null) {
            return false;
        }
        if (session == null) {
            return true;
        }
        Session.State stateL = session2.l();
        Session.State state = Session.State.Crashed;
        if (stateL == state && session.l() != state) {
            return true;
        }
        return session2.e() > 0 && session.e() <= 0;
    }

    private void I(l0 l0Var, Collection<c> collection) {
        List<c> listB = l0Var.B();
        if (listB == null || collection.isEmpty()) {
            return;
        }
        listB.addAll(collection);
        Collections.sort(listB, this.d);
    }

    private void h(o oVar, jd1 jd1Var) {
        if (oVar != null) {
            jd1Var.a(oVar.E());
        }
    }

    private <T extends l0> T i(T t, o oVar) {
        if (oVar != null) {
            if (t.K() == null) {
                t.a0(oVar.g());
            }
            if (t.Q() == null) {
                t.f0(oVar.o());
            }
            if (t.N() == null) {
                t.e0(new HashMap(oVar.getTags()));
            } else {
                for (Map.Entry<String, String> entry : oVar.getTags().entrySet()) {
                    if (!t.N().containsKey(entry.getKey())) {
                        t.N().put(entry.getKey(), entry.getValue());
                    }
                }
            }
            if (t.B() == null) {
                t.R(new ArrayList(oVar.i()));
            } else {
                I(t, oVar.i());
            }
            if (t.H() == null) {
                t.X(new HashMap(oVar.getExtras()));
            } else {
                for (Map.Entry<String, Object> entry2 : oVar.getExtras().entrySet()) {
                    if (!t.H().containsKey(entry2.getKey())) {
                        t.H().put(entry2.getKey(), entry2.getValue());
                    }
                }
            }
            Contexts contextsC = t.C();
            for (Map.Entry<String, Object> entry3 : new Contexts(oVar.k()).entrySet()) {
                if (!contextsC.containsKey(entry3.getKey())) {
                    contextsC.put(entry3.getKey(), entry3.getValue());
                }
            }
        }
        return t;
    }

    private g1 j(g1 g1Var, o oVar, jd1 jd1Var) {
        if (oVar == null) {
            return g1Var;
        }
        i(g1Var, oVar);
        if (g1Var.v0() == null) {
            g1Var.G0(oVar.r());
        }
        if (g1Var.q0() == null) {
            g1Var.A0(oVar.n());
        }
        if (oVar.z() != null) {
            g1Var.B0(oVar.z());
        }
        ig1 ig1VarH = oVar.h();
        if (g1Var.C().getTrace() == null) {
            if (ig1VarH == null) {
                g1Var.C().setTrace(qz3.q(oVar.B()));
            } else {
                g1Var.C().setTrace(ig1VarH.n());
            }
        }
        return B(g1Var, jd1Var, oVar.I());
    }

    private SentryReplayEvent m(SentryReplayEvent sentryReplayEvent, o oVar) {
        if (oVar != null) {
            if (sentryReplayEvent.K() == null) {
                sentryReplayEvent.a0(oVar.g());
            }
            if (sentryReplayEvent.Q() == null) {
                sentryReplayEvent.f0(oVar.o());
            }
            if (sentryReplayEvent.N() == null) {
                sentryReplayEvent.e0(new HashMap(oVar.getTags()));
            } else {
                for (Map.Entry<String, String> entry : oVar.getTags().entrySet()) {
                    if (!sentryReplayEvent.N().containsKey(entry.getKey())) {
                        sentryReplayEvent.N().put(entry.getKey(), entry.getValue());
                    }
                }
            }
            Contexts contextsC = sentryReplayEvent.C();
            for (Map.Entry<String, Object> entry2 : new Contexts(oVar.k()).entrySet()) {
                if (!contextsC.containsKey(entry2.getKey())) {
                    contextsC.put(entry2.getKey(), entry2.getValue());
                }
            }
            ig1 ig1VarH = oVar.h();
            if (sentryReplayEvent.C().getTrace() == null) {
                if (ig1VarH == null) {
                    sentryReplayEvent.C().setTrace(qz3.q(oVar.B()));
                } else {
                    sentryReplayEvent.C().setTrace(ig1VarH.n());
                }
            }
        }
        return sentryReplayEvent;
    }

    private if3 p(l0 l0Var, List<io.sentry.a> list, Session session, t1 t1Var, a0 a0Var) throws SentryEnvelopeException, IOException {
        mg3 mg3Var;
        ArrayList arrayList = new ArrayList();
        if (l0Var != null) {
            arrayList.add(e1.y(this.f22717b.getSerializer(), l0Var));
            mg3Var = l0Var.G();
        } else {
            mg3Var = null;
        }
        if (session != null) {
            arrayList.add(e1.C(this.f22717b.getSerializer(), session));
        }
        if (a0Var != null) {
            arrayList.add(e1.A(a0Var, this.f22717b.getMaxTraceFileSize(), this.f22717b.getSerializer()));
            if (mg3Var == null) {
                mg3Var = new mg3(a0Var.B());
            }
        }
        if (list != null) {
            Iterator<io.sentry.a> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(e1.w(this.f22717b.getSerializer(), this.f22717b.getLogger(), it.next(), this.f22717b.getMaxAttachmentSize()));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new if3(new p0(mg3Var, this.f22717b.getSdkVersion(), t1Var), arrayList);
    }

    private if3 q(SentryReplayEvent sentryReplayEvent, c0 c0Var, t1 t1Var, boolean z) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e1.B(this.f22717b.getSerializer(), this.f22717b.getLogger(), sentryReplayEvent, c0Var, z));
        return new if3(new p0(sentryReplayEvent.G(), this.f22717b.getSessionReplay().i(), t1Var), arrayList);
    }

    private g1 s(g1 g1Var, jd1 jd1Var) {
        SentryOptions.d beforeSend = this.f22717b.getBeforeSend();
        if (beforeSend == null) {
            return g1Var;
        }
        try {
            return beforeSend.execute(g1Var, jd1Var);
        } catch (Throwable th) {
            this.f22717b.getLogger().b(SentryLevel.ERROR, "The BeforeSend callback threw an exception. It will be added as breadcrumb and continue.", th);
            return null;
        }
    }

    private SentryReplayEvent t(SentryReplayEvent sentryReplayEvent, jd1 jd1Var) {
        SentryOptions.e beforeSendReplay = this.f22717b.getBeforeSendReplay();
        if (beforeSendReplay == null) {
            return sentryReplayEvent;
        }
        try {
            return beforeSendReplay.a(sentryReplayEvent, jd1Var);
        } catch (Throwable th) {
            this.f22717b.getLogger().b(SentryLevel.ERROR, "The BeforeSendReplay callback threw an exception. It will be added as breadcrumb and continue.", th);
            return null;
        }
    }

    private lh3 v(lh3 lh3Var, jd1 jd1Var) {
        this.f22717b.getBeforeSendTransaction();
        return lh3Var;
    }

    private List<io.sentry.a> w(List<io.sentry.a> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (io.sentry.a aVar : list) {
            if (aVar.j()) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    private void x(o oVar, jd1 jd1Var) {
        lg1 lg1VarQ = oVar.q();
        if (lg1VarQ == null || !od1.h(jd1Var, rz3.class)) {
            return;
        }
        Object objG = od1.g(jd1Var);
        if (!(objG instanceof ti0)) {
            lg1VarQ.g(SpanStatus.ABORTED, false, null);
        } else {
            ((ti0) objG).c(lg1VarQ.d());
            lg1VarQ.g(SpanStatus.ABORTED, false, jd1Var);
        }
    }

    private List<io.sentry.a> y(jd1 jd1Var) {
        List<io.sentry.a> listE = jd1Var.e();
        io.sentry.a aVarG = jd1Var.g();
        if (aVarG != null) {
            listE.add(aVarG);
        }
        io.sentry.a aVarI = jd1Var.i();
        if (aVarI != null) {
            listE.add(aVarI);
        }
        io.sentry.a aVarH = jd1Var.h();
        if (aVarH != null) {
            listE.add(aVarH);
        }
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void z(Session session) {
    }

    Session J(final g1 g1Var, final jd1 jd1Var, o oVar) {
        if (od1.u(jd1Var)) {
            if (oVar != null) {
                return oVar.j(new e0.b() { // from class: io.sentry.n0
                    @Override // io.sentry.e0.b
                    public final void a(Session session) {
                        this.f22712a.A(g1Var, jd1Var, session);
                    }
                });
            }
            this.f22717b.getLogger().c(SentryLevel.INFO, "Scope is null on client.captureEvent", new Object[0]);
        }
        return null;
    }

    @Override // defpackage.fg1
    @ApiStatus.Internal
    public void a(Session session, jd1 jd1Var) {
        tl2.c(session, "Session is required.");
        if (session.h() == null || session.h().isEmpty()) {
            this.f22717b.getLogger().c(SentryLevel.WARNING, "Sessions can't be captured without setting a release.", new Object[0]);
            return;
        }
        try {
            u(if3.a(this.f22717b.getSerializer(), session, this.f22717b.getSdkVersion()), jd1Var);
        } catch (IOException e) {
            this.f22717b.getLogger().b(SentryLevel.ERROR, "Failed to capture session.", e);
        }
    }

    @Override // defpackage.fg1
    public mg3 b(g1 g1Var, o oVar, jd1 jd1Var) {
        g1 g1Var2;
        t1 t1VarH;
        t1 t1Var;
        tl2.c(g1Var, "SentryEvent is required.");
        if (jd1Var == null) {
            jd1Var = new jd1();
        }
        if (G(g1Var, jd1Var)) {
            h(oVar, jd1Var);
        }
        mf1 logger = this.f22717b.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.c(sentryLevel, "Capturing event: %s", g1Var.G());
        Throwable thO = g1Var.O();
        if (thO != null && this.f22717b.containsIgnoredExceptionForType(thO)) {
            this.f22717b.getLogger().c(sentryLevel, "Event was dropped as the exception %s is ignored", thO.getClass());
            this.f22717b.getClientReportRecorder().a(DiscardReason.EVENT_PROCESSOR, DataCategory.Error);
            return mg3.f24224b;
        }
        if (G(g1Var, jd1Var) && (g1Var = j(g1Var, oVar, jd1Var)) == null) {
            this.f22717b.getLogger().c(sentryLevel, "Event was dropped by applyScope", new Object[0]);
            return mg3.f24224b;
        }
        g1 g1VarB = B(g1Var, jd1Var, this.f22717b.getEventProcessors());
        if (g1VarB != null && (g1VarB = s(g1VarB, jd1Var)) == null) {
            this.f22717b.getLogger().c(sentryLevel, "Event was dropped by beforeSend", new Object[0]);
            this.f22717b.getClientReportRecorder().a(DiscardReason.BEFORE_SEND, DataCategory.Error);
        }
        if (g1VarB == null) {
            return mg3.f24224b;
        }
        Session sessionJ = oVar != null ? oVar.j(new e0.b() { // from class: io.sentry.m0
            @Override // io.sentry.e0.b
            public final void a(Session session) {
                o0.z(session);
            }
        }) : null;
        Session sessionJ2 = (sessionJ == null || !sessionJ.m()) ? J(g1VarB, jd1Var, oVar) : null;
        if (E()) {
            g1Var2 = g1VarB;
        } else {
            this.f22717b.getLogger().c(sentryLevel, "Event %s was dropped due to sampling decision.", g1VarB.G());
            this.f22717b.getClientReportRecorder().a(DiscardReason.SAMPLE_RATE, DataCategory.Error);
            g1Var2 = null;
        }
        boolean zH = H(sessionJ, sessionJ2);
        if (g1Var2 == null && !zH) {
            this.f22717b.getLogger().c(sentryLevel, "Not sending session update for dropped event as it did not cause the session health to change.", new Object[0]);
            return mg3.f24224b;
        }
        mg3 mg3VarF = mg3.f24224b;
        if (g1Var2 != null && g1Var2.G() != null) {
            mg3VarF = g1Var2.G();
        }
        boolean zH2 = od1.h(jd1Var, rj.class);
        if (g1Var2 != null && !zH2 && (g1Var2.y0() || g1Var2.x0())) {
            this.f22717b.getReplayController().h(Boolean.valueOf(g1Var2.x0()));
        }
        try {
            if (zH2) {
                if (g1Var2 != null) {
                    t1VarH = io.sentry.b.b(g1Var2, this.f22717b).H();
                    t1Var = t1VarH;
                }
                t1Var = null;
            } else {
                if (oVar != null) {
                    lg1 lg1VarQ = oVar.q();
                    t1VarH = lg1VarQ != null ? lg1VarQ.h() : sy3.g(oVar, this.f22717b).i();
                    t1Var = t1VarH;
                }
                t1Var = null;
            }
            if3 if3VarP = p(g1Var2, g1Var2 != null ? y(jd1Var) : null, sessionJ2, t1Var, null);
            jd1Var.b();
            if (if3VarP != null) {
                mg3VarF = F(if3VarP, jd1Var);
            }
        } catch (SentryEnvelopeException e) {
            e = e;
            this.f22717b.getLogger().a(SentryLevel.WARNING, e, "Capturing event %s failed.", mg3VarF);
            mg3VarF = mg3.f24224b;
        } catch (IOException e2) {
            e = e2;
            this.f22717b.getLogger().a(SentryLevel.WARNING, e, "Capturing event %s failed.", mg3VarF);
            mg3VarF = mg3.f24224b;
        }
        if (oVar != null) {
            x(oVar, jd1Var);
        }
        return mg3VarF;
    }

    @Override // defpackage.fg1
    public mg3 c(lh3 lh3Var, t1 t1Var, o oVar, jd1 jd1Var, a0 a0Var) {
        lh3 lh3VarD = lh3Var;
        tl2.c(lh3Var, "Transaction is required.");
        jd1 jd1Var2 = jd1Var == null ? new jd1() : jd1Var;
        if (G(lh3Var, jd1Var2)) {
            h(oVar, jd1Var2);
        }
        mf1 logger = this.f22717b.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.c(sentryLevel, "Capturing transaction: %s", lh3Var.G());
        mg3 mg3Var = mg3.f24224b;
        mg3 mg3VarG = lh3Var.G() != null ? lh3Var.G() : mg3Var;
        if (G(lh3Var, jd1Var2)) {
            lh3VarD = (lh3) i(lh3Var, oVar);
            if (lh3VarD != null && oVar != null) {
                lh3VarD = D(lh3VarD, jd1Var2, oVar.I());
            }
            if (lh3VarD == null) {
                this.f22717b.getLogger().c(sentryLevel, "Transaction was dropped by applyScope", new Object[0]);
            }
        }
        if (lh3VarD != null) {
            lh3VarD = D(lh3VarD, jd1Var2, this.f22717b.getEventProcessors());
        }
        if (lh3VarD == null) {
            this.f22717b.getLogger().c(sentryLevel, "Transaction was dropped by Event processors.", new Object[0]);
            return mg3Var;
        }
        int size = lh3VarD.q0().size();
        lh3 lh3VarV = v(lh3VarD, jd1Var2);
        int size2 = lh3VarV == null ? 0 : lh3VarV.q0().size();
        if (lh3VarV == null) {
            this.f22717b.getLogger().c(sentryLevel, "Transaction was dropped by beforeSendTransaction.", new Object[0]);
            ye1 clientReportRecorder = this.f22717b.getClientReportRecorder();
            DiscardReason discardReason = DiscardReason.BEFORE_SEND;
            clientReportRecorder.a(discardReason, DataCategory.Transaction);
            this.f22717b.getClientReportRecorder().b(discardReason, DataCategory.Span, size + 1);
            return mg3Var;
        }
        if (size2 < size) {
            int i = size - size2;
            this.f22717b.getLogger().c(sentryLevel, "%d spans were dropped by beforeSendTransaction.", Integer.valueOf(i));
            this.f22717b.getClientReportRecorder().b(DiscardReason.BEFORE_SEND, DataCategory.Span, i);
        }
        try {
            if3 if3VarP = p(lh3VarV, w(y(jd1Var2)), null, t1Var, a0Var);
            jd1Var2.b();
            return if3VarP != null ? F(if3VarP, jd1Var2) : mg3VarG;
        } catch (SentryEnvelopeException | IOException e) {
            this.f22717b.getLogger().a(SentryLevel.WARNING, e, "Capturing transaction %s failed.", mg3VarG);
            return mg3.f24224b;
        }
    }

    @Override // defpackage.fg1
    public mg3 d(SentryReplayEvent sentryReplayEvent, o oVar, jd1 jd1Var) {
        t1 t1VarH;
        tl2.c(sentryReplayEvent, "SessionReplay is required.");
        if (jd1Var == null) {
            jd1Var = new jd1();
        }
        if (G(sentryReplayEvent, jd1Var)) {
            m(sentryReplayEvent, oVar);
        }
        mf1 logger = this.f22717b.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.c(sentryLevel, "Capturing session replay: %s", sentryReplayEvent.G());
        mg3 mg3Var = mg3.f24224b;
        mg3 mg3VarG = sentryReplayEvent.G() != null ? sentryReplayEvent.G() : mg3Var;
        SentryReplayEvent sentryReplayEventC = C(sentryReplayEvent, jd1Var, this.f22717b.getEventProcessors());
        if (sentryReplayEventC != null && (sentryReplayEventC = t(sentryReplayEventC, jd1Var)) == null) {
            this.f22717b.getLogger().c(sentryLevel, "Event was dropped by beforeSendReplay", new Object[0]);
            this.f22717b.getClientReportRecorder().a(DiscardReason.BEFORE_SEND, DataCategory.Replay);
        }
        if (sentryReplayEventC == null) {
            return mg3Var;
        }
        if (oVar != null) {
            try {
                lg1 lg1VarQ = oVar.q();
                t1VarH = lg1VarQ != null ? lg1VarQ.h() : sy3.g(oVar, this.f22717b).i();
            } catch (IOException e) {
                this.f22717b.getLogger().a(SentryLevel.WARNING, e, "Capturing event %s failed.", mg3VarG);
                return mg3.f24224b;
            }
        } else {
            t1VarH = null;
        }
        if3 if3VarQ = q(sentryReplayEventC, jd1Var.f(), t1VarH, od1.h(jd1Var, rj.class));
        jd1Var.b();
        this.f22718c.z(if3VarQ, jd1Var);
        return mg3VarG;
    }

    @Override // defpackage.rf1
    public mg3 e(lo0 lo0Var) {
        mg3 mg3VarR = r(new if3(new p0(new mg3(), this.f22717b.getSdkVersion(), null), Collections.singleton(e1.z(lo0Var))));
        return mg3VarR != null ? mg3VarR : mg3.f24224b;
    }

    @Override // defpackage.fg1
    public boolean k() {
        return this.f22718c.k();
    }

    @Override // defpackage.fg1
    public void l(boolean z) {
        long shutdownTimeoutMillis;
        this.f22717b.getLogger().c(SentryLevel.INFO, "Closing SentryClient.", new Object[0]);
        try {
            this.e.close();
        } catch (IOException e) {
            this.f22717b.getLogger().b(SentryLevel.WARNING, "Failed to close the metrics aggregator.", e);
        }
        if (z) {
            shutdownTimeoutMillis = 0;
        } else {
            try {
                shutdownTimeoutMillis = this.f22717b.getShutdownTimeoutMillis();
            } catch (IOException e2) {
                this.f22717b.getLogger().b(SentryLevel.WARNING, "Failed to close the connection to the Sentry Server.", e2);
            }
        }
        o(shutdownTimeoutMillis);
        this.f22718c.l(z);
        for (yp0 yp0Var : this.f22717b.getEventProcessors()) {
            if (yp0Var instanceof Closeable) {
                try {
                    ((Closeable) yp0Var).close();
                } catch (IOException e3) {
                    this.f22717b.getLogger().c(SentryLevel.WARNING, "Failed to close the event processor {}.", yp0Var, e3);
                }
            }
        }
        this.f22716a = false;
    }

    @Override // defpackage.fg1
    public c43 n() {
        return this.f22718c.n();
    }

    @Override // defpackage.fg1
    public void o(long j) {
        this.f22718c.o(j);
    }

    public /* synthetic */ mg3 r(if3 if3Var) {
        return eg1.a(this, if3Var);
    }

    @Override // defpackage.fg1
    @ApiStatus.Internal
    public mg3 u(if3 if3Var, jd1 jd1Var) {
        tl2.c(if3Var, "SentryEnvelope is required.");
        if (jd1Var == null) {
            jd1Var = new jd1();
        }
        try {
            jd1Var.b();
            return F(if3Var, jd1Var);
        } catch (IOException e) {
            this.f22717b.getLogger().b(SentryLevel.ERROR, "Failed to capture envelope.", e);
            return mg3.f24224b;
        }
    }
}
