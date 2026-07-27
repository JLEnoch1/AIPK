package io.sentry;

import defpackage.b01;
import defpackage.ff1;
import defpackage.gf1;
import defpackage.hg1;
import defpackage.if3;
import defpackage.jd1;
import defpackage.lf1;
import defpackage.lh3;
import defpackage.mb3;
import defpackage.mf1;
import defpackage.mg3;
import defpackage.mq3;
import defpackage.ny;
import defpackage.od1;
import defpackage.oy3;
import defpackage.pz1;
import defpackage.tl2;
import defpackage.x83;
import defpackage.z63;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class y extends f implements gf1 {
    private static final Charset i = Charset.forName("UTF-8");
    private final lf1 e;
    private final ff1 f;
    private final hg1 g;
    private final mf1 h;

    public y(lf1 lf1Var, ff1 ff1Var, hg1 hg1Var, mf1 mf1Var, long j, int i2) {
        super(lf1Var, mf1Var, j, i2);
        this.e = (lf1) tl2.c(lf1Var, "Hub is required.");
        this.f = (ff1) tl2.c(ff1Var, "Envelope reader is required.");
        this.g = (hg1) tl2.c(hg1Var, "Serializer is required.");
        this.h = (mf1) tl2.c(mf1Var, "Logger is required.");
    }

    private oy3 i(t1 t1Var) {
        String strA;
        if (t1Var != null && (strA = t1Var.a()) != null) {
            try {
                Double dValueOf = Double.valueOf(Double.parseDouble(strA));
                if (mb3.e(dValueOf, false)) {
                    return new oy3(Boolean.TRUE, dValueOf);
                }
                this.h.c(SentryLevel.ERROR, "Invalid sample rate parsed from TraceContext: %s", strA);
            } catch (Exception unused) {
                this.h.c(SentryLevel.ERROR, "Unable to parse sample rate from TraceContext: %s", strA);
            }
        }
        return new oy3(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(File file, x83 x83Var) {
        if (x83Var.a()) {
            return;
        }
        try {
            if (file.delete()) {
                return;
            }
            this.h.c(SentryLevel.ERROR, "Failed to delete: %s", file.getAbsolutePath());
        } catch (RuntimeException e) {
            this.h.a(SentryLevel.ERROR, e, "Failed to delete: %s", file.getAbsolutePath());
        }
    }

    private void l(e1 e1Var, int i2) {
        this.h.c(SentryLevel.ERROR, "Item %d of type %s returned null by the parser.", Integer.valueOf(i2), e1Var.G().getType());
    }

    private void m(int i2) {
        this.h.c(SentryLevel.DEBUG, "Item %d is being captured.", Integer.valueOf(i2));
    }

    private void n(mg3 mg3Var) {
        this.h.c(SentryLevel.WARNING, "Timed out waiting for event id submission: %s", mg3Var);
    }

    private void o(if3 if3Var, mg3 mg3Var, int i2) {
        this.h.c(SentryLevel.ERROR, "Item %d of has a different event id (%s) to the envelope header (%s)", Integer.valueOf(i2), if3Var.b().a(), mg3Var);
    }

    private void p(if3 if3Var, jd1 jd1Var) throws IOException {
        BufferedReader bufferedReader;
        Object objG;
        this.h.c(SentryLevel.DEBUG, "Processing Envelope with %d item(s)", Integer.valueOf(ny.e(if3Var.c())));
        int i2 = 0;
        for (e1 e1Var : if3Var.c()) {
            i2++;
            if (e1Var.G() == null) {
                this.h.c(SentryLevel.ERROR, "Item %d has no header", Integer.valueOf(i2));
            } else if (SentryItemType.Event.equals(e1Var.G().getType())) {
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(e1Var.E()), i));
                } catch (Throwable th) {
                    this.h.b(SentryLevel.ERROR, "Item failed to process.", th);
                }
                try {
                    g1 g1Var = (g1) this.g.c(bufferedReader, g1.class);
                    if (g1Var == null) {
                        l(e1Var, i2);
                    } else {
                        if (g1Var.L() != null) {
                            od1.s(jd1Var, g1Var.L().f());
                        }
                        if (if3Var.b().a() == null || if3Var.b().a().equals(g1Var.G())) {
                            this.e.B(g1Var, jd1Var);
                            m(i2);
                            if (!q(jd1Var)) {
                                n(g1Var.G());
                                bufferedReader.close();
                                return;
                            }
                        } else {
                            o(if3Var, g1Var.G(), i2);
                            bufferedReader.close();
                        }
                    }
                    bufferedReader.close();
                    objG = od1.g(jd1Var);
                    if (!(objG instanceof mq3) && !((mq3) objG).isSuccess()) {
                        this.h.c(SentryLevel.WARNING, "Envelope had a failed capture at item %d. No more items will be sent.", Integer.valueOf(i2));
                        return;
                    }
                    od1.o(jd1Var, z63.class, new od1.a() { // from class: zo2
                        @Override // od1.a
                        public final void accept(Object obj) {
                            ((z63) obj).reset();
                        }
                    });
                } finally {
                }
            } else {
                if (SentryItemType.Transaction.equals(e1Var.G().getType())) {
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(e1Var.E()), i));
                        try {
                            lh3 lh3Var = (lh3) this.g.c(bufferedReader, lh3.class);
                            if (lh3Var == null) {
                                l(e1Var, i2);
                            } else if (if3Var.b().a() == null || if3Var.b().a().equals(lh3Var.G())) {
                                t1 t1VarC = if3Var.b().c();
                                if (lh3Var.C().getTrace() != null) {
                                    lh3Var.C().getTrace().n(i(t1VarC));
                                }
                                this.e.A(lh3Var, t1VarC, jd1Var);
                                m(i2);
                                if (!q(jd1Var)) {
                                    n(lh3Var.G());
                                    bufferedReader.close();
                                    return;
                                }
                            } else {
                                o(if3Var, lh3Var.G(), i2);
                                bufferedReader.close();
                            }
                            bufferedReader.close();
                        } finally {
                        }
                    } catch (Throwable th2) {
                        this.h.b(SentryLevel.ERROR, "Item failed to process.", th2);
                    }
                } else {
                    this.e.u(new if3(if3Var.b().a(), if3Var.b().b(), e1Var), jd1Var);
                    this.h.c(SentryLevel.DEBUG, "%s item %d is being captured.", e1Var.G().getType().getItemType(), Integer.valueOf(i2));
                    if (!q(jd1Var)) {
                        this.h.c(SentryLevel.WARNING, "Timed out waiting for item type submission: %s", e1Var.G().getType().getItemType());
                        return;
                    }
                }
                objG = od1.g(jd1Var);
                if (!(objG instanceof mq3)) {
                }
                od1.o(jd1Var, z63.class, new od1.a() { // from class: zo2
                    @Override // od1.a
                    public final void accept(Object obj) {
                        ((z63) obj).reset();
                    }
                });
            }
        }
    }

    private boolean q(jd1 jd1Var) {
        Object objG = od1.g(jd1Var);
        if (objG instanceof b01) {
            return ((b01) objG).g();
        }
        pz1.a(b01.class, objG, this.h);
        return true;
    }

    @Override // defpackage.gf1
    public void a(String str, jd1 jd1Var) {
        tl2.c(str, "Path is required.");
        f(new File(str), jd1Var);
    }

    @Override // io.sentry.f
    protected boolean c(String str) {
        return (str == null || str.startsWith(com.umeng.analytics.pro.f.aC) || str.startsWith("previous_session") || str.startsWith("startup_crash")) ? false : true;
    }

    @Override // io.sentry.f
    public /* bridge */ /* synthetic */ void e(File file) {
        super.e(file);
    }

    @Override // io.sentry.f
    protected void f(final File file, jd1 jd1Var) {
        mf1 mf1Var;
        od1.a aVar;
        BufferedInputStream bufferedInputStream;
        tl2.c(file, "File is required.");
        try {
            if (!c(file.getName())) {
                this.h.c(SentryLevel.DEBUG, "File '%s' should be ignored.", file.getAbsolutePath());
                return;
            }
            try {
                bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            } catch (IOException e) {
                this.h.b(SentryLevel.ERROR, "Error processing envelope.", e);
                mf1Var = this.h;
                aVar = new od1.a() { // from class: yo2
                    @Override // od1.a
                    public final void accept(Object obj) {
                        this.f28469a.k(file, (x83) obj);
                    }
                };
            }
            try {
                if3 if3VarA = this.f.a(bufferedInputStream);
                if (if3VarA == null) {
                    this.h.c(SentryLevel.ERROR, "Stream from path %s resulted in a null envelope.", file.getAbsolutePath());
                } else {
                    p(if3VarA, jd1Var);
                    this.h.c(SentryLevel.DEBUG, "File '%s' is done.", file.getAbsolutePath());
                }
                bufferedInputStream.close();
                mf1Var = this.h;
                aVar = new od1.a() { // from class: yo2
                    @Override // od1.a
                    public final void accept(Object obj) {
                        this.f28469a.k(file, (x83) obj);
                    }
                };
                od1.q(jd1Var, x83.class, mf1Var, aVar);
            } catch (Throwable th) {
                try {
                    bufferedInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            od1.q(jd1Var, x83.class, this.h, new od1.a() { // from class: yo2
                @Override // od1.a
                public final void accept(Object obj) {
                    this.f28469a.k(file, (x83) obj);
                }
            });
            throw th3;
        }
    }
}
