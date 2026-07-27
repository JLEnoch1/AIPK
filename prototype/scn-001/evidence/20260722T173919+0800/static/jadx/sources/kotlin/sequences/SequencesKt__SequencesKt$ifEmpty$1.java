package kotlin.sequences;

import defpackage.c31;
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
@j90(c = "kotlin.sequences.SequencesKt__SequencesKt$ifEmpty$1", f = "Sequences.kt", l = {69, 71}, m = "invokeSuspend")
final class SequencesKt__SequencesKt$ifEmpty$1 extends RestrictedSuspendLambda implements s31<oh3<Object>, o40<? super k34>, Object> {
    final /* synthetic */ c31<nh3<Object>> $defaultValue;
    final /* synthetic */ nh3<Object> $this_ifEmpty;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    SequencesKt__SequencesKt$ifEmpty$1(nh3<Object> nh3Var, c31<? extends nh3<Object>> c31Var, o40<? super SequencesKt__SequencesKt$ifEmpty$1> o40Var) {
        super(2, o40Var);
        this.$this_ifEmpty = nh3Var;
        this.$defaultValue = c31Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        SequencesKt__SequencesKt$ifEmpty$1 sequencesKt__SequencesKt$ifEmpty$1 = new SequencesKt__SequencesKt$ifEmpty$1(this.$this_ifEmpty, this.$defaultValue, o40Var);
        sequencesKt__SequencesKt$ifEmpty$1.L$0 = obj;
        return sequencesKt__SequencesKt$ifEmpty$1;
    }

    @Override // defpackage.s31
    public final Object invoke(oh3<Object> oh3Var, o40<? super k34> o40Var) {
        return ((SequencesKt__SequencesKt$ifEmpty$1) create(oh3Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            oh3 oh3Var = (oh3) this.L$0;
            Iterator<Object> it = this.$this_ifEmpty.iterator();
            if (it.hasNext()) {
                this.label = 1;
                if (oh3Var.d(it, this) == objD) {
                    return objD;
                }
            } else {
                nh3<Object> nh3VarInvoke = this.$defaultValue.invoke();
                this.label = 2;
                if (oh3Var.b(nh3VarInvoke, this) == objD) {
                    return objD;
                }
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
        }
        return k34.f23233a;
    }
}
