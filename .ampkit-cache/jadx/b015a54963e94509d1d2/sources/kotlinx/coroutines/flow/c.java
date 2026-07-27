package kotlinx.coroutines.flow;

import defpackage.cd2;
import defpackage.e50;
import defpackage.fp3;
import defpackage.g13;
import defpackage.k34;
import defpackage.ly0;
import defpackage.my0;
import defpackage.o40;
import defpackage.s31;
import defpackage.t31;
import defpackage.wp1;
import java.util.Collection;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ReceiveChannel;

/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public static final <T> ly0<T> A(ly0<? extends T> ly0Var, s31<? super T, ? super o40<? super k34>, ? extends Object> s31Var) {
        return FlowKt__TransformKt.a(ly0Var, s31Var);
    }

    public static final <S, T extends S> Object B(ly0<? extends T> ly0Var, t31<? super S, ? super T, ? super o40<? super S>, ? extends Object> t31Var, o40<? super S> o40Var) {
        return FlowKt__ReduceKt.h(ly0Var, t31Var, o40Var);
    }

    public static final <T> Object C(ly0<? extends T> ly0Var, o40<? super T> o40Var) {
        return FlowKt__ReduceKt.i(ly0Var, o40Var);
    }

    public static final <T> Object D(ly0<? extends T> ly0Var, o40<? super T> o40Var) {
        return FlowKt__ReduceKt.j(ly0Var, o40Var);
    }

    public static final <T> ly0<T> E(ly0<? extends T> ly0Var, int i) {
        return FlowKt__LimitKt.d(ly0Var, i);
    }

    public static final <T, C extends Collection<? super T>> Object F(ly0<? extends T> ly0Var, C c2, o40<? super C> o40Var) {
        return FlowKt__CollectionKt.a(ly0Var, c2, o40Var);
    }

    public static final <T, R> ly0<R> G(ly0<? extends T> ly0Var, t31<? super my0<? super R>, ? super T, ? super o40<? super k34>, ? extends Object> t31Var) {
        return FlowKt__MergeKt.b(ly0Var, t31Var);
    }

    public static final <T> fp3<T> a(cd2<T> cd2Var) {
        return j.a(cd2Var);
    }

    public static final <T> ly0<T> b(ly0<? extends T> ly0Var, int i, BufferOverflow bufferOverflow) {
        return e.a(ly0Var, i, bufferOverflow);
    }

    public static final <T> ly0<T> d(s31<? super g13<? super T>, ? super o40<? super k34>, ? extends Object> s31Var) {
        return d.a(s31Var);
    }

    public static final <T> ly0<T> e(ly0<? extends T> ly0Var, t31<? super my0<? super T>, ? super Throwable, ? super o40<? super k34>, ? extends Object> t31Var) {
        return FlowKt__ErrorsKt.a(ly0Var, t31Var);
    }

    public static final <T> Object f(ly0<? extends T> ly0Var, my0<? super T> my0Var, o40<? super Throwable> o40Var) {
        return FlowKt__ErrorsKt.b(ly0Var, my0Var, o40Var);
    }

    public static final Object g(ly0<?> ly0Var, o40<? super k34> o40Var) {
        return FlowKt__CollectKt.a(ly0Var, o40Var);
    }

    public static final <T> Object h(ly0<? extends T> ly0Var, s31<? super T, ? super o40<? super k34>, ? extends Object> s31Var, o40<? super k34> o40Var) {
        return FlowKt__CollectKt.b(ly0Var, s31Var, o40Var);
    }

    public static final <T> Object i(ly0<? extends T> ly0Var, o40<? super Integer> o40Var) {
        return FlowKt__CountKt.a(ly0Var, o40Var);
    }

    public static final <T> Object j(ly0<? extends T> ly0Var, s31<? super T, ? super o40<? super Boolean>, ? extends Object> s31Var, o40<? super Integer> o40Var) {
        return FlowKt__CountKt.b(ly0Var, s31Var, o40Var);
    }

    public static final <T> ly0<T> k(ly0<? extends T> ly0Var) {
        return FlowKt__DistinctKt.a(ly0Var);
    }

    public static final <T> Object l(my0<? super T> my0Var, ly0<? extends T> ly0Var, o40<? super k34> o40Var) {
        return FlowKt__CollectKt.c(my0Var, ly0Var, o40Var);
    }

    public static final <T> Object m(my0<? super T> my0Var, ReceiveChannel<? extends T> receiveChannel, o40<? super k34> o40Var) {
        return FlowKt__ChannelsKt.b(my0Var, receiveChannel, o40Var);
    }

    public static final void n(my0<?> my0Var) {
        FlowKt__EmittersKt.b(my0Var);
    }

    public static final <T> Object o(ly0<? extends T> ly0Var, o40<? super T> o40Var) {
        return FlowKt__ReduceKt.a(ly0Var, o40Var);
    }

    public static final <T> Object p(ly0<? extends T> ly0Var, s31<? super T, ? super o40<? super Boolean>, ? extends Object> s31Var, o40<? super T> o40Var) {
        return FlowKt__ReduceKt.b(ly0Var, s31Var, o40Var);
    }

    public static final <T> Object q(ly0<? extends T> ly0Var, o40<? super T> o40Var) {
        return FlowKt__ReduceKt.c(ly0Var, o40Var);
    }

    public static final <T> Object r(ly0<? extends T> ly0Var, s31<? super T, ? super o40<? super Boolean>, ? extends Object> s31Var, o40<? super T> o40Var) {
        return FlowKt__ReduceKt.d(ly0Var, s31Var, o40Var);
    }

    public static final ReceiveChannel<k34> s(e50 e50Var, long j, long j2) {
        return FlowKt__DelayKt.a(e50Var, j, j2);
    }

    public static final <T> ly0<T> u(s31<? super my0<? super T>, ? super o40<? super k34>, ? extends Object> s31Var) {
        return d.b(s31Var);
    }

    public static final <T> ly0<T> v(T t) {
        return d.c(t);
    }

    public static final <T> Object w(ly0<? extends T> ly0Var, o40<? super T> o40Var) {
        return FlowKt__ReduceKt.f(ly0Var, o40Var);
    }

    public static final <T> Object x(ly0<? extends T> ly0Var, o40<? super T> o40Var) {
        return FlowKt__ReduceKt.g(ly0Var, o40Var);
    }

    public static final <T> wp1 y(ly0<? extends T> ly0Var, e50 e50Var) {
        return FlowKt__CollectKt.d(ly0Var, e50Var);
    }

    public static final <T, R> ly0<R> z(ly0<? extends T> ly0Var, s31<? super T, ? super o40<? super R>, ? extends Object> s31Var) {
        return FlowKt__MergeKt.a(ly0Var, s31Var);
    }
}
