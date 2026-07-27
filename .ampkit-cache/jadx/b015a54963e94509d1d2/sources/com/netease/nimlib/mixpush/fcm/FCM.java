package com.netease.nimlib.mixpush.fcm;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.firebase.messaging.FirebaseMessaging;
import com.netease.nimlib.mixpush.c.b;
import com.netease.nimlib.mixpush.c.d;
import defpackage.Task1;
import defpackage.hm2;

/* JADX INFO: loaded from: classes4.dex */
public class FCM implements b {
    @Override // com.netease.nimlib.mixpush.c.b
    public boolean clearNotification(Context context) {
        return false;
    }

    @Override // com.netease.nimlib.mixpush.c.b
    public void onNotificationClick(Context context, Object obj) {
    }

    @Override // com.netease.nimlib.mixpush.c.b
    public void onToken(String str) {
        com.netease.nimlib.log.b.l("fcm push onToken " + str);
        d.a(8, str);
    }

    @Override // com.netease.nimlib.mixpush.c.b
    public void register(Context context, String str, String str2, String str3) {
        com.netease.nimlib.log.b.l("fcm push register start");
        FirebaseMessaging.getInstance().getToken().b(new hm2<String>() { // from class: com.netease.nimlib.mixpush.fcm.FCM.1
            @Override // defpackage.hm2
            public void onComplete(@NonNull Task1<String> task1) {
                if (task1.n()) {
                    FCM.this.onToken(task1.k());
                    return;
                }
                com.netease.nimlib.log.b.l("getInstanceId failed" + task1.j());
                FCM.this.onToken("");
            }
        });
    }
}
