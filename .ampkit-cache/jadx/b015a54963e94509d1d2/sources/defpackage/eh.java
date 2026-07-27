package defpackage;

import android.annotation.SuppressLint;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import androidx.annotation.RequiresApi;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class eh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f20479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f20480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f20481c;
    private final int d;
    private final Integer e;
    private final int f;

    public eh(boolean z, boolean z2, int i, int i2, Integer num, int i3) {
        this.f20479a = z;
        this.f20480b = z2;
        this.f20481c = i;
        this.d = i2;
        this.e = num;
        this.f = i3;
    }

    public static /* synthetic */ eh c(eh ehVar, boolean z, boolean z2, int i, int i2, Integer num, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            z = ehVar.f20479a;
        }
        if ((i4 & 2) != 0) {
            z2 = ehVar.f20480b;
        }
        boolean z3 = z2;
        if ((i4 & 4) != 0) {
            i = ehVar.f20481c;
        }
        int i5 = i;
        if ((i4 & 8) != 0) {
            i2 = ehVar.d;
        }
        int i6 = i2;
        if ((i4 & 16) != 0) {
            num = ehVar.e;
        }
        Integer num2 = num;
        if ((i4 & 32) != 0) {
            i3 = ehVar.f;
        }
        return ehVar.b(z, z3, i5, i6, num2, i3);
    }

    @RequiresApi(21)
    public final AudioAttributes a() {
        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(this.d).setContentType(this.f20481c).build();
        pn1.e(audioAttributesBuild, "Builder()\n            .s…ype)\n            .build()");
        return audioAttributesBuild;
    }

    public final eh b(boolean z, boolean z2, int i, int i2, Integer num, int i3) {
        return new eh(z, z2, i, i2, num, i3);
    }

    public final Integer d() {
        return this.e;
    }

    public final int e() {
        return this.f;
    }

    public boolean equals(Object obj) {
        if (obj instanceof eh) {
            eh ehVar = (eh) obj;
            if (this.f20479a == ehVar.f20479a && this.f20480b == ehVar.f20480b && this.f20481c == ehVar.f20481c && this.d == ehVar.d && pn1.a(this.e, ehVar.e) && this.f == ehVar.f) {
                return true;
            }
        }
        return false;
    }

    public final boolean f() {
        return this.f20480b;
    }

    public final boolean g() {
        return this.f20479a;
    }

    public final void h(MediaPlayer mediaPlayer) {
        pn1.f(mediaPlayer, "player");
        mediaPlayer.setAudioAttributes(a());
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f20479a), Boolean.valueOf(this.f20480b), Integer.valueOf(this.f20481c), Integer.valueOf(this.d), this.e, Integer.valueOf(this.f));
    }

    public String toString() {
        return "AudioContextAndroid(isSpeakerphoneOn=" + this.f20479a + ", stayAwake=" + this.f20480b + ", contentType=" + this.f20481c + ", usageType=" + this.d + ", audioFocus=" + this.e + ", audioMode=" + this.f + ')';
    }

    @SuppressLint({"InlinedApi"})
    public eh() {
        this(true, false, 2, 1, null, 0);
    }
}
