package kotlinx.coroutines.flow.internal;

import defpackage.e50;
import defpackage.f50;
import defpackage.g13;
import defpackage.j90;
import defpackage.k34;
import defpackage.l41;
import defpackage.my0;
import defpackage.n90;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ChannelFlow<T> implements l41<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineContext f23615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BufferOverflow f23617c;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.ChannelFlow$collect$2, reason: invalid class name */
    @j90(c = "kotlinx.coroutines.flow.internal.ChannelFlow$collect$2", f = "ChannelFlow.kt", l = {123}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements s31<e50, o40<? super k34>, Object> {
        final /* synthetic */ my0<T> $collector;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ ChannelFlow<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(my0<? super T> my0Var, ChannelFlow<T> channelFlow, o40<? super AnonymousClass2> o40Var) {
            super(2, o40Var);
            this.$collector = my0Var;
            this.this$0 = channelFlow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$collector, this.this$0, o40Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // defpackage.s31
        public final Object invoke(e50 e50Var, o40<? super k34> o40Var) {
            return ((AnonymousClass2) create(e50Var, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i = this.label;
            if (i == 0) {
                p83.b(obj);
                e50 e50Var = (e50) this.L$0;
                my0<T> my0Var = this.$collector;
                ReceiveChannel<T> receiveChannelK = this.this$0.k(e50Var);
                this.label = 1;
                if (kotlinx.coroutines.flow.c.m(my0Var, receiveChannelK, this) == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p83.b(obj);
            }
            return k34.f23233a;
        }
    }

    public ChannelFlow(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        this.f23615a = coroutineContext;
        this.f23616b = i;
        this.f23617c = bufferOverflow;
    }

    static /* synthetic */ Object d(ChannelFlow channelFlow, my0 my0Var, o40 o40Var) {
        Object objD = f50.d(new AnonymousClass2(my0Var, channelFlow, null), o40Var);
        return objD == kotlin.coroutines.intrinsics.b.d() ? objD : k34.f23233a;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0013 A[PHI: r4
      0x0013: PHI (r4v5 int) = (r4v2 int), (r4v2 int), (r4v4 int) binds: [B:8:0x0011, B:13:0x0019, B:16:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.l41
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.ly0<T> b(kotlin.coroutines.CoroutineContext r2, int r3, kotlinx.coroutines.channels.BufferOverflow r4) {
        /*
            r1 = this;
            kotlin.coroutines.CoroutineContext r0 = r1.f23615a
            kotlin.coroutines.CoroutineContext r2 = r2.plus(r0)
            kotlinx.coroutines.channels.BufferOverflow r0 = kotlinx.coroutines.channels.BufferOverflow.SUSPEND
            if (r4 == r0) goto Lb
            goto L25
        Lb:
            int r4 = r1.f23616b
            r0 = -3
            if (r4 != r0) goto L11
            goto L23
        L11:
            if (r3 != r0) goto L15
        L13:
            r3 = r4
            goto L23
        L15:
            r0 = -2
            if (r4 != r0) goto L19
            goto L23
        L19:
            if (r3 != r0) goto L1c
            goto L13
        L1c:
            int r4 = r4 + r3
            if (r4 < 0) goto L20
            goto L13
        L20:
            r3 = 2147483647(0x7fffffff, float:NaN)
        L23:
            kotlinx.coroutines.channels.BufferOverflow r4 = r1.f23617c
        L25:
            kotlin.coroutines.CoroutineContext r0 = r1.f23615a
            boolean r0 = defpackage.pn1.a(r2, r0)
            if (r0 == 0) goto L36
            int r0 = r1.f23616b
            if (r3 != r0) goto L36
            kotlinx.coroutines.channels.BufferOverflow r0 = r1.f23617c
            if (r4 != r0) goto L36
            return r1
        L36:
            kotlinx.coroutines.flow.internal.ChannelFlow r2 = r1.g(r2, r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.ChannelFlow.b(kotlin.coroutines.CoroutineContext, int, kotlinx.coroutines.channels.BufferOverflow):ly0");
    }

    protected String c() {
        return null;
    }

    @Override // defpackage.ly0
    public Object collect(my0<? super T> my0Var, o40<? super k34> o40Var) {
        return d(this, my0Var, o40Var);
    }

    protected abstract Object e(g13<? super T> g13Var, o40<? super k34> o40Var);

    protected abstract ChannelFlow<T> g(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow);

    public final s31<g13<? super T>, o40<? super k34>, Object> h() {
        return new ChannelFlow$collectToFun$1(this, null);
    }

    public final int j() {
        int i = this.f23616b;
        if (i == -3) {
            return -2;
        }
        return i;
    }

    public ReceiveChannel<T> k(e50 e50Var) {
        return ProduceKt.e(e50Var, this.f23615a, j(), this.f23617c, CoroutineStart.ATOMIC, null, h(), 16, null);
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strC = c();
        if (strC != null) {
            arrayList.add(strC);
        }
        if (this.f23615a != EmptyCoroutineContext.INSTANCE) {
            arrayList.add("context=" + this.f23615a);
        }
        if (this.f23616b != -3) {
            arrayList.add("capacity=" + this.f23616b);
        }
        if (this.f23617c != BufferOverflow.SUSPEND) {
            arrayList.add("onBufferOverflow=" + this.f23617c);
        }
        return n90.a(this) + '[' + CollectionsKt___CollectionsKt.U(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }
}
