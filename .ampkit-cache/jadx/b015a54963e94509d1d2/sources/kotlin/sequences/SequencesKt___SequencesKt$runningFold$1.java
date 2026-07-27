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
@j90(c = "kotlin.sequences.SequencesKt___SequencesKt$runningFold$1", f = "_Sequences.kt", l = {2290, 2294}, m = "invokeSuspend")
final class SequencesKt___SequencesKt$runningFold$1 extends RestrictedSuspendLambda implements s31<oh3<Object>, o40<? super k34>, Object> {
    final /* synthetic */ Object $initial;
    final /* synthetic */ s31<Object, Object, Object> $operation;
    final /* synthetic */ nh3<Object> $this_runningFold;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SequencesKt___SequencesKt$runningFold$1(Object obj, nh3<Object> nh3Var, s31<Object, Object, Object> s31Var, o40<? super SequencesKt___SequencesKt$runningFold$1> o40Var) {
        super(2, o40Var);
        this.$initial = obj;
        this.$this_runningFold = nh3Var;
        this.$operation = s31Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        SequencesKt___SequencesKt$runningFold$1 sequencesKt___SequencesKt$runningFold$1 = new SequencesKt___SequencesKt$runningFold$1(this.$initial, this.$this_runningFold, this.$operation, o40Var);
        sequencesKt___SequencesKt$runningFold$1.L$0 = obj;
        return sequencesKt___SequencesKt$runningFold$1;
    }

    @Override // defpackage.s31
    public final Object invoke(oh3<Object> oh3Var, o40<? super k34> o40Var) {
        return ((SequencesKt___SequencesKt$runningFold$1) create(oh3Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        oh3 oh3Var;
        Object objInvoke;
        oh3 oh3Var2;
        Iterator<Object> it;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            oh3Var = (oh3) this.L$0;
            Object obj2 = this.$initial;
            this.L$0 = oh3Var;
            this.label = 1;
            if (oh3Var.a(obj2, this) == objD) {
                return objD;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) this.L$2;
                Object obj3 = this.L$1;
                oh3Var2 = (oh3) this.L$0;
                p83.b(obj);
                objInvoke = obj3;
                while (it.hasNext()) {
                    objInvoke = this.$operation.invoke(objInvoke, it.next());
                    this.L$0 = oh3Var2;
                    this.L$1 = objInvoke;
                    this.L$2 = it;
                    this.label = 2;
                    if (oh3Var2.a(objInvoke, this) == objD) {
                        return objD;
                    }
                }
                return k34.f23233a;
            }
            oh3Var = (oh3) this.L$0;
            p83.b(obj);
        }
        objInvoke = this.$initial;
        oh3Var2 = oh3Var;
        it = this.$this_runningFold.iterator();
        while (it.hasNext()) {
        }
        return k34.f23233a;
    }
}
