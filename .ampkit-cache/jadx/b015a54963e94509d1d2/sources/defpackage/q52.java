package defpackage;

import android.media.MediaPlayer;
import android.os.Build;
import com.umeng.analytics.pro.f;
import xyz.luan.audioplayers.player.WrappedPlayer;

/* JADX INFO: loaded from: classes6.dex */
public final class q52 implements px2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WrappedPlayer f25454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MediaPlayer f25455b;

    public q52(WrappedPlayer wrappedPlayer) {
        pn1.f(wrappedPlayer, "wrappedPlayer");
        this.f25454a = wrappedPlayer;
        this.f25455b = k(wrappedPlayer);
    }

    private final MediaPlayer k(final WrappedPlayer wrappedPlayer) {
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: l52
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer2) {
                q52.l(wrappedPlayer, mediaPlayer2);
            }
        });
        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: m52
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer2) {
                q52.m(wrappedPlayer, mediaPlayer2);
            }
        });
        mediaPlayer.setOnSeekCompleteListener(new MediaPlayer.OnSeekCompleteListener() { // from class: n52
            @Override // android.media.MediaPlayer.OnSeekCompleteListener
            public final void onSeekComplete(MediaPlayer mediaPlayer2) {
                q52.n(wrappedPlayer, mediaPlayer2);
            }
        });
        mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: o52
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer2, int i, int i2) {
                return q52.o(wrappedPlayer, mediaPlayer2, i, i2);
            }
        });
        mediaPlayer.setOnBufferingUpdateListener(new MediaPlayer.OnBufferingUpdateListener() { // from class: p52
            @Override // android.media.MediaPlayer.OnBufferingUpdateListener
            public final void onBufferingUpdate(MediaPlayer mediaPlayer2, int i) {
                q52.p(wrappedPlayer, mediaPlayer2, i);
            }
        });
        wrappedPlayer.getContext().h(mediaPlayer);
        return mediaPlayer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(WrappedPlayer wrappedPlayer, MediaPlayer mediaPlayer) {
        pn1.f(wrappedPlayer, "$wrappedPlayer");
        wrappedPlayer.z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(WrappedPlayer wrappedPlayer, MediaPlayer mediaPlayer) {
        pn1.f(wrappedPlayer, "$wrappedPlayer");
        wrappedPlayer.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(WrappedPlayer wrappedPlayer, MediaPlayer mediaPlayer) {
        pn1.f(wrappedPlayer, "$wrappedPlayer");
        wrappedPlayer.A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o(WrappedPlayer wrappedPlayer, MediaPlayer mediaPlayer, int i, int i2) {
        pn1.f(wrappedPlayer, "$wrappedPlayer");
        return wrappedPlayer.y(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(WrappedPlayer wrappedPlayer, MediaPlayer mediaPlayer, int i) {
        pn1.f(wrappedPlayer, "$wrappedPlayer");
        wrappedPlayer.w(i);
    }

    @Override // defpackage.px2
    public void a(eh ehVar) {
        pn1.f(ehVar, f.X);
        ehVar.h(this.f25455b);
        if (ehVar.f()) {
            this.f25455b.setWakeMode(this.f25454a.f(), 1);
        }
    }

    @Override // defpackage.px2
    public void b(hn3 hn3Var) {
        pn1.f(hn3Var, "source");
        reset();
        hn3Var.a(this.f25455b);
    }

    @Override // defpackage.px2
    public boolean c() {
        return this.f25455b.isPlaying();
    }

    @Override // defpackage.px2
    public boolean d() {
        Integer duration = getDuration();
        return duration == null || duration.intValue() == 0;
    }

    @Override // defpackage.px2
    public void e(float f) {
        if (Build.VERSION.SDK_INT >= 23) {
            MediaPlayer mediaPlayer = this.f25455b;
            mediaPlayer.setPlaybackParams(mediaPlayer.getPlaybackParams().setSpeed(f));
        } else {
            if (!(f == 1.0f)) {
                throw new IllegalStateException("Changing the playback rate is only available for Android M/23+ or using LOW_LATENCY mode.".toString());
            }
        }
    }

    @Override // defpackage.px2
    public Integer getCurrentPosition() {
        return Integer.valueOf(this.f25455b.getCurrentPosition());
    }

    @Override // defpackage.px2
    public Integer getDuration() {
        Integer numValueOf = Integer.valueOf(this.f25455b.getDuration());
        if (numValueOf.intValue() == -1) {
            return null;
        }
        return numValueOf;
    }

    @Override // defpackage.px2
    public void pause() {
        this.f25455b.pause();
    }

    @Override // defpackage.px2
    public void prepare() {
        this.f25455b.prepareAsync();
    }

    @Override // defpackage.px2
    public void release() {
        this.f25455b.reset();
        this.f25455b.release();
    }

    @Override // defpackage.px2
    public void reset() {
        this.f25455b.reset();
    }

    @Override // defpackage.px2
    public void seekTo(int i) {
        this.f25455b.seekTo(i);
    }

    @Override // defpackage.px2
    public void setLooping(boolean z) {
        this.f25455b.setLooping(z);
    }

    @Override // defpackage.px2
    public void setVolume(float f, float f2) {
        this.f25455b.setVolume(f, f2);
    }

    @Override // defpackage.px2
    public void start() {
        this.f25455b.start();
    }

    @Override // defpackage.px2
    public void stop() {
        this.f25455b.stop();
    }
}
