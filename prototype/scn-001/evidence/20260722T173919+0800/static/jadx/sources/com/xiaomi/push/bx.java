package com.xiaomi.push;

import com.xiaomi.push.ai;

/* JADX INFO: loaded from: classes5.dex */
class bx extends ai.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bu f19325a;

    bx(bu buVar) {
        this.f19325a = buVar;
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public String mo263a() {
        return "10053";
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f19325a.f306a != null) {
            this.f19325a.f306a.b(this.f19325a.f303a);
            this.f19325a.b("delete_time");
        }
    }
}
