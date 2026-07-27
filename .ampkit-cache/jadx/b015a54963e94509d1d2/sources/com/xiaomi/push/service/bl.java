package com.xiaomi.push.service;

import com.xiaomi.push.service.bk;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
class bl implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bk f19790a;

    bl(bk bkVar) {
        this.f19790a = bkVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Iterator it = this.f19790a.f1080a.values().iterator();
            while (it.hasNext()) {
                ((bk.a) it.next()).run();
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m148a("Sync job exception :" + e.getMessage());
        }
        this.f19790a.f1081a = false;
    }
}
