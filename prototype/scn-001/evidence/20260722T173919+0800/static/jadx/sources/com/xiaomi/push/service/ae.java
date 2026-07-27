package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Notification;
import android.content.Context;
import com.xiaomi.push.ai;

/* JADX INFO: loaded from: classes5.dex */
final class ae extends ai.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f19734a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Notification f1024a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Context f1025a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f1026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f19735b;

    ae(int i, String str, Context context, String str2, Notification notification) {
        this.f19734a = i;
        this.f1026a = str;
        this.f1025a = context;
        this.f19735b = str2;
        this.f1024a = notification;
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public String mo263a() {
        return ac.b(this.f19734a, this.f1026a);
    }

    @Override // java.lang.Runnable
    @TargetApi(19)
    public void run() {
        ac.b(this.f1025a, this.f19735b, this.f19734a, this.f1026a, this.f1024a);
    }
}
