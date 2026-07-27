package com.taobao.accs.messenger;

import android.content.Intent;
import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes5.dex */
class b extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ MessengerService f17968a;

    b(MessengerService messengerService) {
        this.f17968a = messengerService;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        Intent intent;
        if (message == null || (intent = (Intent) message.getData().getParcelable("intent")) == null) {
            return;
        }
        this.f17968a.f17963a.execute(new c(this, intent));
    }
}
