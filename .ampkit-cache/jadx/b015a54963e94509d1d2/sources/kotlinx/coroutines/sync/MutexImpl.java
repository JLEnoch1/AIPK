package kotlinx.coroutines.sync;

import defpackage.dd2;
import defpackage.e31;
import defpackage.gn2;
import defpackage.i0;
import defpackage.ie3;
import defpackage.je3;
import defpackage.k34;
import defpackage.lu;
import defpackage.mu;
import defpackage.nu;
import defpackage.o40;
import defpackage.ou;
import defpackage.pu;
import defpackage.s31;
import defpackage.ty1;
import defpackage.wg;
import defpackage.zj0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;

/* JADX INFO: loaded from: classes5.dex */
public final class MutexImpl implements dd2, ie3<Object, dd2> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ AtomicReferenceFieldUpdater f23677a = AtomicReferenceFieldUpdater.newUpdater(MutexImpl.class, Object.class, "_state");
    volatile /* synthetic */ Object _state;

    private final class LockCont extends a {
        private final lu<k34> g;

        /* JADX WARN: Multi-variable type inference failed */
        public LockCont(Object obj, lu<? super k34> luVar) {
            super(obj);
            this.g = luVar;
        }

        @Override // kotlinx.coroutines.sync.MutexImpl.a
        public void P() {
            this.g.v(nu.f24645a);
        }

        @Override // kotlinx.coroutines.sync.MutexImpl.a
        public boolean R() {
            if (!Q()) {
                return false;
            }
            lu<k34> luVar = this.g;
            k34 k34Var = k34.f23233a;
            final MutexImpl mutexImpl = MutexImpl.this;
            return luVar.s(k34Var, null, new e31<Throwable, k34>() { // from class: kotlinx.coroutines.sync.MutexImpl$LockCont$tryResumeLockWaiter$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // defpackage.e31
                public /* bridge */ /* synthetic */ k34 invoke(Throwable th) {
                    invoke2(th);
                    return k34.f23233a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th) {
                    mutexImpl.b(this.d);
                }
            }) != null;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        public String toString() {
            return "LockCont[" + this.d + ", " + this.g + "] for " + MutexImpl.this;
        }
    }

    private final class LockSelect<R> extends a {
        public final je3<R> g;
        public final s31<dd2, o40<? super R>, Object> h;
        final /* synthetic */ MutexImpl i;

        @Override // kotlinx.coroutines.sync.MutexImpl.a
        public void P() throws Throwable {
            s31<dd2, o40<? super R>, Object> s31Var = this.h;
            MutexImpl mutexImpl = this.i;
            o40<R> o40VarQ = this.g.q();
            final MutexImpl mutexImpl2 = this.i;
            pu.d(s31Var, mutexImpl, o40VarQ, new e31<Throwable, k34>() { // from class: kotlinx.coroutines.sync.MutexImpl$LockSelect$completeResumeLockWaiter$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // defpackage.e31
                public /* bridge */ /* synthetic */ k34 invoke(Throwable th) {
                    invoke2(th);
                    return k34.f23233a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th) {
                    mutexImpl2.b(this.d);
                }
            });
        }

        @Override // kotlinx.coroutines.sync.MutexImpl.a
        public boolean R() {
            return Q() && this.g.n();
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        public String toString() {
            return "LockSelect[" + this.d + ", " + this.g + "] for " + this.i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    abstract class a extends LockFreeLinkedListNode implements zj0 {
        private static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(a.class, "isTaken");
        public final Object d;
        private volatile /* synthetic */ int isTaken = 0;

        public a(Object obj) {
            this.d = obj;
        }

        public abstract void P();

        public final boolean Q() {
            return f.compareAndSet(this, 0, 1);
        }

        public abstract boolean R();

        @Override // defpackage.zj0
        public final void dispose() {
            K();
        }
    }

    private static final class b extends ty1 {
        public volatile Object owner;

        public b(Object obj) {
            this.owner = obj;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        public String toString() {
            return "LockedQueue[" + this.owner + ']';
        }
    }

    private static final class c extends wg<MutexImpl> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b f23678b;

        public c(b bVar) {
            this.f23678b = bVar;
        }

        @Override // defpackage.wg
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void d(MutexImpl mutexImpl, Object obj) {
            i0.a(MutexImpl.f23677a, mutexImpl, this, obj == null ? MutexKt.f : this.f23678b);
        }

        @Override // defpackage.wg
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Object i(MutexImpl mutexImpl) {
            if (this.f23678b.P()) {
                return null;
            }
            return MutexKt.f23680b;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x006e, code lost:
    
        defpackage.ou.c(r0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0071, code lost:
    
        r7 = r0.x();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0079, code lost:
    
        if (r7 != kotlin.coroutines.intrinsics.b.d()) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007b, code lost:
    
        defpackage.m90.c(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0082, code lost:
    
        if (r7 != kotlin.coroutines.intrinsics.b.d()) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0084, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0087, code lost:
    
        return defpackage.k34.f23233a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object c(final Object obj, o40<? super k34> o40Var) {
        mu muVarB = ou.b(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var));
        LockCont lockCont = new LockCont(obj, muVarB);
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof kotlinx.coroutines.sync.b) {
                kotlinx.coroutines.sync.b bVar = (kotlinx.coroutines.sync.b) obj2;
                if (bVar.f23687a != MutexKt.d) {
                    i0.a(f23677a, this, obj2, new b(bVar.f23687a));
                } else {
                    if (i0.a(f23677a, this, obj2, obj == null ? MutexKt.e : new kotlinx.coroutines.sync.b(obj))) {
                        muVarB.o(k34.f23233a, new e31<Throwable, k34>() { // from class: kotlinx.coroutines.sync.MutexImpl$lockSuspend$2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // defpackage.e31
                            public /* bridge */ /* synthetic */ k34 invoke(Throwable th) {
                                invoke2(th);
                                return k34.f23233a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(Throwable th) {
                                this.this$0.b(obj);
                            }
                        });
                        break;
                    }
                }
            } else if (obj2 instanceof b) {
                b bVar2 = (b) obj2;
                if (!(bVar2.owner != obj)) {
                    throw new IllegalStateException(("Already locked by " + obj).toString());
                }
                bVar2.y(lockCont);
                if (this._state == obj2 || !lockCont.Q()) {
                    break;
                }
                lockCont = new LockCont(obj, muVarB);
            } else {
                if (!(obj2 instanceof gn2)) {
                    throw new IllegalStateException(("Illegal state " + obj2).toString());
                }
                ((gn2) obj2).c(this);
            }
        }
    }

    @Override // defpackage.dd2
    public Object a(Object obj, o40<? super k34> o40Var) {
        if (d(obj)) {
            return k34.f23233a;
        }
        Object objC = c(obj, o40Var);
        return objC == kotlin.coroutines.intrinsics.b.d() ? objC : k34.f23233a;
    }

    @Override // defpackage.dd2
    public void b(Object obj) {
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof kotlinx.coroutines.sync.b) {
                if (obj == null) {
                    if (!(((kotlinx.coroutines.sync.b) obj2).f23687a != MutexKt.d)) {
                        throw new IllegalStateException("Mutex is not locked".toString());
                    }
                } else {
                    kotlinx.coroutines.sync.b bVar = (kotlinx.coroutines.sync.b) obj2;
                    if (!(bVar.f23687a == obj)) {
                        throw new IllegalStateException(("Mutex is locked by " + bVar.f23687a + " but expected " + obj).toString());
                    }
                }
                if (i0.a(f23677a, this, obj2, MutexKt.f)) {
                    return;
                }
            } else if (obj2 instanceof gn2) {
                ((gn2) obj2).c(this);
            } else {
                if (!(obj2 instanceof b)) {
                    throw new IllegalStateException(("Illegal state " + obj2).toString());
                }
                if (obj != null) {
                    b bVar2 = (b) obj2;
                    if (!(bVar2.owner == obj)) {
                        throw new IllegalStateException(("Mutex is locked by " + bVar2.owner + " but expected " + obj).toString());
                    }
                }
                b bVar3 = (b) obj2;
                LockFreeLinkedListNode lockFreeLinkedListNodeL = bVar3.L();
                if (lockFreeLinkedListNodeL == null) {
                    c cVar = new c(bVar3);
                    if (i0.a(f23677a, this, obj2, cVar) && cVar.c(this) == null) {
                        return;
                    }
                } else {
                    a aVar = (a) lockFreeLinkedListNodeL;
                    if (aVar.R()) {
                        Object obj3 = aVar.d;
                        if (obj3 == null) {
                            obj3 = MutexKt.f23681c;
                        }
                        bVar3.owner = obj3;
                        aVar.P();
                        return;
                    }
                }
            }
        }
    }

    public boolean d(Object obj) {
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof kotlinx.coroutines.sync.b) {
                if (((kotlinx.coroutines.sync.b) obj2).f23687a != MutexKt.d) {
                    return false;
                }
                if (i0.a(f23677a, this, obj2, obj == null ? MutexKt.e : new kotlinx.coroutines.sync.b(obj))) {
                    return true;
                }
            } else {
                if (obj2 instanceof b) {
                    if (((b) obj2).owner != obj) {
                        return false;
                    }
                    throw new IllegalStateException(("Already locked by " + obj).toString());
                }
                if (!(obj2 instanceof gn2)) {
                    throw new IllegalStateException(("Illegal state " + obj2).toString());
                }
                ((gn2) obj2).c(this);
            }
        }
    }

    public String toString() {
        while (true) {
            Object obj = this._state;
            if (obj instanceof kotlinx.coroutines.sync.b) {
                return "Mutex[" + ((kotlinx.coroutines.sync.b) obj).f23687a + ']';
            }
            if (!(obj instanceof gn2)) {
                if (!(obj instanceof b)) {
                    throw new IllegalStateException(("Illegal state " + obj).toString());
                }
                return "Mutex[" + ((b) obj).owner + ']';
            }
            ((gn2) obj).c(this);
        }
    }
}
