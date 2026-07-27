package kotlinx.coroutines.flow.internal;

import defpackage.bw;
import defpackage.c31;
import defpackage.e50;
import defpackage.eh4;
import defpackage.j90;
import defpackage.k34;
import defpackage.lq;
import defpackage.ly0;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.qe3;
import defpackage.s31;
import defpackage.t31;
import defpackage.uk1;
import defpackage.uk2;
import defpackage.vv;
import defpackage.zv;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.j;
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
            */
            public final Object emit(T t, o40<? super k34> o40Var) {
                CombineKt$combineInternal$2$1$1$emit$1 combineKt$combineInternal$2$1$1$emit$1;
                if (o40Var instanceof CombineKt$combineInternal$2$1$1$emit$1) {
                    combineKt$combineInternal$2$1$1$emit$1 = (CombineKt$combineInternal$2$1$1$emit$1) o40Var;
                    int i = combineKt$combineInternal$2$1$1$emit$1.label;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        combineKt$combineInternal$2$1$1$emit$1.label = i - Integer.MIN_VALUE;
                    } else {
                        combineKt$combineInternal$2$1$1$emit$1 = new CombineKt$combineInternal$2$1$1$emit$1(this, o40Var);
                    }
                }
                Object obj = combineKt$combineInternal$2$1$1$emit$1.result;
                Object objD = kotlin.coroutines.intrinsics.b.d();
                int i2 = combineKt$combineInternal$2$1$1$emit$1.label;
                if (i2 == 0) {
                    p83.b(obj);
                    vv<uk1<Object>> vvVar = this.f23621a;
                    uk1<Object> uk1Var = new uk1<>(this.f23622b, t);
                    combineKt$combineInternal$2$1$1$emit$1.label = 1;
                    if (vvVar.m(uk1Var, combineKt$combineInternal$2$1$1$emit$1) == objD) {
                        return objD;
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p83.b(obj);
                        return k34.f23233a;
                    }
                    p83.b(obj);
                }
                combineKt$combineInternal$2$1$1$emit$1.label = 2;
                if (eh4.a(combineKt$combineInternal$2$1$1$emit$1) == objD) {
                    return objD;
                }
                return k34.f23233a;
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
    */
    public final Object invokeSuspend(Object obj) {
        Object[] objArr;
        int i;
        byte[] bArr;
        CombineKt$combineInternal$2 combineKt$combineInternal$2;
        int i2;
        vv vvVar;
        int i3;
        Object objT;
        Object[] objArr2;
        uk1 uk1Var;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i4 = this.label;
        int i5 = 2;
        if (i4 == 0) {
            p83.b(obj);
            e50 e50Var = (e50) this.L$0;
            int length = this.$flows.length;
            if (length == 0) {
                return k34.f23233a;
            }
            objArr = new Object[length];
            j.m(objArr, uk2.f26820b, 0, 0, 6, null);
            vv vvVarB = zv.b(length, null, null, 6, null);
            AtomicInteger atomicInteger = new AtomicInteger(length);
            i = 0;
            int i6 = 0;
            while (i6 < length) {
                int i7 = i6;
                lq.b(e50Var, null, null, new AnonymousClass1(this.$flows, i7, atomicInteger, vvVarB, null), 3, null);
                i6 = i7 + 1;
                atomicInteger = atomicInteger;
            }
            bArr = new byte[length];
            combineKt$combineInternal$2 = this;
            i2 = length;
            vvVar = vvVarB;
        } else if (i4 == 1) {
            int i8 = this.I$1;
            i2 = this.I$0;
            byte[] bArr2 = (byte[]) this.L$2;
            vv vvVar2 = (vv) this.L$1;
            objArr2 = (Object[]) this.L$0;
            p83.b(obj);
            objT = ((bw) obj).k();
            i3 = i8;
            bArr = bArr2;
            vvVar = vvVar2;
            combineKt$combineInternal$2 = this;
            uk1Var = (uk1) bw.f(objT);
            if (uk1Var != null) {
                return k34.f23233a;
            }
            do {
                int iC = uk1Var.c();
                Object obj2 = objArr2[iC];
                objArr2[iC] = uk1Var.d();
                if (obj2 == uk2.f26820b) {
                    i2--;
                }
                if (bArr[iC] == i3) {
                    break;
                }
                bArr[iC] = (byte) i3;
                uk1Var = (uk1) bw.f(vvVar.k());
            } while (uk1Var != null);
            if (i2 != 0) {
                i = i3;
                objArr = objArr2;
            } else {
                Object[] objArr3 = (Object[]) combineKt$combineInternal$2.$arrayFactory.invoke();
                if (objArr3 == null) {
                    t31<my0<? super R>, T[], o40<? super k34>, Object> t31Var = combineKt$combineInternal$2.$transform;
                    Object obj3 = combineKt$combineInternal$2.$this_combineInternal;
                    combineKt$combineInternal$2.L$0 = objArr2;
                    combineKt$combineInternal$2.L$1 = vvVar;
                    combineKt$combineInternal$2.L$2 = bArr;
                    combineKt$combineInternal$2.I$0 = i2;
                    combineKt$combineInternal$2.I$1 = i3;
                    combineKt$combineInternal$2.label = i5;
                    if (t31Var.invoke(obj3, objArr2, combineKt$combineInternal$2) == objD) {
                        return objD;
                    }
                    objArr = objArr2;
                    i = i3;
                } else {
                    int i9 = i3;
                    j.g(objArr2, objArr3, 0, 0, 0, 14, null);
                    t31<my0<? super R>, T[], o40<? super k34>, Object> t31Var2 = combineKt$combineInternal$2.$transform;
                    Object obj4 = combineKt$combineInternal$2.$this_combineInternal;
                    combineKt$combineInternal$2.L$0 = objArr2;
                    combineKt$combineInternal$2.L$1 = vvVar;
                    combineKt$combineInternal$2.L$2 = bArr;
                    combineKt$combineInternal$2.I$0 = i2;
                    combineKt$combineInternal$2.I$1 = i9;
                    combineKt$combineInternal$2.label = 3;
                    if (t31Var2.invoke(obj4, objArr3, combineKt$combineInternal$2) == objD) {
                        return objD;
                    }
                    i = i9;
                    objArr = objArr2;
                }
            }
            i5 = 2;
        } else if (i4 == 2) {
            int i10 = this.I$1;
            i2 = this.I$0;
            byte[] bArr3 = (byte[]) this.L$2;
            vv vvVar3 = (vv) this.L$1;
            Object[] objArr4 = (Object[]) this.L$0;
            p83.b(obj);
            i = i10;
            bArr = bArr3;
            vvVar = vvVar3;
            objArr = objArr4;
            combineKt$combineInternal$2 = this;
        } else {
            if (i4 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i11 = this.I$1;
            i2 = this.I$0;
            byte[] bArr4 = (byte[]) this.L$2;
            vv vvVar4 = (vv) this.L$1;
            Object[] objArr5 = (Object[]) this.L$0;
            p83.b(obj);
            i = i11;
            bArr = bArr4;
            vvVar = vvVar4;
            objArr = objArr5;
            combineKt$combineInternal$2 = this;
            i5 = 2;
        }
        byte b2 = (byte) (i + 1);
        combineKt$combineInternal$2.L$0 = objArr;
        combineKt$combineInternal$2.L$1 = vvVar;
        combineKt$combineInternal$2.L$2 = bArr;
        combineKt$combineInternal$2.I$0 = i2;
        combineKt$combineInternal$2.I$1 = b2;
        combineKt$combineInternal$2.label = 1;
        objT = vvVar.t(combineKt$combineInternal$2);
        if (objT == objD) {
            return objD;
        }
        i3 = b2;
        objArr2 = objArr;
        uk1Var = (uk1) bw.f(objT);
        if (uk1Var != null) {
        }
    }
}
