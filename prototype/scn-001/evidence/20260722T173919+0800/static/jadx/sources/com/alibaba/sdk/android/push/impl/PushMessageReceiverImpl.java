package com.alibaba.sdk.android.push.impl;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.netease.nimlib.sdk.mixpush.VivoPushMessageReceiver;
import com.vivo.push.model.UPSNotificationMessage;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.control.NotifManager;

/* JADX INFO: loaded from: classes.dex */
public class PushMessageReceiverImpl extends VivoPushMessageReceiver {
    public static final String TAG = "MPS:VIVO:PushMessageReceiverImpl";
    private static final String VIVO_TOKEN = "VIVO_TOKEN";

    static class logger {
        logger() {
        }

        public static void d(String str) {
            Log.e("VivoRegister", str);
        }

        public static void e(String str) {
            Log.e("VivoRegister", str);
        }

        public static void i(String str) {
            Log.e("VivoRegister", str);
        }

        public static void w(String str) {
            Log.e("VivoRegister", str);
        }
    }

    @Override // com.netease.nimlib.sdk.mixpush.VivoPushMessageReceiver
    public void onNotificationMessageClicked(Context context, UPSNotificationMessage uPSNotificationMessage) {
        try {
            logger.d("onNotificationMessageClicked, customMsgId:" + uPSNotificationMessage.getMsgId() + " customMsgContent:" + uPSNotificationMessage.getSkipContent() + " payload:" + uPSNotificationMessage.getParams().get(AgooConstants.MESSAGE_VIVO_PAYLOAD));
            Intent intent = new Intent();
            intent.setClassName(context, uPSNotificationMessage.getSkipContent());
            intent.setFlags(268435456);
            intent.putExtra("AliAgooMsgID", uPSNotificationMessage.getParams().get("AliAgooMsgID"));
            intent.putExtra(AgooConstants.MESSAGE_VIVO_PAYLOAD, uPSNotificationMessage.getParams().get(AgooConstants.MESSAGE_VIVO_PAYLOAD));
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.netease.nimlib.sdk.mixpush.VivoPushMessageReceiver
    public void onReceiveRegId(Context context, String str) {
        if (TextUtils.isEmpty(str) || context == null) {
            return;
        }
        logger.d("onReceiveRegId token:" + str);
        NotifManager notifManager = new NotifManager();
        notifManager.init(context.getApplicationContext());
        notifManager.reportThirdPushToken(str, VIVO_TOKEN, "1.0.4", true);
    }
}
