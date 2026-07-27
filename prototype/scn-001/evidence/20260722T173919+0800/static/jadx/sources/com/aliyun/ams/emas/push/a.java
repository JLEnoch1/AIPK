package com.aliyun.ams.emas.push;

import android.content.Intent;
import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
class a extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AgooMessageIntentService f3633a;

    a(AgooMessageIntentService agooMessageIntentService) {
        this.f3633a = agooMessageIntentService;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        Intent intent;
        if (message == null || (intent = (Intent) message.getData().getParcelable("intent")) == null) {
            return;
        }
        this.f3633a.onStartCommand(intent, 0, 0);
    }
}
