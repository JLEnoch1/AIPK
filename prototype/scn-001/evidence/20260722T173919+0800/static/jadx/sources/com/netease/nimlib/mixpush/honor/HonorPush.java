package com.netease.nimlib.mixpush.honor;

import android.content.Context;
import com.netease.nimlib.mixpush.c.b;
import com.netease.nimlib.mixpush.c.d;
import com.netease.nimlib.mixpush.i;
import com.netease.nimlib.sdk.mixpush.HonorPushMessageService;
import defpackage.wd1;
import defpackage.xd1;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class HonorPush implements b {
    private void getToken(final Context context) {
        xd1.b().c(new wd1<String>() { // from class: com.netease.nimlib.mixpush.honor.HonorPush.1
            @Override // defpackage.wd1
            public void onFailure(int i, String str) {
                com.netease.nimlib.log.b.l("query honor push token error,errorCode = " + i + ",errorString = " + str);
            }

            @Override // defpackage.wd1
            public void onSuccess(String str) {
                com.netease.nimlib.log.b.l("honor push received token: " + str);
                HonorPush.this.onToken(str);
                HonorPushMessageService honorPushMessageServiceSearchService = HonorPushService.searchService(context);
                if (honorPushMessageServiceSearchService != null) {
                    honorPushMessageServiceSearchService.onNewToken(str);
                }
            }
        });
    }

    @Override // com.netease.nimlib.mixpush.c.b
    public boolean clearNotification(Context context) {
        return false;
    }

    @Override // com.netease.nimlib.mixpush.c.b
    public void onNotificationClick(Context context, Object obj) {
        com.netease.nimlib.log.b.l("honor push on notification click");
        try {
            d.a(context, (Map<String, String>) obj, i.a());
        } catch (Throwable th) {
            com.netease.nimlib.log.b.l(th.getMessage());
        }
    }

    @Override // com.netease.nimlib.mixpush.c.b
    public void onToken(String str) {
        com.netease.nimlib.log.b.l("honor push on token:" + str);
        d.a(11, str);
    }

    @Override // com.netease.nimlib.mixpush.c.b
    public void register(Context context, String str, String str2, String str3) {
        com.netease.nimlib.log.b.l("honor push start register");
        getToken(context);
    }
}
