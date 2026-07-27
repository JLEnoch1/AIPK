package kotlinx.coroutines.flow;

import defpackage.k34;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.t31;
import defpackage.uk2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes5.dex */
final class FlowKt__ReduceKt$reduce$2<T> implements my0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Ref$ObjectRef<Object> f23597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ t31<S, T, o40<? super S>, Object> f23598b;

    /* JADX WARN: Multi-variable type inference failed */
    FlowKt__ReduceKt$reduce$2(Ref$ObjectRef<Object> ref$ObjectRef, t31<? super S, ? super T, ? super o40<? super S>, ? extends Object> t31Var) {
        this.f23597a = ref$ObjectRef;
        this.f23598b = t31Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.my0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(T t, o40<? super k34> o40Var) {
        FlowKt__ReduceKt$reduce$2$emit$1 flowKt__ReduceKt$reduce$2$emit$1;
        Ref$ObjectRef<Object> ref$ObjectRef;
        Ref$ObjectRef<Object> ref$ObjectRef2;
        if (o40Var instanceof FlowKt__ReduceKt$reduce$2$emit$1) {
            flowKt__ReduceKt$reduce$2$emit$1 = (FlowKt__ReduceKt$reduce$2$emit$1) o40Var;
            int i = flowKt__ReduceKt$reduce$2$emit$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$reduce$2$emit$1.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$reduce$2$emit$1 = new FlowKt__ReduceKt$reduce$2$emit$1(this, o40Var);
            }
        }
        Object obj = flowKt__ReduceKt$reduce$2$emit$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = flowKt__ReduceKt$reduce$2$emit$1.label;
        if (i2 == 0) {
            p83.b(obj);
            ref$ObjectRef = this.f23597a;
            Object obj2 = ref$ObjectRef.element;
            if (obj2 != uk2.f26819a) {
                t31<S, T, o40<? super S>, Object> t31Var = this.f23598b;
                flowKt__ReduceKt$reduce$2$emit$1.L$0 = ref$ObjectRef;
                flowKt__ReduceKt$reduce$2$emit$1.label = 1;
                Object objInvoke = t31Var.invoke((S) obj2, t, flowKt__ReduceKt$reduce$2$emit$1);
                if (objInvoke == objD) {
                    return objD;
                }
                obj = objInvoke;
                ref$ObjectRef2 = ref$ObjectRef;
            }
            ref$ObjectRef.element = t;
            return k34.f23233a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ref$ObjectRef2 = (Ref$ObjectRef) flowKt__ReduceKt$reduce$2$emit$1.L$0;
        p83.b(obj);
        Object obj3 = obj;
        ref$ObjectRef = ref$ObjectRef2;
        t = (T) obj3;
        ref$ObjectRef.element = t;
        return k34.f23233a;
    }
}
