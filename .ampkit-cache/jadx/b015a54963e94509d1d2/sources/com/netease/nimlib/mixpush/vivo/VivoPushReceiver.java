package com.netease.nimlib.mixpush.vivo;

import android.content.Context;
import com.netease.nimlib.mixpush.c.d;
import com.netease.nimlib.sdk.mixpush.VivoPushMessageReceiver;
import com.vivo.push.model.UnvarnishedMessage;
import com.vivo.push.sdk.OpenClientPushMessageReceiver;

/* JADX INFO: loaded from: classes4.dex */
public class VivoPushReceiver extends OpenClientPushMessageReceiver {
    @Override // com.vivo.push.sdk.OpenClientPushMessageReceiver, com.vivo.push.sdk.PushMessageCallback
    public void onReceiveRegId(Context context, String str) {
        d.a(9).onToken(str);
        VivoPushMessageReceiver vivoPushMessageReceiverC = com.netease.nimlib.mixpush.a.a.c(context);
        if (vivoPushMessageReceiverC != null) {
            vivoPushMessageReceiverC.onReceiveRegId(context, str);
        }
    }

    @Override // com.vivo.push.sdk.OpenClientPushMessageReceiver, com.vivo.push.sdk.BasePushMessageReceiver, com.vivo.push.sdk.PushMessageCallback
    public void onTransmissionMessage(Context context, UnvarnishedMessage unvarnishedMessage) {
        VivoPushMessageReceiver vivoPushMessageReceiverC = com.netease.nimlib.mixpush.a.a.c(context);
        if (vivoPushMessageReceiverC != null) {
            vivoPushMessageReceiverC.onTransmissionMessage(context, unvarnishedMessage);
        }
    }
}
