package com.xiaomi.clientreport.manager;

import com.xiaomi.push.ai;

/* JADX INFO: loaded from: classes5.dex */
class d extends ai.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f19187a;

    d(a aVar) {
        this.f19187a = aVar;
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public String mo263a() {
        return "100888";
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f19187a.a() > 0) {
            this.f19187a.f180a.execute(new e(this));
        }
    }
}
