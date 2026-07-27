package kotlinx.coroutines.flow.internal;

import defpackage.k34;
import defpackage.my0;
import defpackage.o40;
import defpackage.t31;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes5.dex */
/* synthetic */ class SafeCollectorKt$emitFun$1 extends FunctionReferenceImpl implements t31<my0<? super Object>, Object, o40<? super k34>, Object> {
    public static final SafeCollectorKt$emitFun$1 INSTANCE = new SafeCollectorKt$emitFun$1();

    SafeCollectorKt$emitFun$1() {
        super(3, my0.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(my0<Object> my0Var, Object obj, o40<? super k34> o40Var) {
        return my0Var.emit(obj, o40Var);
    }

    @Override // defpackage.t31
    public /* bridge */ /* synthetic */ Object invoke(my0<? super Object> my0Var, Object obj, o40<? super k34> o40Var) {
        return invoke2((my0<Object>) my0Var, obj, o40Var);
    }
}
