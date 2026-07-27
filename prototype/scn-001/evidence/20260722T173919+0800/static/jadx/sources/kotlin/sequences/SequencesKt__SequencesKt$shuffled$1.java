package kotlin.sequences;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.j90;
import defpackage.k34;
import defpackage.nh3;
import defpackage.o40;
import defpackage.oh3;
import defpackage.p83;
import defpackage.s31;
import java.util.List;
import kotlin.collections.t;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.random.Random;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlin.sequences.SequencesKt__SequencesKt$shuffled$1", f = "Sequences.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_SINGLE_PLAY_DOWNLOAD_BYTES}, m = "invokeSuspend")
final class SequencesKt__SequencesKt$shuffled$1 extends RestrictedSuspendLambda implements s31<oh3<Object>, o40<? super k34>, Object> {
    final /* synthetic */ Random $random;
    final /* synthetic */ nh3<Object> $this_shuffled;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SequencesKt__SequencesKt$shuffled$1(nh3<Object> nh3Var, Random random, o40<? super SequencesKt__SequencesKt$shuffled$1> o40Var) {
        super(2, o40Var);
        this.$this_shuffled = nh3Var;
        this.$random = random;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        SequencesKt__SequencesKt$shuffled$1 sequencesKt__SequencesKt$shuffled$1 = new SequencesKt__SequencesKt$shuffled$1(this.$this_shuffled, this.$random, o40Var);
        sequencesKt__SequencesKt$shuffled$1.L$0 = obj;
        return sequencesKt__SequencesKt$shuffled$1;
    }

    @Override // defpackage.s31
    public final Object invoke(oh3<Object> oh3Var, o40<? super k34> o40Var) {
        return ((SequencesKt__SequencesKt$shuffled$1) create(oh3Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List listY;
        oh3 oh3Var;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            oh3 oh3Var2 = (oh3) this.L$0;
            listY = SequencesKt___SequencesKt.y(this.$this_shuffled);
            oh3Var = oh3Var2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            listY = (List) this.L$1;
            oh3Var = (oh3) this.L$0;
            p83.b(obj);
        }
        while (!listY.isEmpty()) {
            int iNextInt = this.$random.nextInt(listY.size());
            Object objD2 = t.D(listY);
            if (iNextInt < listY.size()) {
                objD2 = listY.set(iNextInt, objD2);
            }
            this.L$0 = oh3Var;
            this.L$1 = listY;
            this.label = 1;
            if (oh3Var.a(objD2, this) == objD) {
                return objD;
            }
        }
        return k34.f23233a;
    }
}
