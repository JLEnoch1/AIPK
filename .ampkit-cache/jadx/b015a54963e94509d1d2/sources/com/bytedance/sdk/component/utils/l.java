package com.bytedance.sdk.component.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class l extends Handler {
    protected WeakReference<j> j;

    public interface j {
        void j(Message message);
    }

    public l(Looper looper, j jVar) {
        super(looper);
        if (jVar != null) {
            this.j = new WeakReference<>(jVar);
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        j jVar;
        WeakReference<j> weakReference = this.j;
        if (weakReference == null || (jVar = weakReference.get()) == null || message == null) {
            return;
        }
        jVar.j(message);
    }
}
