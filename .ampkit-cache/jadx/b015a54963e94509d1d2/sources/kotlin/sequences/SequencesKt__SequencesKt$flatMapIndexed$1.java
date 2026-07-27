package kotlin.sequences;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.e31;
import defpackage.j90;
import defpackage.k34;
import defpackage.nh3;
import defpackage.o40;
import defpackage.oh3;
import defpackage.p83;
import defpackage.rp;
import defpackage.s31;
import java.util.Iterator;
import kotlin.collections.o;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlin.sequences.SequencesKt__SequencesKt$flatMapIndexed$1", f = "Sequences.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUTO_REOPEN}, m = "invokeSuspend")
final class SequencesKt__SequencesKt$flatMapIndexed$1 extends RestrictedSuspendLambda implements s31<oh3<Object>, o40<? super k34>, Object> {
    final /* synthetic */ e31<Object, Iterator<Object>> $iterator;
    final /* synthetic */ nh3<Object> $source;
    final /* synthetic */ s31<Integer, Object, Object> $transform;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    SequencesKt__SequencesKt$flatMapIndexed$1(nh3<Object> nh3Var, s31<? super Integer, Object, Object> s31Var, e31<Object, ? extends Iterator<Object>> e31Var, o40<? super SequencesKt__SequencesKt$flatMapIndexed$1> o40Var) {
        super(2, o40Var);
        this.$source = nh3Var;
        this.$transform = s31Var;
        this.$iterator = e31Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        SequencesKt__SequencesKt$flatMapIndexed$1 sequencesKt__SequencesKt$flatMapIndexed$1 = new SequencesKt__SequencesKt$flatMapIndexed$1(this.$source, this.$transform, this.$iterator, o40Var);
        sequencesKt__SequencesKt$flatMapIndexed$1.L$0 = obj;
        return sequencesKt__SequencesKt$flatMapIndexed$1;
    }

    @Override // defpackage.s31
    public final Object invoke(oh3<Object> oh3Var, o40<? super k34> o40Var) {
        return ((SequencesKt__SequencesKt$flatMapIndexed$1) create(oh3Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        oh3 oh3Var;
        Iterator<Object> it;
        int i;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = this.label;
        if (i2 == 0) {
            p83.b(obj);
            oh3Var = (oh3) this.L$0;
            it = this.$source.iterator();
            i = 0;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = this.I$0;
            it = (Iterator) this.L$1;
            oh3Var = (oh3) this.L$0;
            p83.b(obj);
            i = i3;
        }
        while (it.hasNext()) {
            Object next = it.next();
            s31<Integer, Object, Object> s31Var = this.$transform;
            int i4 = i + 1;
            if (i < 0) {
                o.r();
            }
            Iterator<Object> itInvoke = this.$iterator.invoke(s31Var.invoke(rp.b(i), next));
            this.L$0 = oh3Var;
            this.L$1 = it;
            this.I$0 = i4;
            this.label = 1;
            if (oh3Var.d(itInvoke, this) == objD) {
                return objD;
            }
            i = i4;
        }
        return k34.f23233a;
    }
}
