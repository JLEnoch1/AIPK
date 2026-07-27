package io.sentry;

import defpackage.b01;
import defpackage.gf1;
import defpackage.hg1;
import defpackage.if3;
import defpackage.jd1;
import defpackage.lf1;
import defpackage.mf1;
import defpackage.od1;
import defpackage.tl2;
import defpackage.x83;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class i extends f implements gf1 {
    private final lf1 e;
    private final hg1 f;
    private final mf1 g;

    public i(lf1 lf1Var, hg1 hg1Var, mf1 mf1Var, long j, int i) {
        super(lf1Var, mf1Var, j, i);
        this.e = (lf1) tl2.c(lf1Var, "Hub is required.");
        this.f = (hg1) tl2.c(hg1Var, "Serializer is required.");
        this.g = (mf1) tl2.c(mf1Var, "Logger is required.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(b01 b01Var) {
        if (b01Var.g()) {
            return;
        }
        this.g.c(SentryLevel.WARNING, "Timed out waiting for envelope submission.", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(Throwable th, File file, x83 x83Var) {
        x83Var.c(false);
        this.g.a(SentryLevel.INFO, th, "File '%s' won't retry.", file.getAbsolutePath());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(File file, x83 x83Var) {
        if (x83Var.a()) {
            this.g.c(SentryLevel.INFO, "File not deleted since retry was marked. %s.", file.getAbsolutePath());
        } else {
            m(file, "after trying to capture it");
            this.g.c(SentryLevel.DEBUG, "Deleted file %s.", file.getAbsolutePath());
        }
    }

    private void m(File file, String str) {
        try {
            if (file.delete()) {
                return;
            }
            this.g.c(SentryLevel.ERROR, "Failed to delete '%s' %s", file.getAbsolutePath(), str);
        } catch (Throwable th) {
            this.g.a(SentryLevel.ERROR, th, "Failed to delete '%s' %s", file.getAbsolutePath(), str);
        }
    }

    @Override // defpackage.gf1
    public void a(String str, jd1 jd1Var) {
        tl2.c(str, "Path is required.");
        f(new File(str), jd1Var);
    }

    @Override // io.sentry.f
    protected boolean c(String str) {
        return str.endsWith(".envelope");
    }

    @Override // io.sentry.f
    public /* bridge */ /* synthetic */ void e(File file) {
        super.e(file);
    }

    @Override // io.sentry.f
    protected void f(final File file, jd1 jd1Var) {
        mf1 mf1Var;
        od1.a aVar;
        if (!file.isFile()) {
            this.g.c(SentryLevel.DEBUG, "'%s' is not a file.", file.getAbsolutePath());
            return;
        }
        if (!c(file.getName())) {
            this.g.c(SentryLevel.DEBUG, "File '%s' doesn't match extension expected.", file.getAbsolutePath());
            return;
        }
        try {
            if (!file.getParentFile().canWrite()) {
                this.g.c(SentryLevel.WARNING, "File '%s' cannot be deleted so it will not be processed.", file.getAbsolutePath());
                return;
            }
            try {
                try {
                    try {
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                        try {
                            if3 if3VarD = this.f.d(bufferedInputStream);
                            if (if3VarD == null) {
                                this.g.c(SentryLevel.ERROR, "Failed to deserialize cached envelope %s", file.getAbsolutePath());
                            } else {
                                this.e.u(if3VarD, jd1Var);
                            }
                            od1.q(jd1Var, b01.class, this.g, new od1.a() { // from class: cp0
                                @Override // od1.a
                                public final void accept(Object obj) {
                                    this.f19897a.j((b01) obj);
                                }
                            });
                            bufferedInputStream.close();
                            mf1Var = this.g;
                            aVar = new od1.a() { // from class: dp0
                                @Override // od1.a
                                public final void accept(Object obj) {
                                    this.f20228a.l(file, (x83) obj);
                                }
                            };
                        } catch (Throwable th) {
                            try {
                                bufferedInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (IOException e) {
                        this.g.a(SentryLevel.ERROR, e, "I/O on file '%s' failed.", file.getAbsolutePath());
                        mf1Var = this.g;
                        aVar = new od1.a() { // from class: dp0
                            @Override // od1.a
                            public final void accept(Object obj) {
                                this.f20228a.l(file, (x83) obj);
                            }
                        };
                    }
                } catch (FileNotFoundException e2) {
                    this.g.a(SentryLevel.ERROR, e2, "File '%s' cannot be found.", file.getAbsolutePath());
                    mf1Var = this.g;
                    aVar = new od1.a() { // from class: dp0
                        @Override // od1.a
                        public final void accept(Object obj) {
                            this.f20228a.l(file, (x83) obj);
                        }
                    };
                }
            } catch (Throwable th3) {
                this.g.a(SentryLevel.ERROR, th3, "Failed to capture cached envelope %s", file.getAbsolutePath());
                od1.q(jd1Var, x83.class, this.g, new od1.a() { // from class: ep0
                    @Override // od1.a
                    public final void accept(Object obj) {
                        this.f20536a.k(th3, file, (x83) obj);
                    }
                });
                mf1Var = this.g;
                aVar = new od1.a() { // from class: dp0
                    @Override // od1.a
                    public final void accept(Object obj) {
                        this.f20228a.l(file, (x83) obj);
                    }
                };
            }
            od1.q(jd1Var, x83.class, mf1Var, aVar);
        } catch (Throwable th4) {
            od1.q(jd1Var, x83.class, this.g, new od1.a() { // from class: dp0
                @Override // od1.a
                public final void accept(Object obj) {
                    this.f20228a.l(file, (x83) obj);
                }
            });
            throw th4;
        }
    }
}
