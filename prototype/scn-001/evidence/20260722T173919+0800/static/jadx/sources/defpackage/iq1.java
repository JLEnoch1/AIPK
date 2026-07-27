package defpackage;

import defpackage.wp1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CompletionHandlerException;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;

/* JADX INFO: loaded from: classes5.dex */
public class iq1 implements wp1, pw, aq2, ge3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f22833a = AtomicReferenceFieldUpdater.newUpdater(iq1.class, Object.class, "_state");
    private volatile /* synthetic */ Object _parentHandle;
    private volatile /* synthetic */ Object _state;

    private static final class a extends hq1 {
        private final iq1 e;
        private final b f;
        private final ow g;
        private final Object h;

        public a(iq1 iq1Var, b bVar, ow owVar, Object obj) {
            this.e = iq1Var;
            this.f = bVar;
            this.g = owVar;
            this.h = obj;
        }

        @Override // defpackage.o00
        public void P(Throwable th) {
            this.e.Q(this.f, this.g, this.h);
        }

        @Override // defpackage.e31
        public /* bridge */ /* synthetic */ k34 invoke(Throwable th) {
            P(th);
            return k34.f23233a;
        }
    }

    private static final class b implements qk1 {
        private volatile /* synthetic */ Object _exceptionsHolder = null;
        private volatile /* synthetic */ int _isCompleting;
        private volatile /* synthetic */ Object _rootCause;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final of2 f22834a;

        public b(of2 of2Var, boolean z, Throwable th) {
            this.f22834a = of2Var;
            this._isCompleting = z ? 1 : 0;
            this._rootCause = th;
        }

        private final ArrayList<Throwable> b() {
            return new ArrayList<>(4);
        }

        private final Object c() {
            return this._exceptionsHolder;
        }

        private final void k(Object obj) {
            this._exceptionsHolder = obj;
        }

        public final void a(Throwable th) {
            Throwable thD = d();
            if (thD == null) {
                l(th);
                return;
            }
            if (th == thD) {
                return;
            }
            Object objC = c();
            if (objC == null) {
                k(th);
                return;
            }
            if (objC instanceof Throwable) {
                if (th == objC) {
                    return;
                }
                ArrayList<Throwable> arrayListB = b();
                arrayListB.add(objC);
                arrayListB.add(th);
                k(arrayListB);
                return;
            }
            if (objC instanceof ArrayList) {
                ((ArrayList) objC).add(th);
                return;
            }
            throw new IllegalStateException(("State is " + objC).toString());
        }

        public final Throwable d() {
            return (Throwable) this._rootCause;
        }

        @Override // defpackage.qk1
        public of2 e() {
            return this.f22834a;
        }

        public final boolean f() {
            return d() != null;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
        public final boolean g() {
            return this._isCompleting;
        }

        public final boolean h() {
            return c() == jq1.e;
        }

        public final List<Throwable> i(Throwable th) {
            ArrayList<Throwable> arrayListB;
            Object objC = c();
            if (objC == null) {
                arrayListB = b();
            } else if (objC instanceof Throwable) {
                ArrayList<Throwable> arrayListB2 = b();
                arrayListB2.add(objC);
                arrayListB = arrayListB2;
            } else {
                if (!(objC instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + objC).toString());
                }
                arrayListB = (ArrayList) objC;
            }
            Throwable thD = d();
            if (thD != null) {
                arrayListB.add(0, thD);
            }
            if (th != null && !pn1.a(th, thD)) {
                arrayListB.add(th);
            }
            k(jq1.e);
            return arrayListB;
        }

        @Override // defpackage.qk1
        public boolean isActive() {
            return d() == null;
        }

        public final void j(boolean z) {
            this._isCompleting = z ? 1 : 0;
        }

        public final void l(Throwable th) {
            this._rootCause = th;
        }

        public String toString() {
            return "Finishing[cancelling=" + f() + ", completing=" + g() + ", rootCause=" + d() + ", exceptions=" + c() + ", list=" + e() + ']';
        }
    }

    public static final class c extends LockFreeLinkedListNode.b {
        final /* synthetic */ iq1 d;
        final /* synthetic */ Object e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(LockFreeLinkedListNode lockFreeLinkedListNode, iq1 iq1Var, Object obj) {
            super(lockFreeLinkedListNode);
            this.d = iq1Var;
            this.e = obj;
        }

        @Override // defpackage.wg
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Object i(LockFreeLinkedListNode lockFreeLinkedListNode) {
            if (this.d.a0() == this.e) {
                return null;
            }
            return kotlinx.coroutines.internal.a.a();
        }
    }

    public iq1(boolean z) {
        this._state = z ? jq1.g : jq1.f;
        this._parentHandle = null;
    }

    private final boolean A0(qk1 qk1Var, Object obj) throws Throwable {
        if (!i0.a(f22833a, this, qk1Var, jq1.g(obj))) {
            return false;
        }
        o0(null);
        p0(obj);
        P(qk1Var, obj);
        return true;
    }

    private final void B(Throwable th, List<? extends Throwable> list) {
        if (list.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        for (Throwable th2 : list) {
            if (th2 != th && th2 != th && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                qq0.a(th, th2);
            }
        }
    }

    private final boolean B0(qk1 qk1Var, Throwable th) throws Throwable {
        of2 of2VarY = Y(qk1Var);
        if (of2VarY == null) {
            return false;
        }
        if (!i0.a(f22833a, this, qk1Var, new b(of2VarY, false, th))) {
            return false;
        }
        m0(of2VarY, th);
        return true;
    }

    private final Object C0(Object obj, Object obj2) {
        return !(obj instanceof qk1) ? jq1.f23144a : ((!(obj instanceof yn0) && !(obj instanceof hq1)) || (obj instanceof ow) || (obj2 instanceof m00)) ? D0((qk1) obj, obj2) : A0((qk1) obj, obj2) ? obj2 : jq1.f23146c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    private final Object D0(qk1 qk1Var, Object obj) throws Throwable {
        of2 of2VarY = Y(qk1Var);
        if (of2VarY == null) {
            return jq1.f23146c;
        }
        b bVar = qk1Var instanceof b ? (b) qk1Var : null;
        if (bVar == null) {
            bVar = new b(of2VarY, false, null);
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        synchronized (bVar) {
            if (bVar.g()) {
                return jq1.f23144a;
            }
            bVar.j(true);
            if (bVar != qk1Var && !i0.a(f22833a, this, qk1Var, bVar)) {
                return jq1.f23146c;
            }
            boolean zF = bVar.f();
            m00 m00Var = obj instanceof m00 ? (m00) obj : null;
            if (m00Var != null) {
                bVar.a(m00Var.f24064a);
            }
            ?? D = Boolean.valueOf(zF ? false : true).booleanValue() ? bVar.d() : 0;
            ref$ObjectRef.element = D;
            k34 k34Var = k34.f23233a;
            if (D != 0) {
                m0(of2VarY, D);
            }
            ow owVarT = T(qk1Var);
            return (owVarT == null || !E0(bVar, owVarT, obj)) ? S(bVar, obj) : jq1.f23145b;
        }
    }

    private final boolean E0(b bVar, ow owVar, Object obj) {
        while (wp1.a.d(owVar.e, false, false, new a(this, bVar, owVar, obj), 1, null) == qf2.f25541a) {
            owVar = l0(owVar);
            if (owVar == null) {
                return false;
            }
        }
        return true;
    }

    private final Object L(Object obj) {
        Object objC0;
        do {
            Object objA0 = a0();
            if (!(objA0 instanceof qk1) || ((objA0 instanceof b) && ((b) objA0).g())) {
                return jq1.f23144a;
            }
            objC0 = C0(objA0, new m00(R(obj), false, 2, null));
        } while (objC0 == jq1.f23146c);
        return objC0;
    }

    private final boolean M(Throwable th) {
        if (e0()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        nw nwVarZ = Z();
        return (nwVarZ == null || nwVarZ == qf2.f25541a) ? z : nwVarZ.d(th) || z;
    }

    private final void P(qk1 qk1Var, Object obj) throws Throwable {
        nw nwVarZ = Z();
        if (nwVarZ != null) {
            nwVarZ.dispose();
            u0(qf2.f25541a);
        }
        m00 m00Var = obj instanceof m00 ? (m00) obj : null;
        Throwable th = m00Var != null ? m00Var.f24064a : null;
        if (!(qk1Var instanceof hq1)) {
            of2 of2VarE = qk1Var.e();
            if (of2VarE != null) {
                n0(of2VarE, th);
                return;
            }
            return;
        }
        try {
            ((hq1) qk1Var).P(th);
        } catch (Throwable th2) {
            c0(new CompletionHandlerException("Exception in completion handler " + qk1Var + " for " + this, th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q(b bVar, ow owVar, Object obj) {
        ow owVarL0 = l0(owVar);
        if (owVarL0 == null || !E0(bVar, owVarL0, obj)) {
            C(S(bVar, obj));
        }
    }

    private final Throwable R(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new JobCancellationException(N(), null, this) : th;
        }
        if (obj != null) {
            return ((aq2) obj).A();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
    }

    private final Object S(b bVar, Object obj) throws Throwable {
        boolean zF;
        Throwable thV;
        m00 m00Var = obj instanceof m00 ? (m00) obj : null;
        Throwable th = m00Var != null ? m00Var.f24064a : null;
        synchronized (bVar) {
            zF = bVar.f();
            List<Throwable> listI = bVar.i(th);
            thV = V(bVar, listI);
            if (thV != null) {
                B(thV, listI);
            }
        }
        if (thV != null && thV != th) {
            obj = new m00(thV, false, 2, null);
        }
        if (thV != null) {
            if (M(thV) || b0(thV)) {
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
                }
                ((m00) obj).b();
            }
        }
        if (!zF) {
            o0(thV);
        }
        p0(obj);
        i0.a(f22833a, this, bVar, jq1.g(obj));
        P(bVar, obj);
        return obj;
    }

    private final ow T(qk1 qk1Var) {
        ow owVar = qk1Var instanceof ow ? (ow) qk1Var : null;
        if (owVar != null) {
            return owVar;
        }
        of2 of2VarE = qk1Var.e();
        if (of2VarE != null) {
            return l0(of2VarE);
        }
        return null;
    }

    private final Throwable U(Object obj) {
        m00 m00Var = obj instanceof m00 ? (m00) obj : null;
        if (m00Var != null) {
            return m00Var.f24064a;
        }
        return null;
    }

    private final Throwable V(b bVar, List<? extends Throwable> list) {
        Object next;
        Object obj = null;
        if (list.isEmpty()) {
            if (bVar.f()) {
                return new JobCancellationException(N(), null, this);
            }
            return null;
        }
        List<? extends Throwable> list2 = list;
        Iterator<T> it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!(((Throwable) next) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = list.get(0);
        if (th2 instanceof TimeoutCancellationException) {
            Iterator<T> it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                Throwable th3 = (Throwable) next2;
                if (th3 != th2 && (th3 instanceof TimeoutCancellationException)) {
                    obj = next2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    private final of2 Y(qk1 qk1Var) {
        of2 of2VarE = qk1Var.e();
        if (of2VarE != null) {
            return of2VarE;
        }
        if (qk1Var instanceof yn0) {
            return new of2();
        }
        if (qk1Var instanceof hq1) {
            s0((hq1) qk1Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + qk1Var).toString());
    }

    private final boolean f0() {
        Object objA0;
        do {
            objA0 = a0();
            if (!(objA0 instanceof qk1)) {
                return false;
            }
        } while (v0(objA0) < 0);
        return true;
    }

    private final Object g0(o40<? super k34> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        ou.a(muVar, D(new s83(muVar)));
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX == kotlin.coroutines.intrinsics.b.d() ? objX : k34.f23233a;
    }

    private final Object h0(Object obj) throws Throwable {
        Throwable thR = null;
        while (true) {
            Object objA0 = a0();
            if (objA0 instanceof b) {
                synchronized (objA0) {
                    if (((b) objA0).h()) {
                        return jq1.d;
                    }
                    boolean zF = ((b) objA0).f();
                    if (obj != null || !zF) {
                        if (thR == null) {
                            thR = R(obj);
                        }
                        ((b) objA0).a(thR);
                    }
                    Throwable thD = zF ^ true ? ((b) objA0).d() : null;
                    if (thD != null) {
                        m0(((b) objA0).e(), thD);
                    }
                    return jq1.f23144a;
                }
            }
            if (!(objA0 instanceof qk1)) {
                return jq1.d;
            }
            if (thR == null) {
                thR = R(obj);
            }
            qk1 qk1Var = (qk1) objA0;
            if (!qk1Var.isActive()) {
                Object objC0 = C0(objA0, new m00(thR, false, 2, null));
                if (objC0 == jq1.f23144a) {
                    throw new IllegalStateException(("Cannot happen in " + objA0).toString());
                }
                if (objC0 != jq1.f23146c) {
                    return objC0;
                }
            } else if (B0(qk1Var, thR)) {
                return jq1.f23144a;
            }
        }
    }

    private final hq1 j0(e31<? super Throwable, k34> e31Var, boolean z) {
        hq1 vn1Var;
        if (z) {
            vn1Var = e31Var instanceof xp1 ? (xp1) e31Var : null;
            if (vn1Var == null) {
                vn1Var = new un1(e31Var);
            }
        } else {
            vn1Var = e31Var instanceof hq1 ? (hq1) e31Var : null;
            if (vn1Var == null) {
                vn1Var = new vn1(e31Var);
            }
        }
        vn1Var.R(this);
        return vn1Var;
    }

    private final ow l0(LockFreeLinkedListNode lockFreeLinkedListNode) {
        while (lockFreeLinkedListNode.J()) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.G();
        }
        while (true) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.F();
            if (!lockFreeLinkedListNode.J()) {
                if (lockFreeLinkedListNode instanceof ow) {
                    return (ow) lockFreeLinkedListNode;
                }
                if (lockFreeLinkedListNode instanceof of2) {
                    return null;
                }
            }
        }
    }

    private final void m0(of2 of2Var, Throwable th) throws Throwable {
        o0(th);
        CompletionHandlerException completionHandlerException = null;
        for (LockFreeLinkedListNode lockFreeLinkedListNodeF = (LockFreeLinkedListNode) of2Var.E(); !pn1.a(lockFreeLinkedListNodeF, of2Var); lockFreeLinkedListNodeF = lockFreeLinkedListNodeF.F()) {
            if (lockFreeLinkedListNodeF instanceof xp1) {
                hq1 hq1Var = (hq1) lockFreeLinkedListNodeF;
                try {
                    hq1Var.P(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        qq0.a(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + hq1Var + " for " + this, th2);
                        k34 k34Var = k34.f23233a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            c0(completionHandlerException);
        }
        M(th);
    }

    private final void n0(of2 of2Var, Throwable th) throws Throwable {
        CompletionHandlerException completionHandlerException = null;
        for (LockFreeLinkedListNode lockFreeLinkedListNodeF = (LockFreeLinkedListNode) of2Var.E(); !pn1.a(lockFreeLinkedListNodeF, of2Var); lockFreeLinkedListNodeF = lockFreeLinkedListNodeF.F()) {
            if (lockFreeLinkedListNodeF instanceof hq1) {
                hq1 hq1Var = (hq1) lockFreeLinkedListNodeF;
                try {
                    hq1Var.P(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        qq0.a(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + hq1Var + " for " + this, th2);
                        k34 k34Var = k34.f23233a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            c0(completionHandlerException);
        }
    }

    private final void r0(yn0 yn0Var) {
        of2 of2Var = new of2();
        Object nk1Var = of2Var;
        if (!yn0Var.isActive()) {
            nk1Var = new nk1(of2Var);
        }
        i0.a(f22833a, this, yn0Var, nk1Var);
    }

    private final void s0(hq1 hq1Var) {
        hq1Var.A(new of2());
        i0.a(f22833a, this, hq1Var, hq1Var.F());
    }

    private final int v0(Object obj) {
        if (obj instanceof yn0) {
            if (((yn0) obj).isActive()) {
                return 0;
            }
            if (!i0.a(f22833a, this, obj, jq1.g)) {
                return -1;
            }
            q0();
            return 1;
        }
        if (!(obj instanceof nk1)) {
            return 0;
        }
        if (!i0.a(f22833a, this, obj, ((nk1) obj).e())) {
            return -1;
        }
        q0();
        return 1;
    }

    private final String w0(Object obj) {
        if (!(obj instanceof b)) {
            return obj instanceof qk1 ? ((qk1) obj).isActive() ? "Active" : "New" : obj instanceof m00 ? "Cancelled" : "Completed";
        }
        b bVar = (b) obj;
        return bVar.f() ? "Cancelling" : bVar.g() ? "Completing" : "Active";
    }

    public static /* synthetic */ CancellationException y0(iq1 iq1Var, Throwable th, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return iq1Var.x0(th, str);
    }

    private final boolean z(Object obj, of2 of2Var, hq1 hq1Var) {
        int iO;
        c cVar = new c(hq1Var, this, obj);
        do {
            iO = of2Var.G().O(hq1Var, of2Var, cVar);
            if (iO == 1) {
                return true;
            }
        } while (iO != 2);
        return false;
    }

    @Override // defpackage.aq2
    public CancellationException A() {
        Throwable thD;
        Object objA0 = a0();
        if (objA0 instanceof b) {
            thD = ((b) objA0).d();
        } else if (objA0 instanceof m00) {
            thD = ((m00) objA0).f24064a;
        } else {
            if (objA0 instanceof qk1) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objA0).toString());
            }
            thD = null;
        }
        CancellationException cancellationException = thD instanceof CancellationException ? (CancellationException) thD : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        return new JobCancellationException("Parent job is " + w0(objA0), thD, this);
    }

    protected void C(Object obj) {
    }

    @Override // defpackage.wp1
    public final zj0 D(e31<? super Throwable, k34> e31Var) {
        return E(false, true, e31Var);
    }

    @Override // defpackage.wp1
    public final zj0 E(boolean z, boolean z2, e31<? super Throwable, k34> e31Var) {
        hq1 hq1VarJ0 = j0(e31Var, z);
        while (true) {
            Object objA0 = a0();
            if (objA0 instanceof yn0) {
                yn0 yn0Var = (yn0) objA0;
                if (!yn0Var.isActive()) {
                    r0(yn0Var);
                } else if (i0.a(f22833a, this, objA0, hq1VarJ0)) {
                    return hq1VarJ0;
                }
            } else {
                if (!(objA0 instanceof qk1)) {
                    if (z2) {
                        m00 m00Var = objA0 instanceof m00 ? (m00) objA0 : null;
                        e31Var.invoke(m00Var != null ? m00Var.f24064a : null);
                    }
                    return qf2.f25541a;
                }
                of2 of2VarE = ((qk1) objA0).e();
                if (of2VarE != null) {
                    zj0 zj0Var = qf2.f25541a;
                    if (z && (objA0 instanceof b)) {
                        synchronized (objA0) {
                            thD = ((b) objA0).d();
                            if (thD == null || ((e31Var instanceof ow) && !((b) objA0).g())) {
                                if (z(objA0, of2VarE, hq1VarJ0)) {
                                    if (thD == null) {
                                        return hq1VarJ0;
                                    }
                                    zj0Var = hq1VarJ0;
                                }
                            }
                            k34 k34Var = k34.f23233a;
                        }
                    }
                    if (thD != null) {
                        if (z2) {
                            e31Var.invoke(thD);
                        }
                        return zj0Var;
                    }
                    if (z(objA0, of2VarE, hq1VarJ0)) {
                        return hq1VarJ0;
                    }
                } else {
                    if (objA0 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    }
                    s0((hq1) objA0);
                }
            }
        }
    }

    @Override // defpackage.pw
    public final void F(aq2 aq2Var) throws Throwable {
        J(aq2Var);
    }

    public final boolean G(Throwable th) {
        return J(th);
    }

    @Override // defpackage.wp1
    public final nw H(pw pwVar) {
        return (nw) wp1.a.d(this, true, false, new ow(pwVar), 2, null);
    }

    public final boolean J(Object obj) throws Throwable {
        Object objH0 = jq1.f23144a;
        if (X() && (objH0 = L(obj)) == jq1.f23145b) {
            return true;
        }
        if (objH0 == jq1.f23144a) {
            objH0 = h0(obj);
        }
        if (objH0 == jq1.f23144a || objH0 == jq1.f23145b) {
            return true;
        }
        if (objH0 == jq1.d) {
            return false;
        }
        C(objH0);
        return true;
    }

    public void K(Throwable th) throws Throwable {
        J(th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String N() {
        return "Job was cancelled";
    }

    public boolean O(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return J(th) && W();
    }

    public boolean W() {
        return true;
    }

    public boolean X() {
        return false;
    }

    public final nw Z() {
        return (nw) this._parentHandle;
    }

    public final Object a0() {
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof gn2)) {
                return obj;
            }
            ((gn2) obj).c(this);
        }
    }

    @Override // defpackage.wp1
    public void b(CancellationException cancellationException) throws Throwable {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(N(), null, this);
        }
        K(cancellationException);
    }

    protected boolean b0(Throwable th) {
        return false;
    }

    public void c0(Throwable th) throws Throwable {
        throw th;
    }

    protected final void d0(wp1 wp1Var) {
        if (wp1Var == null) {
            u0(qf2.f25541a);
            return;
        }
        wp1Var.start();
        nw nwVarH = wp1Var.H(this);
        u0(nwVarH);
        if (isCompleted()) {
            nwVarH.dispose();
            u0(qf2.f25541a);
        }
    }

    protected boolean e0() {
        return false;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <R> R fold(R r, s31<? super R, ? super CoroutineContext.a, ? extends R> s31Var) {
        return (R) wp1.a.b(this, r, s31Var);
    }

    @Override // defpackage.wp1
    public final Object g(o40<? super k34> o40Var) {
        if (f0()) {
            Object objG0 = g0(o40Var);
            return objG0 == kotlin.coroutines.intrinsics.b.d() ? objG0 : k34.f23233a;
        }
        eq1.h(o40Var.getContext());
        return k34.f23233a;
    }

    @Override // kotlin.coroutines.CoroutineContext.a, kotlin.coroutines.CoroutineContext
    public <E extends CoroutineContext.a> E get(CoroutineContext.b<E> bVar) {
        return (E) wp1.a.c(this, bVar);
    }

    @Override // kotlin.coroutines.CoroutineContext.a
    public final CoroutineContext.b<?> getKey() {
        return wp1.e0;
    }

    public final Object i0(Object obj) {
        Object objC0;
        do {
            objC0 = C0(a0(), obj);
            if (objC0 == jq1.f23144a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, U(obj));
            }
        } while (objC0 == jq1.f23146c);
        return objC0;
    }

    @Override // defpackage.wp1
    public boolean isActive() {
        Object objA0 = a0();
        return (objA0 instanceof qk1) && ((qk1) objA0).isActive();
    }

    @Override // defpackage.wp1
    public final boolean isCancelled() {
        Object objA0 = a0();
        return (objA0 instanceof m00) || ((objA0 instanceof b) && ((b) objA0).f());
    }

    @Override // defpackage.wp1
    public final boolean isCompleted() {
        return !(a0() instanceof qk1);
    }

    public String k0() {
        return n90.a(this);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.b<?> bVar) {
        return wp1.a.e(this, bVar);
    }

    protected void o0(Throwable th) {
    }

    protected void p0(Object obj) {
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return wp1.a.f(this, coroutineContext);
    }

    @Override // defpackage.wp1
    public final CancellationException q() {
        Object objA0 = a0();
        if (!(objA0 instanceof b)) {
            if (objA0 instanceof qk1) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (objA0 instanceof m00) {
                return y0(this, ((m00) objA0).f24064a, null, 1, null);
            }
            return new JobCancellationException(n90.a(this) + " has completed normally", null, this);
        }
        Throwable thD = ((b) objA0).d();
        if (thD != null) {
            CancellationException cancellationExceptionX0 = x0(thD, n90.a(this) + " is cancelling");
            if (cancellationExceptionX0 != null) {
                return cancellationExceptionX0;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    protected void q0() {
    }

    @Override // defpackage.wp1
    public final boolean start() {
        int iV0;
        do {
            iV0 = v0(a0());
            if (iV0 == 0) {
                return false;
            }
        } while (iV0 != 1);
        return true;
    }

    public final void t0(hq1 hq1Var) {
        Object objA0;
        do {
            objA0 = a0();
            if (!(objA0 instanceof hq1)) {
                if (!(objA0 instanceof qk1) || ((qk1) objA0).e() == null) {
                    return;
                }
                hq1Var.K();
                return;
            }
            if (objA0 != hq1Var) {
                return;
            }
        } while (!i0.a(f22833a, this, objA0, jq1.g));
    }

    public String toString() {
        return z0() + '@' + n90.b(this);
    }

    public final void u0(nw nwVar) {
        this._parentHandle = nwVar;
    }

    protected final CancellationException x0(Throwable th, String str) {
        CancellationException jobCancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        if (jobCancellationException == null) {
            if (str == null) {
                str = N();
            }
            jobCancellationException = new JobCancellationException(str, th, this);
        }
        return jobCancellationException;
    }

    public final String z0() {
        return k0() + '{' + w0(a0()) + '}';
    }
}
