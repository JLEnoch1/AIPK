package kotlinx.coroutines.flow;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.bd2;
import defpackage.eq1;
import defpackage.j90;
import defpackage.k34;
import defpackage.l41;
import defpackage.ly0;
import defpackage.m0;
import defpackage.m90;
import defpackage.mu;
import defpackage.my0;
import defpackage.n0;
import defpackage.o0;
import defpackage.o40;
import defpackage.ou;
import defpackage.p83;
import defpackage.pn1;
import defpackage.sr3;
import defpackage.wi3;
import defpackage.wp1;
import defpackage.xi3;
import defpackage.zj0;
import java.util.Arrays;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes5.dex */
public class SharedFlowImpl<T> extends m0<xi3> implements bd2<T>, ly0, l41<T> {
    private final int e;
    private final int f;
    private final BufferOverflow g;
    private Object[] h;
    private long i;
    private long j;
    private int k;
    private int l;

    private static final class a implements zj0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SharedFlowImpl<?> f23606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f23607b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Object f23608c;
        public final o40<k34> d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(SharedFlowImpl<?> sharedFlowImpl, long j, Object obj, o40<? super k34> o40Var) {
            this.f23606a = sharedFlowImpl;
            this.f23607b = j;
            this.f23608c = obj;
            this.d = o40Var;
        }

        @Override // defpackage.zj0
        public void dispose() {
            this.f23606a.x(this);
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23609a;

        static {
            int[] iArr = new int[BufferOverflow.values().length];
            iArr[BufferOverflow.SUSPEND.ordinal()] = 1;
            iArr[BufferOverflow.DROP_LATEST.ordinal()] = 2;
            iArr[BufferOverflow.DROP_OLDEST.ordinal()] = 3;
            f23609a = iArr;
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.SharedFlowImpl$collect$1, reason: invalid class name */
    @j90(c = "kotlinx.coroutines.flow.SharedFlowImpl", f = "SharedFlow.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_DECODE_SWITCH, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_STALL_COUNTER, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_400}, m = "collect$suspendImpl")
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ SharedFlowImpl<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(SharedFlowImpl<T> sharedFlowImpl, o40<? super AnonymousClass1> o40Var) {
            super(o40Var);
            this.this$0 = sharedFlowImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedFlowImpl.z(this.this$0, null, this);
        }
    }

    public SharedFlowImpl(int i, int i2, BufferOverflow bufferOverflow) {
        this.e = i;
        this.f = i2;
        this.g = bufferOverflow;
    }

    private final void A(long j) {
        o0[] o0VarArr;
        if (((m0) this).f24061b != 0 && (o0VarArr = ((m0) this).f24060a) != null) {
            for (o0 o0Var : o0VarArr) {
                if (o0Var != null) {
                    xi3 xi3Var = (xi3) o0Var;
                    long j2 = xi3Var.f27769a;
                    if (j2 >= 0 && j2 < j) {
                        xi3Var.f27769a = j;
                    }
                }
            }
        }
        this.j = j;
    }

    private final void D() {
        Object[] objArr = this.h;
        pn1.c(objArr);
        wi3.e(objArr, J(), null);
        this.k--;
        long J = J() + 1;
        if (this.i < J) {
            this.i = J;
        }
        if (this.j < J) {
            A(J);
        }
    }

    static /* synthetic */ Object E(SharedFlowImpl sharedFlowImpl, Object obj, o40 o40Var) {
        if (sharedFlowImpl.a(obj)) {
            return k34.f23233a;
        }
        Object objF = sharedFlowImpl.F(obj, o40Var);
        return objF == kotlin.coroutines.intrinsics.b.d() ? objF : k34.f23233a;
    }

    private final Object F(T t, o40<? super k34> o40Var) {
        o40<k34>[] o40VarArrH;
        a aVar;
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        o40<k34>[] o40VarArrH2 = n0.f24452a;
        synchronized (this) {
            if (Q(t)) {
                Result.a aVar2 = Result.Companion;
                muVar.resumeWith(Result.m788constructorimpl(k34.f23233a));
                o40VarArrH = H(o40VarArrH2);
                aVar = null;
            } else {
                a aVar3 = new a(this, ((long) O()) + J(), t, muVar);
                G(aVar3);
                this.l++;
                if (this.f == 0) {
                    o40VarArrH2 = H(o40VarArrH2);
                }
                o40VarArrH = o40VarArrH2;
                aVar = aVar3;
            }
        }
        if (aVar != null) {
            ou.a(muVar, aVar);
        }
        for (o40<k34> o40Var2 : o40VarArrH) {
            if (o40Var2 != null) {
                Result.a aVar4 = Result.Companion;
                o40Var2.resumeWith(Result.m788constructorimpl(k34.f23233a));
            }
        }
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX == kotlin.coroutines.intrinsics.b.d() ? objX : k34.f23233a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(Object obj) {
        int iO = O();
        Object[] objArrP = this.h;
        if (objArrP == null) {
            objArrP = P(null, 0, 2);
        } else if (iO >= objArrP.length) {
            objArrP = P(objArrP, iO, objArrP.length * 2);
        }
        wi3.e(objArrP, J() + ((long) iO), obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [o40<k34>[]] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r6v2 */
    public final o40<k34>[] H(o40<k34>[] o40VarArr) {
        o0[] o0VarArr;
        xi3 xi3Var;
        o40<? super k34> o40Var;
        int length = o40VarArr.length;
        if (((m0) this).f24061b != 0 && (o0VarArr = ((m0) this).f24060a) != null) {
            int length2 = o0VarArr.length;
            int i = 0;
            o40VarArr = o40VarArr;
            while (i < length2) {
                o0 o0Var = o0VarArr[i];
                if (o0Var != null && (o40Var = (xi3Var = (xi3) o0Var).f27770b) != null && S(xi3Var) >= 0) {
                    int length3 = o40VarArr.length;
                    o40VarArr = o40VarArr;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) o40VarArr, Math.max(2, o40VarArr.length * 2));
                        pn1.e(objArrCopyOf, "copyOf(this, newSize)");
                        o40VarArr = objArrCopyOf;
                    }
                    ((o40[]) o40VarArr)[length] = o40Var;
                    xi3Var.f27770b = null;
                    length++;
                }
                i++;
                o40VarArr = o40VarArr;
            }
        }
        return (o40[]) o40VarArr;
    }

    private final long I() {
        return J() + ((long) this.k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long J() {
        return Math.min(this.j, this.i);
    }

    private final Object L(long j) {
        Object[] objArr = this.h;
        pn1.c(objArr);
        Object objD = wi3.d(objArr, j);
        return objD instanceof a ? ((a) objD).f23608c : objD;
    }

    private final long M() {
        return J() + ((long) this.k) + ((long) this.l);
    }

    private final int N() {
        return (int) ((J() + ((long) this.k)) - this.i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int O() {
        return this.k + this.l;
    }

    private final Object[] P(Object[] objArr, int i, int i2) {
        if (!(i2 > 0)) {
            throw new IllegalStateException("Buffer size overflow".toString());
        }
        Object[] objArr2 = new Object[i2];
        this.h = objArr2;
        if (objArr == null) {
            return objArr2;
        }
        long J = J();
        for (int i3 = 0; i3 < i; i3++) {
            long j = ((long) i3) + J;
            wi3.e(objArr2, j, wi3.d(objArr, j));
        }
        return objArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean Q(T t) {
        if (k() == 0) {
            return R(t);
        }
        if (this.k >= this.f && this.j <= this.i) {
            int i = b.f23609a[this.g.ordinal()];
            if (i == 1) {
                return false;
            }
            if (i == 2) {
                return true;
            }
        }
        G(t);
        int i2 = this.k + 1;
        this.k = i2;
        if (i2 > this.f) {
            D();
        }
        if (N() > this.e) {
            U(this.i + 1, this.j, I(), M());
        }
        return true;
    }

    private final boolean R(T t) {
        if (this.e == 0) {
            return true;
        }
        G(t);
        int i = this.k + 1;
        this.k = i;
        if (i > this.e) {
            D();
        }
        this.j = J() + ((long) this.k);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long S(xi3 xi3Var) {
        long j = xi3Var.f27769a;
        if (j < I()) {
            return j;
        }
        if (this.f <= 0 && j <= J() && this.l != 0) {
            return j;
        }
        return -1L;
    }

    private final Object T(xi3 xi3Var) {
        Object obj;
        o40<k34>[] o40VarArrV = n0.f24452a;
        synchronized (this) {
            long jS = S(xi3Var);
            if (jS < 0) {
                obj = wi3.f27426a;
            } else {
                long j = xi3Var.f27769a;
                Object objL = L(jS);
                xi3Var.f27769a = jS + 1;
                o40VarArrV = V(j);
                obj = objL;
            }
        }
        for (o40<k34> o40Var : o40VarArrV) {
            if (o40Var != null) {
                Result.a aVar = Result.Companion;
                o40Var.resumeWith(Result.m788constructorimpl(k34.f23233a));
            }
        }
        return obj;
    }

    private final void U(long j, long j2, long j3, long j4) {
        long jMin = Math.min(j2, j);
        for (long J = J(); J < jMin; J++) {
            Object[] objArr = this.h;
            pn1.c(objArr);
            wi3.e(objArr, J, null);
        }
        this.i = j;
        this.j = j2;
        this.k = (int) (j3 - jMin);
        this.l = (int) (j4 - j3);
    }

    private final Object w(xi3 xi3Var, o40<? super k34> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        synchronized (this) {
            if (S(xi3Var) < 0) {
                xi3Var.f27770b = muVar;
            } else {
                Result.a aVar = Result.Companion;
                muVar.resumeWith(Result.m788constructorimpl(k34.f23233a));
            }
            k34 k34Var = k34.f23233a;
        }
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX == kotlin.coroutines.intrinsics.b.d() ? objX : k34.f23233a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(a aVar) {
        synchronized (this) {
            if (aVar.f23607b < J()) {
                return;
            }
            Object[] objArr = this.h;
            pn1.c(objArr);
            if (wi3.d(objArr, aVar.f23607b) != aVar) {
                return;
            }
            wi3.e(objArr, aVar.f23607b, wi3.f27426a);
            y();
            k34 k34Var = k34.f23233a;
        }
    }

    private final void y() {
        if (this.f != 0 || this.l > 1) {
            Object[] objArr = this.h;
            pn1.c(objArr);
            while (this.l > 0 && wi3.d(objArr, (J() + ((long) O())) - 1) == wi3.f27426a) {
                this.l--;
                wi3.e(objArr, J() + ((long) O()), null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object z(SharedFlowImpl sharedFlowImpl, my0 my0Var, o40 o40Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        SharedFlowImpl sharedFlowImpl2;
        Throwable th;
        xi3 xi3Var;
        my0 my0Var2;
        wp1 wp1Var;
        my0 my0Var3;
        if (o40Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) o40Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(sharedFlowImpl, o40Var);
            }
        }
        Object obj = anonymousClass1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                xi3Var = (xi3) anonymousClass1.L$2;
                my0 my0Var4 = (my0) anonymousClass1.L$1;
                SharedFlowImpl sharedFlowImpl3 = (SharedFlowImpl) anonymousClass1.L$0;
                try {
                    p83.b(obj);
                    my0Var2 = my0Var4;
                    sharedFlowImpl = sharedFlowImpl3;
                    try {
                        wp1Var = (wp1) anonymousClass1.getContext().get(wp1.e0);
                        my0Var3 = my0Var2;
                    } catch (Throwable th2) {
                        sharedFlowImpl2 = sharedFlowImpl;
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    sharedFlowImpl2 = sharedFlowImpl3;
                }
            } else {
                if (i2 != 2 && i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wp1 wp1Var2 = (wp1) anonymousClass1.L$3;
                xi3Var = (xi3) anonymousClass1.L$2;
                my0 my0Var5 = (my0) anonymousClass1.L$1;
                sharedFlowImpl2 = (SharedFlowImpl) anonymousClass1.L$0;
                try {
                    p83.b(obj);
                    my0Var3 = my0Var5;
                    wp1Var = wp1Var2;
                    sharedFlowImpl = sharedFlowImpl2;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            sharedFlowImpl2.j(xi3Var);
            throw th;
        }
        p83.b(obj);
        xi3 xi3VarE = sharedFlowImpl.e();
        try {
            if (my0Var instanceof SubscribedFlowCollector) {
                anonymousClass1.L$0 = sharedFlowImpl;
                anonymousClass1.L$1 = my0Var;
                anonymousClass1.L$2 = xi3VarE;
                anonymousClass1.label = 1;
                if (((SubscribedFlowCollector) my0Var).b(anonymousClass1) == objD) {
                    return objD;
                }
            }
            my0Var2 = my0Var;
            xi3Var = xi3VarE;
            wp1Var = (wp1) anonymousClass1.getContext().get(wp1.e0);
            my0Var3 = my0Var2;
        } catch (Throwable th5) {
            sharedFlowImpl2 = sharedFlowImpl;
            th = th5;
            xi3Var = xi3VarE;
        }
        while (true) {
            Object objT = sharedFlowImpl.T(xi3Var);
            if (objT == wi3.f27426a) {
                anonymousClass1.L$0 = sharedFlowImpl;
                anonymousClass1.L$1 = my0Var3;
                anonymousClass1.L$2 = xi3Var;
                anonymousClass1.L$3 = wp1Var;
                anonymousClass1.label = 2;
                if (sharedFlowImpl.w(xi3Var, anonymousClass1) == objD) {
                    return objD;
                }
            } else {
                if (wp1Var != null) {
                    eq1.g(wp1Var);
                }
                anonymousClass1.L$0 = sharedFlowImpl;
                anonymousClass1.L$1 = my0Var3;
                anonymousClass1.L$2 = xi3Var;
                anonymousClass1.L$3 = wp1Var;
                anonymousClass1.label = 3;
                if (my0Var3.emit(objT, anonymousClass1) == objD) {
                    return objD;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m0
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public xi3 g() {
        return new xi3();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m0
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public xi3[] h(int i) {
        return new xi3[i];
    }

    protected final T K() {
        Object[] objArr = this.h;
        pn1.c(objArr);
        return (T) wi3.d(objArr, (this.i + ((long) N())) - 1);
    }

    public final o40<k34>[] V(long j) {
        long j2;
        long j3;
        long j4;
        o0[] o0VarArr;
        if (j > this.j) {
            return n0.f24452a;
        }
        long J = J();
        long j5 = ((long) this.k) + J;
        if (this.f == 0 && this.l > 0) {
            j5++;
        }
        if (((m0) this).f24061b != 0 && (o0VarArr = ((m0) this).f24060a) != null) {
            for (o0 o0Var : o0VarArr) {
                if (o0Var != null) {
                    long j6 = ((xi3) o0Var).f27769a;
                    if (j6 >= 0 && j6 < j5) {
                        j5 = j6;
                    }
                }
            }
        }
        if (j5 <= this.j) {
            return n0.f24452a;
        }
        long jI = I();
        int iMin = k() > 0 ? Math.min(this.l, this.f - ((int) (jI - j5))) : this.l;
        o40<k34>[] o40VarArr = n0.f24452a;
        long j7 = ((long) this.l) + jI;
        if (iMin > 0) {
            o40VarArr = new o40[iMin];
            Object[] objArr = this.h;
            pn1.c(objArr);
            long j8 = jI;
            int i = 0;
            while (true) {
                if (jI >= j7) {
                    j2 = j5;
                    j3 = j7;
                    break;
                }
                Object objD = wi3.d(objArr, jI);
                j2 = j5;
                sr3 sr3Var = wi3.f27426a;
                if (objD == sr3Var) {
                    j3 = j7;
                    j4 = 1;
                } else {
                    if (objD == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    }
                    a aVar = (a) objD;
                    int i2 = i + 1;
                    j3 = j7;
                    o40VarArr[i] = aVar.d;
                    wi3.e(objArr, jI, sr3Var);
                    wi3.e(objArr, j8, aVar.f23608c);
                    j4 = 1;
                    j8++;
                    if (i2 >= iMin) {
                        break;
                    }
                    i = i2;
                }
                jI += j4;
                j5 = j2;
                j7 = j3;
            }
            jI = j8;
        } else {
            j2 = j5;
            j3 = j7;
        }
        int i3 = (int) (jI - J);
        long j9 = k() == 0 ? jI : j2;
        long jMax = Math.max(this.i, jI - ((long) Math.min(this.e, i3)));
        if (this.f == 0 && jMax < j3) {
            Object[] objArr2 = this.h;
            pn1.c(objArr2);
            if (pn1.a(wi3.d(objArr2, jMax), wi3.f27426a)) {
                jI++;
                jMax++;
            }
        }
        U(jMax, j9, jI, j3);
        y();
        return (o40VarArr.length == 0) ^ true ? H(o40VarArr) : o40VarArr;
    }

    public final long W() {
        long j = this.i;
        if (j < this.j) {
            this.j = j;
        }
        return j;
    }

    @Override // defpackage.bd2
    public boolean a(T t) {
        int i;
        boolean z;
        o40<k34>[] o40VarArrH = n0.f24452a;
        synchronized (this) {
            if (Q(t)) {
                o40VarArrH = H(o40VarArrH);
                z = true;
            } else {
                z = false;
            }
        }
        for (o40<k34> o40Var : o40VarArrH) {
            if (o40Var != null) {
                Result.a aVar = Result.Companion;
                o40Var.resumeWith(Result.m788constructorimpl(k34.f23233a));
            }
        }
        return z;
    }

    @Override // defpackage.l41
    public ly0<T> b(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        return wi3.c(this, coroutineContext, i, bufferOverflow);
    }

    @Override // defpackage.vi3, defpackage.ly0
    public Object collect(my0<? super T> my0Var, o40<?> o40Var) {
        return z(this, my0Var, o40Var);
    }

    @Override // defpackage.my0
    public Object emit(T t, o40<? super k34> o40Var) {
        return E(this, t, o40Var);
    }

    @Override // defpackage.bd2
    public void i() {
        synchronized (this) {
            U(I(), this.j, I(), M());
            k34 k34Var = k34.f23233a;
        }
    }
}
