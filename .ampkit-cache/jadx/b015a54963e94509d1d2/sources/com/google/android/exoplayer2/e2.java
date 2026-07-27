package com.google.android.exoplayer2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import defpackage.mf;
import defpackage.p54;
import defpackage.yy1;

/* JADX INFO: loaded from: classes3.dex */
final class e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f9421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f9422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f9423c;
    private final AudioManager d;

    @Nullable
    private c e;
    private int f;
    private int g;
    private boolean h;

    public interface b {
        void s(int i);

        void w(int i, boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class c extends BroadcastReceiver {
        private c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Handler handler = e2.this.f9422b;
            final e2 e2Var = e2.this;
            handler.post(new Runnable() { // from class: com.google.android.exoplayer2.f2
                @Override // java.lang.Runnable
                public final void run() {
                    e2.b(e2Var);
                }
            });
        }
    }

    public e2(Context context, Handler handler, b bVar) {
        Context applicationContext = context.getApplicationContext();
        this.f9421a = applicationContext;
        this.f9422b = handler;
        this.f9423c = bVar;
        AudioManager audioManager = (AudioManager) mf.i((AudioManager) applicationContext.getSystemService(MediaFormat.KEY_AUDIO));
        this.d = audioManager;
        this.f = 3;
        this.g = f(audioManager, 3);
        this.h = e(audioManager, this.f);
        c cVar = new c();
        try {
            applicationContext.registerReceiver(cVar, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.e = cVar;
        } catch (RuntimeException e) {
            yy1.j("StreamVolumeManager", "Error registering stream volume receiver", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void b(e2 e2Var) {
        e2Var.i();
    }

    private static boolean e(AudioManager audioManager, int i) {
        return p54.f25124a >= 23 ? audioManager.isStreamMute(i) : f(audioManager, i) == 0;
    }

    private static int f(AudioManager audioManager, int i) {
        try {
            return audioManager.getStreamVolume(i);
        } catch (RuntimeException e) {
            yy1.j("StreamVolumeManager", "Could not retrieve stream volume for stream type " + i, e);
            return audioManager.getStreamMaxVolume(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        int iF = f(this.d, this.f);
        boolean zE = e(this.d, this.f);
        if (this.g == iF && this.h == zE) {
            return;
        }
        this.g = iF;
        this.h = zE;
        this.f9423c.w(iF, zE);
    }

    public int c() {
        return this.d.getStreamMaxVolume(this.f);
    }

    public int d() {
        if (p54.f25124a >= 28) {
            return this.d.getStreamMinVolume(this.f);
        }
        return 0;
    }

    public void g() {
        c cVar = this.e;
        if (cVar != null) {
            try {
                this.f9421a.unregisterReceiver(cVar);
            } catch (RuntimeException e) {
                yy1.j("StreamVolumeManager", "Error unregistering stream volume receiver", e);
            }
            this.e = null;
        }
    }

    public void h(int i) {
        if (this.f == i) {
            return;
        }
        this.f = i;
        i();
        this.f9423c.s(i);
    }
}
