package kotlinx.coroutines.flow.internal;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.bw;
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
import defpackage.uk2;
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
                */
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objT;
                    my0<Object> my0Var;
                    Object objD = kotlin.coroutines.intrinsics.b.d();
                    int i = this.label;
                    if (i == 0) {
                        p83.b(obj);
                        ReceiveChannel<Object> receiveChannel = this.$second;
                        this.label = 1;
                        objT = receiveChannel.t(this);
                        if (objT == objD) {
                            return objD;
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                p83.b(obj);
                                return k34.f23233a;
                            }
                            my0Var = (my0) this.L$0;
                            p83.b(obj);
                            this.L$0 = null;
                            this.label = 3;
                            if (my0Var.emit(obj, this) == objD) {
                                return objD;
                            }
                            return k34.f23233a;
                        }
                        p83.b(obj);
                        objT = ((bw) obj).k();
                    }
                    my0Var = this.$this_unsafeFlow;
                    if (objT instanceof bw.c) {
                        Throwable thE = bw.e(objT);
                        if (thE == null) {
                            throw new AbortFlowException(my0Var);
                        }
                        throw thE;
                    }
                    t31<Object, Object, o40<Object>, Object> t31Var = this.$transform;
                    Object obj2 = this.$value;
                    if (objT == uk2.f26819a) {
                        objT = null;
                    }
                    this.L$0 = my0Var;
                    this.label = 2;
                    obj = t31Var.invoke(obj2, objT, this);
                    if (obj == objD) {
                        return objD;
                    }
                    this.L$0 = null;
                    this.label = 3;
                    if (my0Var.emit(obj, this) == objD) {
                    }
                    return k34.f23233a;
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
            */
            public final Object emit(Object obj, o40<? super k34> o40Var) {
                CombineKt$zipImpl$1$1$2$1$emit$1 combineKt$zipImpl$1$1$2$1$emit$1;
                if (o40Var instanceof CombineKt$zipImpl$1$1$2$1$emit$1) {
                    combineKt$zipImpl$1$1$2$1$emit$1 = (CombineKt$zipImpl$1$1$2$1$emit$1) o40Var;
                    int i = combineKt$zipImpl$1$1$2$1$emit$1.label;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        combineKt$zipImpl$1$1$2$1$emit$1.label = i - Integer.MIN_VALUE;
                    } else {
                        combineKt$zipImpl$1$1$2$1$emit$1 = new CombineKt$zipImpl$1$1$2$1$emit$1(this, o40Var);
                    }
                }
                Object obj2 = combineKt$zipImpl$1$1$2$1$emit$1.result;
                Object objD = kotlin.coroutines.intrinsics.b.d();
                int i2 = combineKt$zipImpl$1$1$2$1$emit$1.label;
                if (i2 == 0) {
                    p83.b(obj2);
                    CoroutineContext coroutineContext = this.f23623a;
                    k34 k34Var = k34.f23233a;
                    Object obj3 = this.f23624b;
                    C07041 c07041 = new C07041(this.f23625c, this.d, this.e, obj, null);
                    combineKt$zipImpl$1$1$2$1$emit$1.label = 1;
                    if (a.b(coroutineContext, k34Var, obj3, c07041, combineKt$zipImpl$1$1$2$1$emit$1) == objD) {
                        return objD;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p83.b(obj2);
                }
                return k34.f23233a;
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
