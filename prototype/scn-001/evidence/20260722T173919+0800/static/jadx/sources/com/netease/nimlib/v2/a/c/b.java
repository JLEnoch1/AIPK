package com.netease.nimlib.v2.a.c;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.netease.nimlib.biz.l;
import com.netease.nimlib.o.y;
import com.netease.nimlib.v2.a.c;
import com.netease.nimlib.v2.a.c.a.a;
import com.netease.nimlib.v2.a.c.a.c;
import com.netease.nimlib.v2.a.c.b.d;
import com.netease.nimlib.v2.a.c.b.e;
import com.netease.nimlib.v2.a.c.d;
import com.netease.nimlib.v2.a.f;
import java.lang.ref.WeakReference;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b<T extends f> extends com.netease.nimlib.v2.a.c.a.b<T> implements c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Context f16871a;
    protected final WeakReference<a<T>> g;
    protected Runnable l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Handler f16872b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final BlockingQueue<com.netease.nimlib.v2.a.c.a.a> f16873c = new LinkedBlockingQueue();
    protected com.netease.nimlib.push.net.d e = null;
    protected com.netease.nimlib.v2.a.b f = null;
    protected com.netease.nimlib.v2.a.c.b.a<T> h = com.netease.nimlib.v2.a.c.b.d.a(this);
    protected com.netease.nimlib.v2.a.c.b.a<T> i = com.netease.nimlib.v2.a.c.b.d.a(this);
    protected boolean j = false;
    private boolean n = false;
    private T o = null;
    protected boolean k = false;
    protected int m = 0;
    private final d.b p = new d.b(this);
    private final d.a q = new d.a(this);
    protected final c<T> d = new c<>(new WeakReference(this));

    public interface a<T extends f> {
        void onLogin(Object obj);

        void onLoginInfoChanged(T t, T t2, b<T> bVar, Object obj);

        void onLogout(Object obj);
    }

    protected b(Context context, a<T> aVar) {
        this.f16871a = context;
        this.g = new WeakReference<>(aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void d(boolean z) {
        com.netease.nimlib.log.c.b.a.d("V2LoginStateMachine", "onEnterLoggedOutToRetry " + z);
        if (z) {
            this.f16872b.post(new Runnable() { // from class: com.netease.nimlib.v2.a.c.b.1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // java.lang.Runnable
                public void run() {
                    b bVar = b.this;
                    bVar.a(bVar.l(), true, b.this.k());
                }
            });
            return;
        }
        if (d()) {
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2LoginStateMachine", String.format("V2LoginStateDisconnected %s %s %s", Boolean.valueOf(l.N()), Boolean.valueOf(this.j), Boolean.valueOf(z)));
        a(l());
        com.netease.nimlib.v2.a.b bVar = this.f;
        if (bVar != null) {
            bVar.b(this.f16871a);
            this.f.b();
        }
    }

    private void f() {
        a<T> aVar = this.g.get();
        if (aVar != null) {
            aVar.onLogin(c());
        }
    }

    public static long g() {
        return 30000L;
    }

    public static long h() {
        return 30000L;
    }

    private void r() {
        a<T> aVar = this.g.get();
        if (aVar != null) {
            aVar.onLogout(c());
        }
    }

    public abstract com.netease.nimlib.v2.a.c a(c.a aVar);

    @Override // com.netease.nimlib.v2.a.c.a.b
    public void a(com.netease.nimlib.v2.a.c.a.a aVar) {
        if (this.f16873c.offer(aVar)) {
            return;
        }
        com.netease.nimlib.log.c.b.a.e("V2LoginStateMachine", String.format("sendEvent %s offer false", aVar));
    }

    protected abstract void a(@NonNull com.netease.nimlib.v2.a.c.b.a<T> aVar, @NonNull com.netease.nimlib.v2.a.c.b.a<T> aVar2, @NonNull com.netease.nimlib.v2.a.c.a.a aVar3);

    protected abstract void a(com.netease.nimlib.v2.a.c.b.d<T> dVar, c.d dVar2, int i, boolean z);

    public abstract void a(T t);

    public abstract void a(T t, boolean z);

    public abstract boolean a(long j, boolean z, boolean z2);

    public abstract boolean a(a.C0580a<T> c0580a, long j, boolean z, boolean z2);

    protected abstract boolean a(com.netease.nimlib.v2.a.c.b.c<T> cVar, T t);

    public abstract void b();

    public void b(com.netease.nimlib.v2.a.c.a.a aVar) {
        if (!(aVar instanceof a.C0580a) || a((a.C0580a) aVar)) {
            com.netease.nimlib.v2.a.c.b.a<T> aVarI = i();
            com.netease.nimlib.v2.a.c.b.a<T> aVarA = aVarI.a(aVar);
            com.netease.nimlib.log.c.b.a.d("V2LoginStateMachine", String.format("transitionToState %s: %s -> %s", aVar, aVarI, aVarA));
            this.i = aVarI;
            this.h = aVarA;
            aVarA.a(aVarI, aVar);
            a(aVarI, aVarA, aVar);
        }
    }

    protected abstract Object c();

    protected synchronized void c(boolean z) {
        com.netease.nimlib.push.net.d dVar;
        this.n = false;
        this.m = 0;
        this.k = false;
        this.f16872b.removeCallbacks(this.p);
        this.f16872b.removeCallbacks(this.q);
        this.f16872b.removeCallbacks(this.l);
        if (!z && (dVar = this.e) != null) {
            dVar.c();
        }
        com.netease.nimlib.v2.a.b bVar = this.f;
        if (bVar != null) {
            bVar.c();
        }
    }

    protected boolean d() {
        return false;
    }

    public com.netease.nimlib.v2.a.c.b.a<T> i() {
        return this.h;
    }

    public boolean j() {
        return this.n;
    }

    public boolean k() {
        if (this.n) {
            return this.j;
        }
        return false;
    }

    protected T l() {
        return this.o;
    }

    public synchronized Context m() {
        return this.f16871a;
    }

    BlockingQueue<com.netease.nimlib.v2.a.c.a.a> n() {
        return this.f16873c;
    }

    public int o() {
        return l().f();
    }

    protected boolean a(a.C0580a<T> c0580a) {
        if (!c0580a.d()) {
            return true;
        }
        T tA = c0580a.a();
        f fVarL = l();
        if (fVarL != null && fVarL.a(tA)) {
            a(tA, fVarL);
            return false;
        }
        if (this.h instanceof com.netease.nimlib.v2.a.c.b.c) {
            com.netease.nimlib.log.c.b.a.d("V2LoginStateMachine", String.format("preprocessLoginEvent V2LoginStateLoggedIn: %s %s", l(), tA));
            if (a((com.netease.nimlib.v2.a.c.b.c) this.h, tA)) {
                return false;
            }
        }
        com.netease.nimlib.log.c.b.a.d("V2LoginStateMachine", String.format("preprocessLoginEvent isByRetry: %s loggingInByAPI: %s", Boolean.valueOf(c0580a.e()), Boolean.valueOf(this.n)));
        if (!c0580a.e()) {
            this.m = 0;
            if (this.n) {
                a(tA.e());
                return false;
            }
            a(tA.e());
        }
        this.n = true;
        this.o = tA;
        this.j = c0580a.c();
        this.k = false;
        com.netease.nimlib.v2.a.b bVar = this.f;
        if (bVar != null) {
            bVar.i();
        }
        com.netease.nimlib.v2.a.c.b.a<T> aVar = this.h;
        if (!(aVar instanceof com.netease.nimlib.v2.a.c.b.b) && !(aVar instanceof e)) {
            this.h = com.netease.nimlib.v2.a.c.b.d.a(this);
            this.i = com.netease.nimlib.v2.a.c.b.d.a(this);
        } else {
            com.netease.nimlib.log.c.b.a.d("V2LoginStateMachine", "login to continue... " + this.h);
        }
        return true;
    }

    private void b(long j) {
        this.f16872b.removeCallbacks(this.p);
        this.f16872b.postDelayed(this.p, j);
        this.p.a(y.a());
    }

    protected void b(boolean z) {
        com.netease.nimlib.log.c.b.a.d("V2LoginStateMachine", "onEnterLoggedOutByDisconnectToRetry " + z);
        d(z);
    }

    protected void a(long j) {
        this.f16872b.removeCallbacks(this.q);
        this.f16872b.postDelayed(this.q, j);
        this.q.a(y.a());
    }

    public void a(com.netease.nimlib.v2.a.c.b.a<T> aVar, com.netease.nimlib.v2.a.c.a.a aVar2, com.netease.nimlib.v2.a.c.b.b<T> bVar) {
        com.netease.nimlib.log.c.b.a.d("V2LoginStateMachine", "onEnterConnectingState " + this.m);
        this.m = this.m + 1;
    }

    public void a(com.netease.nimlib.v2.a.c.b.a<T> aVar, com.netease.nimlib.v2.a.c.a.a aVar2, com.netease.nimlib.v2.a.c.b.c<T> cVar) {
        com.netease.nimlib.log.c.b.a.d("V2LoginStateMachine", "onEnterLoggedInState ");
        this.f16872b.removeCallbacks(this.p);
        c(true);
        if (!cVar.d() || cVar.e()) {
            return;
        }
        f();
    }

    public void a(com.netease.nimlib.v2.a.c.b.a<T> aVar, com.netease.nimlib.v2.a.c.a.a aVar2, com.netease.nimlib.v2.a.c.b.d<T> dVar) {
        com.netease.nimlib.log.c.b.a.d("V2LoginStateMachine", String.format("onEnterLoggedOutState %s %s", Integer.valueOf(dVar.d()), l()));
        this.f16872b.removeCallbacks(this.p);
        int iD = dVar.d();
        if (iD == 1) {
            a(dVar);
            return;
        }
        if (iD == 2) {
            a((c.C0581c) aVar2);
            return;
        }
        if (iD == 3) {
            if (!(aVar2 instanceof c.b)) {
                com.netease.nimlib.log.c.b.a.e("V2LoginStateMachine", "LogOutReason.DISCONNECT but " + aVar2);
                return;
            }
            c.b bVar = (c.b) aVar2;
            a(aVar, dVar, bVar, bVar);
            return;
        }
        if (iD != 4) {
            com.netease.nimlib.log.c.b.a.e("V2LoginStateMachine", "no case in V2LoginStateLoggedOut:" + dVar);
            return;
        }
        if (!(aVar2 instanceof c.d)) {
            com.netease.nimlib.log.c.b.a.e("V2LoginStateMachine", "LogOutReason.LOGIN_FAILED but " + aVar2);
            return;
        }
        a(dVar, (c.d) aVar2);
    }

    public void a(com.netease.nimlib.v2.a.c.b.a<T> aVar, com.netease.nimlib.v2.a.c.a.a aVar2, e<T> eVar) {
        com.netease.nimlib.log.c.b.a.d("V2LoginStateMachine", "onEnterLoggingInState ");
        b(g());
        a(eVar.c(), eVar.d());
    }

    public void a(com.netease.nimlib.v2.a.c.b.a<T> aVar, com.netease.nimlib.v2.a.c.a.a aVar2, com.netease.nimlib.v2.a.c.b.f<T> fVar) {
        com.netease.nimlib.log.c.b.a.d("V2LoginStateMachine", "onEnterWaitingToReconnectState ");
    }

    protected void a(com.netease.nimlib.v2.a.c.b.d<T> dVar, c.d dVar2) {
        int iR = dVar2.a().r();
        com.netease.nimlib.log.c.b.a.d("V2LoginStateMachine", "onEnterLoggedOutByLoginFailed " + iR);
        if (com.netease.nimlib.v2.e.a(iR)) {
            a(dVar, dVar2, j());
            return;
        }
        if (!j()) {
            if (iR == 399) {
                a((com.netease.nimlib.v2.a.c.b.d) dVar, dVar2, iR, false);
                return;
            } else {
                a(false);
                return;
            }
        }
        if (this.m > o()) {
            a((com.netease.nimlib.v2.a.c.b.d) dVar, dVar2, true);
        } else if (iR == 399) {
            a((com.netease.nimlib.v2.a.c.b.d) dVar, dVar2, iR, true);
        } else {
            a(true);
        }
    }

    protected void a(com.netease.nimlib.v2.a.c.b.a<T> aVar, com.netease.nimlib.v2.a.c.b.d<T> dVar, c.b bVar, c.b bVar2) {
        d.a aVarA = bVar2.a();
        com.netease.nimlib.log.c.b.a.d("V2LoginStateMachine", "onEnterLoggedOutByDisconnect " + aVarA);
        boolean z = false;
        if (j()) {
            if ((aVarA instanceof d.a.b) && ((d.a.b) aVarA).b()) {
                z = true;
            }
            if (!z && this.m <= o()) {
                b(true);
                return;
            } else {
                a(aVar, dVar, aVarA, z);
                return;
            }
        }
        b(false);
    }

    protected void a(com.netease.nimlib.v2.a.c.b.d<T> dVar) {
        com.netease.nimlib.log.c.b.a.d("V2LoginStateMachine", "onEnterLoggedOutByLogout ");
        if (j()) {
            this.n = false;
            c(false);
        }
        r();
    }

    protected void a(c.C0581c c0581c) {
        com.netease.nimlib.log.c.b.a.d("V2LoginStateMachine", "onEnterLoggedOutByKickOut ");
        r();
    }

    protected void a(com.netease.nimlib.v2.a.c.b.d<T> dVar, c.d dVar2, boolean z) {
        com.netease.nimlib.log.c.b.a.d("V2LoginStateMachine", "onEnterLoggedOutByLoginFailedToGiveUp ");
        dVar.a(false);
        c(false);
        r();
    }

    protected void a(boolean z) {
        com.netease.nimlib.log.c.b.a.d("V2LoginStateMachine", "onEnterLoggedOutByLoginFailedToRetry ");
        d(z);
    }

    protected void a(com.netease.nimlib.v2.a.c.b.a<T> aVar, com.netease.nimlib.v2.a.c.b.d<T> dVar, d.a aVar2, boolean z) {
        com.netease.nimlib.log.c.b.a.d("V2LoginStateMachine", "onEnterLoggedOutByDisconnectToGiveUp ");
        dVar.a(false);
        c(false);
        r();
    }

    protected void a(T t, boolean z, boolean z2) {
        a(t, z, z2, true);
    }

    protected void a(T t, T t2) {
        a<T> aVar = this.g.get();
        com.netease.nimlib.log.c.b.a.d("V2LoginStateMachine", String.format("preprocessLoginEvent onLoginInfoChanged: %s -> %s %s", t2, t, aVar));
        if (aVar != null) {
            aVar.onLoginInfoChanged(t2, t, this, c());
        }
    }

    public synchronized void a(com.netease.nimlib.push.net.d dVar) {
        this.d.start();
        this.e = dVar;
        this.f = a(this);
        this.h = com.netease.nimlib.v2.a.c.b.d.a(this);
        this.i = com.netease.nimlib.v2.a.c.b.d.a(this);
    }

    public void a() {
        this.d.interrupt();
        this.f16872b.removeCallbacks(this.p);
        this.f16872b.removeCallbacks(this.q);
        this.f16872b.removeCallbacks(this.l);
        this.h = com.netease.nimlib.v2.a.c.b.d.a(this);
        this.i = com.netease.nimlib.v2.a.c.b.d.a(this);
        this.e = null;
        com.netease.nimlib.v2.a.b bVar = this.f;
        if (bVar != null) {
            bVar.i();
            this.f = null;
        }
    }
}
