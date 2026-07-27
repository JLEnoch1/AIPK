package com.cai.android.push.receiver;

import android.content.Context;
import android.util.Log;
import com.alibaba.sdk.android.push.MessageReceiver;
import com.alibaba.sdk.android.push.notification.CPushMessage;
import com.vivo.push.sdk.BasePushMessageReceiver;
import defpackage.c82;
import defpackage.t23;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class PushMessageReceiver extends MessageReceiver {
    @Override // com.alibaba.sdk.android.push.MessageReceiver
    public void onMessage(Context context, CPushMessage cPushMessage) {
        List<c82> listB = t23.a().b();
        if (listB != null) {
            Iterator<c82> it = listB.iterator();
            while (it.hasNext()) {
                it.next().k(context, cPushMessage.getMessageId(), cPushMessage.getTitle(), cPushMessage.getContent(), cPushMessage.getTraceInfo());
            }
        }
    }

    @Override // com.alibaba.sdk.android.push.MessageReceiver
    public void onNotification(Context context, String str, String str2, Map<String, String> map) {
        Log.e(BasePushMessageReceiver.TAG, "onNotification-----------------");
        List<c82> listB = t23.a().b();
        if (listB != null) {
            Iterator<c82> it = listB.iterator();
            while (it.hasNext()) {
                it.next().e(context, str, str2, map);
            }
        }
    }

    @Override // com.alibaba.sdk.android.push.MessageReceiver
    protected void onNotificationClickedWithNoAction(Context context, String str, String str2, String str3) {
    }

    @Override // com.alibaba.sdk.android.push.MessageReceiver
    public void onNotificationOpened(Context context, String str, String str2, String str3) {
        Log.e(BasePushMessageReceiver.TAG, "onNotificationOpened-----------------");
        List<c82> listB = t23.a().b();
        if (listB != null) {
            Iterator<c82> it = listB.iterator();
            while (it.hasNext()) {
                it.next().g(context, str, str2, str3);
            }
        }
    }

    @Override // com.alibaba.sdk.android.push.MessageReceiver
    protected void onNotificationReceivedInApp(Context context, String str, String str2, Map<String, String> map, int i, String str3, String str4) {
    }

    @Override // com.alibaba.sdk.android.push.MessageReceiver
    protected void onNotificationRemoved(Context context, String str) {
    }
}
