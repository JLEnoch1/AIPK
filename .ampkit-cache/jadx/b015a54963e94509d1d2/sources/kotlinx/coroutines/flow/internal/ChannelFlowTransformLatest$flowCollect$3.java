package kotlinx.coroutines.flow.internal;

import defpackage.e50;
import defpackage.j90;
import defpackage.k34;
import defpackage.lq;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import defpackage.t31;
import defpackage.wp1;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3", f = "Merge.kt", l = {27}, m = "invokeSuspend")
final class ChannelFlowTransformLatest$flowCollect$3 extends SuspendLambda implements s31<e50, o40<? super k34>, Object> {
    final /* synthetic */ my0<R> $collector;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ChannelFlowTransformLatest<T, R> this$0;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1, reason: invalid class name */
    static final class AnonymousClass1<T> implements my0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref$ObjectRef<wp1> f23618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e50 f23619b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ChannelFlowTransformLatest<T, R> f23620c;
        final /* synthetic */ my0<R> d;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$2, reason: invalid class name */
        @j90(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$2", f = "Merge.kt", l = {34}, m = "invokeSuspend")
        static final class AnonymousClass2 extends SuspendLambda implements s31<e50, o40<? super k34>, Object> {
            final /* synthetic */ my0<R> $collector;
            final /* synthetic */ T $value;
            int label;
            final /* synthetic */ ChannelFlowTransformLatest<T, R> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass2(ChannelFlowTransformLatest<T, R> channelFlowTransformLatest, my0<? super R> my0Var, T t, o40<? super AnonymousClass2> o40Var) {
                super(2, o40Var);
                this.this$0 = channelFlowTransformLatest;
                this.$collector = my0Var;
                this.$value = t;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final o40<k34> create(Object obj, o40<?> o40Var) {
                return new AnonymousClass2(this.this$0, this.$collector, this.$value, o40Var);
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
                    t31 t31Var = ((ChannelFlowTransformLatest) this.this$0).e;
                    Object obj2 = this.$collector;
                    T t = this.$value;
                    this.label = 1;
                    if (t31Var.invoke(obj2, t, this) == objD) {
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

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Ref$ObjectRef<wp1> ref$ObjectRef, e50 e50Var, ChannelFlowTransformLatest<T, R> channelFlowTransformLatest, my0<? super R> my0Var) {
            this.f23618a = ref$ObjectRef;
            this.f23619b = e50Var;
            this.f23620c = channelFlowTransformLatest;
            this.d = my0Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // defpackage.my0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t, o40<? super k34> o40Var) {
            ChannelFlowTransformLatest$flowCollect$3$1$emit$1 channelFlowTransformLatest$flowCollect$3$1$emit$1;
            AnonymousClass1<T> anonymousClass1;
            if (o40Var instanceof ChannelFlowTransformLatest$flowCollect$3$1$emit$1) {
                channelFlowTransformLatest$flowCollect$3$1$emit$1 = (ChannelFlowTransformLatest$flowCollect$3$1$emit$1) o40Var;
                int i = channelFlowTransformLatest$flowCollect$3$1$emit$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    channelFlowTransformLatest$flowCollect$3$1$emit$1.label = i - Integer.MIN_VALUE;
                } else {
                    channelFlowTransformLatest$flowCollect$3$1$emit$1 = new ChannelFlowTransformLatest$flowCollect$3$1$emit$1(this, o40Var);
                }
            }
            Object obj = channelFlowTransformLatest$flowCollect$3$1$emit$1.result;
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i2 = channelFlowTransformLatest$flowCollect$3$1$emit$1.label;
            if (i2 == 0) {
                p83.b(obj);
                wp1 wp1Var = this.f23618a.element;
                if (wp1Var != null) {
                    wp1Var.b(new ChildCancelledException());
                    channelFlowTransformLatest$flowCollect$3$1$emit$1.L$0 = this;
                    channelFlowTransformLatest$flowCollect$3$1$emit$1.L$1 = t;
                    channelFlowTransformLatest$flowCollect$3$1$emit$1.L$2 = wp1Var;
                    channelFlowTransformLatest$flowCollect$3$1$emit$1.label = 1;
                    if (wp1Var.g(channelFlowTransformLatest$flowCollect$3$1$emit$1) == objD) {
                        return objD;
                    }
                }
                anonymousClass1 = this;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                t = (T) channelFlowTransformLatest$flowCollect$3$1$emit$1.L$1;
                anonymousClass1 = (AnonymousClass1) channelFlowTransformLatest$flowCollect$3$1$emit$1.L$0;
                p83.b(obj);
            }
            anonymousClass1.f23618a.element = (T) lq.b(anonymousClass1.f23619b, null, CoroutineStart.UNDISPATCHED, new AnonymousClass2(anonymousClass1.f23620c, anonymousClass1.d, t, null), 1, null);
            return k34.f23233a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChannelFlowTransformLatest$flowCollect$3(ChannelFlowTransformLatest<T, R> channelFlowTransformLatest, my0<? super R> my0Var, o40<? super ChannelFlowTransformLatest$flowCollect$3> o40Var) {
        super(2, o40Var);
        this.this$0 = channelFlowTransformLatest;
        this.$collector = my0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        ChannelFlowTransformLatest$flowCollect$3 channelFlowTransformLatest$flowCollect$3 = new ChannelFlowTransformLatest$flowCollect$3(this.this$0, this.$collector, o40Var);
        channelFlowTransformLatest$flowCollect$3.L$0 = obj;
        return channelFlowTransformLatest$flowCollect$3;
    }

    @Override // defpackage.s31
    public final Object invoke(e50 e50Var, o40<? super k34> o40Var) {
        return ((ChannelFlowTransformLatest$flowCollect$3) create(e50Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type o40 to kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3 for r7v1 'this'  o40
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            defpackage.p83.b(r8)
            goto L37
        Lf:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L17:
            defpackage.p83.b(r8)
            java.lang.Object r8 = r7.L$0
            e50 r8 = (defpackage.e50) r8
            kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
            r1.<init>()
            kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest<T, R> r3 = r7.this$0
            ly0<S> r4 = r3.d
            kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1 r5 = new kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1
            my0<R> r6 = r7.$collector
            r5.<init>(r1, r8, r3, r6)
            r7.label = r2
            java.lang.Object r8 = r4.collect(r5, r7)
            if (r8 != r0) goto L37
            return r0
        L37:
            k34 r8 = defpackage.k34.f23233a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
