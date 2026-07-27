package com.netease.nimflutter;

import android.os.Handler;
import android.os.Looper;
import com.netease.nimflutter.SafeResult;
import defpackage.c31;
import defpackage.k34;
import defpackage.pn1;
import io.flutter.plugin.common.MethodChannel;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes4.dex */
public final class SafeResult implements MethodChannel.Result {
    private Handler handler;
    private final MethodChannel.Result unsafeResult;

    /* JADX INFO: renamed from: com.netease.nimflutter.SafeResult$notImplemented$1, reason: invalid class name and case insensitive filesystem */
    /* synthetic */ class C07611 extends FunctionReferenceImpl implements c31<k34> {
        C07611(Object obj) {
            super(0, obj, MethodChannel.Result.class, "notImplemented", "notImplemented()V", 0);
        }

        @Override // defpackage.c31
        public /* bridge */ /* synthetic */ k34 invoke() {
            invoke2();
            return k34.f23233a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((MethodChannel.Result) this.receiver).notImplemented();
        }
    }

    public SafeResult(MethodChannel.Result result) {
        pn1.f(result, "unsafeResult");
        this.unsafeResult = result;
        this.handler = new Handler(Looper.getMainLooper());
    }

    private final void runOnMainThread(final c31<k34> c31Var) {
        if (pn1.a(Looper.getMainLooper(), Looper.myLooper())) {
            c31Var.invoke();
        } else {
            this.handler.post(new Runnable() { // from class: kb3
                @Override // java.lang.Runnable
                public final void run() {
                    SafeResult.runOnMainThread$lambda$0(c31Var);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runOnMainThread$lambda$0(c31 c31Var) {
        pn1.f(c31Var, "$tmp0");
        c31Var.invoke();
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public void error(final String str, final String str2, final Object obj) {
        pn1.f(str, "errorCode");
        runOnMainThread(new c31<k34>() { // from class: com.netease.nimflutter.SafeResult.error.1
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
                SafeResult.this.unsafeResult.error(str, str2, obj);
            }
        });
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public void notImplemented() {
        runOnMainThread(new C07611(this.unsafeResult));
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public void success(final Object obj) {
        runOnMainThread(new c31<k34>() { // from class: com.netease.nimflutter.SafeResult.success.1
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
                SafeResult.this.unsafeResult.success(obj);
            }
        });
    }
}
