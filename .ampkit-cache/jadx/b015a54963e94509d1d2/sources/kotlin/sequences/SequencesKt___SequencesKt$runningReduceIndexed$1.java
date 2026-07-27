package kotlin.sequences;

import defpackage.j90;
import defpackage.k34;
import defpackage.nh3;
import defpackage.o40;
import defpackage.oh3;
import defpackage.p83;
import defpackage.rp;
import defpackage.s31;
import defpackage.t31;
import java.util.Iterator;
import kotlin.collections.o;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlin.sequences.SequencesKt___SequencesKt$runningReduceIndexed$1", f = "_Sequences.kt", l = {2377, 2381}, m = "invokeSuspend")
final class SequencesKt___SequencesKt$runningReduceIndexed$1 extends RestrictedSuspendLambda implements s31<oh3<Object>, o40<? super k34>, Object> {
    final /* synthetic */ t31<Integer, Object, Object, Object> $operation;
    final /* synthetic */ nh3<Object> $this_runningReduceIndexed;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    SequencesKt___SequencesKt$runningReduceIndexed$1(nh3<Object> nh3Var, t31<? super Integer, Object, Object, Object> t31Var, o40<? super SequencesKt___SequencesKt$runningReduceIndexed$1> o40Var) {
        super(2, o40Var);
        this.$this_runningReduceIndexed = nh3Var;
        this.$operation = t31Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        SequencesKt___SequencesKt$runningReduceIndexed$1 sequencesKt___SequencesKt$runningReduceIndexed$1 = new SequencesKt___SequencesKt$runningReduceIndexed$1(this.$this_runningReduceIndexed, this.$operation, o40Var);
        sequencesKt___SequencesKt$runningReduceIndexed$1.L$0 = obj;
        return sequencesKt___SequencesKt$runningReduceIndexed$1;
    }

    @Override // defpackage.s31
    public final Object invoke(oh3<Object> oh3Var, o40<? super k34> o40Var) {
        return ((SequencesKt___SequencesKt$runningReduceIndexed$1) create(oh3Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0066  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        oh3 oh3Var;
        Iterator<Object> it;
        Object next;
        SequencesKt___SequencesKt$runningReduceIndexed$1 sequencesKt___SequencesKt$runningReduceIndexed$1;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            p83.b(obj);
            oh3Var = (oh3) this.L$0;
            it = this.$this_runningReduceIndexed.iterator();
            if (it.hasNext()) {
                next = it.next();
                this.L$0 = oh3Var;
                this.L$1 = it;
                this.L$2 = next;
                this.label = 1;
                if (oh3Var.a(next, this) == objD) {
                    return objD;
                }
            }
            return k34.f23233a;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = this.I$0;
            Object obj2 = this.L$2;
            it = (Iterator) this.L$1;
            oh3Var = (oh3) this.L$0;
            p83.b(obj);
            sequencesKt___SequencesKt$runningReduceIndexed$1 = this;
            i2 = i3;
            next = obj2;
            while (it.hasNext()) {
                t31<Integer, Object, Object, Object> t31Var = sequencesKt___SequencesKt$runningReduceIndexed$1.$operation;
                int i4 = i2 + 1;
                if (i2 < 0) {
                    o.r();
                }
                Object objInvoke = t31Var.invoke(rp.b(i2), next, it.next());
                sequencesKt___SequencesKt$runningReduceIndexed$1.L$0 = oh3Var;
                sequencesKt___SequencesKt$runningReduceIndexed$1.L$1 = it;
                sequencesKt___SequencesKt$runningReduceIndexed$1.L$2 = objInvoke;
                sequencesKt___SequencesKt$runningReduceIndexed$1.I$0 = i4;
                sequencesKt___SequencesKt$runningReduceIndexed$1.label = 2;
                if (oh3Var.a(objInvoke, sequencesKt___SequencesKt$runningReduceIndexed$1) == objD) {
                    return objD;
                }
                next = objInvoke;
                i2 = i4;
            }
            return k34.f23233a;
        }
        next = this.L$2;
        it = (Iterator) this.L$1;
        oh3Var = (oh3) this.L$0;
        p83.b(obj);
        sequencesKt___SequencesKt$runningReduceIndexed$1 = this;
        while (it.hasNext()) {
        }
        return k34.f23233a;
    }
}
