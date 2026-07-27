package defpackage;

import com.google.errorprone.annotations.concurrent.GuardedBy;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes4.dex */
public final class uq0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f26863c = Logger.getLogger(uq0.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @CheckForNull
    @GuardedBy("this")
    private a f26864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("this")
    private boolean f26865b;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f26866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f26867b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @CheckForNull
        a f26868c;

        a(Runnable runnable, Executor executor, @CheckForNull a aVar) {
            this.f26866a = runnable;
            this.f26867b = executor;
            this.f26868c = aVar;
        }
    }

    private static void c(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            Logger logger = f26863c;
            Level level = Level.SEVERE;
            String strValueOf = String.valueOf(runnable);
            String strValueOf2 = String.valueOf(executor);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 57 + strValueOf2.length());
            sb.append("RuntimeException while executing runnable ");
            sb.append(strValueOf);
            sb.append(" with executor ");
            sb.append(strValueOf2);
            logger.log(level, sb.toString(), (Throwable) e);
        }
    }

    public void a(Runnable runnable, Executor executor) {
        nz2.q(runnable, "Runnable was null.");
        nz2.q(executor, "Executor was null.");
        synchronized (this) {
            if (this.f26865b) {
                c(runnable, executor);
            } else {
                this.f26864a = new a(runnable, executor, this.f26864a);
            }
        }
    }

    public void b() {
        synchronized (this) {
            if (this.f26865b) {
                return;
            }
            this.f26865b = true;
            a aVar = this.f26864a;
            a aVar2 = null;
            this.f26864a = null;
            while (aVar != null) {
                a aVar3 = aVar.f26868c;
                aVar.f26868c = aVar2;
                aVar2 = aVar;
                aVar = aVar3;
            }
            while (aVar2 != null) {
                c(aVar2.f26866a, aVar2.f26867b);
                aVar2 = aVar2.f26868c;
            }
        }
    }
}
