package com.haoge.easyandroid.easy;

import defpackage.e31;
import defpackage.pn1;
import defpackage.sk2;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
final class EasyExecutor$async$2 extends Lambda implements e31<sk2, Object> {
    final /* synthetic */ Callable $task;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EasyExecutor$async$2(Callable callable) {
        super(1);
        this.$task = callable;
    }

    @Override // defpackage.e31
    public final Object invoke(sk2 sk2Var) {
        pn1.g(sk2Var, "it");
        return this.$task.call();
    }
}
