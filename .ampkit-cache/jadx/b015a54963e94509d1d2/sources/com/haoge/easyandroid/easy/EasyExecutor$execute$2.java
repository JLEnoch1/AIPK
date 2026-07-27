package com.haoge.easyandroid.easy;

import defpackage.e31;
import defpackage.k34;
import defpackage.pn1;
import defpackage.sk2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
final class EasyExecutor$execute$2 extends Lambda implements e31<sk2, k34> {
    final /* synthetic */ Runnable $task;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EasyExecutor$execute$2(Runnable runnable) {
        super(1);
        this.$task = runnable;
    }

    @Override // defpackage.e31
    public /* bridge */ /* synthetic */ k34 invoke(sk2 sk2Var) {
        invoke2(sk2Var);
        return k34.f23233a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(sk2 sk2Var) {
        pn1.g(sk2Var, "it");
        this.$task.run();
    }
}
