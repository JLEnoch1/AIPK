package com.example.flutter_official_webview.download;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
class a extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f8966a;

    a(Handler handler) {
        super(handler);
        this.f8966a = handler;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Handler handler = this.f8966a;
        handler.sendMessage(handler.obtainMessage(0));
    }
}
