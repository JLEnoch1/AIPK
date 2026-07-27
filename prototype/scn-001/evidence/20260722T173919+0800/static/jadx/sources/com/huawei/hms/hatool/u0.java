package com.huawei.hms.hatool;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.UserManager;
import com.umeng.analytics.pro.bd;

/* JADX INFO: loaded from: classes4.dex */
public class u0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static u0 f12397c = new u0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12398a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f12399b = b.f();

    public static u0 b() {
        return f12397c;
    }

    @TargetApi(24)
    public boolean a() {
        boolean zIsUserUnlocked;
        if (!this.f12398a) {
            Context context = this.f12399b;
            if (context == null) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 24) {
                UserManager userManager = (UserManager) context.getSystemService(bd.m);
                if (userManager != null) {
                    zIsUserUnlocked = userManager.isUserUnlocked();
                } else {
                    this.f12398a = false;
                }
            } else {
                zIsUserUnlocked = true;
            }
            this.f12398a = zIsUserUnlocked;
        }
        return this.f12398a;
    }
}
