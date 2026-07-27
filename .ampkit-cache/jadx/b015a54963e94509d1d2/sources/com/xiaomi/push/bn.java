package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.push.ai;

/* JADX INFO: loaded from: classes5.dex */
public class bn extends ai.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f19316a;

    public bn(Context context) {
        this.f19316a = context;
    }

    private boolean a() {
        return com.xiaomi.clientreport.manager.a.a(this.f19316a).m153a().isEventUploadSwitchOpen();
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String mo263a() {
        return "100886";
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (a()) {
                com.xiaomi.channel.commonutils.logger.b.c(this.f19316a.getPackageName() + " begin upload event");
                com.xiaomi.clientreport.manager.a.a(this.f19316a).m155b();
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }
}
