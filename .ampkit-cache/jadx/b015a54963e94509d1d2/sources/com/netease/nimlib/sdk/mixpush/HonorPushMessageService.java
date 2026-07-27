package com.netease.nimlib.sdk.mixpush;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.Nullable;
import com.netease.nimlib.log.b;
import com.netease.nimlib.mixpush.c.d;
import defpackage.yd1;

/* JADX INFO: loaded from: classes4.dex */
public class HonorPushMessageService extends Service {
    public static final String ACTION = "com.netease.nimlib.mixpush.honor.action.MESSAGING_EVENT";
    private static final String TAG = "HonorPushMessageService";

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return null;
    }

    public void onCreate(Context context) {
        b.l("HonorPushMessageService onCreate");
    }

    public void onMessageReceived(yd1 yd1Var) {
        b.l("HonorPushMessageService onMessageReceived");
    }

    public void onNewToken(String str) {
        b.l("HonorPushMessageService onNewToken, token=" + str);
        d.a(11).onToken(str);
    }
}
