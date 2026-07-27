package com.netease.nimlib.apm.event.d;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HandlerThread f14249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f14250b;

    public a() {
        this.f14249a = null;
        this.f14250b = null;
        HandlerThread handlerThread = new HandlerThread("EventReportExecutor");
        this.f14249a = handlerThread;
        handlerThread.start();
        this.f14250b = new Handler(this.f14249a.getLooper());
    }

    public void a(b bVar) {
        this.f14250b.post(bVar);
    }

    public void a() {
        this.f14250b.removeCallbacksAndMessages(null);
    }
}
