package com.xiaomi.push;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.xiaomi.push.al;

/* JADX INFO: loaded from: classes5.dex */
class am extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ al f19274a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    am(al alVar, Looper looper) {
        super(looper);
        this.f19274a = alVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        al.b bVar = (al.b) message.obj;
        int i = message.what;
        if (i == 0) {
            bVar.a();
        } else if (i == 1) {
            bVar.mo322c();
        }
        super.handleMessage(message);
    }
}
