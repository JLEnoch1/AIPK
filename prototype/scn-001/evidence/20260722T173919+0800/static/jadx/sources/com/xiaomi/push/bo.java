package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.push.ai;

/* JADX INFO: loaded from: classes5.dex */
public class bo extends ai.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f19317a;

    public bo(Context context) {
        this.f19317a = context;
    }

    private boolean a() {
        return com.xiaomi.clientreport.manager.a.a(this.f19317a).m153a().isPerfUploadSwitchOpen();
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public String mo263a() {
        return "100887";
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (a()) {
                com.xiaomi.clientreport.manager.a.a(this.f19317a).c();
                com.xiaomi.channel.commonutils.logger.b.c(this.f19317a.getPackageName() + "perf  begin upload");
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.d("fail to send perf data. " + e);
        }
    }
}
