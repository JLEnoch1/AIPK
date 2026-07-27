package defpackage;

import kotlinx.coroutines.CoroutinesInternalError;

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
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj0.run():void");
    }
}
