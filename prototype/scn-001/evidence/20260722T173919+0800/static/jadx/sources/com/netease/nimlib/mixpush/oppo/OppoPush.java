package com.netease.nimlib.mixpush.oppo;

import android.content.Context;
import android.text.TextUtils;
import com.netease.nimlib.mixpush.c.b;
import com.netease.nimlib.mixpush.c.d;
import com.netease.nimlib.mixpush.i;
import defpackage.id1;
import defpackage.xe1;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class OppoPush implements b {
    public static final int INIT_MAX_TIMES = 3;
    public static int initCount;

    /* JADX INFO: Access modifiers changed from: private */
    public void doRegister(final Context context, final String str, final String str2) {
        int i = initCount + 1;
        initCount = i;
        if (i > 3) {
            return;
        }
        try {
            id1.c(context, str, str2, new xe1() { // from class: com.netease.nimlib.mixpush.oppo.OppoPush.1
                public void onError(int i2, String str3) {
                }

                @Override // defpackage.xe1
                public void onGetNotificationStatus(int i2, int i3) {
                }

                @Override // defpackage.xe1
                public void onGetPushStatus(int i2, int i3) {
                }

                @Override // defpackage.xe1
                public void onRegister(int i2, String str3) {
                    com.netease.nimlib.log.b.l(String.format("oppo push on register, state=%s, registerId(token)=%s", Integer.valueOf(i2), str3));
                    if (i2 == 11 || i2 == 14) {
                        OppoPush.this.onToken("");
                        return;
                    }
                    if (i2 == -1 || i2 == 13) {
                        OppoPush.this.doRegister(context, str, str2);
                    } else {
                        if (i2 != 0 || TextUtils.isEmpty(str3)) {
                            return;
                        }
                        OppoPush.this.onToken(str3);
                    }
                }

                @Override // defpackage.xe1
                public void onSetPushTime(int i2, String str3) {
                }

                @Override // defpackage.xe1
                public void onUnRegister(int i2) {
                }
            });
            id1.e();
        } catch (Exception e) {
            e.printStackTrace();
            com.netease.nimlib.log.b.l("oppo push query token with exception " + e.getMessage());
        }
    }

    @Override // com.netease.nimlib.mixpush.c.b
    public boolean clearNotification(Context context) {
        return false;
    }

    @Override // com.netease.nimlib.mixpush.c.b
    public void onNotificationClick(Context context, Object obj) {
        com.netease.nimlib.log.b.l("oppo push on onNotificationClick");
        d.a(context, (Map<String, String>) obj, i.a());
    }

    @Override // com.netease.nimlib.mixpush.c.b
    public void onToken(String str) {
        com.netease.nimlib.log.b.l("oppo push on token:" + str);
        d.a(10, str);
    }

    @Override // com.netease.nimlib.mixpush.c.b
    public void register(Context context, String str, String str2, String str3) {
        com.netease.nimlib.log.b.l("oppo push start register");
        initCount = 0;
        if (id1.isSupportPush(context)) {
            doRegister(context, str2, str3);
        } else {
            onToken("");
        }
    }
}
