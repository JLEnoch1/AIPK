package com.netease.nimlib.mixpush.oppo;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import com.netease.nimlib.log.b;
import com.netease.nimlib.mixpush.d;
import com.netease.nimlib.mixpush.f;
import defpackage.id1;

/* JADX INFO: loaded from: classes4.dex */
public class a extends com.netease.nimlib.mixpush.c.a {
    public a(int i) {
        super(i);
    }

    @Override // com.netease.nimlib.mixpush.c.a
    protected boolean isFrameWorkSupport(Context context) {
        try {
            return id1.isSupportPush(context);
        } catch (Throwable th) {
            th.printStackTrace();
            com.netease.nimlib.log.c.b.a.d("OppoLocalChecker", "isFrameWorkSupport Exception:" + th, th);
            return false;
        }
    }

    @Override // com.netease.nimlib.mixpush.c.a
    protected boolean isManifestConfig(Context context) {
        try {
            String packageName = context.getPackageName();
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent("com.coloros.mcs.action.RECEIVE_MCS_MESSAGE");
            intent.setPackage(packageName);
            d.b(packageManager, intent, "com.netease.nimlib.mixpush.oppo.OppoPushService");
            Intent intent2 = new Intent("com.heytap.mcs.action.RECEIVE_MCS_MESSAGE");
            intent2.setPackage(packageName);
            d.b(packageManager, intent2, "com.netease.nimlib.mixpush.oppo.OppoAppPushService");
            return true;
        } catch (f e) {
            b.l("oppo android manifest miss push config " + e.getMessage());
            return false;
        }
    }

    @Override // com.netease.nimlib.mixpush.c.a
    protected boolean isPushSDKFinder() {
        try {
            b.l("oppo push sdk find");
            return true;
        } catch (Throwable unused) {
            b.l("oppo push sdk not find");
            return false;
        }
    }
}
