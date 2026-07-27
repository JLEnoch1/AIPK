package com.netease.nimlib.mixpush.fcm;

import android.content.Context;
import com.netease.nimlib.log.b;

/* JADX INFO: loaded from: classes4.dex */
public class FCMLocalChecker extends com.netease.nimlib.mixpush.c.a {
    public FCMLocalChecker(int i) {
        super(i);
    }

    @Override // com.netease.nimlib.mixpush.c.a
    protected boolean isFrameWorkSupport(Context context) {
        return a.a() == 2;
    }

    @Override // com.netease.nimlib.mixpush.c.a
    protected boolean isManifestConfig(Context context) {
        return true;
    }

    @Override // com.netease.nimlib.mixpush.c.a
    protected boolean isPushSDKFinder() {
        try {
            Class.forName("com.google.firebase.messaging.FirebaseMessaging");
            b.l("fcm push sdk find");
            return true;
        } catch (Throwable unused) {
            b.l("fcm push sdk not find");
            return false;
        }
    }
}
