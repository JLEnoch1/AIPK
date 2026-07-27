package com.alibaba.sdk.android.push.oppo;

import android.content.Context;
import android.util.Log;
import com.netease.nimlib.sdk.mixpush.OppoAppPushMessageService;
import defpackage.s70;

/* JADX INFO: loaded from: classes.dex */
public class MyOppoAppMessagePush extends OppoAppPushMessageService {
    @Override // com.netease.nimlib.sdk.mixpush.OppoAppPushMessageService
    public void processMessage(Context context, s70 s70Var) {
        super.processMessage(context, s70Var);
        Log.e("mix_push", s70Var.b());
    }
}
