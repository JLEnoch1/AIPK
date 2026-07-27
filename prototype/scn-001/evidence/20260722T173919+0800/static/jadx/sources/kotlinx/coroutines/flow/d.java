package kotlinx.coroutines.flow;

import defpackage.g13;
import defpackage.k34;
import defpackage.ly0;
import defpackage.my0;
import defpackage.o40;
import defpackage.s31;

/* JADX INFO: loaded from: classes5.dex */
final /* synthetic */ class d {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> implements ly0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f23614a;

        public a(Object obj) {
            this.f23614a = obj;
        }

        @Override // defpackage.ly0
        public Object collect(my0<? super T> my0Var, o40<? super k34> o40Var) {
            Object objEmit = my0Var.emit((Object) this.f23614a, o40Var);
            return objEmit == kotlin.coroutines.intrinsics.b.d() ? objEmit : k34.f23233a;
        }
    }

    public static final <T> ly0<T> a(s31<? super g13<? super T>, ? super o40<? super k34>, ? extends Object> s31Var) {
        return new CallbackFlowBuilder(s31Var, null, 0, null, 14, null);
    }

    public static final <T> ly0<T> b(s31<? super my0<? super T>, ? super o40<? super k34>, ? extends Object> s31Var) {
        return new o(s31Var);
    }

    public static final <T> ly0<T> c(T t) {
        return new a(t);
    }
}
