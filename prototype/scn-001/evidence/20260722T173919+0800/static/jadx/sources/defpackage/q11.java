package defpackage;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import androidx.annotation.RequiresApi;
import xyz.luan.audioplayers.player.WrappedPlayer;

/* JADX INFO: loaded from: classes6.dex */
public final class q11 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WrappedPlayer f25410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AudioManager.OnAudioFocusChangeListener f25411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AudioFocusRequest f25412c;

    public q11(WrappedPlayer wrappedPlayer) {
        pn1.f(wrappedPlayer, "player");
        this.f25410a = wrappedPlayer;
    }

    private final AudioManager c() {
        return this.f25410a.g();
    }

    private final void d(int i, c31<k34> c31Var) {
        if (i == 1) {
            c31Var.invoke();
        }
    }

    @RequiresApi(26)
    private final void g(final c31<k34> c31Var) {
        Integer numD = getContext().d();
        if (numD == null) {
            c31Var.invoke();
            return;
        }
        AudioFocusRequest audioFocusRequestBuild = new AudioFocusRequest.Builder(numD.intValue()).setAudioAttributes(getContext().a()).setOnAudioFocusChangeListener(new AudioManager.OnAudioFocusChangeListener() { // from class: o11
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                q11.h(this.f24700a, c31Var, i);
            }
        }).build();
        this.f25412c = audioFocusRequestBuild;
        d(c().requestAudioFocus(audioFocusRequestBuild), c31Var);
    }

    private final eh getContext() {
        return this.f25410a.getContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(q11 q11Var, c31 c31Var, int i) {
        pn1.f(q11Var, "this$0");
        pn1.f(c31Var, "$andThen");
        q11Var.d(i, c31Var);
    }

    private final void i(final c31<k34> c31Var) {
        Integer numD = getContext().d();
        if (numD == null) {
            c31Var.invoke();
            return;
        }
        int iIntValue = numD.intValue();
        this.f25411b = new AudioManager.OnAudioFocusChangeListener() { // from class: p11
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                q11.j(this.f25103a, c31Var, i);
            }
        };
        d(c().requestAudioFocus(this.f25411b, 3, iIntValue), c31Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(q11 q11Var, c31 c31Var, int i) {
        pn1.f(q11Var, "this$0");
        pn1.f(c31Var, "$andThen");
        q11Var.d(i, c31Var);
    }

    public final void e() {
        if (getContext().d() != null) {
            if (Build.VERSION.SDK_INT < 26) {
                c().abandonAudioFocus(this.f25411b);
                return;
            }
            AudioFocusRequest audioFocusRequest = this.f25412c;
            if (audioFocusRequest != null) {
                c().abandonAudioFocusRequest(audioFocusRequest);
            }
        }
    }

    public final void f(c31<k34> c31Var) {
        pn1.f(c31Var, "andThen");
        if (getContext().d() == null) {
            c31Var.invoke();
        } else if (Build.VERSION.SDK_INT >= 26) {
            g(c31Var);
        } else {
            i(c31Var);
        }
    }
}
