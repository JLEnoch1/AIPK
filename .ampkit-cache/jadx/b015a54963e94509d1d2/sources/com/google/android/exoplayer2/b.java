package com.google.android.exoplayer2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f9332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f9333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f9334c;

    private final class a extends BroadcastReceiver implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC0424b f9335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Handler f9336b;

        public a(Handler handler, InterfaceC0424b interfaceC0424b) {
            this.f9336b = handler;
            this.f9335a = interfaceC0424b;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f9336b.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.f9334c) {
                this.f9335a.t();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.b$b, reason: collision with other inner class name */
    public interface InterfaceC0424b {
        void t();
    }

    public b(Context context, Handler handler, InterfaceC0424b interfaceC0424b) {
        this.f9332a = context.getApplicationContext();
        this.f9333b = new a(handler, interfaceC0424b);
    }

    public void b(boolean z) {
        if (z && !this.f9334c) {
            this.f9332a.registerReceiver(this.f9333b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.f9334c = true;
        } else {
            if (z || !this.f9334c) {
                return;
            }
            this.f9332a.unregisterReceiver(this.f9333b);
            this.f9334c = false;
        }
    }
}
