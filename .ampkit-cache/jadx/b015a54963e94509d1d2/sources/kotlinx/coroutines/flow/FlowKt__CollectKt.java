package kotlinx.coroutines.flow;

import defpackage.e50;
import defpackage.k34;
import defpackage.lq;
import defpackage.ly0;
import defpackage.my0;
import defpackage.o40;
import defpackage.s31;
import defpackage.uf2;
import defpackage.wp1;

/* JADX INFO: loaded from: classes5.dex */
final /* synthetic */ class FlowKt__CollectKt {
    public static final Object a(ly0<?> ly0Var, o40<? super k34> o40Var) {
        Object objCollect = ly0Var.collect(uf2.f26778a, o40Var);
        return objCollect == kotlin.coroutines.intrinsics.b.d() ? objCollect : k34.f23233a;
    }

    public static final <T> Object b(ly0<? extends T> ly0Var, s31<? super T, ? super o40<? super k34>, ? extends Object> s31Var, o40<? super k34> o40Var) {
        Object objG = c.g(e.b(c.z(ly0Var, s31Var), 0, null, 2, null), o40Var);
        return objG == kotlin.coroutines.intrinsics.b.d() ? objG : k34.f23233a;
    }

    public static final <T> Object c(my0<? super T> my0Var, ly0<? extends T> ly0Var, o40<? super k34> o40Var) {
        c.n(my0Var);
        Object objCollect = ly0Var.collect(my0Var, o40Var);
        return objCollect == kotlin.coroutines.intrinsics.b.d() ? objCollect : k34.f23233a;
    }

    public static final <T> wp1 d(ly0<? extends T> ly0Var, e50 e50Var) {
        return lq.b(e50Var, null, null, new FlowKt__CollectKt$launchIn$1(ly0Var, null), 3, null);
    }
}
