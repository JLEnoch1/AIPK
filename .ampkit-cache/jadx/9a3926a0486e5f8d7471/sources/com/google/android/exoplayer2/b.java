package com.google.android.exoplayer2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f3682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3683c;

    private final class a extends BroadcastReceiver implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC0037b f3684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Handler f3685b;

        public a(Handler handler, InterfaceC0037b interfaceC0037b) {
            this.f3685b = handler;
            this.f3684a = interfaceC0037b;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f3685b.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.f3683c) {
                this.f3684a.t();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.b$b, reason: collision with other inner class name */
    public interface InterfaceC0037b {
        void t();
    }

    public b(Context context, Handler handler, InterfaceC0037b interfaceC0037b) {
        this.f3681a = context.getApplicationContext();
        this.f3682b = new a(handler, interfaceC0037b);
    }

    public void b(boolean z5) {
        boolean z6;
        if (z5 && !this.f3683c) {
            this.f3681a.registerReceiver(this.f3682b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            z6 = true;
        } else {
            if (z5 || !this.f3683c) {
                return;
            }
            this.f3681a.unregisterReceiver(this.f3682b);
            z6 = false;
        }
        this.f3683c = z6;
    }
}
