package kotlinx.coroutines.flow.internal;

import defpackage.c31;
import defpackage.e50;
import defpackage.j90;
import defpackage.k34;
import defpackage.ly0;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.qe3;
import defpackage.s31;
import defpackage.t31;
import defpackage.uk1;
import defpackage.vv;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2", f = "Combine.kt", l = {57, 79, 82}, m = "invokeSuspend")
final class CombineKt$combineInternal$2 extends SuspendLambda implements s31<e50, o40<? super k34>, Object> {
    final /* synthetic */ c31<T[]> $arrayFactory;
    final /* synthetic */ ly0<T>[] $flows;
    final /* synthetic */ my0<R> $this_combineInternal;
    final /* synthetic */ t31<my0<? super R>, T[], o40<? super k34>, Object> $transform;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1, reason: invalid class name */
    @j90(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1", f = "Combine.kt", l = {34}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements s31<e50, o40<? super k34>, Object> {
        final /* synthetic */ ly0<T>[] $flows;
        final /* synthetic */ int $i;
        final /* synthetic */ AtomicInteger $nonClosed;
        final /* synthetic */ vv<uk1<Object>> $resultChannel;
        int label;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1$1, reason: invalid class name and collision with other inner class name */
        static final class C07031<T> implements my0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ vv<uk1<Object>> f23621a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f23622b;

            C07031(vv<uk1<Object>> vvVar, int i) {
                this.f23621a = vvVar;
                this.f23622b = i;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // defpackage.my0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(T r7, defpackage.o40<? super defpackage.k34> r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1$1$emit$1
                    if (r0 == 0) goto L13
                    r0 = r8
                    kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1$1$emit$1 r0 = (kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1$1$emit$1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1$1$emit$1 r0 = new kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1$1$emit$1
                    r0.<init>(r6, r8)
                L18:
                    java.lang.Object r8 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
                    int r2 = r0.label
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L38
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    defpackage.p83.b(r8)
                    goto L56
                L2c:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L34:
                    defpackage.p83.b(r8)
                    goto L4d
                L38:
                    defpackage.p83.b(r8)
                    vv<uk1<java.lang.Object>> r8 = r6.f23621a
                    uk1 r2 = new uk1
                    int r5 = r6.f23622b
                    r2.<init>(r5, r7)
                    r0.label = r4
                    java.lang.Object r7 = r8.m(r2, r0)
                    if (r7 != r1) goto L4d
                    return r1
                L4d:
                    r0.label = r3
                    java.lang.Object r7 = defpackage.eh4.a(r0)
                    if (r7 != r1) goto L56
                    return r1
                L56:
                    k34 r7 = defpackage.k34.f23233a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2.AnonymousClass1.C07031.emit(java.lang.Object, o40):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(ly0<? extends T>[] ly0VarArr, int i, AtomicInteger atomicInteger, vv<uk1<Object>> vvVar, o40<? super AnonymousClass1> o40Var) {
            super(2, o40Var);
            this.$flows = ly0VarArr;
            this.$i = i;
            this.$nonClosed = atomicInteger;
            this.$resultChannel = vvVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            return new AnonymousClass1(this.$flows, this.$i, this.$nonClosed, this.$resultChannel, o40Var);
        }

        @Override // defpackage.s31
        public final Object invoke(e50 e50Var, o40<? super k34> o40Var) {
            return ((AnonymousClass1) create(e50Var, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AtomicInteger atomicInteger;
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i = this.label;
            try {
                if (i == 0) {
                    p83.b(obj);
                    ly0[] ly0VarArr = this.$flows;
                    int i2 = this.$i;
                    ly0 ly0Var = ly0VarArr[i2];
                    C07031 c07031 = new C07031(this.$resultChannel, i2);
                    this.label = 1;
                    if (ly0Var.collect(c07031, this) == objD) {
                        return objD;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p83.b(obj);
                }
                if (atomicInteger.decrementAndGet() == 0) {
                    qe3.a.a(this.$resultChannel, null, 1, null);
                }
                return k34.f23233a;
            } finally {
                if (this.$nonClosed.decrementAndGet() == 0) {
                    qe3.a.a(this.$resultChannel, null, 1, null);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CombineKt$combineInternal$2(ly0<? extends T>[] ly0VarArr, c31<T[]> c31Var, t31<? super my0<? super R>, ? super T[], ? super o40<? super k34>, ? extends Object> t31Var, my0<? super R> my0Var, o40<? super CombineKt$combineInternal$2> o40Var) {
        super(2, o40Var);
        this.$flows = ly0VarArr;
        this.$arrayFactory = c31Var;
        this.$transform = t31Var;
        this.$this_combineInternal = my0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        CombineKt$combineInternal$2 combineKt$combineInternal$2 = new CombineKt$combineInternal$2(this.$flows, this.$arrayFactory, this.$transform, this.$this_combineInternal, o40Var);
        combineKt$combineInternal$2.L$0 = obj;
        return combineKt$combineInternal$2;
    }

    @Override // defpackage.s31
    public final Object invoke(e50 e50Var, o40<? super k34> o40Var) {
        return ((CombineKt$combineInternal$2) create(e50Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e5 A[LOOP:0: B:28:0x00e5->B:51:?, LOOP_START, PHI: r6 r10
      0x00e5: PHI (r6v6 int) = (r6v5 int), (r6v7 int) binds: [B:25:0x00e0, B:51:?] A[DONT_GENERATE, DONT_INLINE]
      0x00e5: PHI (r10v8 uk1) = (r10v7 uk1), (r10v21 uk1) binds: [B:25:0x00e0, B:51:?] A[DONT_GENERATE, DONT_INLINE]] */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x012d -> B:20:0x00c2). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
