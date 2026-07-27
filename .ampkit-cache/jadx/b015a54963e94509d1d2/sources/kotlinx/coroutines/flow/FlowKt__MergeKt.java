package kotlinx.coroutines.flow;

import defpackage.bs3;
import defpackage.k34;
import defpackage.ly0;
import defpackage.my0;
import defpackage.o40;
import defpackage.s31;
import defpackage.t31;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: loaded from: classes5.dex */
final /* synthetic */ class FlowKt__MergeKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f23584a = bs3.b("kotlinx.coroutines.flow.defaultConcurrency", 16, 1, Integer.MAX_VALUE);

    public static final <T, R> ly0<R> a(ly0<? extends T> ly0Var, s31<? super T, ? super o40<? super R>, ? extends Object> s31Var) {
        return c.G(ly0Var, new FlowKt__MergeKt$mapLatest$1(s31Var, null));
    }

    public static final <T, R> ly0<R> b(ly0<? extends T> ly0Var, t31<? super my0<? super R>, ? super T, ? super o40<? super k34>, ? extends Object> t31Var) {
        return new ChannelFlowTransformLatest(t31Var, ly0Var, null, 0, null, 28, null);
    }
}
