package kotlinx.coroutines.flow;

import defpackage.my0;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes5.dex */
final class FlowKt__LimitKt$take$2$1<T> implements my0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Ref$IntRef f23579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f23580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ my0<T> f23581c;

    /* JADX WARN: Multi-variable type inference failed */
    FlowKt__LimitKt$take$2$1(Ref$IntRef ref$IntRef, int i, my0<? super T> my0Var) {
        this.f23579a = ref$IntRef;
        this.f23580b = i;
        this.f23581c = my0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.my0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(T r6, defpackage.o40<? super defpackage.k34> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1$emit$1
            if (r0 == 0) goto L13
            r0 = r7
            kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1$emit$1 r0 = (kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1$emit$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1$emit$1 r0 = new kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1$emit$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            defpackage.p83.b(r7)
            goto L5f
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            defpackage.p83.b(r7)
            goto L51
        L38:
            defpackage.p83.b(r7)
            kotlin.jvm.internal.Ref$IntRef r7 = r5.f23579a
            int r2 = r7.element
            int r2 = r2 + r4
            r7.element = r2
            int r7 = r5.f23580b
            if (r2 >= r7) goto L54
            my0<T> r7 = r5.f23581c
            r0.label = r4
            java.lang.Object r6 = r7.emit(r6, r0)
            if (r6 != r1) goto L51
            return r1
        L51:
            k34 r6 = defpackage.k34.f23233a
            return r6
        L54:
            my0<T> r7 = r5.f23581c
            r0.label = r3
            java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt__LimitKt.a(r7, r6, r0)
            if (r6 != r1) goto L5f
            return r1
        L5f:
            k34 r6 = defpackage.k34.f23233a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1.emit(java.lang.Object, o40):java.lang.Object");
    }
}
