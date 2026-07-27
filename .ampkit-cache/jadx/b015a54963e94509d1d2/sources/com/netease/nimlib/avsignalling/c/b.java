package com.netease.nimlib.avsignalling.c;

import com.netease.nimlib.avsignalling.e.g;
import com.netease.nimlib.biz.i;

/* JADX INFO: loaded from: classes4.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f14264a;

    public b(String str) {
        this.f14264a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        i.a().a(new g(this.f14264a));
        a.a().a(this.f14264a, this);
        com.netease.nimlib.log.c.b.a.c("DelayChannelTask", "run task , channelId = " + this.f14264a);
    }
}
