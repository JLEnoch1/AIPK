package defpackage;

import android.media.MediaPlayer;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes6.dex */
@RequiresApi(23)
public final class nr implements hn3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final fr f24628a;

    public nr(fr frVar) {
        pn1.f(frVar, "dataSource");
        this.f24628a = frVar;
    }

    @Override // defpackage.hn3
    public void a(MediaPlayer mediaPlayer) {
        pn1.f(mediaPlayer, "mediaPlayer");
        mediaPlayer.setDataSource(this.f24628a);
    }

    @Override // defpackage.hn3
    public void b(fn3 fn3Var) {
        pn1.f(fn3Var, "soundPoolPlayer");
        throw new IllegalStateException("Bytes sources are not supported on LOW_LATENCY mode yet.".toString());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nr) && pn1.a(this.f24628a, ((nr) obj).f24628a);
    }

    public int hashCode() {
        return this.f24628a.hashCode();
    }

    public String toString() {
        return "BytesSource(dataSource=" + this.f24628a + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public nr(byte[] bArr) {
        this(new fr(bArr));
        pn1.f(bArr, "bytes");
    }
}
