package com.bytedance.adsdk.ugeno.m;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class g extends Handler {
    private final WeakReference<j> j;

    public interface j {
        void j(Message message);
    }

    public g(Looper looper, j jVar) {
        super(looper);
        this.j = new WeakReference<>(jVar);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        j jVar = this.j.get();
        if (jVar == null || message == null) {
            return;
        }
        jVar.j(message);
    }
}
