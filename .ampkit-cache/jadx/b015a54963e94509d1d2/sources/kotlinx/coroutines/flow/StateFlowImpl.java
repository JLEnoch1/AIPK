package kotlinx.coroutines.flow;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.cd2;
import defpackage.eq1;
import defpackage.j90;
import defpackage.k34;
import defpackage.l41;
import defpackage.ly0;
import defpackage.m0;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.pn1;
import defpackage.sr3;
import defpackage.uk2;
import defpackage.wp1;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes5.dex */
final class StateFlowImpl<T> extends m0<t> implements cd2<T>, ly0, l41<T> {
    private volatile /* synthetic */ Object _state;
    private int e;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.StateFlowImpl$collect$1, reason: invalid class name */
    @j90(c = "kotlinx.coroutines.flow.StateFlowImpl", f = "StateFlow.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_PRE_STALL_500, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_MILLISECOND, 403}, m = "collect")
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ StateFlowImpl<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(StateFlowImpl<T> stateFlowImpl, o40<? super AnonymousClass1> o40Var) {
            super(o40Var);
            this.this$0 = stateFlowImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.collect(null, this);
        }
    }

    public StateFlowImpl(Object obj) {
        this._state = obj;
    }

    private final boolean o(Object obj, Object obj2) {
        int i;
        t[] tVarArrL;
        l();
        synchronized (this) {
            Object obj3 = this._state;
            if (obj != null && !pn1.a(obj3, obj)) {
                return false;
            }
            if (pn1.a(obj3, obj2)) {
                return true;
            }
            this._state = obj2;
            int i2 = this.e;
            if ((i2 & 1) != 0) {
                this.e = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.e = i3;
            t[] tVarArrL2 = l();
            k34 k34Var = k34.f23233a;
            while (true) {
                t[] tVarArr = tVarArrL2;
                if (tVarArr != null) {
                    for (t tVar : tVarArr) {
                        if (tVar != null) {
                            tVar.f();
                        }
                    }
                }
                synchronized (this) {
                    i = this.e;
                    if (i == i3) {
                        this.e = i3 + 1;
                        return true;
                    }
                    tVarArrL = l();
                    k34 k34Var2 = k34.f23233a;
                }
                tVarArrL2 = tVarArrL;
                i3 = i;
            }
        }
    }

    @Override // defpackage.bd2
    public boolean a(T t) {
        setValue(t);
        return true;
    }

    @Override // defpackage.l41
    public ly0<T> b(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        return s.d(this, coroutineContext, i, bufferOverflow);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:38:0x00af, B:40:0x00b5], limit reached: 57 */
    /* JADX WARN: Path cross not found for [B:40:0x00b5, B:38:0x00af], limit reached: 57 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00aa A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:14:0x003e, B:34:0x00a6, B:36:0x00aa, B:38:0x00af, B:48:0x00d0, B:50:0x00d6, B:40:0x00b5, B:44:0x00bc, B:19:0x005c, B:22:0x006f, B:33:0x0097), top: B:57:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00af A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:14:0x003e, B:34:0x00a6, B:36:0x00aa, B:38:0x00af, B:48:0x00d0, B:50:0x00d6, B:40:0x00b5, B:44:0x00bc, B:19:0x005c, B:22:0x006f, B:33:0x0097), top: B:57:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ce A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d6 A[Catch: all -> 0x0073, TRY_LEAVE, TryCatch #0 {all -> 0x0073, blocks: (B:14:0x003e, B:34:0x00a6, B:36:0x00aa, B:38:0x00af, B:48:0x00d0, B:50:0x00d6, B:40:0x00b5, B:44:0x00bc, B:19:0x005c, B:22:0x006f, B:33:0x0097), top: B:57:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2, types: [o0] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object, kotlinx.coroutines.flow.t] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, my0] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00d4 -> B:34:0x00a6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00e6 -> B:34:0x00a6). Please report as a decompilation issue!!! */
    @Override // defpackage.vi3, defpackage.ly0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(my0<? super T> my0Var, o40<?> o40Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        StateFlowImpl<T> stateFlowImpl;
        t tVar;
        ?? r7;
        wp1 wp1Var;
        Object obj;
        ?? r72;
        ?? r6;
        boolean zG;
        Object obj2;
        if (o40Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) o40Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(this, o40Var);
            }
        }
        Object obj3 = anonymousClass1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = anonymousClass1.label;
        ?? r62 = 1;
        try {
            if (i2 == 0) {
                p83.b(obj3);
                t tVarE = e();
                try {
                    if (my0Var instanceof SubscribedFlowCollector) {
                        anonymousClass1.L$0 = this;
                        anonymousClass1.L$1 = my0Var;
                        anonymousClass1.L$2 = tVarE;
                        anonymousClass1.label = 1;
                        if (((SubscribedFlowCollector) my0Var).b(anonymousClass1) == objD) {
                            return objD;
                        }
                    }
                    stateFlowImpl = this;
                    tVar = tVarE;
                } catch (Throwable th) {
                    th = th;
                    stateFlowImpl = this;
                    r62 = tVarE;
                    stateFlowImpl.j(r62);
                    throw th;
                }
            } else if (i2 == 1) {
                t tVar2 = (t) anonymousClass1.L$2;
                my0Var = (my0) anonymousClass1.L$1;
                stateFlowImpl = (StateFlowImpl) anonymousClass1.L$0;
                p83.b(obj3);
                tVar = tVar2;
            } else if (i2 == 2) {
                obj = anonymousClass1.L$4;
                wp1Var = (wp1) anonymousClass1.L$3;
                t tVar3 = (t) anonymousClass1.L$2;
                my0 my0Var2 = (my0) anonymousClass1.L$1;
                stateFlowImpl = (StateFlowImpl) anonymousClass1.L$0;
                p83.b(obj3);
                r6 = tVar3;
                r72 = my0Var2;
                zG = r6.g();
                r62 = r6;
                r7 = r72;
                if (!zG) {
                }
                Object obj4 = stateFlowImpl._state;
                if (wp1Var != null) {
                }
                if (obj != null) {
                }
                if (obj4 != uk2.f26819a) {
                }
                anonymousClass1.L$0 = stateFlowImpl;
                anonymousClass1.L$1 = r7;
                anonymousClass1.L$2 = r62;
                anonymousClass1.L$3 = wp1Var;
                anonymousClass1.L$4 = obj4;
                anonymousClass1.label = 2;
                if (r7.emit(obj2, anonymousClass1) != objD) {
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = anonymousClass1.L$4;
                wp1Var = (wp1) anonymousClass1.L$3;
                t tVar4 = (t) anonymousClass1.L$2;
                my0 my0Var3 = (my0) anonymousClass1.L$1;
                stateFlowImpl = (StateFlowImpl) anonymousClass1.L$0;
                p83.b(obj3);
                r62 = tVar4;
                r7 = my0Var3;
                Object obj42 = stateFlowImpl._state;
                if (wp1Var != null) {
                    eq1.g(wp1Var);
                }
                if (obj != null) {
                    r6 = r62;
                    r72 = r7;
                    if (!pn1.a(obj, obj42)) {
                    }
                    zG = r6.g();
                    r62 = r6;
                    r7 = r72;
                    if (!zG) {
                        anonymousClass1.L$0 = stateFlowImpl;
                        anonymousClass1.L$1 = r72;
                        anonymousClass1.L$2 = r6;
                        anonymousClass1.L$3 = wp1Var;
                        anonymousClass1.L$4 = obj;
                        anonymousClass1.label = 3;
                        Object objD2 = r6.d(anonymousClass1);
                        r62 = r6;
                        r7 = r72;
                        if (objD2 == objD) {
                            return objD;
                        }
                    }
                    Object obj422 = stateFlowImpl._state;
                    if (wp1Var != null) {
                    }
                    if (obj != null) {
                    }
                }
                obj2 = obj422 != uk2.f26819a ? null : obj422;
                anonymousClass1.L$0 = stateFlowImpl;
                anonymousClass1.L$1 = r7;
                anonymousClass1.L$2 = r62;
                anonymousClass1.L$3 = wp1Var;
                anonymousClass1.L$4 = obj422;
                anonymousClass1.label = 2;
                if (r7.emit(obj2, anonymousClass1) != objD) {
                    return objD;
                }
                obj = obj422;
                r6 = r62;
                r72 = r7;
                zG = r6.g();
                r62 = r6;
                r7 = r72;
                if (!zG) {
                }
                Object obj4222 = stateFlowImpl._state;
                if (wp1Var != null) {
                }
                if (obj != null) {
                }
                if (obj4222 != uk2.f26819a) {
                }
                anonymousClass1.L$0 = stateFlowImpl;
                anonymousClass1.L$1 = r7;
                anonymousClass1.L$2 = r62;
                anonymousClass1.L$3 = wp1Var;
                anonymousClass1.L$4 = obj4222;
                anonymousClass1.label = 2;
                if (r7.emit(obj2, anonymousClass1) != objD) {
                }
            }
            r7 = my0Var;
            wp1Var = (wp1) anonymousClass1.getContext().get(wp1.e0);
            obj = null;
            r62 = tVar;
            Object obj42222 = stateFlowImpl._state;
            if (wp1Var != null) {
            }
            if (obj != null) {
            }
            if (obj42222 != uk2.f26819a) {
            }
            anonymousClass1.L$0 = stateFlowImpl;
            anonymousClass1.L$1 = r7;
            anonymousClass1.L$2 = r62;
            anonymousClass1.L$3 = wp1Var;
            anonymousClass1.L$4 = obj42222;
            anonymousClass1.label = 2;
            if (r7.emit(obj2, anonymousClass1) != objD) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // defpackage.cd2
    public boolean compareAndSet(T t, T t2) {
        if (t == null) {
            t = (T) uk2.f26819a;
        }
        if (t2 == null) {
            t2 = (T) uk2.f26819a;
        }
        return o(t, t2);
    }

    @Override // defpackage.my0
    public Object emit(T t, o40<? super k34> o40Var) {
        setValue(t);
        return k34.f23233a;
    }

    @Override // defpackage.cd2
    public T getValue() {
        sr3 sr3Var = uk2.f26819a;
        T t = (T) this._state;
        if (t == sr3Var) {
            return null;
        }
        return t;
    }

    @Override // defpackage.bd2
    public void i() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m0
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public t g() {
        return new t();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m0
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public t[] h(int i) {
        return new t[i];
    }

    @Override // defpackage.cd2
    public void setValue(T t) {
        if (t == null) {
            t = (T) uk2.f26819a;
        }
        o(null, t);
    }
}
