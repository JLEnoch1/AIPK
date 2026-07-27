package com.netease.nimlib.mixpush.vivo;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import com.netease.nimlib.log.b;
import com.netease.nimlib.mixpush.d;
import com.netease.nimlib.mixpush.f;
import com.vivo.push.PushClient;

/* JADX INFO: loaded from: classes4.dex */
public class a extends com.netease.nimlib.mixpush.c.a {
    public a(int i) {
        super(i);
    }

    @Override // com.netease.nimlib.mixpush.c.a
    protected boolean isFrameWorkSupport(Context context) {
        return PushClient.getInstance(context).isSupport();
    }

    @Override // com.netease.nimlib.mixpush.c.a
    protected boolean isManifestConfig(Context context) {
        try {
            String packageName = context.getPackageName();
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent("com.vivo.pushclient.action.RECEIVE");
            intent.setPackage(packageName);
            d.a(packageManager, intent, "com.netease.nimlib.mixpush.vivo.VivoPushReceiver");
            return true;
        } catch (f e) {
            b.l("vivo android manifest miss push config " + e.getMessage());
            return false;
        }
    }

    @Override // com.netease.nimlib.mixpush.c.a
    protected boolean isPushSDKFinder() {
        try {
            b.l("vivo push sdk find");
            return true;
        } catch (Throwable unused) {
            b.l("vivo push sdk not find");
            return false;
        }
    }
}
