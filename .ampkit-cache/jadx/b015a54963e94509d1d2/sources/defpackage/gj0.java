package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutinesInternalError;
import kotlinx.coroutines.f;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class gj0<T> extends ms3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21584c;

    public gj0(int i) {
        this.f21584c = i;
    }

    public void a(Object obj, Throwable th) {
    }

    public abstract o40<T> b();

    public Throwable d(Object obj) {
        m00 m00Var = obj instanceof m00 ? (m00) obj : null;
        if (m00Var != null) {
            return m00Var.f24064a;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T e(Object obj) {
        return obj;
    }

    public final void f(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            qq0.a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        pn1.c(th);
        b50.a(b().getContext(), new CoroutinesInternalError("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object g();

    /* JADX WARN: Removed duplicated region for block: B:25:0x0083 A[Catch: all -> 0x00b0, DONT_GENERATE, TRY_LEAVE, TryCatch #1 {all -> 0x00b0, blocks: (B:3:0x0002, B:5:0x0019, B:23:0x007d, B:25:0x0083, B:33:0x00a6, B:36:0x00af, B:35:0x00ac, B:8:0x001f, B:10:0x002d, B:12:0x0035, B:15:0x0041, B:17:0x0047, B:21:0x0079, B:19:0x005e, B:20:0x006c), top: B:46:0x0002, inners: #2 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Object objM788constructorimpl;
        Object objM788constructorimpl2;
        ps3 ps3Var = this.f24398b;
        try {
            dj0 dj0Var = (dj0) b();
            o40<T> o40Var = dj0Var.e;
            Object obj = dj0Var.g;
            CoroutineContext context = o40Var.getContext();
            Object objC = ThreadContextKt.c(context, obj);
            f<?> fVarG = objC != ThreadContextKt.f23656a ? CoroutineContextKt.g(o40Var, context, objC) : null;
            try {
                CoroutineContext context2 = o40Var.getContext();
                Object objG = g();
                Throwable thD = d(objG);
                wp1 wp1Var = (thD == null && hj0.b(this.f21584c)) ? (wp1) context2.get(wp1.e0) : null;
                if (wp1Var != null && !wp1Var.isActive()) {
                    CancellationException cancellationExceptionQ = wp1Var.q();
                    a(objG, cancellationExceptionQ);
                    Result.a aVar = Result.Companion;
                    o40Var.resumeWith(Result.m788constructorimpl(p83.a(cancellationExceptionQ)));
                } else if (thD != null) {
                    Result.a aVar2 = Result.Companion;
                    o40Var.resumeWith(Result.m788constructorimpl(p83.a(thD)));
                } else {
                    Result.a aVar3 = Result.Companion;
                    o40Var.resumeWith(Result.m788constructorimpl(e(objG)));
                }
                k34 k34Var = k34.f23233a;
                try {
                    ps3Var.a();
                    objM788constructorimpl2 = Result.m788constructorimpl(k34.f23233a);
                } catch (Throwable th) {
                    Result.a aVar4 = Result.Companion;
                    objM788constructorimpl2 = Result.m788constructorimpl(p83.a(th));
                }
                f(null, Result.m791exceptionOrNullimpl(objM788constructorimpl2));
            } finally {
                if (fVarG == null || fVarG.K0()) {
                    ThreadContextKt.a(context, objC);
                }
            }
        } catch (Throwable th2) {
            try {
                Result.a aVar5 = Result.Companion;
                ps3Var.a();
                objM788constructorimpl = Result.m788constructorimpl(k34.f23233a);
            } catch (Throwable th3) {
                Result.a aVar6 = Result.Companion;
                objM788constructorimpl = Result.m788constructorimpl(p83.a(th3));
            }
            f(th2, Result.m791exceptionOrNullimpl(objM788constructorimpl));
        }
    }
}
