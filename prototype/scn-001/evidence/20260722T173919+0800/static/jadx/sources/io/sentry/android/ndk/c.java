package io.sentry.android.ndk;

import defpackage.b90;
import defpackage.tl2;
import defpackage.y44;
import defpackage.zc3;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.util.Locale;
import java.util.Map;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class c extends zc3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SentryOptions f22531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f22532b;

    public c(SentryOptions sentryOptions) {
        this(sentryOptions, new NativeScope());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(io.sentry.c cVar) throws Exception {
        String strE = null;
        String lowerCase = cVar.j() != null ? cVar.j().name().toLowerCase(Locale.ROOT) : null;
        String strG = b90.g(cVar.l());
        try {
            Map<String, Object> mapI = cVar.i();
            if (!mapI.isEmpty()) {
                strE = this.f22531a.getSerializer().e(mapI);
            }
        } catch (Throwable th) {
            this.f22531a.getLogger().a(SentryLevel.ERROR, th, "Breadcrumb data is not serializable.", new Object[0]);
        }
        this.f22532b.e(lowerCase, cVar.k(), cVar.h(), cVar.getType(), strG, strE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(String str) {
        this.f22532b.a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(String str) {
        this.f22532b.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(String str, String str2) {
        this.f22532b.d(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(String str, String str2) {
        this.f22532b.c(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(y44 y44Var) {
        if (y44Var == null) {
            this.f22532b.f();
        } else {
            this.f22532b.g(y44Var.m(), y44Var.l(), y44Var.n(), y44Var.p());
        }
    }

    @Override // defpackage.zc3, defpackage.dg1
    public void a(final String str) {
        try {
            this.f22531a.getExecutorService().submit(new Runnable() { // from class: rd2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f25875a.u(str);
                }
            });
        } catch (Throwable th) {
            this.f22531a.getLogger().a(SentryLevel.ERROR, th, "Scope sync removeExtra(%s) has an error.", str);
        }
    }

    @Override // defpackage.zc3, defpackage.dg1
    public void b(final String str) {
        try {
            this.f22531a.getExecutorService().submit(new Runnable() { // from class: sd2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f26157a.v(str);
                }
            });
        } catch (Throwable th) {
            this.f22531a.getLogger().a(SentryLevel.ERROR, th, "Scope sync removeTag(%s) has an error.", str);
        }
    }

    @Override // defpackage.zc3, defpackage.dg1
    public void c(final String str, final String str2) {
        try {
            this.f22531a.getExecutorService().submit(new Runnable() { // from class: vd2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f27068a.x(str, str2);
                }
            });
        } catch (Throwable th) {
            this.f22531a.getLogger().a(SentryLevel.ERROR, th, "Scope sync setTag(%s) has an error.", str);
        }
    }

    @Override // defpackage.zc3, defpackage.dg1
    public void d(final String str, final String str2) {
        try {
            this.f22531a.getExecutorService().submit(new Runnable() { // from class: ud2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f26765a.w(str, str2);
                }
            });
        } catch (Throwable th) {
            this.f22531a.getLogger().a(SentryLevel.ERROR, th, "Scope sync setExtra(%s) has an error.", str);
        }
    }

    @Override // defpackage.dg1
    public void e(final y44 y44Var) {
        try {
            this.f22531a.getExecutorService().submit(new Runnable() { // from class: td2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f26465a.y(y44Var);
                }
            });
        } catch (Throwable th) {
            this.f22531a.getLogger().a(SentryLevel.ERROR, th, "Scope sync setUser has an error.", new Object[0]);
        }
    }

    @Override // defpackage.dg1
    public void r(final io.sentry.c cVar) {
        try {
            this.f22531a.getExecutorService().submit(new Runnable() { // from class: wd2
                @Override // java.lang.Runnable
                public final void run() throws Exception {
                    this.f27384a.t(cVar);
                }
            });
        } catch (Throwable th) {
            this.f22531a.getLogger().a(SentryLevel.ERROR, th, "Scope sync addBreadcrumb has an error.", new Object[0]);
        }
    }

    c(SentryOptions sentryOptions, b bVar) {
        this.f22531a = (SentryOptions) tl2.c(sentryOptions, "The SentryOptions object is required.");
        this.f22532b = (b) tl2.c(bVar, "The NativeScope object is required.");
    }
}
