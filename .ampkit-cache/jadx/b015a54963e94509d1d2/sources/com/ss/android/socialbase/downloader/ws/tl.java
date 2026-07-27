package com.ss.android.socialbase.downloader.ws;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public class tl extends Handler {
    private final WeakReference<j> j;

    public interface j {
        void j(Message message);
    }

    public tl(Looper looper, j jVar) {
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
