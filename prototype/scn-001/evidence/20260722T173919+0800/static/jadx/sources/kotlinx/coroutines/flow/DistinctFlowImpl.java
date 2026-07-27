package kotlinx.coroutines.flow;

import defpackage.e31;
import defpackage.k34;
import defpackage.ly0;
import defpackage.my0;
import defpackage.o40;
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
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(T r6, defpackage.o40<? super defpackage.k34> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof kotlinx.coroutines.flow.DistinctFlowImpl$collect$2$emit$1
                if (r0 == 0) goto L13
                r0 = r7
                kotlinx.coroutines.flow.DistinctFlowImpl$collect$2$emit$1 r0 = (kotlinx.coroutines.flow.DistinctFlowImpl$collect$2$emit$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                kotlinx.coroutines.flow.DistinctFlowImpl$collect$2$emit$1 r0 = new kotlinx.coroutines.flow.DistinctFlowImpl$collect$2$emit$1
                r0.<init>(r5, r7)
            L18:
                java.lang.Object r7 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                defpackage.p83.b(r7)
                goto L67
            L29:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L31:
                defpackage.p83.b(r7)
                kotlinx.coroutines.flow.DistinctFlowImpl<T> r7 = r5.f23559a
                e31<T, java.lang.Object> r7 = r7.f23557b
                java.lang.Object r7 = r7.invoke(r6)
                kotlin.jvm.internal.Ref$ObjectRef<java.lang.Object> r2 = r5.f23560b
                T r2 = r2.element
                sr3 r4 = defpackage.uk2.f26819a
                if (r2 == r4) goto L58
                kotlinx.coroutines.flow.DistinctFlowImpl<T> r4 = r5.f23559a
                s31<java.lang.Object, java.lang.Object, java.lang.Boolean> r4 = r4.f23558c
                java.lang.Object r2 = r4.invoke(r2, r7)
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 != 0) goto L55
                goto L58
            L55:
                k34 r6 = defpackage.k34.f23233a
                return r6
            L58:
                kotlin.jvm.internal.Ref$ObjectRef<java.lang.Object> r2 = r5.f23560b
                r2.element = r7
                my0<T> r7 = r5.f23561c
                r0.label = r3
                java.lang.Object r6 = r7.emit(r6, r0)
                if (r6 != r1) goto L67
                return r1
            L67:
                k34 r6 = defpackage.k34.f23233a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.DistinctFlowImpl.AnonymousClass2.emit(java.lang.Object, o40):java.lang.Object");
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
