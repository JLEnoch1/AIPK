package com.xiaomi.push.service;

import com.xiaomi.push.ai;

/* JADX INFO: loaded from: classes5.dex */
final class ad extends ai.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f19733a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ ao f1022a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f1023a;

    ad(String str, ao aoVar, int i) {
        this.f1023a = str;
        this.f1022a = aoVar;
        this.f19733a = i;
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public String mo263a() {
        return this.f1023a;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f1022a.a(this.f19733a);
    }
}
