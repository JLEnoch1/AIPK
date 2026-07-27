package com.xiaomi.push.service;

import com.xiaomi.push.gz;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class ah implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ List f19738a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ boolean f1030a;

    ah(List list, boolean z) {
        this.f19738a = list;
        this.f1030a = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zB = ag.b("www.baidu.com:80");
        Iterator it = this.f19738a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            zB = zB || ag.b((String) it.next());
            if (zB && !this.f1030a) {
                break;
            }
        }
        gz.a(zB ? 1 : 2);
    }
}
