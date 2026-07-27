package com.netease.nimlib.mixpush.hw;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.netease.nimlib.log.b;
import com.netease.nimlib.mixpush.d;
import com.netease.nimlib.mixpush.f;
import com.netease.nimlib.o.x;

/* JADX INFO: loaded from: classes4.dex */
public class a extends com.netease.nimlib.mixpush.c.a {

    /* JADX INFO: renamed from: com.netease.nimlib.mixpush.hw.a$a, reason: collision with other inner class name */
    public static class C0557a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f15464a = x.a("ro.build.version.emui", null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f15465b;

        public C0557a() {
            String strA = x.a("ro.build.hw_emui_api_level", "0");
            try {
                this.f15465b = Integer.parseInt(strA);
                b.l("get EMUI version is:" + this.f15464a + " api level = " + this.f15465b);
            } catch (Throwable unused) {
                b.m("get EMUI error, version is:" + this.f15464a + " api level = " + strA);
            }
        }

        public boolean a() {
            return !TextUtils.isEmpty(this.f15464a) && this.f15465b >= 10;
        }
    }

    public a(int i) {
        super(i);
    }

    private boolean a(Context context) {
        return HuaweiApiAvailability.getInstance().isHuaweiMobileServicesAvailable(context) == 0;
    }

    @Override // com.netease.nimlib.mixpush.c.a
    protected boolean isFrameWorkSupport(Context context) {
        if (!new C0557a().a()) {
            b.l("HW EMUI version is not support push");
            return false;
        }
        if (a(context)) {
            return true;
        }
        b.l("HW HMS version is not support push");
        return false;
    }

    @Override // com.netease.nimlib.mixpush.c.a
    protected boolean isManifestConfig(Context context) {
        try {
            String packageName = context.getPackageName();
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent("com.huawei.push.action.MESSAGING_EVENT");
            intent.setPackage(packageName);
            d.b(packageManager, intent, "com.netease.nimlib.mixpush.hw.HWPushService");
            return true;
        } catch (f e) {
            b.l("HW android manifest miss push config " + e.getMessage());
            return false;
        }
    }

    @Override // com.netease.nimlib.mixpush.c.a
    protected boolean isPushSDKFinder() {
        try {
            b.l("HW push sdk find");
            return true;
        } catch (Throwable unused) {
            b.l("HW push sdk not find");
            return false;
        }
    }
}
