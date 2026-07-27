package kotlin.sequences;

import defpackage.j90;
import defpackage.k34;
import defpackage.nh3;
import defpackage.o40;
import defpackage.oh3;
import defpackage.p83;
import defpackage.s31;
import java.util.Iterator;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlin.sequences.SequencesKt___SequencesKt$runningReduce$1", f = "_Sequences.kt", l = {2348, 2351}, m = "invokeSuspend")
final class SequencesKt___SequencesKt$runningReduce$1 extends RestrictedSuspendLambda implements s31<oh3<Object>, o40<? super k34>, Object> {
    final /* synthetic */ s31<Object, Object, Object> $operation;
    final /* synthetic */ nh3<Object> $this_runningReduce;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SequencesKt___SequencesKt$runningReduce$1(nh3<Object> nh3Var, s31<Object, Object, Object> s31Var, o40<? super SequencesKt___SequencesKt$runningReduce$1> o40Var) {
        super(2, o40Var);
        this.$this_runningReduce = nh3Var;
        this.$operation = s31Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        SequencesKt___SequencesKt$runningReduce$1 sequencesKt___SequencesKt$runningReduce$1 = new SequencesKt___SequencesKt$runningReduce$1(this.$this_runningReduce, this.$operation, o40Var);
        sequencesKt___SequencesKt$runningReduce$1.L$0 = obj;
        return sequencesKt___SequencesKt$runningReduce$1;
    }

    @Override // defpackage.s31
    public final Object invoke(oh3<Object> oh3Var, o40<? super k34> o40Var) {
        return ((SequencesKt___SequencesKt$runningReduce$1) create(oh3Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        oh3 oh3Var;
        Object next;
        Iterator<Object> it;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            oh3Var = (oh3) this.L$0;
            Iterator<Object> it2 = this.$this_runningReduce.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                this.L$0 = oh3Var;
                this.L$1 = it2;
                this.L$2 = next;
                this.label = 1;
                if (oh3Var.a(next, this) == objD) {
                    return objD;
                }
                it = it2;
            }
            return k34.f23233a;
        }
        if (i != 1 && i != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        next = this.L$2;
        it = (Iterator) this.L$1;
        oh3Var = (oh3) this.L$0;
        p83.b(obj);
        while (it.hasNext()) {
            next = this.$operation.invoke(next, it.next());
            this.L$0 = oh3Var;
            this.L$1 = it;
            this.L$2 = next;
            this.label = 2;
            if (oh3Var.a(next, this) == objD) {
                return objD;
            }
        }
        return k34.f23233a;
    }
}
