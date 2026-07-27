package com.netease.nimflutter;

import android.os.Handler;
import android.os.Looper;
import com.netease.nimflutter.SafeMethodChannel;
import defpackage.c31;
import defpackage.k34;
import defpackage.pn1;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes4.dex */
public final class SafeMethodChannel {
    private final Handler handler;
    private final MethodChannel methodChannel;

    public SafeMethodChannel(BinaryMessenger binaryMessenger, String str) {
        pn1.f(binaryMessenger, "messenger");
        pn1.f(str, "name");
        this.methodChannel = new MethodChannel(binaryMessenger, str);
        this.handler = new Handler(Looper.getMainLooper());
    }

    public static /* synthetic */ void invokeMethod$default(SafeMethodChannel safeMethodChannel, String str, Object obj, MethodChannel.Result result, int i, Object obj2) {
        if ((i & 4) != 0) {
            result = null;
        }
        safeMethodChannel.invokeMethod(str, obj, result);
    }

    private final void runOnMainThread(final c31<k34> c31Var) {
        if (pn1.a(Looper.getMainLooper(), Looper.myLooper())) {
            c31Var.invoke();
        } else {
            this.handler.post(new Runnable() { // from class: ib3
                @Override // java.lang.Runnable
                public final void run() {
                    SafeMethodChannel.runOnMainThread$lambda$0(c31Var);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runOnMainThread$lambda$0(c31 c31Var) {
        pn1.f(c31Var, "$tmp0");
        c31Var.invoke();
    }

    public final void invokeMethod(final String str, final Object obj, final MethodChannel.Result result) {
        pn1.f(str, "method");
        runOnMainThread(new c31<k34>() { // from class: com.netease.nimflutter.SafeMethodChannel.invokeMethod.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // defpackage.c31
            public /* bridge */ /* synthetic */ k34 invoke() {
                invoke2();
                return k34.f23233a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SafeMethodChannel.this.methodChannel.invokeMethod(str, obj, result);
            }
        });
    }

    public final void setMethodCallHandler(final MethodChannel.MethodCallHandler methodCallHandler) {
        runOnMainThread(new c31<k34>() { // from class: com.netease.nimflutter.SafeMethodChannel.setMethodCallHandler.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // defpackage.c31
            public /* bridge */ /* synthetic */ k34 invoke() {
                invoke2();
                return k34.f23233a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SafeMethodChannel.this.methodChannel.setMethodCallHandler(methodCallHandler);
            }
        });
    }
}
