package io.sentry.cache;

import defpackage.f33;
import defpackage.il2;
import defpackage.mg3;
import defpackage.xt1;
import defpackage.y44;
import defpackage.zc3;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.o;
import io.sentry.p1;
import io.sentry.protocol.Contexts;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends zc3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Charset f22629c = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SentryOptions f22630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final xt1<il2<io.sentry.c>> f22631b = new xt1<>(new xt1.a() { // from class: us2
        @Override // xt1.a
        public final Object a() {
            return this.f26884a.B();
        }
    });

    class a implements il2.a<io.sentry.c> {
        a() {
        }

        @Override // il2.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public io.sentry.c b(byte[] bArr) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr), c.f22629c));
                try {
                    io.sentry.c cVar = (io.sentry.c) c.this.f22630a.getSerializer().c(bufferedReader, io.sentry.c.class);
                    bufferedReader.close();
                    return cVar;
                } finally {
                }
            } catch (Throwable th) {
                c.this.f22630a.getLogger().a(SentryLevel.ERROR, th, "Error reading entity from scope cache", new Object[0]);
                return null;
            }
        }

        @Override // il2.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(io.sentry.c cVar, OutputStream outputStream) throws IOException {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, c.f22629c));
            try {
                c.this.f22630a.getSerializer().b(cVar, bufferedWriter);
                bufferedWriter.close();
            } catch (Throwable th) {
                try {
                    bufferedWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    public c(SentryOptions sentryOptions) {
        this.f22630a = sentryOptions;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(io.sentry.c cVar) {
        try {
            this.f22631b.a().m(cVar);
        } catch (IOException e) {
            this.f22630a.getLogger().b(SentryLevel.ERROR, "Failed to add breadcrumb to file queue", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ il2 B() {
        f33 f33VarA;
        File fileA = io.sentry.cache.a.a(this.f22630a, ".scope-cache");
        if (fileA == null) {
            this.f22630a.getLogger().c(SentryLevel.INFO, "Cache dir is not set, cannot store in scope cache", new Object[0]);
            return il2.M();
        }
        File file = new File(fileA, "breadcrumbs.json");
        try {
            try {
                f33VarA = new f33.a(file).b(this.f22630a.getMaxBreadcrumbs()).a();
            } catch (IOException e) {
                this.f22630a.getLogger().b(SentryLevel.ERROR, "Failed to create breadcrumbs queue", e);
                return il2.M();
            }
        } catch (IOException unused) {
            file.delete();
            f33VarA = new f33.a(file).b(this.f22630a.getMaxBreadcrumbs()).a();
        }
        return il2.I(f33VarA, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(Runnable runnable) {
        try {
            runnable.run();
        } catch (Throwable th) {
            this.f22630a.getLogger().b(SentryLevel.ERROR, "Serialization task failed", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D() {
        try {
            this.f22631b.a().clear();
        } catch (IOException e) {
            this.f22630a.getLogger().b(SentryLevel.ERROR, "Failed to clear breadcrumbs from file queue", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(Contexts contexts) {
        P(contexts, "contexts.json");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(Map map) {
        P(map, "extras.json");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(mg3 mg3Var) {
        P(mg3Var, "replay.json");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(Map map) {
        P(map, "tags.json");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(p1 p1Var, o oVar) {
        if (p1Var == null) {
            P(oVar.B().h(), "trace.json");
        } else {
            P(p1Var, "trace.json");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(String str) {
        if (str == null) {
            delete("transaction.json");
        } else {
            P(str, "transaction.json");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(y44 y44Var) {
        if (y44Var == null) {
            delete("user.json");
        } else {
            P(y44Var, "user.json");
        }
    }

    private void N(final Runnable runnable) {
        if (this.f22630a.isEnableScopePersistence()) {
            if (Thread.currentThread().getName().contains("SentryExecutor")) {
                try {
                    runnable.run();
                    return;
                } catch (Throwable th) {
                    this.f22630a.getLogger().b(SentryLevel.ERROR, "Serialization task failed", th);
                    return;
                }
            }
            try {
                this.f22630a.getExecutorService().submit(new Runnable() { // from class: ct2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f19931a.C(runnable);
                    }
                });
            } catch (Throwable th2) {
                this.f22630a.getLogger().b(SentryLevel.ERROR, "Serialization task could not be scheduled", th2);
            }
        }
    }

    public static <T> void O(SentryOptions sentryOptions, T t, String str) {
        io.sentry.cache.a.c(sentryOptions, t, ".scope-cache", str);
    }

    private <T> void P(T t, String str) {
        O(this.f22630a, t, str);
    }

    private void delete(String str) {
        io.sentry.cache.a.delete(this.f22630a, ".scope-cache", str);
    }

    public <T> T L(SentryOptions sentryOptions, String str, Class<T> cls) {
        if (!str.equals("breadcrumbs.json")) {
            return (T) io.sentry.cache.a.b(sentryOptions, ".scope-cache", str, cls, null);
        }
        try {
            return cls.cast(this.f22631b.a().A());
        } catch (IOException unused) {
            sentryOptions.getLogger().c(SentryLevel.ERROR, "Unable to read serialized breadcrumbs from QueueFile", new Object[0]);
            return null;
        }
    }

    public void M() {
        try {
            this.f22631b.a().clear();
        } catch (IOException e) {
            this.f22630a.getLogger().b(SentryLevel.ERROR, "Failed to clear breadcrumbs from file queue", e);
        }
        delete("user.json");
        delete("level.json");
        delete("request.json");
        delete("fingerprint.json");
        delete("contexts.json");
        delete("extras.json");
        delete("tags.json");
        delete("trace.json");
        delete("transaction.json");
    }

    @Override // defpackage.dg1
    public void e(final y44 y44Var) {
        N(new Runnable() { // from class: ys2
            @Override // java.lang.Runnable
            public final void run() {
                this.f28496a.K(y44Var);
            }
        });
    }

    @Override // defpackage.zc3, defpackage.dg1
    public void f(final mg3 mg3Var) {
        N(new Runnable() { // from class: vs2
            @Override // java.lang.Runnable
            public final void run() {
                this.f27200a.G(mg3Var);
            }
        });
    }

    @Override // defpackage.zc3, defpackage.dg1
    public void g(final Map<String, String> map) {
        N(new Runnable() { // from class: ws2
            @Override // java.lang.Runnable
            public final void run() {
                this.f27541a.H(map);
            }
        });
    }

    @Override // defpackage.zc3, defpackage.dg1
    public void h(Collection<io.sentry.c> collection) {
        if (collection.isEmpty()) {
            N(new Runnable() { // from class: at2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1906a.D();
                }
            });
        }
    }

    @Override // defpackage.zc3, defpackage.dg1
    public void i(final p1 p1Var, final o oVar) {
        N(new Runnable() { // from class: bt2
            @Override // java.lang.Runnable
            public final void run() {
                this.f2255a.I(p1Var, oVar);
            }
        });
    }

    @Override // defpackage.zc3, defpackage.dg1
    public void j(final Contexts contexts) {
        N(new Runnable() { // from class: xs2
            @Override // java.lang.Runnable
            public final void run() {
                this.f27857a.E(contexts);
            }
        });
    }

    @Override // defpackage.zc3, defpackage.dg1
    public void k(final Map<String, Object> map) {
        N(new Runnable() { // from class: ss2
            @Override // java.lang.Runnable
            public final void run() {
                this.f26299a.F(map);
            }
        });
    }

    @Override // defpackage.zc3, defpackage.dg1
    public void l(final String str) {
        N(new Runnable() { // from class: ts2
            @Override // java.lang.Runnable
            public final void run() {
                this.f26571a.J(str);
            }
        });
    }

    @Override // defpackage.dg1
    public void r(final io.sentry.c cVar) {
        N(new Runnable() { // from class: zs2
            @Override // java.lang.Runnable
            public final void run() {
                this.f28766a.A(cVar);
            }
        });
    }
}
