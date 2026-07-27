package kotlinx.coroutines.flow.internal;

import defpackage.g13;
import defpackage.j90;
import defpackage.k34;
import defpackage.ly0;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$second$1", f = "Combine.kt", l = {92}, m = "invokeSuspend")
final class CombineKt$zipImpl$1$1$second$1 extends SuspendLambda implements s31<g13<? super Object>, o40<? super k34>, Object> {
    final /* synthetic */ ly0<Object> $flow2;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$second$1$1, reason: invalid class name */
    static final class AnonymousClass1<T> implements my0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g13<Object> f23626a;

        AnonymousClass1(g13<Object> g13Var) {
            this.f23626a = g13Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // defpackage.my0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r5, defpackage.o40<? super defpackage.k34> r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$second$1$1$emit$1
                if (r0 == 0) goto L13
                r0 = r6
                kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$second$1$1$emit$1 r0 = (kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$second$1$1$emit$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$second$1$1$emit$1 r0 = new kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$second$1$1$emit$1
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                defpackage.p83.b(r6)
                goto L47
            L29:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L31:
                defpackage.p83.b(r6)
                g13<java.lang.Object> r6 = r4.f23626a
                qe3 r6 = r6.getChannel()
                if (r5 != 0) goto L3e
                sr3 r5 = defpackage.uk2.f26819a
            L3e:
                r0.label = r3
                java.lang.Object r5 = r6.m(r5, r0)
                if (r5 != r1) goto L47
                return r1
            L47:
                k34 r5 = defpackage.k34.f23233a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$second$1.AnonymousClass1.emit(java.lang.Object, o40):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CombineKt$zipImpl$1$1$second$1(ly0<Object> ly0Var, o40<? super CombineKt$zipImpl$1$1$second$1> o40Var) {
        super(2, o40Var);
        this.$flow2 = ly0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        CombineKt$zipImpl$1$1$second$1 combineKt$zipImpl$1$1$second$1 = new CombineKt$zipImpl$1$1$second$1(this.$flow2, o40Var);
        combineKt$zipImpl$1$1$second$1.L$0 = obj;
        return combineKt$zipImpl$1$1$second$1;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(g13<Object> g13Var, o40<? super k34> o40Var) {
        return ((CombineKt$zipImpl$1$1$second$1) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    @Override // defpackage.s31
    public /* bridge */ /* synthetic */ Object invoke(g13<? super Object> g13Var, o40<? super k34> o40Var) {
        return invoke2((g13<Object>) g13Var, o40Var);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            g13 g13Var = (g13) this.L$0;
            ly0<Object> ly0Var = this.$flow2;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(g13Var);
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
}
