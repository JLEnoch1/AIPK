package kotlinx.coroutines.flow;

import defpackage.my0;
import defpackage.o40;
import defpackage.s31;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes5.dex */
final class FlowKt__CountKt$count$4<T> implements my0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ s31<T, o40<? super Boolean>, Object> f23564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Ref$IntRef f23565b;

    /* JADX WARN: Multi-variable type inference failed */
    FlowKt__CountKt$count$4(s31<? super T, ? super o40<? super Boolean>, ? extends Object> s31Var, Ref$IntRef ref$IntRef) {
        this.f23564a = s31Var;
        this.f23565b = ref$IntRef;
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
            boolean r0 = r6 instanceof kotlinx.coroutines.flow.FlowKt__CountKt$count$4$emit$1
            if (r0 == 0) goto L13
            r0 = r6
            kotlinx.coroutines.flow.FlowKt__CountKt$count$4$emit$1 r0 = (kotlinx.coroutines.flow.FlowKt__CountKt$count$4$emit$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.FlowKt__CountKt$count$4$emit$1 r0 = new kotlinx.coroutines.flow.FlowKt__CountKt$count$4$emit$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            kotlinx.coroutines.flow.FlowKt__CountKt$count$4 r5 = (kotlinx.coroutines.flow.FlowKt__CountKt$count$4) r5
            defpackage.p83.b(r6)
            goto L46
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            defpackage.p83.b(r6)
            s31<T, o40<? super java.lang.Boolean>, java.lang.Object> r6 = r4.f23564a
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r6 = r6.invoke(r5, r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            r5 = r4
        L46:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L55
            kotlin.jvm.internal.Ref$IntRef r5 = r5.f23565b
            int r6 = r5.element
            int r6 = r6 + r3
            r5.element = r6
        L55:
            k34 r5 = defpackage.k34.f23233a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__CountKt$count$4.emit(java.lang.Object, o40):java.lang.Object");
    }
}
