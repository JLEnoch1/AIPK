package com.netease.nimlib.mixpush.mz;

import android.content.Context;
import android.content.Intent;
import com.meizu.cloud.pushsdk.MzPushMessageReceiver;
import com.meizu.cloud.pushsdk.handler.MzPushMessage;
import com.meizu.cloud.pushsdk.notification.PushNotificationBuilder;
import com.meizu.cloud.pushsdk.platform.message.PushSwitchStatus;
import com.meizu.cloud.pushsdk.platform.message.RegisterStatus;
import com.meizu.cloud.pushsdk.platform.message.SubAliasStatus;
import com.meizu.cloud.pushsdk.platform.message.SubTagsStatus;
import com.meizu.cloud.pushsdk.platform.message.UnRegisterStatus;
import com.netease.nimlib.c;
import com.netease.nimlib.mixpush.c.d;
import com.netease.nimlib.mixpush.h;
import com.netease.nimlib.o.l;
import com.netease.nimlib.sdk.StatusBarNotificationConfig;
import com.netease.nimlib.sdk.mixpush.MeiZuPushReceiver;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class MZPushReceiver extends MzPushMessageReceiver {
    public void onMessage(Context context, String str) {
        MeiZuPushReceiver meiZuPushReceiverB = com.netease.nimlib.mixpush.a.a.b(context);
        if (meiZuPushReceiverB != null) {
            meiZuPushReceiverB.onMessage(context, str);
        }
    }

    public void onNotificationArrived(Context context, MzPushMessage mzPushMessage) {
        MeiZuPushReceiver meiZuPushReceiverB = com.netease.nimlib.mixpush.a.a.b(context);
        if (meiZuPushReceiverB != null) {
            meiZuPushReceiverB.onNotificationArrived(context, mzPushMessage);
        }
    }

    public void onNotificationClicked(Context context, MzPushMessage mzPushMessage) {
        JSONObject jSONObject;
        com.netease.nimlib.log.b.l("MZ onNotificationClicked extra = " + mzPushMessage.getSelfDefineContentString());
        try {
            jSONObject = new JSONObject(mzPushMessage.getSelfDefineContentString());
        } catch (JSONException e) {
            e.printStackTrace();
            jSONObject = null;
        }
        Map<String, String> mapA = l.a(jSONObject);
        if (h.a(mapA)) {
            d.a(7).onNotificationClick(context, mapA);
            return;
        }
        MeiZuPushReceiver meiZuPushReceiverB = com.netease.nimlib.mixpush.a.a.b(context);
        if (meiZuPushReceiverB != null) {
            meiZuPushReceiverB.onNotificationClicked(context, mzPushMessage);
        }
    }

    public void onNotificationDeleted(Context context, MzPushMessage mzPushMessage) {
        MeiZuPushReceiver meiZuPushReceiverB = com.netease.nimlib.mixpush.a.a.b(context);
        if (meiZuPushReceiverB != null) {
            meiZuPushReceiverB.onNotificationDeleted(context, mzPushMessage);
        }
    }

    public void onNotifyMessageArrived(Context context, String str) {
        MeiZuPushReceiver meiZuPushReceiverB = com.netease.nimlib.mixpush.a.a.b(context);
        if (meiZuPushReceiverB != null) {
            meiZuPushReceiverB.onNotifyMessageArrived(context, str);
        }
    }

    public void onPushStatus(Context context, PushSwitchStatus pushSwitchStatus) {
        MeiZuPushReceiver meiZuPushReceiverB = com.netease.nimlib.mixpush.a.a.b(context);
        if (meiZuPushReceiverB != null) {
            meiZuPushReceiverB.onPushStatus(context, pushSwitchStatus);
        }
    }

    public void onRegister(Context context, String str) {
        MeiZuPushReceiver meiZuPushReceiverB = com.netease.nimlib.mixpush.a.a.b(context);
        if (meiZuPushReceiverB != null) {
            meiZuPushReceiverB.onRegister(context, str);
        }
    }

    public void onRegisterStatus(Context context, RegisterStatus registerStatus) {
        if (registerStatus != null && registerStatus.getPushId() != null) {
            d.a(7).onToken(registerStatus.getPushId());
        }
        MeiZuPushReceiver meiZuPushReceiverB = com.netease.nimlib.mixpush.a.a.b(context);
        if (meiZuPushReceiverB != null) {
            meiZuPushReceiverB.onRegisterStatus(context, registerStatus);
        }
    }

    public void onSubAliasStatus(Context context, SubAliasStatus subAliasStatus) {
        MeiZuPushReceiver meiZuPushReceiverB = com.netease.nimlib.mixpush.a.a.b(context);
        if (meiZuPushReceiverB != null) {
            meiZuPushReceiverB.onSubAliasStatus(context, subAliasStatus);
        }
    }

    public void onSubTagsStatus(Context context, SubTagsStatus subTagsStatus) {
        MeiZuPushReceiver meiZuPushReceiverB = com.netease.nimlib.mixpush.a.a.b(context);
        if (meiZuPushReceiverB != null) {
            meiZuPushReceiverB.onSubTagsStatus(context, subTagsStatus);
        }
    }

    public void onUnRegister(Context context, boolean z) {
        MeiZuPushReceiver meiZuPushReceiverB = com.netease.nimlib.mixpush.a.a.b(context);
        if (meiZuPushReceiverB != null) {
            meiZuPushReceiverB.onUnRegister(context, z);
        }
    }

    public void onUnRegisterStatus(Context context, UnRegisterStatus unRegisterStatus) {
        MeiZuPushReceiver meiZuPushReceiverB = com.netease.nimlib.mixpush.a.a.b(context);
        if (meiZuPushReceiverB != null) {
            meiZuPushReceiverB.onUnRegisterStatus(context, unRegisterStatus);
        }
    }

    public void onUpdateNotificationBuilder(PushNotificationBuilder pushNotificationBuilder) {
        int i;
        StatusBarNotificationConfig statusBarNotificationConfig = c.f().statusBarNotificationConfig;
        if (statusBarNotificationConfig != null && (i = statusBarNotificationConfig.notificationSmallIconId) != 0) {
            pushNotificationBuilder.setStatusBarIcon(i);
        }
        MeiZuPushReceiver meiZuPushReceiverB = com.netease.nimlib.mixpush.a.a.b(c.b());
        if (meiZuPushReceiverB != null) {
            meiZuPushReceiverB.onUpdateNotificationBuilder(pushNotificationBuilder);
        }
    }

    public void onMessage(Context context, Intent intent) {
        MeiZuPushReceiver meiZuPushReceiverB = com.netease.nimlib.mixpush.a.a.b(context);
        if (meiZuPushReceiverB != null) {
            meiZuPushReceiverB.onMessage(context, intent);
        }
    }

    public void onMessage(Context context, String str, String str2) {
        MeiZuPushReceiver meiZuPushReceiverB = com.netease.nimlib.mixpush.a.a.b(context);
        if (meiZuPushReceiverB != null) {
            meiZuPushReceiverB.onMessage(context, str, str2);
        }
    }
}
