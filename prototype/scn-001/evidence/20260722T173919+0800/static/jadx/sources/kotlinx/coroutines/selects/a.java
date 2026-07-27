package kotlinx.coroutines.selects;

import defpackage.b50;
import defpackage.e31;
import defpackage.ee3;
import defpackage.g50;
import defpackage.gn2;
import defpackage.h34;
import defpackage.he3;
import defpackage.i0;
import defpackage.je3;
import defpackage.k34;
import defpackage.ke3;
import defpackage.m00;
import defpackage.nu;
import defpackage.o40;
import defpackage.p00;
import defpackage.p83;
import defpackage.pn1;
import defpackage.pu;
import defpackage.s31;
import defpackage.tg;
import defpackage.ty1;
import defpackage.wg;
import defpackage.wp1;
import defpackage.xp1;
import defpackage.zj0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;

/* JADX INFO: loaded from: classes5.dex */
public final class a<R> extends ty1 implements ee3<R>, je3<R>, o40<R>, g50 {
    static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_state");
    private static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_result");
    private final o40<R> d;
    volatile /* synthetic */ Object _state = ke3.e();
    private volatile /* synthetic */ Object _result = ke3.f23335c;
    private volatile /* synthetic */ Object _parentHandle = null;

    /* JADX INFO: renamed from: kotlinx.coroutines.selects.a$a, reason: collision with other inner class name */
    private static final class C0705a extends wg<Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a<?> f23672b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final tg f23673c;
        private final long d = ke3.e.a();

        public C0705a(a<?> aVar, tg tgVar) {
            this.f23672b = aVar;
            this.f23673c = tgVar;
            tgVar.d(this);
        }

        private final void j(Object obj) {
            boolean z = obj == null;
            if (i0.a(a.e, this.f23672b, this, z ? null : ke3.e()) && z) {
                this.f23672b.S();
            }
        }

        private final Object k() {
            a<?> aVar = this.f23672b;
            while (true) {
                Object obj = aVar._state;
                if (obj == this) {
                    return null;
                }
                if (obj instanceof gn2) {
                    ((gn2) obj).c(this.f23672b);
                } else {
                    if (obj != ke3.e()) {
                        return ke3.d();
                    }
                    if (i0.a(a.e, this.f23672b, ke3.e(), this)) {
                        return null;
                    }
                }
            }
        }

        private final void l() {
            i0.a(a.e, this.f23672b, this, ke3.e());
        }

        @Override // defpackage.wg
        public void d(Object obj, Object obj2) {
            j(obj2);
            this.f23673c.a(this, obj2);
        }

        @Override // defpackage.wg
        public long g() {
            return this.d;
        }

        @Override // defpackage.wg
        public Object i(Object obj) {
            Object objK;
            if (obj == null && (objK = k()) != null) {
                return objK;
            }
            try {
                return this.f23673c.c(this);
            } catch (Throwable th) {
                if (obj == null) {
                    l();
                }
                throw th;
            }
        }

        @Override // defpackage.gn2
        public String toString() {
            return "AtomicSelectOp(sequence=" + g() + ')';
        }
    }

    private static final class b extends LockFreeLinkedListNode {
        public final zj0 d;

        public b(zj0 zj0Var) {
            this.d = zj0Var;
        }
    }

    private static final class c extends gn2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LockFreeLinkedListNode.c f23674a;

        public c(LockFreeLinkedListNode.c cVar) {
            this.f23674a = cVar;
        }

        @Override // defpackage.gn2
        public wg<?> a() {
            return this.f23674a.a();
        }

        @Override // defpackage.gn2
        public Object c(Object obj) {
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.selects.SelectBuilderImpl<*>");
            }
            a aVar = (a) obj;
            this.f23674a.d();
            Object objE = this.f23674a.a().e(null);
            i0.a(a.e, aVar, this, objE == null ? this.f23674a.f23653c : ke3.e());
            return objE;
        }
    }

    private final class d extends xp1 {
        public d() {
        }

        @Override // defpackage.o00
        public void P(Throwable th) {
            if (a.this.n()) {
                a.this.r(Q().q());
            }
        }

        @Override // defpackage.e31
        public /* bridge */ /* synthetic */ k34 invoke(Throwable th) {
            P(th);
            return k34.f23233a;
        }
    }

    public static final class e implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e31 f23676b;

        public e(e31 e31Var) {
            this.f23676b = e31Var;
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            if (a.this.n()) {
                pu.c(this.f23676b, a.this.q());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(o40<? super R> o40Var) {
        this.d = o40Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S() {
        zj0 zj0VarT = T();
        if (zj0VarT != null) {
            zj0VarT.dispose();
        }
        for (LockFreeLinkedListNode lockFreeLinkedListNodeF = (LockFreeLinkedListNode) E(); !pn1.a(lockFreeLinkedListNodeF, this); lockFreeLinkedListNodeF = lockFreeLinkedListNodeF.F()) {
            if (lockFreeLinkedListNodeF instanceof b) {
                ((b) lockFreeLinkedListNodeF).d.dispose();
            }
        }
    }

    private final zj0 T() {
        return (zj0) this._parentHandle;
    }

    private final void W() {
        wp1 wp1Var = (wp1) getContext().get(wp1.e0);
        if (wp1Var == null) {
            return;
        }
        zj0 zj0VarD = wp1.a.d(wp1Var, true, false, new d(), 2, null);
        X(zj0VarD);
        if (f()) {
            zj0VarD.dispose();
        }
    }

    private final void X(zj0 zj0Var) {
        this._parentHandle = zj0Var;
    }

    public final Object U() throws Throwable {
        if (!f()) {
            W();
        }
        Object obj = this._result;
        if (obj == ke3.f23335c) {
            if (i0.a(f, this, ke3.f23335c, kotlin.coroutines.intrinsics.b.d())) {
                return kotlin.coroutines.intrinsics.b.d();
            }
            obj = this._result;
        }
        if (obj == ke3.d) {
            throw new IllegalStateException("Already resumed");
        }
        if (obj instanceof m00) {
            throw ((m00) obj).f24064a;
        }
        return obj;
    }

    public final void V(Throwable th) throws Throwable {
        if (n()) {
            Result.a aVar = Result.Companion;
            resumeWith(Result.m788constructorimpl(p83.a(th)));
        } else {
            if (th instanceof CancellationException) {
                return;
            }
            Object objU = U();
            if ((objU instanceof m00) && ((m00) objU).f24064a == th) {
                return;
            }
            b50.a(getContext(), th);
        }
    }

    @Override // defpackage.ee3
    public void a(long j, e31<? super o40<? super R>, ? extends Object> e31Var) {
        if (j > 0) {
            j(DelayKt.c(getContext()).m(j, new e(e31Var), getContext()));
        } else if (n()) {
            h34.c(e31Var, q());
        }
    }

    @Override // defpackage.je3
    public boolean f() {
        while (true) {
            Object obj = this._state;
            if (obj == ke3.e()) {
                return false;
            }
            if (!(obj instanceof gn2)) {
                return true;
            }
            ((gn2) obj).c(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ee3
    public <Q> void g(he3<? extends Q> he3Var, s31<? super Q, ? super o40<? super R>, ? extends Object> s31Var) {
        he3Var.a(this, s31Var);
    }

    @Override // defpackage.g50
    public g50 getCallerFrame() {
        o40<R> o40Var = this.d;
        if (o40Var instanceof g50) {
            return (g50) o40Var;
        }
        return null;
    }

    @Override // defpackage.o40
    public CoroutineContext getContext() {
        return this.d.getContext();
    }

    @Override // defpackage.g50
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // defpackage.je3
    public void j(zj0 zj0Var) {
        b bVar = new b(zj0Var);
        if (!f()) {
            y(bVar);
            if (!f()) {
                return;
            }
        }
        zj0Var.dispose();
    }

    @Override // defpackage.je3
    public Object k(tg tgVar) {
        return new C0705a(this, tgVar).c(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
    
        S();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
    
        return defpackage.nu.f24645a;
     */
    @Override // defpackage.je3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m(kotlinx.coroutines.internal.LockFreeLinkedListNode.c r4) {
        /*
            r3 = this;
        L0:
            java.lang.Object r0 = r3._state
            java.lang.Object r1 = defpackage.ke3.e()
            r2 = 0
            if (r0 != r1) goto L36
            if (r4 != 0) goto L18
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.selects.a.e
            java.lang.Object r1 = defpackage.ke3.e()
            boolean r0 = defpackage.i0.a(r0, r3, r1, r2)
            if (r0 != 0) goto L30
            goto L0
        L18:
            kotlinx.coroutines.selects.a$c r0 = new kotlinx.coroutines.selects.a$c
            r0.<init>(r4)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = kotlinx.coroutines.selects.a.e
            java.lang.Object r2 = defpackage.ke3.e()
            boolean r1 = defpackage.i0.a(r1, r3, r2, r0)
            if (r1 == 0) goto L0
            java.lang.Object r4 = r0.c(r3)
            if (r4 == 0) goto L30
            return r4
        L30:
            r3.S()
            sr3 r4 = defpackage.nu.f24645a
            return r4
        L36:
            boolean r1 = r0 instanceof defpackage.gn2
            if (r1 == 0) goto L6a
            if (r4 == 0) goto L64
            wg r1 = r4.a()
            boolean r2 = r1 instanceof kotlinx.coroutines.selects.a.C0705a
            if (r2 == 0) goto L58
            r2 = r1
            kotlinx.coroutines.selects.a$a r2 = (kotlinx.coroutines.selects.a.C0705a) r2
            kotlinx.coroutines.selects.a<?> r2 = r2.f23672b
            if (r2 == r3) goto L4c
            goto L58
        L4c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot use matching select clauses on the same object"
            java.lang.String r0 = r0.toString()
            r4.<init>(r0)
            throw r4
        L58:
            r2 = r0
            gn2 r2 = (defpackage.gn2) r2
            boolean r1 = r1.b(r2)
            if (r1 == 0) goto L64
            java.lang.Object r4 = defpackage.vg.f27086b
            return r4
        L64:
            gn2 r0 = (defpackage.gn2) r0
            r0.c(r3)
            goto L0
        L6a:
            if (r4 != 0) goto L6d
            return r2
        L6d:
            kotlinx.coroutines.internal.LockFreeLinkedListNode$a r4 = r4.f23653c
            if (r0 != r4) goto L74
            sr3 r4 = defpackage.nu.f24645a
            return r4
        L74:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.selects.a.m(kotlinx.coroutines.internal.LockFreeLinkedListNode$c):java.lang.Object");
    }

    @Override // defpackage.je3
    public boolean n() {
        Object objM = m(null);
        if (objM == nu.f24645a) {
            return true;
        }
        if (objM == null) {
            return false;
        }
        throw new IllegalStateException(("Unexpected trySelectIdempotent result " + objM).toString());
    }

    @Override // defpackage.je3
    public o40<R> q() {
        return this;
    }

    @Override // defpackage.je3
    public void r(Throwable th) {
        while (true) {
            Object obj = this._result;
            if (obj == ke3.f23335c) {
                if (i0.a(f, this, ke3.f23335c, new m00(th, false, 2, null))) {
                    return;
                }
            } else {
                if (obj != kotlin.coroutines.intrinsics.b.d()) {
                    throw new IllegalStateException("Already resumed");
                }
                if (i0.a(f, this, kotlin.coroutines.intrinsics.b.d(), ke3.d)) {
                    o40 o40VarC = IntrinsicsKt__IntrinsicsJvmKt.c(this.d);
                    Result.a aVar = Result.Companion;
                    o40VarC.resumeWith(Result.m788constructorimpl(p83.a(th)));
                    return;
                }
            }
        }
    }

    @Override // defpackage.o40
    public void resumeWith(Object obj) {
        while (true) {
            Object obj2 = this._result;
            if (obj2 == ke3.f23335c) {
                if (i0.a(f, this, ke3.f23335c, p00.d(obj, null, 1, null))) {
                    return;
                }
            } else {
                if (obj2 != kotlin.coroutines.intrinsics.b.d()) {
                    throw new IllegalStateException("Already resumed");
                }
                if (i0.a(f, this, kotlin.coroutines.intrinsics.b.d(), ke3.d)) {
                    if (!Result.m794isFailureimpl(obj)) {
                        this.d.resumeWith(obj);
                        return;
                    }
                    o40<R> o40Var = this.d;
                    Throwable thM791exceptionOrNullimpl = Result.m791exceptionOrNullimpl(obj);
                    pn1.c(thM791exceptionOrNullimpl);
                    o40Var.resumeWith(Result.m788constructorimpl(p83.a(thM791exceptionOrNullimpl)));
                    return;
                }
            }
        }
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public String toString() {
        return "SelectInstance(state=" + this._state + ", result=" + this._result + ')';
    }
}
