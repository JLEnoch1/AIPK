package com.google.android.exoplayer2;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import defpackage.mf;
import defpackage.p54;
import defpackage.yy1;

/* JADX INFO: loaded from: classes3.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AudioManager f9350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f9351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private b f9352c;

    @Nullable
    private com.google.android.exoplayer2.audio.a d;
    private int f;
    private AudioFocusRequest h;
    private boolean i;
    private float g = 1.0f;
    private int e = 0;

    /* JADX INFO: Access modifiers changed from: private */
    class a implements AudioManager.OnAudioFocusChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f9353a;

        public a(Handler handler) {
            this.f9353a = handler;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(int i) {
            d.this.h(i);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i) {
            this.f9353a.post(new Runnable() { // from class: com.google.android.exoplayer2.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f9344a.b(i);
                }
            });
        }
    }

    public interface b {
        void A(float f);

        void B(int i);
    }

    public d(Context context, Handler handler, b bVar) {
        this.f9350a = (AudioManager) mf.e((AudioManager) context.getApplicationContext().getSystemService(MediaFormat.KEY_AUDIO));
        this.f9352c = bVar;
        this.f9351b = new a(handler);
    }

    private void a() {
        this.f9350a.abandonAudioFocus(this.f9351b);
    }

    private void b() {
        if (this.e == 0) {
            return;
        }
        if (p54.f25124a >= 26) {
            c();
        } else {
            a();
        }
        n(0);
    }

    @RequiresApi(26)
    private void c() {
        AudioFocusRequest audioFocusRequest = this.h;
        if (audioFocusRequest != null) {
            this.f9350a.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    private static int e(@Nullable com.google.android.exoplayer2.audio.a aVar) {
        if (aVar == null) {
            return 0;
        }
        switch (aVar.f9303c) {
            case 0:
                yy1.i("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                return 1;
            case 1:
            case 14:
                return 1;
            case 2:
            case 4:
                return 2;
            case 3:
                return 0;
            case 11:
                if (aVar.f9301a == 1) {
                    return 2;
                }
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 12:
            case 13:
                return 3;
            case 15:
            default:
                yy1.i("AudioFocusManager", "Unidentified audio usage: " + aVar.f9303c);
                return 0;
            case 16:
                return p54.f25124a >= 19 ? 4 : 2;
        }
    }

    private void f(int i) {
        b bVar = this.f9352c;
        if (bVar != null) {
            bVar.B(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(int i) {
        if (i == -3 || i == -2) {
            if (i != -2 && !q()) {
                n(3);
                return;
            } else {
                f(0);
                n(2);
                return;
            }
        }
        if (i == -1) {
            f(-1);
            b();
        } else if (i == 1) {
            n(1);
            f(1);
        } else {
            yy1.i("AudioFocusManager", "Unknown focus change type: " + i);
        }
    }

    private int j() {
        if (this.e == 1) {
            return 1;
        }
        if ((p54.f25124a >= 26 ? l() : k()) == 1) {
            n(1);
            return 1;
        }
        n(0);
        return -1;
    }

    private int k() {
        return this.f9350a.requestAudioFocus(this.f9351b, p54.g0(((com.google.android.exoplayer2.audio.a) mf.e(this.d)).f9303c), this.f);
    }

    @RequiresApi(26)
    private int l() {
        AudioFocusRequest audioFocusRequest = this.h;
        if (audioFocusRequest == null || this.i) {
            this.h = (audioFocusRequest == null ? new AudioFocusRequest.Builder(this.f) : new AudioFocusRequest.Builder(this.h)).setAudioAttributes(((com.google.android.exoplayer2.audio.a) mf.e(this.d)).b().f9304a).setWillPauseWhenDucked(q()).setOnAudioFocusChangeListener(this.f9351b).build();
            this.i = false;
        }
        return this.f9350a.requestAudioFocus(this.h);
    }

    private void n(int i) {
        if (this.e == i) {
            return;
        }
        this.e = i;
        float f = i == 3 ? 0.2f : 1.0f;
        if (this.g == f) {
            return;
        }
        this.g = f;
        b bVar = this.f9352c;
        if (bVar != null) {
            bVar.A(f);
        }
    }

    private boolean o(int i) {
        return i == 1 || this.f != 1;
    }

    private boolean q() {
        com.google.android.exoplayer2.audio.a aVar = this.d;
        return aVar != null && aVar.f9301a == 1;
    }

    public float g() {
        return this.g;
    }

    public void i() {
        this.f9352c = null;
        b();
    }

    public void m(@Nullable com.google.android.exoplayer2.audio.a aVar) {
        if (p54.c(this.d, aVar)) {
            return;
        }
        this.d = aVar;
        int iE = e(aVar);
        this.f = iE;
        boolean z = true;
        if (iE != 1 && iE != 0) {
            z = false;
        }
        mf.b(z, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    public int p(boolean z, int i) {
        if (o(i)) {
            b();
            return z ? 1 : -1;
        }
        if (z) {
            return j();
        }
        return -1;
    }
}
