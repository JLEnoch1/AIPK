package com.haoge.easyandroid.easy;

import defpackage.k34;
import defpackage.pn1;
import defpackage.t31;
import kotlin.jvm.internal.Lambda;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
final class EasyLog$wtf$1 extends Lambda implements t31<Thread, StackTraceElement, String, k34> {
    final /* synthetic */ Object $any;
    final /* synthetic */ EasyLog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EasyLog$wtf$1(EasyLog easyLog, Object obj) {
        super(3);
        this.this$0 = easyLog;
        this.$any = obj;
    }

    @Override // defpackage.t31
    public /* bridge */ /* synthetic */ k34 invoke(Thread thread, StackTraceElement stackTraceElement, String str) {
        invoke2(thread, stackTraceElement, str);
        return k34.f23233a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Thread thread, StackTraceElement stackTraceElement, String str) {
        pn1.g(thread, "thread");
        pn1.g(stackTraceElement, AgooConstants.MESSAGE_TRACE);
        pn1.g(str, "TAG");
        EasyLog easyLog = this.this$0;
        easyLog.k(easyLog.i(this.$any), stackTraceElement, "wtf", str, thread);
    }
}
