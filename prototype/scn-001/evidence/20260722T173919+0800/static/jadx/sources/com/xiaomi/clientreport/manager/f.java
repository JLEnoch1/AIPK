package com.xiaomi.clientreport.manager;

import com.xiaomi.push.ai;

/* JADX INFO: loaded from: classes5.dex */
class f extends ai.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f19189a;

    f(a aVar) {
        this.f19189a = aVar;
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public String mo263a() {
        return "100889";
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f19189a.b() > 0) {
            this.f19189a.f180a.execute(new g(this));
        }
    }
}
