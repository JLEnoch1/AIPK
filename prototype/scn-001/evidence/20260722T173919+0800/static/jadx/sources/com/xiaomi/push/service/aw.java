package com.xiaomi.push.service;

import com.xiaomi.push.service.av;

/* JADX INFO: loaded from: classes5.dex */
class aw implements av.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ av.b f19767a;

    aw(av.b bVar) {
        this.f19767a = bVar;
    }

    @Override // com.xiaomi.push.service.av.b.a
    public void a(av.c cVar, av.c cVar2, int i) {
        if (cVar2 == av.c.binding) {
            this.f19767a.f1050a.a(this.f19767a.f1049a, 60000L);
        } else {
            this.f19767a.f1050a.b(this.f19767a.f1049a);
        }
    }
}
