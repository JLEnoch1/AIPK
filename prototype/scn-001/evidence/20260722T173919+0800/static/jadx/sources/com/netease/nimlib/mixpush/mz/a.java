package com.netease.nimlib.mixpush.mz;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.netease.nimlib.mixpush.d;
import com.netease.nimlib.mixpush.f;
import com.netease.nimlib.o.x;

/* JADX INFO: loaded from: classes4.dex */
public class a extends com.netease.nimlib.mixpush.c.a {
    public a(int i) {
        super(i);
    }

    @Override // com.netease.nimlib.mixpush.c.a
    protected boolean isFrameWorkSupport(Context context) {
        String strA = x.a("ro.build.display.id", "");
        boolean z = !TextUtils.isEmpty(strA) && strA.toLowerCase().contains("flyme");
        if (z) {
            com.netease.nimlib.log.b.l("Mei Zu push frameWork support");
        }
        return z;
    }

    @Override // com.netease.nimlib.mixpush.c.a
    protected boolean isManifestConfig(Context context) {
        try {
            String packageName = context.getPackageName();
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent("com.meizu.flyme.push.intent.REGISTER.FEEDBACK");
            intent.setPackage(packageName);
            d.a(packageManager, intent, "com.netease.nimlib.mixpush.mz.MZPushReceiver");
            return true;
        } catch (f e) {
            com.netease.nimlib.log.b.l("Mei Zu android manifest miss push config " + e.getMessage());
            return false;
        }
    }

    @Override // com.netease.nimlib.mixpush.c.a
    protected boolean isPushSDKFinder() {
        try {
            Class.forName("com.meizu.cloud.pushsdk.PushManager");
            com.netease.nimlib.log.b.l("Mei Zu push sdk find");
            return true;
        } catch (Throwable unused) {
            com.netease.nimlib.log.b.l("Mei Zu push sdk not find");
            return false;
        }
    }
}
