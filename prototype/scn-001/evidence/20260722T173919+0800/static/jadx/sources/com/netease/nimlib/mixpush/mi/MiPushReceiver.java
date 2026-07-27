package com.netease.nimlib.mixpush.mi;

import android.content.Context;
import com.netease.nimlib.mixpush.h;
import com.netease.nimlib.sdk.mixpush.MiPushMessageReceiver;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageReceiver;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class MiPushReceiver extends PushMessageReceiver {
    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    public void onCommandResult(Context context, MiPushCommandMessage miPushCommandMessage) {
        MiPushMessageReceiver miPushMessageReceiverA = com.netease.nimlib.mixpush.a.a.a(context);
        if (miPushMessageReceiverA != null) {
            miPushMessageReceiverA.onCommandResult(context, miPushCommandMessage);
        }
    }

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    public void onNotificationMessageArrived(Context context, MiPushMessage miPushMessage) {
        MiPushMessageReceiver miPushMessageReceiverA = com.netease.nimlib.mixpush.a.a.a(context);
        if (miPushMessageReceiverA != null) {
            miPushMessageReceiverA.onNotificationMessageArrived(context, miPushMessage);
        }
    }

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    public void onNotificationMessageClicked(Context context, MiPushMessage miPushMessage) {
        if (h.a(miPushMessage.getExtra())) {
            com.netease.nimlib.mixpush.c.d.a(5).onNotificationClick(context, miPushMessage);
            return;
        }
        MiPushMessageReceiver miPushMessageReceiverA = com.netease.nimlib.mixpush.a.a.a(context);
        if (miPushMessageReceiverA != null) {
            miPushMessageReceiverA.onNotificationMessageClicked(context, miPushMessage);
        }
    }

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    public void onReceivePassThroughMessage(Context context, MiPushMessage miPushMessage) {
        MiPushMessageReceiver miPushMessageReceiverA = com.netease.nimlib.mixpush.a.a.a(context);
        if (miPushMessageReceiverA != null) {
            miPushMessageReceiverA.onReceivePassThroughMessage(context, miPushMessage);
        }
    }

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    public void onReceiveRegisterResult(Context context, MiPushCommandMessage miPushCommandMessage) {
        String command = miPushCommandMessage.getCommand();
        List<String> commandArguments = miPushCommandMessage.getCommandArguments();
        String str = (commandArguments == null || commandArguments.size() <= 0) ? null : commandArguments.get(0);
        long resultCode = miPushCommandMessage.getResultCode();
        if (com.taobao.agoo.a.a.c.JSON_CMD_REGISTER.equals(command)) {
            com.netease.nimlib.mixpush.c.d.a(5).onToken(resultCode == 0 ? str : null);
            MiPushMessageReceiver miPushMessageReceiverA = com.netease.nimlib.mixpush.a.a.a(context);
            if (miPushMessageReceiverA != null) {
                miPushMessageReceiverA.onReceiveRegisterResult(context, miPushCommandMessage);
            }
        }
    }

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    public void onRequirePermissions(Context context, String[] strArr) {
        MiPushMessageReceiver miPushMessageReceiverA = com.netease.nimlib.mixpush.a.a.a(context);
        if (miPushMessageReceiverA != null) {
            miPushMessageReceiverA.onRequirePermissions(context, strArr);
        }
    }
}
