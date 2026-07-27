package com.netease.nimlib.sdk.mixpush;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.Nullable;
import com.huawei.hms.push.RemoteMessage;
import com.netease.nimlib.log.b;
import com.netease.nimlib.mixpush.c.d;

/* JADX INFO: loaded from: classes4.dex */
public class HWPushMessageService extends Service {
    private static final String TAG = "HWPushMessageService";

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return null;
    }

    public void onCreate(Context context) {
        b.l("HWPushMessageService onCreate");
    }

    public void onDeletedMessages() {
        b.l("HWPushMessageService onDeletedMessages");
    }

    public void onMessageReceived(RemoteMessage remoteMessage) {
        b.l("HWPushMessageService onMessageReceived");
    }

    public void onMessageSent(String str) {
        b.l("HWPushMessageService onMessageSent");
    }

    public void onNewToken(String str) {
        b.l("HWPushMessageService onNewToken, token=" + str);
        d.a(6).onToken(str);
    }

    public void onSendError(String str, Exception exc) {
        b.l("HWPushMessageService onSendError, " + exc);
    }
}
