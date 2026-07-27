package xyz.luan.audioplayers.player;

import defpackage.c31;
import defpackage.k34;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes6.dex */
/* synthetic */ class WrappedPlayer$play$1 extends FunctionReferenceImpl implements c31<k34> {
    WrappedPlayer$play$1(Object obj) {
        super(0, obj, WrappedPlayer.class, "actuallyPlay", "actuallyPlay()V", 0);
    }

    @Override // defpackage.c31
    public /* bridge */ /* synthetic */ k34 invoke() {
        invoke2();
        return k34.f23233a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((WrappedPlayer) this.receiver).b();
    }
}
