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
    */
    public final Object invokeSuspend(Object obj) {
        oh3 oh3Var;
        Object obj2;
        Iterator<Object> it;
        int i;
        oh3 oh3Var2;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = this.label;
        if (i2 == 0) {
            p83.b(obj);
            oh3Var = (oh3) this.L$0;
            Object obj3 = this.$initial;
            this.L$0 = oh3Var;
            this.label = 1;
            if (oh3Var.a(obj3, this) == objD) {
                return objD;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i3 = this.I$0;
                it = (Iterator) this.L$2;
                Object obj4 = this.L$1;
                oh3Var2 = (oh3) this.L$0;
                p83.b(obj);
                obj2 = obj4;
                i = i3;
                while (it.hasNext()) {
                    Object next = it.next();
                    t31<Integer, Object, Object, Object> t31Var = this.$operation;
                    int i4 = i + 1;
                    if (i < 0) {
                        o.r();
                    }
                    Object objInvoke = t31Var.invoke(rp.b(i), obj2, next);
                    this.L$0 = oh3Var2;
                    this.L$1 = objInvoke;
                    this.L$2 = it;
                    this.I$0 = i4;
                    this.label = 2;
                    if (oh3Var2.a(objInvoke, this) == objD) {
                        return objD;
                    }
                    obj2 = objInvoke;
                    i = i4;
                }
                return k34.f23233a;
            }
            oh3Var = (oh3) this.L$0;
            p83.b(obj);
        }
        obj2 = this.$initial;
        it = this.$this_runningFoldIndexed.iterator();
        i = 0;
        oh3Var2 = oh3Var;
        while (it.hasNext()) {
        }
        return k34.f23233a;
    }
}
