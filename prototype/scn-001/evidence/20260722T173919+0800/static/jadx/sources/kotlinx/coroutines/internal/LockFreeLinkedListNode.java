package kotlinx.coroutines.internal;

import defpackage.gn2;
import defpackage.i0;
import defpackage.n90;
import defpackage.pn1;
import defpackage.tg;
import defpackage.uy1;
import defpackage.vg;
import defpackage.wg;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.PropertyReference0Impl;

/* JADX INFO: loaded from: classes5.dex */
public class LockFreeLinkedListNode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ AtomicReferenceFieldUpdater f23646a = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_next");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final /* synthetic */ AtomicReferenceFieldUpdater f23647b = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_prev");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f23648c = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_removedRef");
    volatile /* synthetic */ Object _next = this;
    volatile /* synthetic */ Object _prev = this;
    private volatile /* synthetic */ Object _removedRef = null;

    public static abstract class a extends tg {
        @Override // defpackage.tg
        public final void a(wg<?> wgVar, Object obj) {
            LockFreeLinkedListNode lockFreeLinkedListNodeI;
            boolean z = obj == null;
            LockFreeLinkedListNode lockFreeLinkedListNodeH = h();
            if (lockFreeLinkedListNodeH == null || (lockFreeLinkedListNodeI = i()) == null) {
                return;
            }
            if (i0.a(LockFreeLinkedListNode.f23646a, lockFreeLinkedListNodeH, wgVar, z ? n(lockFreeLinkedListNodeH, lockFreeLinkedListNodeI) : lockFreeLinkedListNodeI) && z) {
                f(lockFreeLinkedListNodeH, lockFreeLinkedListNodeI);
            }
        }

        @Override // defpackage.tg
        public final Object c(wg<?> wgVar) {
            while (true) {
                LockFreeLinkedListNode lockFreeLinkedListNodeM = m(wgVar);
                if (lockFreeLinkedListNodeM == null) {
                    return vg.f27086b;
                }
                Object obj = lockFreeLinkedListNodeM._next;
                if (obj == wgVar || wgVar.h()) {
                    return null;
                }
                if (obj instanceof gn2) {
                    gn2 gn2Var = (gn2) obj;
                    if (wgVar.b(gn2Var)) {
                        return vg.f27086b;
                    }
                    gn2Var.c(lockFreeLinkedListNodeM);
                } else {
                    Object objE = e(lockFreeLinkedListNodeM);
                    if (objE != null) {
                        return objE;
                    }
                    if (l(lockFreeLinkedListNodeM, obj)) {
                        continue;
                    } else {
                        c cVar = new c(lockFreeLinkedListNodeM, (LockFreeLinkedListNode) obj, this);
                        if (i0.a(LockFreeLinkedListNode.f23646a, lockFreeLinkedListNodeM, obj, cVar)) {
                            try {
                                if (cVar.c(lockFreeLinkedListNodeM) != uy1.f26932a) {
                                    return null;
                                }
                            } catch (Throwable th) {
                                i0.a(LockFreeLinkedListNode.f23646a, lockFreeLinkedListNodeM, cVar, obj);
                                throw th;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }

        protected abstract Object e(LockFreeLinkedListNode lockFreeLinkedListNode);

        protected abstract void f(LockFreeLinkedListNode lockFreeLinkedListNode, LockFreeLinkedListNode lockFreeLinkedListNode2);

        public abstract void g(c cVar);

        protected abstract LockFreeLinkedListNode h();

        protected abstract LockFreeLinkedListNode i();

        public Object j(c cVar) {
            g(cVar);
            return null;
        }

        public void k(LockFreeLinkedListNode lockFreeLinkedListNode) {
        }

        protected abstract boolean l(LockFreeLinkedListNode lockFreeLinkedListNode, Object obj);

        protected abstract LockFreeLinkedListNode m(gn2 gn2Var);

        public abstract Object n(LockFreeLinkedListNode lockFreeLinkedListNode, LockFreeLinkedListNode lockFreeLinkedListNode2);
    }

    public static abstract class b extends wg<LockFreeLinkedListNode> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LockFreeLinkedListNode f23649b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public LockFreeLinkedListNode f23650c;

        public b(LockFreeLinkedListNode lockFreeLinkedListNode) {
            this.f23649b = lockFreeLinkedListNode;
        }

        @Override // defpackage.wg
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void d(LockFreeLinkedListNode lockFreeLinkedListNode, Object obj) {
            boolean z = obj == null;
            LockFreeLinkedListNode lockFreeLinkedListNode2 = z ? this.f23649b : this.f23650c;
            if (lockFreeLinkedListNode2 != null && i0.a(LockFreeLinkedListNode.f23646a, lockFreeLinkedListNode, this, lockFreeLinkedListNode2) && z) {
                LockFreeLinkedListNode lockFreeLinkedListNode3 = this.f23649b;
                LockFreeLinkedListNode lockFreeLinkedListNode4 = this.f23650c;
                pn1.c(lockFreeLinkedListNode4);
                lockFreeLinkedListNode3.D(lockFreeLinkedListNode4);
            }
        }
    }

    public static final class c extends gn2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LockFreeLinkedListNode f23651a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LockFreeLinkedListNode f23652b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f23653c;

        public c(LockFreeLinkedListNode lockFreeLinkedListNode, LockFreeLinkedListNode lockFreeLinkedListNode2, a aVar) {
            this.f23651a = lockFreeLinkedListNode;
            this.f23652b = lockFreeLinkedListNode2;
            this.f23653c = aVar;
        }

        @Override // defpackage.gn2
        public wg<?> a() {
            return this.f23653c.b();
        }

        @Override // defpackage.gn2
        public Object c(Object obj) {
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            }
            LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) obj;
            Object objJ = this.f23653c.j(this);
            Object obj2 = uy1.f26932a;
            if (objJ != obj2) {
                Object objE = objJ != null ? a().e(objJ) : a().f();
                i0.a(LockFreeLinkedListNode.f23646a, lockFreeLinkedListNode, this, objE == vg.f27085a ? a() : objE == null ? this.f23653c.n(lockFreeLinkedListNode, this.f23652b) : this.f23652b);
                return null;
            }
            LockFreeLinkedListNode lockFreeLinkedListNode2 = this.f23652b;
            if (i0.a(LockFreeLinkedListNode.f23646a, lockFreeLinkedListNode, this, lockFreeLinkedListNode2.N())) {
                this.f23653c.k(lockFreeLinkedListNode);
                lockFreeLinkedListNode2.B(null);
            }
            return obj2;
        }

        public final void d() {
            this.f23653c.g(this);
        }

        @Override // defpackage.gn2
        public String toString() {
            return "PrepareOp(op=" + a() + ')';
        }
    }

    public static class d<T> extends a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f23654c = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "_affectedNode");
        private static final /* synthetic */ AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "_originalNext");
        private volatile /* synthetic */ Object _affectedNode = null;
        private volatile /* synthetic */ Object _originalNext = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LockFreeLinkedListNode f23655b;

        public d(LockFreeLinkedListNode lockFreeLinkedListNode) {
            this.f23655b = lockFreeLinkedListNode;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.a
        protected Object e(LockFreeLinkedListNode lockFreeLinkedListNode) {
            if (lockFreeLinkedListNode == this.f23655b) {
                return kotlinx.coroutines.internal.a.b();
            }
            return null;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.a
        protected final void f(LockFreeLinkedListNode lockFreeLinkedListNode, LockFreeLinkedListNode lockFreeLinkedListNode2) {
            lockFreeLinkedListNode2.B(null);
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.a
        public void g(c cVar) {
            i0.a(f23654c, this, null, cVar.f23651a);
            i0.a(d, this, null, cVar.f23652b);
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.a
        protected final LockFreeLinkedListNode h() {
            return (LockFreeLinkedListNode) this._affectedNode;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.a
        protected final LockFreeLinkedListNode i() {
            return (LockFreeLinkedListNode) this._originalNext;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.a
        protected final boolean l(LockFreeLinkedListNode lockFreeLinkedListNode, Object obj) {
            if (!(obj instanceof kotlinx.coroutines.internal.b)) {
                return false;
            }
            ((kotlinx.coroutines.internal.b) obj).f23661a.I();
            return true;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.a
        protected final LockFreeLinkedListNode m(gn2 gn2Var) {
            LockFreeLinkedListNode lockFreeLinkedListNode = this.f23655b;
            while (true) {
                Object obj = lockFreeLinkedListNode._next;
                if (!(obj instanceof gn2)) {
                    return (LockFreeLinkedListNode) obj;
                }
                gn2 gn2Var2 = (gn2) obj;
                if (gn2Var.b(gn2Var2)) {
                    return null;
                }
                gn2Var2.c(this.f23655b);
            }
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.a
        public final Object n(LockFreeLinkedListNode lockFreeLinkedListNode, LockFreeLinkedListNode lockFreeLinkedListNode2) {
            return lockFreeLinkedListNode2.N();
        }

        public final T o() {
            T t = (T) h();
            pn1.c(t);
            return t;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0048, code lost:
    
        if (defpackage.i0.a(kotlinx.coroutines.internal.LockFreeLinkedListNode.f23646a, r3, r2, ((kotlinx.coroutines.internal.b) r4).f23661a) != false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlinx.coroutines.internal.LockFreeLinkedListNode B(defpackage.gn2 r8) {
        /*
            r7 = this;
        L0:
            java.lang.Object r0 = r7._prev
            kotlinx.coroutines.internal.LockFreeLinkedListNode r0 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r0
            r1 = 0
            r2 = r0
        L6:
            r3 = r1
        L7:
            java.lang.Object r4 = r2._next
            if (r4 != r7) goto L18
            if (r0 != r2) goto Le
            return r2
        Le:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = kotlinx.coroutines.internal.LockFreeLinkedListNode.f23647b
            boolean r0 = defpackage.i0.a(r1, r7, r0, r2)
            if (r0 != 0) goto L17
            goto L0
        L17:
            return r2
        L18:
            boolean r5 = r7.J()
            if (r5 == 0) goto L1f
            return r1
        L1f:
            if (r4 != r8) goto L22
            return r2
        L22:
            boolean r5 = r4 instanceof defpackage.gn2
            if (r5 == 0) goto L38
            if (r8 == 0) goto L32
            r0 = r4
            gn2 r0 = (defpackage.gn2) r0
            boolean r0 = r8.b(r0)
            if (r0 == 0) goto L32
            return r1
        L32:
            gn2 r4 = (defpackage.gn2) r4
            r4.c(r2)
            goto L0
        L38:
            boolean r5 = r4 instanceof kotlinx.coroutines.internal.b
            if (r5 == 0) goto L52
            if (r3 == 0) goto L4d
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = kotlinx.coroutines.internal.LockFreeLinkedListNode.f23646a
            kotlinx.coroutines.internal.b r4 = (kotlinx.coroutines.internal.b) r4
            kotlinx.coroutines.internal.LockFreeLinkedListNode r4 = r4.f23661a
            boolean r2 = defpackage.i0.a(r5, r3, r2, r4)
            if (r2 != 0) goto L4b
            goto L0
        L4b:
            r2 = r3
            goto L6
        L4d:
            java.lang.Object r2 = r2._prev
            kotlinx.coroutines.internal.LockFreeLinkedListNode r2 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r2
            goto L7
        L52:
            r3 = r4
            kotlinx.coroutines.internal.LockFreeLinkedListNode r3 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r3
            r6 = r3
            r3 = r2
            r2 = r6
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.LockFreeLinkedListNode.B(gn2):kotlinx.coroutines.internal.LockFreeLinkedListNode");
    }

    private final LockFreeLinkedListNode C(LockFreeLinkedListNode lockFreeLinkedListNode) {
        while (lockFreeLinkedListNode.J()) {
            lockFreeLinkedListNode = (LockFreeLinkedListNode) lockFreeLinkedListNode._prev;
        }
        return lockFreeLinkedListNode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D(LockFreeLinkedListNode lockFreeLinkedListNode) {
        LockFreeLinkedListNode lockFreeLinkedListNode2;
        do {
            lockFreeLinkedListNode2 = (LockFreeLinkedListNode) lockFreeLinkedListNode._prev;
            if (E() != lockFreeLinkedListNode) {
                return;
            }
        } while (!i0.a(f23647b, lockFreeLinkedListNode, lockFreeLinkedListNode2, this));
        if (J()) {
            lockFreeLinkedListNode.B(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final kotlinx.coroutines.internal.b N() {
        kotlinx.coroutines.internal.b bVar = (kotlinx.coroutines.internal.b) this._removedRef;
        if (bVar != null) {
            return bVar;
        }
        kotlinx.coroutines.internal.b bVar2 = new kotlinx.coroutines.internal.b(this);
        f23648c.lazySet(this, bVar2);
        return bVar2;
    }

    public final boolean A(LockFreeLinkedListNode lockFreeLinkedListNode) {
        f23647b.lazySet(lockFreeLinkedListNode, this);
        f23646a.lazySet(lockFreeLinkedListNode, this);
        while (E() == this) {
            if (i0.a(f23646a, this, this, lockFreeLinkedListNode)) {
                lockFreeLinkedListNode.D(this);
                return true;
            }
        }
        return false;
    }

    public final Object E() {
        while (true) {
            Object obj = this._next;
            if (!(obj instanceof gn2)) {
                return obj;
            }
            ((gn2) obj).c(this);
        }
    }

    public final LockFreeLinkedListNode F() {
        return kotlinx.coroutines.internal.a.c(E());
    }

    public final LockFreeLinkedListNode G() {
        LockFreeLinkedListNode lockFreeLinkedListNodeB = B(null);
        return lockFreeLinkedListNodeB == null ? C((LockFreeLinkedListNode) this._prev) : lockFreeLinkedListNodeB;
    }

    public final void H() {
        ((kotlinx.coroutines.internal.b) E()).f23661a.I();
    }

    public final void I() {
        LockFreeLinkedListNode lockFreeLinkedListNode = this;
        while (true) {
            Object objE = lockFreeLinkedListNode.E();
            if (!(objE instanceof kotlinx.coroutines.internal.b)) {
                lockFreeLinkedListNode.B(null);
                return;
            }
            lockFreeLinkedListNode = ((kotlinx.coroutines.internal.b) objE).f23661a;
        }
    }

    public boolean J() {
        return E() instanceof kotlinx.coroutines.internal.b;
    }

    public boolean K() {
        return M() == null;
    }

    public final LockFreeLinkedListNode L() {
        while (true) {
            LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) E();
            if (lockFreeLinkedListNode == this) {
                return null;
            }
            if (lockFreeLinkedListNode.K()) {
                return lockFreeLinkedListNode;
            }
            lockFreeLinkedListNode.H();
        }
    }

    public final LockFreeLinkedListNode M() {
        Object objE;
        LockFreeLinkedListNode lockFreeLinkedListNode;
        do {
            objE = E();
            if (objE instanceof kotlinx.coroutines.internal.b) {
                return ((kotlinx.coroutines.internal.b) objE).f23661a;
            }
            if (objE == this) {
                return (LockFreeLinkedListNode) objE;
            }
            lockFreeLinkedListNode = (LockFreeLinkedListNode) objE;
        } while (!i0.a(f23646a, this, objE, lockFreeLinkedListNode.N()));
        lockFreeLinkedListNode.B(null);
        return null;
    }

    public final int O(LockFreeLinkedListNode lockFreeLinkedListNode, LockFreeLinkedListNode lockFreeLinkedListNode2, b bVar) {
        f23647b.lazySet(lockFreeLinkedListNode, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23646a;
        atomicReferenceFieldUpdater.lazySet(lockFreeLinkedListNode, lockFreeLinkedListNode2);
        bVar.f23650c = lockFreeLinkedListNode2;
        if (i0.a(atomicReferenceFieldUpdater, this, lockFreeLinkedListNode2, bVar)) {
            return bVar.c(this) == null ? 1 : 2;
        }
        return 0;
    }

    public String toString() {
        return new PropertyReference0Impl(this) { // from class: kotlinx.coroutines.internal.LockFreeLinkedListNode.toString.1
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.jvm.internal.PropertyReference0
            public Object get() {
                return n90.a(this.receiver);
            }
        } + '@' + n90.b(this);
    }

    public final void y(LockFreeLinkedListNode lockFreeLinkedListNode) {
        while (!G().z(lockFreeLinkedListNode, this)) {
        }
    }

    public final boolean z(LockFreeLinkedListNode lockFreeLinkedListNode, LockFreeLinkedListNode lockFreeLinkedListNode2) {
        f23647b.lazySet(lockFreeLinkedListNode, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23646a;
        atomicReferenceFieldUpdater.lazySet(lockFreeLinkedListNode, lockFreeLinkedListNode2);
        if (!i0.a(atomicReferenceFieldUpdater, this, lockFreeLinkedListNode2, lockFreeLinkedListNode)) {
            return false;
        }
        lockFreeLinkedListNode.D(lockFreeLinkedListNode2);
        return true;
    }
}
