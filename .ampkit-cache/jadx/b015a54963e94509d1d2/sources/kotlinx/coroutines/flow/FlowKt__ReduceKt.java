package kotlinx.coroutines.flow;

import defpackage.k34;
import defpackage.ly0;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.py0;
import defpackage.s31;
import defpackage.t31;
import defpackage.uk2;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: loaded from: classes5.dex */
final /* synthetic */ class FlowKt__ReduceKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> implements my0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref$ObjectRef f23585a;

        public a(Ref$ObjectRef ref$ObjectRef) {
            this.f23585a = ref$ObjectRef;
        }

        @Override // defpackage.my0
        public Object emit(T t, o40<? super k34> o40Var) {
            this.f23585a.element = t;
            throw new AbortFlowException(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class b<T> implements my0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref$ObjectRef f23586a;

        public b(Ref$ObjectRef ref$ObjectRef) {
            this.f23586a = ref$ObjectRef;
        }

        @Override // defpackage.my0
        public Object emit(T t, o40<? super k34> o40Var) {
            this.f23586a.element = t;
            throw new AbortFlowException(this);
        }
    }

    static final class c<T> implements my0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref$ObjectRef<Object> f23587a;

        c(Ref$ObjectRef<Object> ref$ObjectRef) {
            this.f23587a = ref$ObjectRef;
        }

        @Override // defpackage.my0
        public final Object emit(T t, o40<? super k34> o40Var) {
            this.f23587a.element = t;
            return k34.f23233a;
        }
    }

    static final class d<T> implements my0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref$ObjectRef<T> f23588a;

        d(Ref$ObjectRef<T> ref$ObjectRef) {
            this.f23588a = ref$ObjectRef;
        }

        @Override // defpackage.my0
        public final Object emit(T t, o40<? super k34> o40Var) {
            this.f23588a.element = t;
            return k34.f23233a;
        }
    }

    static final class e<T> implements my0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref$ObjectRef<Object> f23589a;

        e(Ref$ObjectRef<Object> ref$ObjectRef) {
            this.f23589a = ref$ObjectRef;
        }

        @Override // defpackage.my0
        public final Object emit(T t, o40<? super k34> o40Var) {
            Ref$ObjectRef<Object> ref$ObjectRef = this.f23589a;
            if (!(ref$ObjectRef.element == uk2.f26819a)) {
                throw new IllegalArgumentException("Flow has more than one element".toString());
            }
            ref$ObjectRef.element = t;
            return k34.f23233a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class f<T> implements my0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref$ObjectRef f23590a;

        public f(Ref$ObjectRef ref$ObjectRef) {
            this.f23590a = ref$ObjectRef;
        }

        @Override // defpackage.my0
        public Object emit(T t, o40<? super k34> o40Var) {
            boolean z;
            Ref$ObjectRef ref$ObjectRef = this.f23590a;
            T t2 = ref$ObjectRef.element;
            T t3 = (T) uk2.f26819a;
            if (t2 == t3) {
                ref$ObjectRef.element = t;
                z = true;
            } else {
                ref$ObjectRef.element = t3;
                z = false;
            }
            if (z) {
                return k34.f23233a;
            }
            throw new AbortFlowException(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object a(ly0<? extends T> ly0Var, o40<? super T> o40Var) {
        FlowKt__ReduceKt$first$1 flowKt__ReduceKt$first$1;
        Ref$ObjectRef ref$ObjectRef;
        AbortFlowException e2;
        my0<? super Object> my0Var;
        if (o40Var instanceof FlowKt__ReduceKt$first$1) {
            flowKt__ReduceKt$first$1 = (FlowKt__ReduceKt$first$1) o40Var;
            int i = flowKt__ReduceKt$first$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$first$1.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$first$1 = new FlowKt__ReduceKt$first$1(o40Var);
            }
        }
        Object obj = flowKt__ReduceKt$first$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = flowKt__ReduceKt$first$1.label;
        if (i2 == 0) {
            p83.b(obj);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            ref$ObjectRef2.element = (T) uk2.f26819a;
            my0<? super Object> aVar = new a<>(ref$ObjectRef2);
            try {
                flowKt__ReduceKt$first$1.L$0 = ref$ObjectRef2;
                flowKt__ReduceKt$first$1.L$1 = aVar;
                flowKt__ReduceKt$first$1.label = 1;
                if (ly0Var.collect(aVar, flowKt__ReduceKt$first$1) == objD) {
                    return objD;
                }
                ref$ObjectRef = ref$ObjectRef2;
            } catch (AbortFlowException e3) {
                ref$ObjectRef = ref$ObjectRef2;
                e2 = e3;
                my0Var = aVar;
                py0.a(e2, my0Var);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            my0Var = (a) flowKt__ReduceKt$first$1.L$1;
            ref$ObjectRef = (Ref$ObjectRef) flowKt__ReduceKt$first$1.L$0;
            try {
                p83.b(obj);
            } catch (AbortFlowException e4) {
                e2 = e4;
                py0.a(e2, my0Var);
            }
        }
        T t = ref$ObjectRef.element;
        if (t != uk2.f26819a) {
            return t;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object b(ly0<? extends T> ly0Var, s31<? super T, ? super o40<? super Boolean>, ? extends Object> s31Var, o40<? super T> o40Var) {
        FlowKt__ReduceKt$first$3 flowKt__ReduceKt$first$3;
        s31<? super T, ? super o40<? super Boolean>, ? extends Object> s31Var2;
        Ref$ObjectRef ref$ObjectRef;
        AbortFlowException e2;
        my0<? super Object> my0Var;
        if (o40Var instanceof FlowKt__ReduceKt$first$3) {
            flowKt__ReduceKt$first$3 = (FlowKt__ReduceKt$first$3) o40Var;
            int i = flowKt__ReduceKt$first$3.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$first$3.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$first$3 = new FlowKt__ReduceKt$first$3(o40Var);
            }
        }
        Object obj = flowKt__ReduceKt$first$3.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = flowKt__ReduceKt$first$3.label;
        if (i2 == 0) {
            p83.b(obj);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            ref$ObjectRef2.element = (T) uk2.f26819a;
            my0<? super Object> flowKt__ReduceKt$first$$inlined$collectWhile$2 = new FlowKt__ReduceKt$first$$inlined$collectWhile$2<>(s31Var, ref$ObjectRef2);
            try {
                flowKt__ReduceKt$first$3.L$0 = s31Var;
                flowKt__ReduceKt$first$3.L$1 = ref$ObjectRef2;
                flowKt__ReduceKt$first$3.L$2 = flowKt__ReduceKt$first$$inlined$collectWhile$2;
                flowKt__ReduceKt$first$3.label = 1;
                if (ly0Var.collect(flowKt__ReduceKt$first$$inlined$collectWhile$2, flowKt__ReduceKt$first$3) == objD) {
                    return objD;
                }
                s31Var2 = s31Var;
                ref$ObjectRef = ref$ObjectRef2;
            } catch (AbortFlowException e3) {
                s31Var2 = s31Var;
                ref$ObjectRef = ref$ObjectRef2;
                e2 = e3;
                my0Var = flowKt__ReduceKt$first$$inlined$collectWhile$2;
                py0.a(e2, my0Var);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            my0Var = (FlowKt__ReduceKt$first$$inlined$collectWhile$2) flowKt__ReduceKt$first$3.L$2;
            ref$ObjectRef = (Ref$ObjectRef) flowKt__ReduceKt$first$3.L$1;
            s31Var2 = (s31) flowKt__ReduceKt$first$3.L$0;
            try {
                p83.b(obj);
            } catch (AbortFlowException e4) {
                e2 = e4;
                py0.a(e2, my0Var);
            }
        }
        T t = ref$ObjectRef.element;
        if (t != uk2.f26819a) {
            return t;
        }
        throw new NoSuchElementException("Expected at least one element matching the predicate " + s31Var2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object c(ly0<? extends T> ly0Var, o40<? super T> o40Var) {
        FlowKt__ReduceKt$firstOrNull$1 flowKt__ReduceKt$firstOrNull$1;
        Ref$ObjectRef ref$ObjectRef;
        AbortFlowException e2;
        my0<? super Object> my0Var;
        if (o40Var instanceof FlowKt__ReduceKt$firstOrNull$1) {
            flowKt__ReduceKt$firstOrNull$1 = (FlowKt__ReduceKt$firstOrNull$1) o40Var;
            int i = flowKt__ReduceKt$firstOrNull$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$firstOrNull$1.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$firstOrNull$1 = new FlowKt__ReduceKt$firstOrNull$1(o40Var);
            }
        }
        Object obj = flowKt__ReduceKt$firstOrNull$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = flowKt__ReduceKt$firstOrNull$1.label;
        if (i2 == 0) {
            p83.b(obj);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            my0<? super Object> bVar = new b<>(ref$ObjectRef2);
            try {
                flowKt__ReduceKt$firstOrNull$1.L$0 = ref$ObjectRef2;
                flowKt__ReduceKt$firstOrNull$1.L$1 = bVar;
                flowKt__ReduceKt$firstOrNull$1.label = 1;
                if (ly0Var.collect(bVar, flowKt__ReduceKt$firstOrNull$1) == objD) {
                    return objD;
                }
                ref$ObjectRef = ref$ObjectRef2;
            } catch (AbortFlowException e3) {
                ref$ObjectRef = ref$ObjectRef2;
                e2 = e3;
                my0Var = bVar;
                py0.a(e2, my0Var);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            my0Var = (b) flowKt__ReduceKt$firstOrNull$1.L$1;
            ref$ObjectRef = (Ref$ObjectRef) flowKt__ReduceKt$firstOrNull$1.L$0;
            try {
                p83.b(obj);
            } catch (AbortFlowException e4) {
                e2 = e4;
                py0.a(e2, my0Var);
            }
        }
        return ref$ObjectRef.element;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object d(ly0<? extends T> ly0Var, s31<? super T, ? super o40<? super Boolean>, ? extends Object> s31Var, o40<? super T> o40Var) {
        FlowKt__ReduceKt$firstOrNull$3 flowKt__ReduceKt$firstOrNull$3;
        Ref$ObjectRef ref$ObjectRef;
        AbortFlowException e2;
        my0<? super Object> my0Var;
        if (o40Var instanceof FlowKt__ReduceKt$firstOrNull$3) {
            flowKt__ReduceKt$firstOrNull$3 = (FlowKt__ReduceKt$firstOrNull$3) o40Var;
            int i = flowKt__ReduceKt$firstOrNull$3.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$firstOrNull$3.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$firstOrNull$3 = new FlowKt__ReduceKt$firstOrNull$3(o40Var);
            }
        }
        Object obj = flowKt__ReduceKt$firstOrNull$3.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = flowKt__ReduceKt$firstOrNull$3.label;
        if (i2 == 0) {
            p83.b(obj);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            my0<? super Object> flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2 = new FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2<>(s31Var, ref$ObjectRef2);
            try {
                flowKt__ReduceKt$firstOrNull$3.L$0 = ref$ObjectRef2;
                flowKt__ReduceKt$firstOrNull$3.L$1 = flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2;
                flowKt__ReduceKt$firstOrNull$3.label = 1;
                if (ly0Var.collect(flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2, flowKt__ReduceKt$firstOrNull$3) == objD) {
                    return objD;
                }
                ref$ObjectRef = ref$ObjectRef2;
            } catch (AbortFlowException e3) {
                ref$ObjectRef = ref$ObjectRef2;
                e2 = e3;
                my0Var = flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2;
                py0.a(e2, my0Var);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            my0Var = (FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2) flowKt__ReduceKt$firstOrNull$3.L$1;
            ref$ObjectRef = (Ref$ObjectRef) flowKt__ReduceKt$firstOrNull$3.L$0;
            try {
                p83.b(obj);
            } catch (AbortFlowException e4) {
                e2 = e4;
                py0.a(e2, my0Var);
            }
        }
        return ref$ObjectRef.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T, R> Object e(ly0<? extends T> ly0Var, R r, t31<? super R, ? super T, ? super o40<? super R>, ? extends Object> t31Var, o40<? super R> o40Var) {
        FlowKt__ReduceKt$fold$1 flowKt__ReduceKt$fold$1;
        Ref$ObjectRef ref$ObjectRef;
        if (o40Var instanceof FlowKt__ReduceKt$fold$1) {
            flowKt__ReduceKt$fold$1 = (FlowKt__ReduceKt$fold$1) o40Var;
            int i = flowKt__ReduceKt$fold$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$fold$1.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$fold$1 = new FlowKt__ReduceKt$fold$1(o40Var);
            }
        }
        Object obj = flowKt__ReduceKt$fold$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = flowKt__ReduceKt$fold$1.label;
        if (i2 == 0) {
            p83.b(obj);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            ref$ObjectRef2.element = r;
            my0<? super Object> flowKt__ReduceKt$fold$2 = new FlowKt__ReduceKt$fold$2<>(ref$ObjectRef2, t31Var);
            flowKt__ReduceKt$fold$1.L$0 = ref$ObjectRef2;
            flowKt__ReduceKt$fold$1.label = 1;
            if (ly0Var.collect(flowKt__ReduceKt$fold$2, flowKt__ReduceKt$fold$1) == objD) {
                return objD;
            }
            ref$ObjectRef = ref$ObjectRef2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ref$ObjectRef = (Ref$ObjectRef) flowKt__ReduceKt$fold$1.L$0;
            p83.b(obj);
        }
        return ref$ObjectRef.element;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object f(ly0<? extends T> ly0Var, o40<? super T> o40Var) {
        FlowKt__ReduceKt$last$1 flowKt__ReduceKt$last$1;
        Ref$ObjectRef ref$ObjectRef;
        if (o40Var instanceof FlowKt__ReduceKt$last$1) {
            flowKt__ReduceKt$last$1 = (FlowKt__ReduceKt$last$1) o40Var;
            int i = flowKt__ReduceKt$last$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$last$1.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$last$1 = new FlowKt__ReduceKt$last$1(o40Var);
            }
        }
        Object obj = flowKt__ReduceKt$last$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = flowKt__ReduceKt$last$1.label;
        if (i2 == 0) {
            p83.b(obj);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            ref$ObjectRef2.element = (T) uk2.f26819a;
            my0<? super Object> cVar = new c<>(ref$ObjectRef2);
            flowKt__ReduceKt$last$1.L$0 = ref$ObjectRef2;
            flowKt__ReduceKt$last$1.label = 1;
            if (ly0Var.collect(cVar, flowKt__ReduceKt$last$1) == objD) {
                return objD;
            }
            ref$ObjectRef = ref$ObjectRef2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ref$ObjectRef = (Ref$ObjectRef) flowKt__ReduceKt$last$1.L$0;
            p83.b(obj);
        }
        T t = ref$ObjectRef.element;
        if (t != uk2.f26819a) {
            return t;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object g(ly0<? extends T> ly0Var, o40<? super T> o40Var) {
        FlowKt__ReduceKt$lastOrNull$1 flowKt__ReduceKt$lastOrNull$1;
        Ref$ObjectRef ref$ObjectRef;
        if (o40Var instanceof FlowKt__ReduceKt$lastOrNull$1) {
            flowKt__ReduceKt$lastOrNull$1 = (FlowKt__ReduceKt$lastOrNull$1) o40Var;
            int i = flowKt__ReduceKt$lastOrNull$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$lastOrNull$1.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$lastOrNull$1 = new FlowKt__ReduceKt$lastOrNull$1(o40Var);
            }
        }
        Object obj = flowKt__ReduceKt$lastOrNull$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = flowKt__ReduceKt$lastOrNull$1.label;
        if (i2 == 0) {
            p83.b(obj);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            my0<? super Object> dVar = new d<>(ref$ObjectRef2);
            flowKt__ReduceKt$lastOrNull$1.L$0 = ref$ObjectRef2;
            flowKt__ReduceKt$lastOrNull$1.label = 1;
            if (ly0Var.collect(dVar, flowKt__ReduceKt$lastOrNull$1) == objD) {
                return objD;
            }
            ref$ObjectRef = ref$ObjectRef2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ref$ObjectRef = (Ref$ObjectRef) flowKt__ReduceKt$lastOrNull$1.L$0;
            p83.b(obj);
        }
        return ref$ObjectRef.element;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, sr3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <S, T extends S> Object h(ly0<? extends T> ly0Var, t31<? super S, ? super T, ? super o40<? super S>, ? extends Object> t31Var, o40<? super S> o40Var) {
        FlowKt__ReduceKt$reduce$1 flowKt__ReduceKt$reduce$1;
        Ref$ObjectRef ref$ObjectRef;
        if (o40Var instanceof FlowKt__ReduceKt$reduce$1) {
            flowKt__ReduceKt$reduce$1 = (FlowKt__ReduceKt$reduce$1) o40Var;
            int i = flowKt__ReduceKt$reduce$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$reduce$1.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$reduce$1 = new FlowKt__ReduceKt$reduce$1(o40Var);
            }
        }
        Object obj = flowKt__ReduceKt$reduce$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = flowKt__ReduceKt$reduce$1.label;
        if (i2 == 0) {
            p83.b(obj);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            ref$ObjectRef2.element = uk2.f26819a;
            my0<? super Object> flowKt__ReduceKt$reduce$2 = new FlowKt__ReduceKt$reduce$2<>(ref$ObjectRef2, t31Var);
            flowKt__ReduceKt$reduce$1.L$0 = ref$ObjectRef2;
            flowKt__ReduceKt$reduce$1.label = 1;
            if (ly0Var.collect(flowKt__ReduceKt$reduce$2, flowKt__ReduceKt$reduce$1) == objD) {
                return objD;
            }
            ref$ObjectRef = ref$ObjectRef2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ref$ObjectRef = (Ref$ObjectRef) flowKt__ReduceKt$reduce$1.L$0;
            p83.b(obj);
        }
        T t = ref$ObjectRef.element;
        if (t != uk2.f26819a) {
            return t;
        }
        throw new NoSuchElementException("Empty flow can't be reduced");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object i(ly0<? extends T> ly0Var, o40<? super T> o40Var) {
        FlowKt__ReduceKt$single$1 flowKt__ReduceKt$single$1;
        Ref$ObjectRef ref$ObjectRef;
        if (o40Var instanceof FlowKt__ReduceKt$single$1) {
            flowKt__ReduceKt$single$1 = (FlowKt__ReduceKt$single$1) o40Var;
            int i = flowKt__ReduceKt$single$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$single$1.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$single$1 = new FlowKt__ReduceKt$single$1(o40Var);
            }
        }
        Object obj = flowKt__ReduceKt$single$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = flowKt__ReduceKt$single$1.label;
        if (i2 == 0) {
            p83.b(obj);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            ref$ObjectRef2.element = (T) uk2.f26819a;
            my0<? super Object> eVar = new e<>(ref$ObjectRef2);
            flowKt__ReduceKt$single$1.L$0 = ref$ObjectRef2;
            flowKt__ReduceKt$single$1.label = 1;
            if (ly0Var.collect(eVar, flowKt__ReduceKt$single$1) == objD) {
                return objD;
            }
            ref$ObjectRef = ref$ObjectRef2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ref$ObjectRef = (Ref$ObjectRef) flowKt__ReduceKt$single$1.L$0;
            p83.b(obj);
        }
        T t = ref$ObjectRef.element;
        if (t != uk2.f26819a) {
            return t;
        }
        throw new NoSuchElementException("Flow is empty");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object j(ly0<? extends T> ly0Var, o40<? super T> o40Var) {
        FlowKt__ReduceKt$singleOrNull$1 flowKt__ReduceKt$singleOrNull$1;
        Ref$ObjectRef ref$ObjectRef;
        AbortFlowException e2;
        my0<? super Object> my0Var;
        if (o40Var instanceof FlowKt__ReduceKt$singleOrNull$1) {
            flowKt__ReduceKt$singleOrNull$1 = (FlowKt__ReduceKt$singleOrNull$1) o40Var;
            int i = flowKt__ReduceKt$singleOrNull$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$singleOrNull$1.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$singleOrNull$1 = new FlowKt__ReduceKt$singleOrNull$1(o40Var);
            }
        }
        Object obj = flowKt__ReduceKt$singleOrNull$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = flowKt__ReduceKt$singleOrNull$1.label;
        if (i2 == 0) {
            p83.b(obj);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            ref$ObjectRef2.element = (T) uk2.f26819a;
            my0<? super Object> fVar = new f<>(ref$ObjectRef2);
            try {
                flowKt__ReduceKt$singleOrNull$1.L$0 = ref$ObjectRef2;
                flowKt__ReduceKt$singleOrNull$1.L$1 = fVar;
                flowKt__ReduceKt$singleOrNull$1.label = 1;
                if (ly0Var.collect(fVar, flowKt__ReduceKt$singleOrNull$1) == objD) {
                    return objD;
                }
                ref$ObjectRef = ref$ObjectRef2;
            } catch (AbortFlowException e3) {
                ref$ObjectRef = ref$ObjectRef2;
                e2 = e3;
                my0Var = fVar;
                py0.a(e2, my0Var);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            my0Var = (f) flowKt__ReduceKt$singleOrNull$1.L$1;
            ref$ObjectRef = (Ref$ObjectRef) flowKt__ReduceKt$singleOrNull$1.L$0;
            try {
                p83.b(obj);
            } catch (AbortFlowException e4) {
                e2 = e4;
                py0.a(e2, my0Var);
            }
        }
        T t = ref$ObjectRef.element;
        if (t == uk2.f26819a) {
            return null;
        }
        return t;
    }
}
