package com.google.android.exoplayer2;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes.dex */
final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AudioManager f3935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f3936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f3937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.exoplayer2.audio.e f3938d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3940f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AudioFocusRequest f3942h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3943i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f3941g = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3939e = 0;

    /* JADX INFO: Access modifiers changed from: private */
    class a implements AudioManager.OnAudioFocusChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f3944a;

        public a(Handler handler) {
            this.f3944a = handler;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(int i6) {
            m.this.h(i6);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i6) {
            this.f3944a.post(new Runnable() { // from class: com.google.android.exoplayer2.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3925a.b(i6);
                }
            });
        }
    }

    public interface b {
        void j(int i6);

        void v(float f6);
    }

    public m(Context context, Handler handler, b bVar) {
        this.f3935a = (AudioManager) com.google.android.exoplayer2.util.a.e((AudioManager) context.getApplicationContext().getSystemService("audio"));
        this.f3937c = bVar;
        this.f3936b = new a(handler);
    }

    private void a() {
        if (this.f3939e == 0) {
            return;
        }
        if (com.google.android.exoplayer2.util.s0.f4801a >= 26) {
            c();
        } else {
            b();
        }
        n(0);
    }

    private void b() {
        this.f3935a.abandonAudioFocus(this.f3936b);
    }

    private void c() {
        AudioFocusRequest audioFocusRequest = this.f3942h;
        if (audioFocusRequest != null) {
            this.f3935a.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    private static int e(com.google.android.exoplayer2.audio.e eVar) {
        if (eVar == null) {
            return 0;
        }
        int i6 = eVar.f3482c;
        switch (i6) {
            case 0:
                com.google.android.exoplayer2.util.n.h("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                if (eVar.f3480a == 1) {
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
            case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
            default:
                StringBuilder sb = new StringBuilder(37);
                sb.append("Unidentified audio usage: ");
                sb.append(i6);
                com.google.android.exoplayer2.util.n.h("AudioFocusManager", sb.toString());
                return 0;
            case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                return com.google.android.exoplayer2.util.s0.f4801a >= 19 ? 4 : 2;
        }
    }

    private void f(int i6) {
        b bVar = this.f3937c;
        if (bVar != null) {
            bVar.j(i6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(int i6) {
        int i7;
        if (i6 == -3 || i6 == -2) {
            if (i6 == -2 || q()) {
                f(0);
                i7 = 2;
            } else {
                i7 = 3;
            }
            n(i7);
            return;
        }
        if (i6 == -1) {
            f(-1);
            a();
        } else if (i6 == 1) {
            n(1);
            f(1);
        } else {
            StringBuilder sb = new StringBuilder(38);
            sb.append("Unknown focus change type: ");
            sb.append(i6);
            com.google.android.exoplayer2.util.n.h("AudioFocusManager", sb.toString());
        }
    }

    private int j() {
        if (this.f3939e == 1) {
            return 1;
        }
        if ((com.google.android.exoplayer2.util.s0.f4801a >= 26 ? l() : k()) == 1) {
            n(1);
            return 1;
        }
        n(0);
        return -1;
    }

    private int k() {
        return this.f3935a.requestAudioFocus(this.f3936b, com.google.android.exoplayer2.util.s0.c0(((com.google.android.exoplayer2.audio.e) com.google.android.exoplayer2.util.a.e(this.f3938d)).f3482c), this.f3940f);
    }

    private int l() {
        AudioFocusRequest.Builder builderA;
        AudioFocusRequest audioFocusRequest = this.f3942h;
        if (audioFocusRequest == null || this.f3943i) {
            if (audioFocusRequest == null) {
                k.a();
                builderA = j.a(this.f3940f);
            } else {
                k.a();
                builderA = i.a(this.f3942h);
            }
            this.f3942h = builderA.setAudioAttributes(((com.google.android.exoplayer2.audio.e) com.google.android.exoplayer2.util.a.e(this.f3938d)).a()).setWillPauseWhenDucked(q()).setOnAudioFocusChangeListener(this.f3936b).build();
            this.f3943i = false;
        }
        return this.f3935a.requestAudioFocus(this.f3942h);
    }

    private void n(int i6) {
        if (this.f3939e == i6) {
            return;
        }
        this.f3939e = i6;
        float f6 = i6 == 3 ? 0.2f : 1.0f;
        if (this.f3941g == f6) {
            return;
        }
        this.f3941g = f6;
        b bVar = this.f3937c;
        if (bVar != null) {
            bVar.v(f6);
        }
    }

    private boolean o(int i6) {
        return i6 == 1 || this.f3940f != 1;
    }

    private boolean q() {
        com.google.android.exoplayer2.audio.e eVar = this.f3938d;
        return eVar != null && eVar.f3480a == 1;
    }

    public float g() {
        return this.f3941g;
    }

    public void i() {
        this.f3937c = null;
        a();
    }

    public void m(com.google.android.exoplayer2.audio.e eVar) {
        if (com.google.android.exoplayer2.util.s0.c(this.f3938d, eVar)) {
            return;
        }
        this.f3938d = eVar;
        int iE = e(eVar);
        this.f3940f = iE;
        boolean z5 = true;
        if (iE != 1 && iE != 0) {
            z5 = false;
        }
        com.google.android.exoplayer2.util.a.b(z5, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    public int p(boolean z5, int i6) {
        if (o(i6)) {
            a();
            return z5 ? 1 : -1;
        }
        if (z5) {
            return j();
        }
        return -1;
    }
}
