package com.netease.nimflutter;

import com.netease.yunxin.kit.alog.ALog;
import defpackage.a50;
import defpackage.t;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes4.dex */
public final class NimCore$special$$inlined$CoroutineExceptionHandler$1 extends t implements a50 {
    final /* synthetic */ NimCore this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NimCore$special$$inlined$CoroutineExceptionHandler$1(a50.a aVar, NimCore nimCore) {
        super(aVar);
        this.this$0 = nimCore;
    }

    @Override // defpackage.a50
    public void handleException(CoroutineContext coroutineContext, Throwable th) {
        ALog.e(this.this$0.tag, "coroutine exception", th);
    }
}
