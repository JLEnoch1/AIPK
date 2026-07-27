package kotlinx.coroutines.channels;

import defpackage.bl1;
import defpackage.bw;
import defpackage.cy;
import defpackage.e31;
import defpackage.i0;
import defpackage.k34;
import defpackage.m90;
import defpackage.me3;
import defpackage.mu;
import defpackage.n90;
import defpackage.nu;
import defpackage.o40;
import defpackage.o43;
import defpackage.ou;
import defpackage.p43;
import defpackage.p83;
import defpackage.pn1;
import defpackage.q;
import defpackage.qe3;
import defpackage.qq0;
import defpackage.re3;
import defpackage.s14;
import defpackage.se3;
import defpackage.sr3;
import defpackage.ty1;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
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
    */
    private final Object E(E e, o40<? super k34> o40Var) {
        Object objB;
        mu muVarB = ou.b(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var));
        while (true) {
            if (A()) {
                me3 re3Var = this.f23528a == null ? new re3(e, muVarB) : new se3(e, muVarB, this.f23528a);
                Object objH = h(re3Var);
                if (objH == null) {
                    ou.c(muVarB, re3Var);
                    break;
                }
                if (objH instanceof cy) {
                    w(muVarB, e, (cy) objH);
                    break;
                }
                if (objH != q.e && !(objH instanceof o43)) {
                    throw new IllegalStateException(("enqueueSend returned " + objH).toString());
                }
                objB = B(e);
                if (objB != q.f25394b) {
                }
            } else {
                objB = B(e);
                if (objB != q.f25394b) {
                    Result.a aVar = Result.Companion;
                    muVarB.resumeWith(Result.m788constructorimpl(k34.f23233a));
                    break;
                }
                if (objB != q.f25395c) {
                    if (!(objB instanceof cy)) {
                        throw new IllegalStateException(("offerInternal returned " + objB).toString());
                    }
                    w(muVarB, e, (cy) objB);
                }
            }
        }
        Object objX = muVarB.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX == kotlin.coroutines.intrinsics.b.d() ? objX : k34.f23233a;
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
    */
    protected p43<E> F() {
        ?? r1;
        LockFreeLinkedListNode lockFreeLinkedListNodeM;
        ty1 ty1Var = this.f23529b;
        while (true) {
            r1 = (LockFreeLinkedListNode) ty1Var.E();
            if (r1 == ty1Var || !(r1 instanceof p43)) {
                break;
            }
            if (((((p43) r1) instanceof cy) && !r1.J()) || (lockFreeLinkedListNodeM = r1.M()) == null) {
                break;
            }
            lockFreeLinkedListNodeM.I();
        }
        return (p43) r1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000b, code lost:
    
        r1 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final me3 G() {
        LockFreeLinkedListNode lockFreeLinkedListNode;
        LockFreeLinkedListNode lockFreeLinkedListNodeM;
        ty1 ty1Var = this.f23529b;
        while (true) {
            lockFreeLinkedListNode = (LockFreeLinkedListNode) ty1Var.E();
            if (lockFreeLinkedListNode == ty1Var || !(lockFreeLinkedListNode instanceof me3)) {
                break;
            }
            if (((((me3) lockFreeLinkedListNode) instanceof cy) && !lockFreeLinkedListNode.J()) || (lockFreeLinkedListNodeM = lockFreeLinkedListNode.M()) == null) {
                break;
            }
            lockFreeLinkedListNodeM.I();
        }
        return (me3) lockFreeLinkedListNode;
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
    */
    protected Object h(me3 me3Var) {
        LockFreeLinkedListNode lockFreeLinkedListNodeG;
        if (!y()) {
            LockFreeLinkedListNode lockFreeLinkedListNode = this.f23529b;
            b bVar = new b(me3Var, this);
            while (true) {
                LockFreeLinkedListNode lockFreeLinkedListNodeG2 = lockFreeLinkedListNode.G();
                if (!(lockFreeLinkedListNodeG2 instanceof p43)) {
                    int iO = lockFreeLinkedListNodeG2.O(me3Var, lockFreeLinkedListNode, bVar);
                    boolean z = true;
                    if (iO != 1) {
                        if (iO == 2) {
                            z = false;
                            break;
                        }
                    } else {
                        break;
                    }
                } else {
                    return lockFreeLinkedListNodeG2;
                }
            }
        } else {
            LockFreeLinkedListNode lockFreeLinkedListNode2 = this.f23529b;
            do {
                lockFreeLinkedListNodeG = lockFreeLinkedListNode2.G();
                if (lockFreeLinkedListNodeG instanceof p43) {
                    return lockFreeLinkedListNodeG;
                }
            } while (!lockFreeLinkedListNodeG.z(me3Var, lockFreeLinkedListNode2));
            return null;
        }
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
