package com.example.flutter_official_webview.handler;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import com.example.flutter_official_webview.activity.ScanActivity;
import com.google.zxing.integration.android.b;
import defpackage.e31;
import defpackage.e83;
import defpackage.k34;
import defpackage.pn1;
import defpackage.t31;
import io.flutter.plugin.common.MethodChannel;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
final class ScanQRHandler$handle$1 extends Lambda implements e31<Boolean, k34> {
    final /* synthetic */ AlertDialog $alert;
    final /* synthetic */ MethodChannel.Result $channelResult;
    final /* synthetic */ Context $context;
    final /* synthetic */ ScanQRHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScanQRHandler$handle$1(AlertDialog alertDialog, ScanQRHandler scanQRHandler, Context context, MethodChannel.Result result) {
        super(1);
        this.$alert = alertDialog;
        this.this$0 = scanQRHandler;
        this.$context = context;
        this.$channelResult = result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(Context context, final ScanQRHandler scanQRHandler, final MethodChannel.Result result) {
        pn1.f(context, "$context");
        pn1.f(scanQRHandler, "this$0");
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        com.google.zxing.integration.android.a aVar = new com.google.zxing.integration.android.a(fragmentActivity);
        aVar.l(ScanActivity.class);
        e83.a aVar2 = e83.f20411a;
        Intent intentC = aVar.c();
        pn1.e(intentC, "intent.createScanIntent()");
        aVar2.a(fragmentActivity, intentC, 49374, new t31<Integer, Integer, Intent, k34>() { // from class: com.example.flutter_official_webview.handler.ScanQRHandler$handle$1$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // defpackage.t31
            public /* bridge */ /* synthetic */ k34 invoke(Integer num, Integer num2, Intent intent) {
                invoke(num.intValue(), num2.intValue(), intent);
                return k34.f23233a;
            }

            public final void invoke(int i, int i2, Intent intent) {
                ScanQRHandler scanQRHandler2 = scanQRHandler;
                MethodChannel.Result result2 = result;
                b bVarH = com.google.zxing.integration.android.a.h(i, i2, intent);
                if (bVarH == null) {
                    if (result2 != null) {
                        result2.success(scanQRHandler2.b(-3, "二维码扫描异常"));
                    }
                } else {
                    if (bVarH.b() == null || result2 == null) {
                        return;
                    }
                    String strB = bVarH.b();
                    pn1.e(strB, "result.contents");
                    result2.success(scanQRHandler2.d(0, strB));
                }
            }
        });
        fragmentActivity.overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
    }

    @Override // defpackage.e31
    public /* bridge */ /* synthetic */ k34 invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return k34.f23233a;
    }

    public final void invoke(boolean z) {
        this.$alert.dismiss();
        if (z && this.this$0.c(this.$context)) {
            Handler handler = new Handler(Looper.getMainLooper());
            final Context context = this.$context;
            final ScanQRHandler scanQRHandler = this.this$0;
            final MethodChannel.Result result = this.$channelResult;
            handler.post(new Runnable() { // from class: com.example.flutter_official_webview.handler.a
                @Override // java.lang.Runnable
                public final void run() {
                    ScanQRHandler$handle$1.invoke$lambda$0(context, scanQRHandler, result);
                }
            });
        }
    }
}
