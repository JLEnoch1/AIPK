package kotlinx.coroutines.flow;

import defpackage.e31;
import defpackage.k34;
import defpackage.ly0;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import defpackage.uk2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes5.dex */
final class DistinctFlowImpl<T> implements ly0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ly0<T> f23556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e31<T, Object> f23557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s31<Object, Object, Boolean> f23558c;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.DistinctFlowImpl$collect$2, reason: invalid class name */
    static final class AnonymousClass2<T> implements my0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DistinctFlowImpl<T> f23559a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref$ObjectRef<Object> f23560b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ my0<T> f23561c;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(DistinctFlowImpl<T> distinctFlowImpl, Ref$ObjectRef<Object> ref$ObjectRef, my0<? super T> my0Var) {
            this.f23559a = distinctFlowImpl;
            this.f23560b = ref$ObjectRef;
            this.f23561c = my0Var;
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
            DistinctFlowImpl$collect$2$emit$1 distinctFlowImpl$collect$2$emit$1;
            if (o40Var instanceof DistinctFlowImpl$collect$2$emit$1) {
                distinctFlowImpl$collect$2$emit$1 = (DistinctFlowImpl$collect$2$emit$1) o40Var;
                int i = distinctFlowImpl$collect$2$emit$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    distinctFlowImpl$collect$2$emit$1.label = i - Integer.MIN_VALUE;
                } else {
                    distinctFlowImpl$collect$2$emit$1 = new DistinctFlowImpl$collect$2$emit$1(this, o40Var);
                }
            }
            Object obj = distinctFlowImpl$collect$2$emit$1.result;
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i2 = distinctFlowImpl$collect$2$emit$1.label;
            if (i2 == 0) {
                p83.b(obj);
                T t2 = (T) this.f23559a.f23557b.invoke(t);
                Object obj2 = this.f23560b.element;
                if (obj2 != uk2.f26819a && this.f23559a.f23558c.invoke(obj2, t2).booleanValue()) {
                    return k34.f23233a;
                }
                this.f23560b.element = t2;
                my0<T> my0Var = this.f23561c;
                distinctFlowImpl$collect$2$emit$1.label = 1;
                if (my0Var.emit(t, distinctFlowImpl$collect$2$emit$1) == objD) {
                    return objD;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p83.b(obj);
            }
            return k34.f23233a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DistinctFlowImpl(ly0<? extends T> ly0Var, e31<? super T, ? extends Object> e31Var, s31<Object, Object, Boolean> s31Var) {
        this.f23556a = ly0Var;
        this.f23557b = e31Var;
        this.f23558c = s31Var;
    }

    @Override // defpackage.ly0
    public Object collect(my0<? super T> my0Var, o40<? super k34> o40Var) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = (T) uk2.f26819a;
        Object objCollect = this.f23556a.collect(new AnonymousClass2(this, ref$ObjectRef, my0Var), o40Var);
        return objCollect == kotlin.coroutines.intrinsics.b.d() ? objCollect : k34.f23233a;
    }
}
