package kotlinx.coroutines.channels;

import defpackage.bl1;
import defpackage.bw;
import defpackage.cy;
import defpackage.e31;
import defpackage.h34;
import defpackage.he3;
import defpackage.je3;
import defpackage.k34;
import defpackage.ke3;
import defpackage.lu;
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
import defpackage.pu;
import defpackage.q;
import defpackage.ql;
import defpackage.rp;
import defpackage.s31;
import defpackage.sr3;
import defpackage.to3;
import defpackage.ty1;
import defpackage.uy1;
import defpackage.vg;
import defpackage.vv;
import defpackage.zj0;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractChannel<E> extends kotlinx.coroutines.channels.a<E> implements vv<E> {

    private static final class a<E> implements ChannelIterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractChannel<E> f23520a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f23521b = q.d;

        public a(AbstractChannel<E> abstractChannel) {
            this.f23520a = abstractChannel;
        }

        private final boolean b(Object obj) throws Throwable {
            if (!(obj instanceof cy)) {
                return true;
            }
            cy cyVar = (cy) obj;
            if (cyVar.d == null) {
                return false;
            }
            throw to3.a(cyVar.W());
        }

        private final Object c(o40<? super Boolean> o40Var) {
            mu muVarB = ou.b(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var));
            d dVar = new d(this, muVarB);
            while (true) {
                if (this.f23520a.M(dVar)) {
                    this.f23520a.b0(muVarB, dVar);
                    break;
                }
                Object objX = this.f23520a.X();
                setResult(objX);
                if (objX instanceof cy) {
                    cy cyVar = (cy) objX;
                    if (cyVar.d == null) {
                        Result.a aVar = Result.Companion;
                        muVarB.resumeWith(Result.m788constructorimpl(rp.a(false)));
                    } else {
                        Result.a aVar2 = Result.Companion;
                        muVarB.resumeWith(Result.m788constructorimpl(p83.a(cyVar.W())));
                    }
                } else if (objX != q.d) {
                    Boolean boolA = rp.a(true);
                    e31<E, k34> e31Var = this.f23520a.f23528a;
                    muVarB.o(boolA, e31Var != null ? OnUndeliveredElementKt.a(e31Var, objX, muVarB.getContext()) : null);
                }
            }
            Object objX2 = muVarB.x();
            if (objX2 == kotlin.coroutines.intrinsics.b.d()) {
                m90.c(o40Var);
            }
            return objX2;
        }

        @Override // kotlinx.coroutines.channels.ChannelIterator
        public Object a(o40<? super Boolean> o40Var) {
            Object obj = this.f23521b;
            sr3 sr3Var = q.d;
            if (obj != sr3Var) {
                return rp.a(b(obj));
            }
            Object objX = this.f23520a.X();
            this.f23521b = objX;
            return objX != sr3Var ? rp.a(b(objX)) : c(o40Var);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlinx.coroutines.channels.ChannelIterator
        public E next() throws Throwable {
            E e = (E) this.f23521b;
            if (e instanceof cy) {
                throw to3.a(((cy) e).W());
            }
            sr3 sr3Var = q.d;
            if (e == sr3Var) {
                throw new IllegalStateException("'hasNext' should be called prior to 'next' invocation");
            }
            this.f23521b = sr3Var;
            return e;
        }

        public final void setResult(Object obj) {
            this.f23521b = obj;
        }
    }

    private static class b<E> extends o43<E> {
        public final lu<Object> d;
        public final int e;

        public b(lu<Object> luVar, int i) {
            this.d = luVar;
            this.e = i;
        }

        @Override // defpackage.o43
        public void R(cy<?> cyVar) {
            if (this.e == 1) {
                this.d.resumeWith(Result.m788constructorimpl(bw.b(bw.f2279b.a(cyVar.d))));
                return;
            }
            lu<Object> luVar = this.d;
            Result.a aVar = Result.Companion;
            luVar.resumeWith(Result.m788constructorimpl(p83.a(cyVar.W())));
        }

        public final Object S(E e) {
            return this.e == 1 ? bw.b(bw.f2279b.c(e)) : e;
        }

        @Override // defpackage.p43
        public void i(E e) {
            this.d.v(nu.f24645a);
        }

        @Override // defpackage.p43
        public sr3 t(E e, LockFreeLinkedListNode.c cVar) {
            if (this.d.s(S(e), cVar != null ? cVar.f23653c : null, Q(e)) == null) {
                return null;
            }
            if (cVar != null) {
                cVar.d();
            }
            return nu.f24645a;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        public String toString() {
            return "ReceiveElement@" + n90.b(this) + "[receiveMode=" + this.e + ']';
        }
    }

    private static final class c<E> extends b<E> {
        public final e31<E, k34> f;

        /* JADX WARN: Multi-variable type inference failed */
        public c(lu<Object> luVar, int i, e31<? super E, k34> e31Var) {
            super(luVar, i);
            this.f = e31Var;
        }

        @Override // defpackage.o43
        public e31<Throwable, k34> Q(E e) {
            return OnUndeliveredElementKt.a(this.f, e, this.d.getContext());
        }
    }

    private static class d<E> extends o43<E> {
        public final a<E> d;
        public final lu<Boolean> e;

        /* JADX WARN: Multi-variable type inference failed */
        public d(a<E> aVar, lu<? super Boolean> luVar) {
            this.d = aVar;
            this.e = luVar;
        }

        @Override // defpackage.o43
        public e31<Throwable, k34> Q(E e) {
            e31<E, k34> e31Var = this.d.f23520a.f23528a;
            if (e31Var != null) {
                return OnUndeliveredElementKt.a(e31Var, e, this.e.getContext());
            }
            return null;
        }

        @Override // defpackage.o43
        public void R(cy<?> cyVar) {
            Object objA = cyVar.d == null ? lu.a.a(this.e, Boolean.FALSE, null, 2, null) : this.e.h(cyVar.W());
            if (objA != null) {
                this.d.setResult(cyVar);
                this.e.v(objA);
            }
        }

        @Override // defpackage.p43
        public void i(E e) {
            this.d.setResult(e);
            this.e.v(nu.f24645a);
        }

        @Override // defpackage.p43
        public sr3 t(E e, LockFreeLinkedListNode.c cVar) {
            if (this.e.s(Boolean.TRUE, cVar != null ? cVar.f23653c : null, Q(e)) == null) {
                return null;
            }
            if (cVar != null) {
                cVar.d();
            }
            return nu.f24645a;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        public String toString() {
            return "ReceiveHasNext@" + n90.b(this);
        }
    }

    private static final class e<R, E> extends o43<E> implements zj0 {
        public final AbstractChannel<E> d;
        public final je3<R> e;
        public final s31<Object, o40<? super R>, Object> f;
        public final int g;

        /* JADX WARN: Multi-variable type inference failed */
        public e(AbstractChannel<E> abstractChannel, je3<? super R> je3Var, s31<Object, ? super o40<? super R>, ? extends Object> s31Var, int i) {
            this.d = abstractChannel;
            this.e = je3Var;
            this.f = s31Var;
            this.g = i;
        }

        @Override // defpackage.o43
        public e31<Throwable, k34> Q(E e) {
            e31<E, k34> e31Var = this.d.f23528a;
            if (e31Var != null) {
                return OnUndeliveredElementKt.a(e31Var, e, this.e.q().getContext());
            }
            return null;
        }

        @Override // defpackage.o43
        public void R(cy<?> cyVar) throws Throwable {
            if (this.e.n()) {
                int i = this.g;
                if (i == 0) {
                    this.e.r(cyVar.W());
                } else {
                    if (i != 1) {
                        return;
                    }
                    pu.e(this.f, bw.b(bw.f2279b.a(cyVar.d)), this.e.q(), null, 4, null);
                }
            }
        }

        @Override // defpackage.zj0
        public void dispose() {
            if (K()) {
                this.d.V();
            }
        }

        @Override // defpackage.p43
        public void i(E e) throws Throwable {
            pu.d(this.f, this.g == 1 ? bw.b(bw.f2279b.c(e)) : e, this.e.q(), Q(e));
        }

        @Override // defpackage.p43
        public sr3 t(E e, LockFreeLinkedListNode.c cVar) {
            return (sr3) this.e.m(cVar);
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        public String toString() {
            return "ReceiveSelect@" + n90.b(this) + '[' + this.e + ",receiveMode=" + this.g + ']';
        }
    }

    private final class f extends ql {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o43<?> f23522a;

        public f(o43<?> o43Var) {
            this.f23522a = o43Var;
        }

        @Override // defpackage.ku
        public void a(Throwable th) {
            if (this.f23522a.K()) {
                AbstractChannel.this.V();
            }
        }

        @Override // defpackage.e31
        public /* bridge */ /* synthetic */ k34 invoke(Throwable th) {
            a(th);
            return k34.f23233a;
        }

        public String toString() {
            return "RemoveReceiveOnCancel[" + this.f23522a + ']';
        }
    }

    protected static final class g<E> extends LockFreeLinkedListNode.d<me3> {
        public g(ty1 ty1Var) {
            super(ty1Var);
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.d, kotlinx.coroutines.internal.LockFreeLinkedListNode.a
        protected Object e(LockFreeLinkedListNode lockFreeLinkedListNode) {
            if (lockFreeLinkedListNode instanceof cy) {
                return lockFreeLinkedListNode;
            }
            if (lockFreeLinkedListNode instanceof me3) {
                return null;
            }
            return q.d;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.a
        public Object j(LockFreeLinkedListNode.c cVar) {
            sr3 sr3VarS = ((me3) cVar.f23651a).S(cVar);
            if (sr3VarS == null) {
                return uy1.f26932a;
            }
            Object obj = vg.f27086b;
            if (sr3VarS == obj) {
                return obj;
            }
            return null;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.a
        public void k(LockFreeLinkedListNode lockFreeLinkedListNode) {
            ((me3) lockFreeLinkedListNode).T();
        }
    }

    public static final class h extends LockFreeLinkedListNode.b {
        final /* synthetic */ AbstractChannel d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(LockFreeLinkedListNode lockFreeLinkedListNode, AbstractChannel abstractChannel) {
            super(lockFreeLinkedListNode);
            this.d = abstractChannel;
        }

        @Override // defpackage.wg
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Object i(LockFreeLinkedListNode lockFreeLinkedListNode) {
            if (this.d.Q()) {
                return null;
            }
            return kotlinx.coroutines.internal.a.a();
        }
    }

    public static final class i implements he3<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractChannel<E> f23524a;

        i(AbstractChannel<E> abstractChannel) {
            this.f23524a = abstractChannel;
        }

        @Override // defpackage.he3
        public <R> void a(je3<? super R> je3Var, s31<? super E, ? super o40<? super R>, ? extends Object> s31Var) throws Throwable {
            this.f23524a.a0(je3Var, 0, s31Var);
        }
    }

    public static final class j implements he3<bw<? extends E>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractChannel<E> f23525a;

        j(AbstractChannel<E> abstractChannel) {
            this.f23525a = abstractChannel;
        }

        @Override // defpackage.he3
        public <R> void a(je3<? super R> je3Var, s31<? super bw<? extends E>, ? super o40<? super R>, ? extends Object> s31Var) throws Throwable {
            this.f23525a.a0(je3Var, 1, s31Var);
        }
    }

    public AbstractChannel(e31<? super E, k34> e31Var) {
        super(e31Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean M(o43<? super E> o43Var) {
        boolean zN = N(o43Var);
        if (zN) {
            W();
        }
        return zN;
    }

    private final <R> boolean O(je3<? super R> je3Var, s31<Object, ? super o40<? super R>, ? extends Object> s31Var, int i2) {
        e eVar = new e(this, je3Var, s31Var, i2);
        boolean zM = M(eVar);
        if (zM) {
            je3Var.j(eVar);
        }
        return zM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <R> Object Z(int i2, o40<? super R> o40Var) {
        mu muVarB = ou.b(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var));
        b bVar = this.f23528a == null ? new b(muVarB, i2) : new c(muVarB, i2, this.f23528a);
        while (true) {
            if (M(bVar)) {
                b0(muVarB, bVar);
                break;
            }
            Object objX = X();
            if (objX instanceof cy) {
                bVar.R((cy) objX);
                break;
            }
            if (objX != q.d) {
                muVarB.o(bVar.S(objX), bVar.Q(objX));
                break;
            }
        }
        Object objX2 = muVarB.x();
        if (objX2 == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <R> void a0(je3<? super R> je3Var, int i2, s31<Object, ? super o40<? super R>, ? extends Object> s31Var) throws Throwable {
        while (!je3Var.f()) {
            if (!S()) {
                Object objY = Y(je3Var);
                if (objY == ke3.d()) {
                    return;
                }
                if (objY != q.d && objY != vg.f27086b) {
                    c0(s31Var, je3Var, i2, objY);
                }
            } else if (O(je3Var, s31Var, i2)) {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b0(lu<?> luVar, o43<?> o43Var) {
        luVar.l(new f(o43Var));
    }

    private final <R> void c0(s31<Object, ? super o40<? super R>, ? extends Object> s31Var, je3<? super R> je3Var, int i2, Object obj) throws Throwable {
        boolean z = obj instanceof cy;
        if (!z) {
            if (i2 != 1) {
                h34.d(s31Var, obj, je3Var.q());
                return;
            } else {
                bw.b bVar = bw.f2279b;
                h34.d(s31Var, bw.b(z ? bVar.a(((cy) obj).d) : bVar.c(obj)), je3Var.q());
                return;
            }
        }
        if (i2 == 0) {
            throw to3.a(((cy) obj).W());
        }
        if (i2 == 1 && je3Var.n()) {
            h34.d(s31Var, bw.b(bw.f2279b.a(((cy) obj).d)), je3Var.q());
        }
    }

    @Override // kotlinx.coroutines.channels.a
    protected p43<E> F() {
        p43<E> p43VarF = super.F();
        if (p43VarF != null && !(p43VarF instanceof cy)) {
            V();
        }
        return p43VarF;
    }

    public final boolean K(Throwable th) {
        boolean zN = n(th);
        T(zN);
        return zN;
    }

    protected final g<E> L() {
        return new g<>(q());
    }

    protected boolean N(o43<? super E> o43Var) {
        int iO;
        LockFreeLinkedListNode lockFreeLinkedListNodeG;
        if (!P()) {
            LockFreeLinkedListNode lockFreeLinkedListNodeQ = q();
            h hVar = new h(o43Var, this);
            do {
                LockFreeLinkedListNode lockFreeLinkedListNodeG2 = lockFreeLinkedListNodeQ.G();
                if (!(!(lockFreeLinkedListNodeG2 instanceof me3))) {
                    return false;
                }
                iO = lockFreeLinkedListNodeG2.O(o43Var, lockFreeLinkedListNodeQ, hVar);
                if (iO != 1) {
                }
            } while (iO != 2);
            return false;
        }
        LockFreeLinkedListNode lockFreeLinkedListNodeQ2 = q();
        do {
            lockFreeLinkedListNodeG = lockFreeLinkedListNodeQ2.G();
            if (!(!(lockFreeLinkedListNodeG instanceof me3))) {
                return false;
            }
        } while (!lockFreeLinkedListNodeG.z(o43Var, lockFreeLinkedListNodeQ2));
        return true;
    }

    protected abstract boolean P();

    protected abstract boolean Q();

    public boolean R() {
        return o() != null && Q();
    }

    protected final boolean S() {
        return !(q().F() instanceof me3) && Q();
    }

    protected void T(boolean z) {
        cy<?> cyVarP = p();
        if (cyVarP == null) {
            throw new IllegalStateException("Cannot happen".toString());
        }
        Object objB = bl1.b(null, 1, null);
        while (true) {
            LockFreeLinkedListNode lockFreeLinkedListNodeG = cyVarP.G();
            if (lockFreeLinkedListNodeG instanceof ty1) {
                U(objB, cyVarP);
                return;
            } else if (lockFreeLinkedListNodeG.K()) {
                objB = bl1.c(objB, (me3) lockFreeLinkedListNodeG);
            } else {
                lockFreeLinkedListNodeG.H();
            }
        }
    }

    protected void U(Object obj, cy<?> cyVar) {
        if (obj == null) {
            return;
        }
        if (!(obj instanceof ArrayList)) {
            ((me3) obj).R(cyVar);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        int size = arrayList.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            } else {
                ((me3) arrayList.get(size)).R(cyVar);
            }
        }
    }

    protected void V() {
    }

    protected void W() {
    }

    protected Object X() {
        while (true) {
            me3 me3VarG = G();
            if (me3VarG == null) {
                return q.d;
            }
            if (me3VarG.S(null) != null) {
                me3VarG.P();
                return me3VarG.Q();
            }
            me3VarG.T();
        }
    }

    protected Object Y(je3<?> je3Var) {
        g<E> gVarL = L();
        Object objK = je3Var.k(gVarL);
        if (objK != null) {
            return objK;
        }
        gVarL.o().P();
        return gVarL.o().Q();
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final void b(CancellationException cancellationException) {
        if (R()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new CancellationException(n90.a(this) + " was cancelled");
        }
        K(cancellationException);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final he3<E> i() {
        return new i(this);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final ChannelIterator<E> iterator() {
        return new a(this);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final he3<bw<E>> j() {
        return new j(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final Object k() {
        Object objX = X();
        return objX == q.d ? bw.f2279b.b() : objX instanceof cy ? bw.f2279b.a(((cy) objX).d) : bw.f2279b.c(objX);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.channels.ReceiveChannel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(defpackage.o40<? super defpackage.bw<? extends E>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof kotlinx.coroutines.channels.AbstractChannel$receiveCatching$1
            if (r0 == 0) goto L13
            r0 = r5
            kotlinx.coroutines.channels.AbstractChannel$receiveCatching$1 r0 = (kotlinx.coroutines.channels.AbstractChannel$receiveCatching$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.channels.AbstractChannel$receiveCatching$1 r0 = new kotlinx.coroutines.channels.AbstractChannel$receiveCatching$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            defpackage.p83.b(r5)
            goto L5b
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            defpackage.p83.b(r5)
            java.lang.Object r5 = r4.X()
            sr3 r2 = defpackage.q.d
            if (r5 == r2) goto L52
            boolean r0 = r5 instanceof defpackage.cy
            if (r0 == 0) goto L4b
            bw$b r0 = defpackage.bw.f2279b
            cy r5 = (defpackage.cy) r5
            java.lang.Throwable r5 = r5.d
            java.lang.Object r5 = r0.a(r5)
            goto L51
        L4b:
            bw$b r0 = defpackage.bw.f2279b
            java.lang.Object r5 = r0.c(r5)
        L51:
            return r5
        L52:
            r0.label = r3
            java.lang.Object r5 = r4.Z(r3, r0)
            if (r5 != r1) goto L5b
            return r1
        L5b:
            bw r5 = (defpackage.bw) r5
            java.lang.Object r5 = r5.k()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.AbstractChannel.t(o40):java.lang.Object");
    }
}
