package kotlinx.coroutines.flow;

import defpackage.cl1;
import defpackage.j90;
import defpackage.k34;
import defpackage.ly0;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import defpackage.t31;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$transform$1", f = "Emitters.kt", l = {40}, m = "invokeSuspend")
public final class FlowKt__EmittersKt$transform$1 extends SuspendLambda implements s31<my0<Object>, o40<? super k34>, Object> {
    final /* synthetic */ ly0<Object> $this_transform;
    final /* synthetic */ t31<my0<Object>, Object, o40<? super k34>, Object> $transform;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__EmittersKt$transform$1$1, reason: invalid class name */
    public static final class AnonymousClass1<T> implements my0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t31<my0<Object>, T, o40<? super k34>, Object> f23570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ my0<Object> f23571b;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(t31<? super my0<Object>, ? super T, ? super o40<? super k34>, ? extends Object> t31Var, my0<Object> my0Var) {
            this.f23570a = t31Var;
            this.f23571b = my0Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // defpackage.my0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(T r5, defpackage.o40<? super defpackage.k34> r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof kotlinx.coroutines.flow.FlowKt__EmittersKt$transform$1$1$emit$1
                if (r0 == 0) goto L13
                r0 = r6
                kotlinx.coroutines.flow.FlowKt__EmittersKt$transform$1$1$emit$1 r0 = (kotlinx.coroutines.flow.FlowKt__EmittersKt$transform$1$1$emit$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                kotlinx.coroutines.flow.FlowKt__EmittersKt$transform$1$1$emit$1 r0 = new kotlinx.coroutines.flow.FlowKt__EmittersKt$transform$1$1$emit$1
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                defpackage.p83.b(r6)
                goto L41
            L29:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L31:
                defpackage.p83.b(r6)
                t31<my0<java.lang.Object>, T, o40<? super k34>, java.lang.Object> r6 = r4.f23570a
                my0<java.lang.Object> r2 = r4.f23571b
                r0.label = r3
                java.lang.Object r5 = r6.invoke(r2, r5, r0)
                if (r5 != r1) goto L41
                return r1
            L41:
                k34 r5 = defpackage.k34.f23233a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__EmittersKt$transform$1.AnonymousClass1.emit(java.lang.Object, o40):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__EmittersKt$transform$1(ly0<Object> ly0Var, t31<? super my0<Object>, Object, ? super o40<? super k34>, ? extends Object> t31Var, o40<? super FlowKt__EmittersKt$transform$1> o40Var) {
        super(2, o40Var);
        this.$this_transform = ly0Var;
        this.$transform = t31Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        FlowKt__EmittersKt$transform$1 flowKt__EmittersKt$transform$1 = new FlowKt__EmittersKt$transform$1(this.$this_transform, this.$transform, o40Var);
        flowKt__EmittersKt$transform$1.L$0 = obj;
        return flowKt__EmittersKt$transform$1;
    }

    @Override // defpackage.s31
    public final Object invoke(my0<Object> my0Var, o40<? super k34> o40Var) {
        return ((FlowKt__EmittersKt$transform$1) create(my0Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            my0 my0Var = (my0) this.L$0;
            ly0<Object> ly0Var = this.$this_transform;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$transform, my0Var);
            this.label = 1;
            if (ly0Var.collect(anonymousClass1, this) == objD) {
                return objD;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
        }
        return k34.f23233a;
    }

    public final Object invokeSuspend$$forInline(Object obj) {
        my0 my0Var = (my0) this.L$0;
        ly0<Object> ly0Var = this.$this_transform;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$transform, my0Var);
        cl1.c(0);
        ly0Var.collect(anonymousClass1, this);
        cl1.c(1);
        return k34.f23233a;
    }
}
