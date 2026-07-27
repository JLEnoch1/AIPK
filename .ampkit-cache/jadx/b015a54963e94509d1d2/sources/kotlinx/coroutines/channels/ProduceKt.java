package kotlinx.coroutines.channels;

import defpackage.c31;
import defpackage.e31;
import defpackage.e50;
import defpackage.g13;
import defpackage.k34;
import defpackage.lu;
import defpackage.m90;
import defpackage.mu;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import defpackage.wp1;
import defpackage.zv;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes5.dex */
public final class ProduceKt {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(g13<?> g13Var, c31<k34> c31Var, o40<? super k34> o40Var) {
        ProduceKt$awaitClose$1 produceKt$awaitClose$1;
        if (o40Var instanceof ProduceKt$awaitClose$1) {
            produceKt$awaitClose$1 = (ProduceKt$awaitClose$1) o40Var;
            int i = produceKt$awaitClose$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                produceKt$awaitClose$1.label = i - Integer.MIN_VALUE;
            } else {
                produceKt$awaitClose$1 = new ProduceKt$awaitClose$1(o40Var);
            }
        }
        Object obj = produceKt$awaitClose$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = produceKt$awaitClose$1.label;
        try {
            if (i2 == 0) {
                p83.b(obj);
                if (!(produceKt$awaitClose$1.getContext().get(wp1.e0) == g13Var)) {
                    throw new IllegalStateException("awaitClose() can only be invoked from the producer context".toString());
                }
                produceKt$awaitClose$1.L$0 = g13Var;
                produceKt$awaitClose$1.L$1 = c31Var;
                produceKt$awaitClose$1.label = 1;
                final mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(produceKt$awaitClose$1), 1);
                muVar.A();
                g13Var.a(new e31<Throwable, k34>() { // from class: kotlinx.coroutines.channels.ProduceKt$awaitClose$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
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
                        lu<k34> luVar = muVar;
                        Result.a aVar = Result.Companion;
                        luVar.resumeWith(Result.m788constructorimpl(k34.f23233a));
                    }
                });
                Object objX = muVar.x();
                if (objX == kotlin.coroutines.intrinsics.b.d()) {
                    m90.c(produceKt$awaitClose$1);
                }
                if (objX == objD) {
                    return objD;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c31Var = (c31) produceKt$awaitClose$1.L$1;
                p83.b(obj);
            }
            c31Var.invoke();
            return k34.f23233a;
        } catch (Throwable th) {
            c31Var.invoke();
            throw th;
        }
    }

    public static final <E> ReceiveChannel<E> b(e50 e50Var, CoroutineContext coroutineContext, int i, s31<? super g13<? super E>, ? super o40<? super k34>, ? extends Object> s31Var) {
        return c(e50Var, coroutineContext, i, BufferOverflow.SUSPEND, CoroutineStart.DEFAULT, null, s31Var);
    }

    public static final <E> ReceiveChannel<E> c(e50 e50Var, CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow, CoroutineStart coroutineStart, e31<? super Throwable, k34> e31Var, s31<? super g13<? super E>, ? super o40<? super k34>, ? extends Object> s31Var) {
        c cVar = new c(CoroutineContextKt.d(e50Var, coroutineContext), zv.b(i, bufferOverflow, null, 4, null));
        if (e31Var != null) {
            cVar.D(e31Var);
        }
        cVar.I0(coroutineStart, cVar, s31Var);
        return cVar;
    }

    public static /* synthetic */ ReceiveChannel d(e50 e50Var, CoroutineContext coroutineContext, int i, s31 s31Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return b(e50Var, coroutineContext, i, s31Var);
    }

    public static /* synthetic */ ReceiveChannel e(e50 e50Var, CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow, CoroutineStart coroutineStart, e31 e31Var, s31 s31Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        int i3 = (i2 & 2) != 0 ? 0 : i;
        if ((i2 & 4) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        BufferOverflow bufferOverflow2 = bufferOverflow;
        if ((i2 & 8) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        CoroutineStart coroutineStart2 = coroutineStart;
        if ((i2 & 16) != 0) {
            e31Var = null;
        }
        return c(e50Var, coroutineContext2, i3, bufferOverflow2, coroutineStart2, e31Var, s31Var);
    }
}
