package com.google.android.exoplayer2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
final class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f4877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f4878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AudioManager f4879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f4880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f4881f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f4882g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f4883h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f4884i;

    public interface b {
        void l(int i6, boolean z5);

        void q(int i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class c extends BroadcastReceiver {
        private c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Handler handler = w1.this.f4877b;
            final w1 w1Var = w1.this;
            handler.post(new Runnable() { // from class: com.google.android.exoplayer2.x1
                @Override // java.lang.Runnable
                public final void run() {
                    w1.b(w1Var);
                }
            });
        }
    }

    public w1(Context context, Handler handler, b bVar) {
        Context applicationContext = context.getApplicationContext();
        this.f4876a = applicationContext;
        this.f4877b = handler;
        this.f4878c = bVar;
        AudioManager audioManager = (AudioManager) com.google.android.exoplayer2.util.a.i((AudioManager) applicationContext.getSystemService("audio"));
        this.f4879d = audioManager;
        this.f4881f = 3;
        this.f4882g = f(audioManager, 3);
        this.f4883h = e(audioManager, this.f4881f);
        c cVar = new c();
        this.f4880e = cVar;
        applicationContext.registerReceiver(cVar, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void b(w1 w1Var) {
        w1Var.i();
    }

    private static boolean e(AudioManager audioManager, int i6) {
        return com.google.android.exoplayer2.util.s0.f4801a >= 23 ? audioManager.isStreamMute(i6) : audioManager.getStreamVolume(i6) == 0;
    }

    private static int f(AudioManager audioManager, int i6) {
        return audioManager.getStreamVolume(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        int iF = f(this.f4879d, this.f4881f);
        boolean zE = e(this.f4879d, this.f4881f);
        if (this.f4882g == iF && this.f4883h == zE) {
            return;
        }
        this.f4882g = iF;
        this.f4883h = zE;
        this.f4878c.l(iF, zE);
    }

    public int c() {
        return this.f4879d.getStreamMaxVolume(this.f4881f);
    }

    public int d() {
        if (com.google.android.exoplayer2.util.s0.f4801a >= 28) {
            return this.f4879d.getStreamMinVolume(this.f4881f);
        }
        return 0;
    }

    public void g() {
        if (this.f4884i) {
            return;
        }
        this.f4876a.unregisterReceiver(this.f4880e);
        this.f4884i = true;
    }

    public void h(int i6) {
        if (this.f4881f == i6) {
            return;
        }
        this.f4881f = i6;
        i();
        this.f4878c.q(i6);
    }
}
