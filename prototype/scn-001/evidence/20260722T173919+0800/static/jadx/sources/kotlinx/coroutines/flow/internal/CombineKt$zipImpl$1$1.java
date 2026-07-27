package kotlinx.coroutines.flow.internal;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.e31;
import defpackage.e50;
import defpackage.gq1;
import defpackage.j00;
import defpackage.j90;
import defpackage.k34;
import defpackage.ly0;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.py0;
import defpackage.qe3;
import defpackage.s31;
import defpackage.t31;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1", f = "Combine.kt", l = {129}, m = "invokeSuspend")
final class CombineKt$zipImpl$1$1 extends SuspendLambda implements s31<e50, o40<? super k34>, Object> {
    final /* synthetic */ ly0<Object> $flow;
    final /* synthetic */ ly0<Object> $flow2;
    final /* synthetic */ my0<Object> $this_unsafeFlow;
    final /* synthetic */ t31<Object, Object, o40<Object>, Object> $transform;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2, reason: invalid class name */
    @j90(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2", f = "Combine.kt", l = {130}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements s31<k34, o40<? super k34>, Object> {
        final /* synthetic */ Object $cnt;
        final /* synthetic */ ly0<Object> $flow;
        final /* synthetic */ CoroutineContext $scopeContext;
        final /* synthetic */ ReceiveChannel<Object> $second;
        final /* synthetic */ my0<Object> $this_unsafeFlow;
        final /* synthetic */ t31<Object, Object, o40<Object>, Object> $transform;
        int label;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1, reason: invalid class name */
        static final class AnonymousClass1<T> implements my0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CoroutineContext f23623a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object f23624b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ ReceiveChannel<Object> f23625c;
            final /* synthetic */ my0<Object> d;
            final /* synthetic */ t31<Object, Object, o40<Object>, Object> e;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1, reason: invalid class name and collision with other inner class name */
            @j90(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1", f = "Combine.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA, MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET, MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET}, m = "invokeSuspend")
            static final class C07041 extends SuspendLambda implements s31<k34, o40<? super k34>, Object> {
                final /* synthetic */ ReceiveChannel<Object> $second;
                final /* synthetic */ my0<Object> $this_unsafeFlow;
                final /* synthetic */ t31<Object, Object, o40<Object>, Object> $transform;
                final /* synthetic */ Object $value;
                Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C07041(ReceiveChannel<? extends Object> receiveChannel, my0<Object> my0Var, t31<Object, Object, ? super o40<Object>, ? extends Object> t31Var, Object obj, o40<? super C07041> o40Var) {
                    super(2, o40Var);
                    this.$second = receiveChannel;
                    this.$this_unsafeFlow = my0Var;
                    this.$transform = t31Var;
                    this.$value = obj;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final o40<k34> create(Object obj, o40<?> o40Var) {
                    return new C07041(this.$second, this.$this_unsafeFlow, this.$transform, this.$value, o40Var);
                }

                @Override // defpackage.s31
                public final Object invoke(k34 k34Var, o40<? super k34> o40Var) {
                    return ((C07041) create(k34Var, o40Var)).invokeSuspend(k34.f23233a);
                }

                /* JADX WARN: Removed duplicated region for block: B:29:0x006e A[RETURN] */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
                    /*
                        r8 = this;
                        java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
                        int r1 = r8.label
                        r2 = 0
                        r3 = 3
                        r4 = 2
                        r5 = 1
                        if (r1 == 0) goto L30
                        if (r1 == r5) goto L26
                        if (r1 == r4) goto L1e
                        if (r1 != r3) goto L16
                        defpackage.p83.b(r9)
                        goto L6f
                    L16:
                        java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r9.<init>(r0)
                        throw r9
                    L1e:
                        java.lang.Object r1 = r8.L$0
                        my0 r1 = (defpackage.my0) r1
                        defpackage.p83.b(r9)
                        goto L64
                    L26:
                        defpackage.p83.b(r9)
                        bw r9 = (defpackage.bw) r9
                        java.lang.Object r9 = r9.k()
                        goto L3e
                    L30:
                        defpackage.p83.b(r9)
                        kotlinx.coroutines.channels.ReceiveChannel<java.lang.Object> r9 = r8.$second
                        r8.label = r5
                        java.lang.Object r9 = r9.t(r8)
                        if (r9 != r0) goto L3e
                        return r0
                    L3e:
                        my0<java.lang.Object> r1 = r8.$this_unsafeFlow
                        boolean r5 = r9 instanceof bw.c
                        if (r5 == 0) goto L50
                        java.lang.Throwable r9 = defpackage.bw.e(r9)
                        if (r9 != 0) goto L4f
                        kotlinx.coroutines.flow.internal.AbortFlowException r9 = new kotlinx.coroutines.flow.internal.AbortFlowException
                        r9.<init>(r1)
                    L4f:
                        throw r9
                    L50:
                        t31<java.lang.Object, java.lang.Object, o40<java.lang.Object>, java.lang.Object> r5 = r8.$transform
                        java.lang.Object r6 = r8.$value
                        sr3 r7 = defpackage.uk2.f26819a
                        if (r9 != r7) goto L59
                        r9 = r2
                    L59:
                        r8.L$0 = r1
                        r8.label = r4
                        java.lang.Object r9 = r5.invoke(r6, r9, r8)
                        if (r9 != r0) goto L64
                        return r0
                    L64:
                        r8.L$0 = r2
                        r8.label = r3
                        java.lang.Object r9 = r1.emit(r9, r8)
                        if (r9 != r0) goto L6f
                        return r0
                    L6f:
                        k34 r9 = defpackage.k34.f23233a
                        return r9
                    */
                    throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1.AnonymousClass2.AnonymousClass1.C07041.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(CoroutineContext coroutineContext, Object obj, ReceiveChannel<? extends Object> receiveChannel, my0<Object> my0Var, t31<Object, Object, ? super o40<Object>, ? extends Object> t31Var) {
                this.f23623a = coroutineContext;
                this.f23624b = obj;
                this.f23625c = receiveChannel;
                this.d = my0Var;
                this.e = t31Var;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // defpackage.my0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r13, defpackage.o40<? super defpackage.k34> r14) {
                /*
                    r12 = this;
                    boolean r0 = r14 instanceof kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$emit$1
                    if (r0 == 0) goto L13
                    r0 = r14
                    kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$emit$1 r0 = (kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$emit$1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$emit$1 r0 = new kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$emit$1
                    r0.<init>(r12, r14)
                L18:
                    java.lang.Object r14 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
                    int r2 = r0.label
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    defpackage.p83.b(r14)
                    goto L51
                L29:
                    java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                    java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                    r13.<init>(r14)
                    throw r13
                L31:
                    defpackage.p83.b(r14)
                    kotlin.coroutines.CoroutineContext r14 = r12.f23623a
                    k34 r2 = defpackage.k34.f23233a
                    java.lang.Object r4 = r12.f23624b
                    kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1 r11 = new kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1
                    kotlinx.coroutines.channels.ReceiveChannel<java.lang.Object> r6 = r12.f23625c
                    my0<java.lang.Object> r7 = r12.d
                    t31<java.lang.Object, java.lang.Object, o40<java.lang.Object>, java.lang.Object> r8 = r12.e
                    r10 = 0
                    r5 = r11
                    r9 = r13
                    r5.<init>(r6, r7, r8, r9, r10)
                    r0.label = r3
                    java.lang.Object r13 = kotlinx.coroutines.flow.internal.a.b(r14, r2, r4, r11, r0)
                    if (r13 != r1) goto L51
                    return r1
                L51:
                    k34 r13 = defpackage.k34.f23233a
                    return r13
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1.AnonymousClass2.AnonymousClass1.emit(java.lang.Object, o40):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(ly0<Object> ly0Var, CoroutineContext coroutineContext, Object obj, ReceiveChannel<? extends Object> receiveChannel, my0<Object> my0Var, t31<Object, Object, ? super o40<Object>, ? extends Object> t31Var, o40<? super AnonymousClass2> o40Var) {
            super(2, o40Var);
            this.$flow = ly0Var;
            this.$scopeContext = coroutineContext;
            this.$cnt = obj;
            this.$second = receiveChannel;
            this.$this_unsafeFlow = my0Var;
            this.$transform = t31Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            return new AnonymousClass2(this.$flow, this.$scopeContext, this.$cnt, this.$second, this.$this_unsafeFlow, this.$transform, o40Var);
        }

        @Override // defpackage.s31
        public final Object invoke(k34 k34Var, o40<? super k34> o40Var) {
            return ((AnonymousClass2) create(k34Var, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i = this.label;
            if (i == 0) {
                p83.b(obj);
                ly0<Object> ly0Var = this.$flow;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$scopeContext, this.$cnt, this.$second, this.$this_unsafeFlow, this.$transform);
                this.label = 1;
                if (ly0Var.collect(anonymousClass1, this) == objD) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CombineKt$zipImpl$1$1(my0<Object> my0Var, ly0<Object> ly0Var, ly0<Object> ly0Var2, t31<Object, Object, ? super o40<Object>, ? extends Object> t31Var, o40<? super CombineKt$zipImpl$1$1> o40Var) {
        super(2, o40Var);
        this.$this_unsafeFlow = my0Var;
        this.$flow2 = ly0Var;
        this.$flow = ly0Var2;
        this.$transform = t31Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        CombineKt$zipImpl$1$1 combineKt$zipImpl$1$1 = new CombineKt$zipImpl$1$1(this.$this_unsafeFlow, this.$flow2, this.$flow, this.$transform, o40Var);
        combineKt$zipImpl$1$1.L$0 = obj;
        return combineKt$zipImpl$1$1;
    }

    @Override // defpackage.s31
    public final Object invoke(e50 e50Var, o40<? super k34> o40Var) {
        return ((CombineKt$zipImpl$1$1) create(e50Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v12, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r1v5 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        ReceiveChannel receiveChannel;
        ReceiveChannel receiveChannel2;
        CoroutineContext coroutineContextPlus;
        k34 k34Var;
        AnonymousClass2 anonymousClass2;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        ?? r1 = this.label;
        try {
            if (r1 != 0) {
                if (r1 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                receiveChannel2 = (ReceiveChannel) this.L$0;
                try {
                    p83.b(obj);
                    r1 = receiveChannel2;
                } catch (AbortFlowException e) {
                    e = e;
                    py0.a(e, this.$this_unsafeFlow);
                    r1 = receiveChannel2;
                }
                ReceiveChannel.DefaultImpls.a(r1, null, 1, null);
                return k34.f23233a;
            }
            p83.b(obj);
            e50 e50Var = (e50) this.L$0;
            ReceiveChannel receiveChannelD = ProduceKt.d(e50Var, null, 0, new CombineKt$zipImpl$1$1$second$1(this.$flow2, null), 3, null);
            final j00 j00VarB = gq1.b(null, 1, null);
            final my0<Object> my0Var = this.$this_unsafeFlow;
            ((qe3) receiveChannelD).a(new e31<Throwable, k34>() { // from class: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1.1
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
                    if (j00VarB.isActive()) {
                        j00VarB.b(new AbortFlowException(my0Var));
                    }
                }
            });
            try {
                CoroutineContext coroutineContext = e50Var.getCoroutineContext();
                Object objB = ThreadContextKt.b(coroutineContext);
                coroutineContextPlus = e50Var.getCoroutineContext().plus(j00VarB);
                k34Var = k34.f23233a;
                anonymousClass2 = new AnonymousClass2(this.$flow, coroutineContext, objB, receiveChannelD, this.$this_unsafeFlow, this.$transform, null);
                this.L$0 = receiveChannelD;
                this.label = 1;
                receiveChannel = receiveChannelD;
                try {
                } catch (AbortFlowException e2) {
                    e = e2;
                    receiveChannel2 = receiveChannel;
                    py0.a(e, this.$this_unsafeFlow);
                    r1 = receiveChannel2;
                } catch (Throwable th) {
                    th = th;
                    r1 = receiveChannel;
                    ReceiveChannel.DefaultImpls.a(r1, null, 1, null);
                    throw th;
                }
            } catch (AbortFlowException e3) {
                e = e3;
                receiveChannel = receiveChannelD;
            } catch (Throwable th2) {
                th = th2;
                receiveChannel = receiveChannelD;
            }
            if (a.c(coroutineContextPlus, k34Var, null, anonymousClass2, this, 4, null) == objD) {
                return objD;
            }
            r1 = receiveChannel;
            ReceiveChannel.DefaultImpls.a(r1, null, 1, null);
            return k34.f23233a;
            py0.a(e, this.$this_unsafeFlow);
            r1 = receiveChannel2;
            ReceiveChannel.DefaultImpls.a(r1, null, 1, null);
            return k34.f23233a;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
