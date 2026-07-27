package kotlinx.coroutines.channels;

import defpackage.bl1;
import defpackage.bw;
import defpackage.cy;
import defpackage.e31;
import defpackage.i0;
import defpackage.k34;
import defpackage.me3;
import defpackage.n90;
import defpackage.nu;
import defpackage.o40;
import defpackage.o43;
import defpackage.p43;
import defpackage.p83;
import defpackage.pn1;
import defpackage.q;
import defpackage.qe3;
import defpackage.qq0;
import defpackage.s14;
import defpackage.sr3;
import defpackage.ty1;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.UndeliveredElementException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a<E> implements qe3<E> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f23527c = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "onCloseHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final e31<E, k34> f23528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ty1 f23529b = new ty1();
    private volatile /* synthetic */ Object onCloseHandler = null;

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.a$a, reason: collision with other inner class name */
    public static final class C0701a<E> extends me3 {
        public final E d;

        public C0701a(E e) {
            this.d = e;
        }

        @Override // defpackage.me3
        public void P() {
        }

        @Override // defpackage.me3
        public Object Q() {
            return this.d;
        }

        @Override // defpackage.me3
        public void R(cy<?> cyVar) {
        }

        @Override // defpackage.me3
        public sr3 S(LockFreeLinkedListNode.c cVar) {
            sr3 sr3Var = nu.f24645a;
            if (cVar != null) {
                cVar.d();
            }
            return sr3Var;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        public String toString() {
            return "SendBuffered@" + n90.b(this) + '(' + this.d + ')';
        }
    }

    public static final class b extends LockFreeLinkedListNode.b {
        final /* synthetic */ a d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(LockFreeLinkedListNode lockFreeLinkedListNode, a aVar) {
            super(lockFreeLinkedListNode);
            this.d = aVar;
        }

        @Override // defpackage.wg
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Object i(LockFreeLinkedListNode lockFreeLinkedListNode) {
            if (this.d.z()) {
                return null;
            }
            return kotlinx.coroutines.internal.a.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(e31<? super E, k34> e31Var) {
        this.f23528a = e31Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean A() {
        return !(this.f23529b.F() instanceof p43) && z();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x005f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object E(E r4, defpackage.o40<? super defpackage.k34> r5) {
        /*
            r3 = this;
            o40 r0 = kotlin.coroutines.intrinsics.a.c(r5)
            mu r0 = defpackage.ou.b(r0)
        L8:
            boolean r1 = d(r3)
            if (r1 == 0) goto L57
            e31<E, k34> r1 = r3.f23528a
            if (r1 != 0) goto L18
            re3 r1 = new re3
            r1.<init>(r4, r0)
            goto L1f
        L18:
            se3 r1 = new se3
            e31<E, k34> r2 = r3.f23528a
            r1.<init>(r4, r0, r2)
        L1f:
            java.lang.Object r2 = r3.h(r1)
            if (r2 != 0) goto L29
            defpackage.ou.c(r0, r1)
            goto L78
        L29:
            boolean r1 = r2 instanceof defpackage.cy
            if (r1 == 0) goto L33
            cy r2 = (defpackage.cy) r2
            c(r3, r0, r4, r2)
            goto L78
        L33:
            sr3 r1 = defpackage.q.e
            if (r2 == r1) goto L57
            boolean r1 = r2 instanceof defpackage.o43
            if (r1 == 0) goto L3c
            goto L57
        L3c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r0 = "enqueueSend returned "
            r5.append(r0)
            r5.append(r2)
            java.lang.String r5 = r5.toString()
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L57:
            java.lang.Object r1 = r3.B(r4)
            sr3 r2 = defpackage.q.f25394b
            if (r1 != r2) goto L6b
            kotlin.Result$a r4 = kotlin.Result.Companion
            k34 r4 = defpackage.k34.f23233a
            java.lang.Object r4 = kotlin.Result.m788constructorimpl(r4)
            r0.resumeWith(r4)
            goto L78
        L6b:
            sr3 r2 = defpackage.q.f25395c
            if (r1 == r2) goto L8
            boolean r2 = r1 instanceof defpackage.cy
            if (r2 == 0) goto L8f
            cy r1 = (defpackage.cy) r1
            c(r3, r0, r4, r1)
        L78:
            java.lang.Object r4 = r0.x()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
            if (r4 != r0) goto L85
            defpackage.m90.c(r5)
        L85:
            java.lang.Object r5 = kotlin.coroutines.intrinsics.a.d()
            if (r4 != r5) goto L8c
            return r4
        L8c:
            k34 r4 = defpackage.k34.f23233a
            return r4
        L8f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r0 = "offerInternal returned "
            r5.append(r0)
            r5.append(r1)
            java.lang.String r5 = r5.toString()
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.a.E(java.lang.Object, o40):java.lang.Object");
    }

    private final int g() {
        ty1 ty1Var = this.f23529b;
        int i = 0;
        for (LockFreeLinkedListNode lockFreeLinkedListNodeF = (LockFreeLinkedListNode) ty1Var.E(); !pn1.a(lockFreeLinkedListNodeF, ty1Var); lockFreeLinkedListNodeF = lockFreeLinkedListNodeF.F()) {
            if (lockFreeLinkedListNodeF instanceof LockFreeLinkedListNode) {
                i++;
            }
        }
        return i;
    }

    private final String r() {
        String string;
        LockFreeLinkedListNode lockFreeLinkedListNodeF = this.f23529b.F();
        if (lockFreeLinkedListNodeF == this.f23529b) {
            return "EmptyQueue";
        }
        if (lockFreeLinkedListNodeF instanceof cy) {
            string = lockFreeLinkedListNodeF.toString();
        } else if (lockFreeLinkedListNodeF instanceof o43) {
            string = "ReceiveQueued";
        } else if (lockFreeLinkedListNodeF instanceof me3) {
            string = "SendQueued";
        } else {
            string = "UNEXPECTED:" + lockFreeLinkedListNodeF;
        }
        LockFreeLinkedListNode lockFreeLinkedListNodeG = this.f23529b.G();
        if (lockFreeLinkedListNodeG == lockFreeLinkedListNodeF) {
            return string;
        }
        String str = string + ",queueSize=" + g();
        if (!(lockFreeLinkedListNodeG instanceof cy)) {
            return str;
        }
        return str + ",closedForSend=" + lockFreeLinkedListNodeG;
    }

    private final void s(cy<?> cyVar) {
        Object objB = bl1.b(null, 1, null);
        while (true) {
            LockFreeLinkedListNode lockFreeLinkedListNodeG = cyVar.G();
            o43 o43Var = lockFreeLinkedListNodeG instanceof o43 ? (o43) lockFreeLinkedListNodeG : null;
            if (o43Var == null) {
                break;
            } else if (o43Var.K()) {
                objB = bl1.c(objB, o43Var);
            } else {
                o43Var.H();
            }
        }
        if (objB != null) {
            if (objB instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) objB;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    ((o43) arrayList.get(size)).R(cyVar);
                }
            } else {
                ((o43) objB).R(cyVar);
            }
        }
        C(cyVar);
    }

    private final Throwable v(cy<?> cyVar) {
        s(cyVar);
        return cyVar.X();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(o40<?> o40Var, E e, cy<?> cyVar) {
        UndeliveredElementException undeliveredElementExceptionD;
        s(cyVar);
        Throwable thX = cyVar.X();
        e31<E, k34> e31Var = this.f23528a;
        if (e31Var == null || (undeliveredElementExceptionD = OnUndeliveredElementKt.d(e31Var, e, null, 2, null)) == null) {
            Result.a aVar = Result.Companion;
            o40Var.resumeWith(Result.m788constructorimpl(p83.a(thX)));
        } else {
            qq0.a(undeliveredElementExceptionD, thX);
            Result.a aVar2 = Result.Companion;
            o40Var.resumeWith(Result.m788constructorimpl(p83.a(undeliveredElementExceptionD)));
        }
    }

    private final void x(Throwable th) {
        sr3 sr3Var;
        Object obj = this.onCloseHandler;
        if (obj == null || obj == (sr3Var = q.f) || !i0.a(f23527c, this, obj, sr3Var)) {
            return;
        }
        ((e31) s14.d(obj, 1)).invoke(th);
    }

    protected Object B(E e) {
        p43<E> p43VarF;
        do {
            p43VarF = F();
            if (p43VarF == null) {
                return q.f25395c;
            }
        } while (p43VarF.t(e, null) == null);
        p43VarF.i(e);
        return p43VarF.b();
    }

    protected void C(LockFreeLinkedListNode lockFreeLinkedListNode) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final p43<?> D(E e) {
        LockFreeLinkedListNode lockFreeLinkedListNodeG;
        ty1 ty1Var = this.f23529b;
        C0701a c0701a = new C0701a(e);
        do {
            lockFreeLinkedListNodeG = ty1Var.G();
            if (lockFreeLinkedListNodeG instanceof p43) {
                return (p43) lockFreeLinkedListNodeG;
            }
        } while (!lockFreeLinkedListNodeG.z(c0701a, ty1Var));
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000b, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.internal.LockFreeLinkedListNode] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected defpackage.p43<E> F() {
        /*
            r4 = this;
            ty1 r0 = r4.f23529b
        L2:
            java.lang.Object r1 = r0.E()
            kotlinx.coroutines.internal.LockFreeLinkedListNode r1 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r1
            r2 = 0
            if (r1 != r0) goto Ld
        Lb:
            r1 = r2
            goto L26
        Ld:
            boolean r3 = r1 instanceof defpackage.p43
            if (r3 != 0) goto L12
            goto Lb
        L12:
            r2 = r1
            p43 r2 = (defpackage.p43) r2
            boolean r2 = r2 instanceof defpackage.cy
            if (r2 == 0) goto L20
            boolean r2 = r1.J()
            if (r2 != 0) goto L20
            goto L26
        L20:
            kotlinx.coroutines.internal.LockFreeLinkedListNode r2 = r1.M()
            if (r2 != 0) goto L29
        L26:
            p43 r1 = (defpackage.p43) r1
            return r1
        L29:
            r2.I()
            goto L2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.a.F():p43");
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000b, code lost:
    
        r1 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final defpackage.me3 G() {
        /*
            r4 = this;
            ty1 r0 = r4.f23529b
        L2:
            java.lang.Object r1 = r0.E()
            kotlinx.coroutines.internal.LockFreeLinkedListNode r1 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r1
            r2 = 0
            if (r1 != r0) goto Ld
        Lb:
            r1 = r2
            goto L26
        Ld:
            boolean r3 = r1 instanceof defpackage.me3
            if (r3 != 0) goto L12
            goto Lb
        L12:
            r2 = r1
            me3 r2 = (defpackage.me3) r2
            boolean r2 = r2 instanceof defpackage.cy
            if (r2 == 0) goto L20
            boolean r2 = r1.J()
            if (r2 != 0) goto L20
            goto L26
        L20:
            kotlinx.coroutines.internal.LockFreeLinkedListNode r2 = r1.M()
            if (r2 != 0) goto L29
        L26:
            me3 r1 = (defpackage.me3) r1
            return r1
        L29:
            r2.I()
            goto L2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.a.G():me3");
    }

    @Override // defpackage.qe3
    public void a(e31<? super Throwable, k34> e31Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23527c;
        if (i0.a(atomicReferenceFieldUpdater, this, null, e31Var)) {
            cy<?> cyVarP = p();
            if (cyVarP == null || !i0.a(atomicReferenceFieldUpdater, this, e31Var, q.f)) {
                return;
            }
            e31Var.invoke(cyVarP.d);
            return;
        }
        Object obj = this.onCloseHandler;
        if (obj == q.f) {
            throw new IllegalStateException("Another handler was already registered and successfully invoked");
        }
        throw new IllegalStateException("Another handler was already registered: " + obj);
    }

    @Override // defpackage.qe3
    public final Object f(E e) {
        Object objB = B(e);
        if (objB == q.f25394b) {
            return bw.f2279b.c(k34.f23233a);
        }
        if (objB == q.f25395c) {
            cy<?> cyVarP = p();
            return cyVarP == null ? bw.f2279b.b() : bw.f2279b.a(v(cyVarP));
        }
        if (objB instanceof cy) {
            return bw.f2279b.a(v((cy) objB));
        }
        throw new IllegalStateException(("trySend returned " + objB).toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0034, code lost:
    
        if (r3 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0038, code lost:
    
        return defpackage.q.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0039, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected java.lang.Object h(defpackage.me3 r5) {
        /*
            r4 = this;
            boolean r0 = r4.y()
            if (r0 == 0) goto L18
            ty1 r0 = r4.f23529b
        L8:
            kotlinx.coroutines.internal.LockFreeLinkedListNode r1 = r0.G()
            boolean r2 = r1 instanceof defpackage.p43
            if (r2 == 0) goto L11
            return r1
        L11:
            boolean r1 = r1.z(r5, r0)
            if (r1 == 0) goto L8
            goto L39
        L18:
            ty1 r0 = r4.f23529b
            kotlinx.coroutines.channels.a$b r1 = new kotlinx.coroutines.channels.a$b
            r1.<init>(r5, r4)
        L1f:
            kotlinx.coroutines.internal.LockFreeLinkedListNode r2 = r0.G()
            boolean r3 = r2 instanceof defpackage.p43
            if (r3 == 0) goto L28
            return r2
        L28:
            int r2 = r2.O(r5, r0, r1)
            r3 = 1
            if (r2 == r3) goto L34
            r3 = 2
            if (r2 == r3) goto L33
            goto L1f
        L33:
            r3 = 0
        L34:
            if (r3 != 0) goto L39
            sr3 r5 = defpackage.q.e
            return r5
        L39:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.a.h(me3):java.lang.Object");
    }

    protected String l() {
        return "";
    }

    @Override // defpackage.qe3
    public final Object m(E e, o40<? super k34> o40Var) {
        if (B(e) == q.f25394b) {
            return k34.f23233a;
        }
        Object objE = E(e, o40Var);
        return objE == kotlin.coroutines.intrinsics.b.d() ? objE : k34.f23233a;
    }

    @Override // defpackage.qe3
    public boolean n(Throwable th) {
        boolean z;
        cy<?> cyVar = new cy<>(th);
        LockFreeLinkedListNode lockFreeLinkedListNode = this.f23529b;
        while (true) {
            LockFreeLinkedListNode lockFreeLinkedListNodeG = lockFreeLinkedListNode.G();
            z = true;
            if (!(!(lockFreeLinkedListNodeG instanceof cy))) {
                z = false;
                break;
            }
            if (lockFreeLinkedListNodeG.z(cyVar, lockFreeLinkedListNode)) {
                break;
            }
        }
        if (!z) {
            cyVar = (cy) this.f23529b.G();
        }
        s(cyVar);
        if (z) {
            x(th);
        }
        return z;
    }

    protected final cy<?> o() {
        LockFreeLinkedListNode lockFreeLinkedListNodeF = this.f23529b.F();
        cy<?> cyVar = lockFreeLinkedListNodeF instanceof cy ? (cy) lockFreeLinkedListNodeF : null;
        if (cyVar == null) {
            return null;
        }
        s(cyVar);
        return cyVar;
    }

    protected final cy<?> p() {
        LockFreeLinkedListNode lockFreeLinkedListNodeG = this.f23529b.G();
        cy<?> cyVar = lockFreeLinkedListNodeG instanceof cy ? (cy) lockFreeLinkedListNodeG : null;
        if (cyVar == null) {
            return null;
        }
        s(cyVar);
        return cyVar;
    }

    protected final ty1 q() {
        return this.f23529b;
    }

    public String toString() {
        return n90.a(this) + '@' + n90.b(this) + '{' + r() + '}' + l();
    }

    @Override // defpackage.qe3
    public final boolean u() {
        return p() != null;
    }

    protected abstract boolean y();

    protected abstract boolean z();
}
