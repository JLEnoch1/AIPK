package kotlinx.coroutines.flow;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.cl1;
import defpackage.j90;
import defpackage.k34;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.t31;
import defpackage.w31;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3$2", f = "Zip.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_VIDEO_FRAME_META_CALLBACK, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_VIDEO_FRAME_META_CALLBACK}, m = "invokeSuspend")
public final class FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3$2 extends SuspendLambda implements t31<my0<Object>, Object[], o40<? super k34>, Object> {
    final /* synthetic */ w31 $transform$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3$2(o40 o40Var, w31 w31Var) {
        super(3, o40Var);
        this.$transform$inlined = w31Var;
    }

    @Override // defpackage.t31
    public final Object invoke(my0<Object> my0Var, Object[] objArr, o40<? super k34> o40Var) {
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3$2 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3$2 = new FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3$2(o40Var, this.$transform$inlined);
        flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3$2.L$0 = my0Var;
        flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3$2.L$1 = objArr;
        return flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3$2.invokeSuspend(k34.f23233a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        my0 my0Var;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            my0Var = (my0) this.L$0;
            Object[] objArr = (Object[]) this.L$1;
            w31 w31Var = this.$transform$inlined;
            Object obj2 = objArr[0];
            Object obj3 = objArr[1];
            Object obj4 = objArr[2];
            Object obj5 = objArr[3];
            Object obj6 = objArr[4];
            this.L$0 = my0Var;
            this.label = 1;
            cl1.c(6);
            obj = w31Var.invoke(obj2, obj3, obj4, obj5, obj6, this);
            cl1.c(7);
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p83.b(obj);
                return k34.f23233a;
            }
            my0Var = (my0) this.L$0;
            p83.b(obj);
        }
        this.L$0 = null;
        this.label = 2;
        if (my0Var.emit(obj, this) == objD) {
            return objD;
        }
        return k34.f23233a;
    }
}
