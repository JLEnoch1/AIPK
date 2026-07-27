package com.xiaomi.push;

import com.xiaomi.push.ai;

/* JADX INFO: loaded from: classes5.dex */
class bv extends ai.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bu f19323a;

    bv(bu buVar) {
        this.f19323a = buVar;
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public String mo263a() {
        return "10052";
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xiaomi.channel.commonutils.logger.b.c("exec== mUploadJob");
        if (this.f19323a.f306a != null) {
            this.f19323a.f306a.a(this.f19323a.f303a);
            this.f19323a.b("upload_time");
        }
    }
}
