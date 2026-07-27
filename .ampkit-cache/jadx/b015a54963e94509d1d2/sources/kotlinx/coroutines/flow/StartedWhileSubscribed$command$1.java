package kotlinx.coroutines.flow;

import defpackage.j90;
import defpackage.k34;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.t31;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1", f = "SharingStarted.kt", l = {178, 180, 182, 183, 185}, m = "invokeSuspend")
final class StartedWhileSubscribed$command$1 extends SuspendLambda implements t31<my0<? super SharingCommand>, Integer, o40<? super k34>, Object> {
    /* synthetic */ int I$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ r this$0;

    StartedWhileSubscribed$command$1(r rVar, o40<? super StartedWhileSubscribed$command$1> o40Var) {
        super(3, o40Var);
    }

    @Override // defpackage.t31
    public /* bridge */ /* synthetic */ Object invoke(my0<? super SharingCommand> my0Var, Integer num, o40<? super k34> o40Var) {
        return invoke(my0Var, num.intValue(), o40Var);
    }

    public final Object invoke(my0<? super SharingCommand> my0Var, int i, o40<? super k34> o40Var) {
        StartedWhileSubscribed$command$1 startedWhileSubscribed$command$1 = new StartedWhileSubscribed$command$1(null, o40Var);
        startedWhileSubscribed$command$1.L$0 = my0Var;
        startedWhileSubscribed$command$1.I$0 = i;
        return startedWhileSubscribed$command$1.invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0088 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0095 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        my0 my0Var;
        long jB;
        SharingCommand sharingCommand;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    my0Var = (my0) this.L$0;
                    p83.b(obj);
                    if (r.b(null) > 0) {
                        SharingCommand sharingCommand2 = SharingCommand.STOP;
                        this.L$0 = my0Var;
                        this.label = 3;
                        if (my0Var.emit(sharingCommand2, this) == objD) {
                            return objD;
                        }
                        jB = r.b(null);
                        this.L$0 = my0Var;
                        this.label = 4;
                        if (DelayKt.b(jB, this) == objD) {
                        }
                    }
                    sharingCommand = SharingCommand.STOP_AND_RESET_REPLAY_CACHE;
                    this.L$0 = null;
                    this.label = 5;
                    if (my0Var.emit(sharingCommand, this) == objD) {
                    }
                } else if (i == 3) {
                    my0Var = (my0) this.L$0;
                    p83.b(obj);
                    jB = r.b(null);
                    this.L$0 = my0Var;
                    this.label = 4;
                    if (DelayKt.b(jB, this) == objD) {
                        return objD;
                    }
                    sharingCommand = SharingCommand.STOP_AND_RESET_REPLAY_CACHE;
                    this.L$0 = null;
                    this.label = 5;
                    if (my0Var.emit(sharingCommand, this) == objD) {
                    }
                } else if (i == 4) {
                    my0Var = (my0) this.L$0;
                    p83.b(obj);
                    sharingCommand = SharingCommand.STOP_AND_RESET_REPLAY_CACHE;
                    this.L$0 = null;
                    this.label = 5;
                    if (my0Var.emit(sharingCommand, this) == objD) {
                        return objD;
                    }
                } else if (i != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            p83.b(obj);
        } else {
            p83.b(obj);
            my0Var = (my0) this.L$0;
            if (this.I$0 > 0) {
                SharingCommand sharingCommand3 = SharingCommand.START;
                this.label = 1;
                if (my0Var.emit(sharingCommand3, this) == objD) {
                    return objD;
                }
            } else {
                long jC = r.c(null);
                this.L$0 = my0Var;
                this.label = 2;
                if (DelayKt.b(jC, this) == objD) {
                    return objD;
                }
                if (r.b(null) > 0) {
                }
                sharingCommand = SharingCommand.STOP_AND_RESET_REPLAY_CACHE;
                this.L$0 = null;
                this.label = 5;
                if (my0Var.emit(sharingCommand, this) == objD) {
                }
            }
        }
        return k34.f23233a;
    }
}
