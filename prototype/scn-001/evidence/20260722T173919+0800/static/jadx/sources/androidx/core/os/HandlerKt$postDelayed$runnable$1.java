package androidx.core.os;

import defpackage.c31;
import defpackage.k34;

/* JADX INFO: loaded from: classes.dex */
public final class HandlerKt$postDelayed$runnable$1 implements Runnable {
    final /* synthetic */ c31<k34> $action;

    public HandlerKt$postDelayed$runnable$1(c31<k34> c31Var) {
        this.$action = c31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.$action.invoke();
    }
}
