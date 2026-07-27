package com.xiaomi.push;

import com.xiaomi.push.ai;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
class bw extends ai.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bu f19324a;

    bw(bu buVar) {
        this.f19324a = buVar;
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public String mo263a() {
        return "10054";
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xiaomi.channel.commonutils.logger.b.c("exec== DbSizeControlJob");
        cg.a(this.f19324a.f303a).a(new bz(this.f19324a.c(), new WeakReference(this.f19324a.f303a)));
        this.f19324a.b("check_time");
    }
}
