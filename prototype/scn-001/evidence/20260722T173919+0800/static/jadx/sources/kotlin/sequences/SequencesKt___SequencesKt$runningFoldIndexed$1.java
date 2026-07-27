package kotlin.sequences;

import defpackage.j90;
import defpackage.k34;
import defpackage.nh3;
import defpackage.o40;
import defpackage.oh3;
import defpackage.s31;
import defpackage.t31;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlin.sequences.SequencesKt___SequencesKt$runningFoldIndexed$1", f = "_Sequences.kt", l = {2318, 2323}, m = "invokeSuspend")
final class SequencesKt___SequencesKt$runningFoldIndexed$1 extends RestrictedSuspendLambda implements s31<oh3<Object>, o40<? super k34>, Object> {
    final /* synthetic */ Object $initial;
    final /* synthetic */ t31<Integer, Object, Object, Object> $operation;
    final /* synthetic */ nh3<Object> $this_runningFoldIndexed;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    SequencesKt___SequencesKt$runningFoldIndexed$1(Object obj, nh3<Object> nh3Var, t31<? super Integer, Object, Object, Object> t31Var, o40<? super SequencesKt___SequencesKt$runningFoldIndexed$1> o40Var) {
        super(2, o40Var);
        this.$initial = obj;
        this.$this_runningFoldIndexed = nh3Var;
        this.$operation = t31Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        SequencesKt___SequencesKt$runningFoldIndexed$1 sequencesKt___SequencesKt$runningFoldIndexed$1 = new SequencesKt___SequencesKt$runningFoldIndexed$1(this.$initial, this.$this_runningFoldIndexed, this.$operation, o40Var);
        sequencesKt___SequencesKt$runningFoldIndexed$1.L$0 = obj;
        return sequencesKt___SequencesKt$runningFoldIndexed$1;
    }

    @Override // defpackage.s31
    public final Object invoke(oh3<Object> oh3Var, o40<? super k34> o40Var) {
        return ((SequencesKt___SequencesKt$runningFoldIndexed$1) create(oh3Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
            int r1 = r9.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 == r3) goto L28
            if (r1 != r2) goto L20
            int r1 = r9.I$0
            java.lang.Object r3 = r9.L$2
            java.util.Iterator r3 = (java.util.Iterator) r3
            java.lang.Object r4 = r9.L$1
            java.lang.Object r5 = r9.L$0
            oh3 r5 = (defpackage.oh3) r5
            defpackage.p83.b(r10)
            r10 = r4
            r4 = r1
            goto L4f
        L20:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L28:
            java.lang.Object r1 = r9.L$0
            oh3 r1 = (defpackage.oh3) r1
            defpackage.p83.b(r10)
            goto L45
        L30:
            defpackage.p83.b(r10)
            java.lang.Object r10 = r9.L$0
            r1 = r10
            oh3 r1 = (defpackage.oh3) r1
            java.lang.Object r10 = r9.$initial
            r9.L$0 = r1
            r9.label = r3
            java.lang.Object r10 = r1.a(r10, r9)
            if (r10 != r0) goto L45
            return r0
        L45:
            java.lang.Object r10 = r9.$initial
            nh3<java.lang.Object> r3 = r9.$this_runningFoldIndexed
            java.util.Iterator r3 = r3.iterator()
            r4 = 0
            r5 = r1
        L4f:
            r1 = r9
        L50:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto L7f
            java.lang.Object r6 = r3.next()
            t31<java.lang.Integer, java.lang.Object, java.lang.Object, java.lang.Object> r7 = r1.$operation
            int r8 = r4 + 1
            if (r4 >= 0) goto L63
            kotlin.collections.m.r()
        L63:
            java.lang.Integer r4 = defpackage.rp.b(r4)
            java.lang.Object r4 = r7.invoke(r4, r10, r6)
            r1.L$0 = r5
            r1.L$1 = r4
            r1.L$2 = r3
            r1.I$0 = r8
            r1.label = r2
            java.lang.Object r10 = r5.a(r4, r1)
            if (r10 != r0) goto L7c
            return r0
        L7c:
            r10 = r4
            r4 = r8
            goto L50
        L7f:
            k34 r10 = defpackage.k34.f23233a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.sequences.SequencesKt___SequencesKt$runningFoldIndexed$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
