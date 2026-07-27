package com.google.android.exoplayer2;

import android.os.Looper;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.y1;
import defpackage.h60;
import defpackage.l60;
import defpackage.w74;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class w0 implements y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y1 f10248a;

    private static final class a implements y1.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final w0 f10249a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final y1.d f10250b;

        public a(w0 w0Var, y1.d dVar) {
            this.f10249a = w0Var;
            this.f10250b = dVar;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f10249a.equals(aVar.f10249a)) {
                return this.f10250b.equals(aVar.f10250b);
            }
            return false;
        }

        public int hashCode() {
            return (this.f10249a.hashCode() * 31) + this.f10250b.hashCode();
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onAudioAttributesChanged(com.google.android.exoplayer2.audio.a aVar) {
            this.f10250b.onAudioAttributesChanged(aVar);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onAvailableCommandsChanged(y1.b bVar) {
            this.f10250b.onAvailableCommandsChanged(bVar);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onCues(List<h60> list) {
            this.f10250b.onCues(list);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onDeviceInfoChanged(j jVar) {
            this.f10250b.onDeviceInfoChanged(jVar);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onDeviceVolumeChanged(int i, boolean z) {
            this.f10250b.onDeviceVolumeChanged(i, z);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onEvents(y1 y1Var, y1.c cVar) {
            this.f10250b.onEvents(this.f10249a, cVar);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onIsLoadingChanged(boolean z) {
            this.f10250b.onIsLoadingChanged(z);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onIsPlayingChanged(boolean z) {
            this.f10250b.onIsPlayingChanged(z);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onLoadingChanged(boolean z) {
            this.f10250b.onIsLoadingChanged(z);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onMediaItemTransition(@Nullable z0 z0Var, int i) {
            this.f10250b.onMediaItemTransition(z0Var, i);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onMediaMetadataChanged(a1 a1Var) {
            this.f10250b.onMediaMetadataChanged(a1Var);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onMetadata(Metadata metadata) {
            this.f10250b.onMetadata(metadata);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onPlayWhenReadyChanged(boolean z, int i) {
            this.f10250b.onPlayWhenReadyChanged(z, i);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onPlaybackParametersChanged(x1 x1Var) {
            this.f10250b.onPlaybackParametersChanged(x1Var);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onPlaybackStateChanged(int i) {
            this.f10250b.onPlaybackStateChanged(i);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onPlaybackSuppressionReasonChanged(int i) {
            this.f10250b.onPlaybackSuppressionReasonChanged(i);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onPlayerError(PlaybackException playbackException) {
            this.f10250b.onPlayerError(playbackException);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onPlayerErrorChanged(@Nullable PlaybackException playbackException) {
            this.f10250b.onPlayerErrorChanged(playbackException);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onPlayerStateChanged(boolean z, int i) {
            this.f10250b.onPlayerStateChanged(z, i);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onPositionDiscontinuity(int i) {
            this.f10250b.onPositionDiscontinuity(i);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onRenderedFirstFrame() {
            this.f10250b.onRenderedFirstFrame();
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onRepeatModeChanged(int i) {
            this.f10250b.onRepeatModeChanged(i);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onSeekProcessed() {
            this.f10250b.onSeekProcessed();
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onSkipSilenceEnabledChanged(boolean z) {
            this.f10250b.onSkipSilenceEnabledChanged(z);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onSurfaceSizeChanged(int i, int i2) {
            this.f10250b.onSurfaceSizeChanged(i, i2);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onTimelineChanged(h2 h2Var, int i) {
            this.f10250b.onTimelineChanged(h2Var, i);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onTracksChanged(i2 i2Var) {
            this.f10250b.onTracksChanged(i2Var);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onVideoSizeChanged(w74 w74Var) {
            this.f10250b.onVideoSizeChanged(w74Var);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onVolumeChanged(float f) {
            this.f10250b.onVolumeChanged(f);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onCues(l60 l60Var) {
            this.f10250b.onCues(l60Var);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onPositionDiscontinuity(y1.e eVar, y1.e eVar2, int i) {
            this.f10250b.onPositionDiscontinuity(eVar, eVar2, i);
        }
    }

    @Override // com.google.android.exoplayer2.y1
    public int B() {
        return this.f10248a.B();
    }

    @Override // com.google.android.exoplayer2.y1
    public void D(@Nullable TextureView textureView) {
        this.f10248a.D(textureView);
    }

    @Override // com.google.android.exoplayer2.y1
    public boolean E() {
        return this.f10248a.E();
    }

    @Override // com.google.android.exoplayer2.y1
    public int F() {
        return this.f10248a.F();
    }

    @Override // com.google.android.exoplayer2.y1
    public long G() {
        return this.f10248a.G();
    }

    @Override // com.google.android.exoplayer2.y1
    public long H() {
        return this.f10248a.H();
    }

    @Override // com.google.android.exoplayer2.y1
    public void I(y1.d dVar) {
        this.f10248a.I(new a(this, dVar));
    }

    @Override // com.google.android.exoplayer2.y1
    public boolean K() {
        return this.f10248a.K();
    }

    @Override // com.google.android.exoplayer2.y1
    public void L(@Nullable SurfaceView surfaceView) {
        this.f10248a.L(surfaceView);
    }

    @Override // com.google.android.exoplayer2.y1
    public boolean M() {
        return this.f10248a.M();
    }

    @Override // com.google.android.exoplayer2.y1
    public long N() {
        return this.f10248a.N();
    }

    @Override // com.google.android.exoplayer2.y1
    public void O() {
        this.f10248a.O();
    }

    @Override // com.google.android.exoplayer2.y1
    public void P() {
        this.f10248a.P();
    }

    @Override // com.google.android.exoplayer2.y1
    public a1 Q() {
        return this.f10248a.Q();
    }

    @Override // com.google.android.exoplayer2.y1
    public long R() {
        return this.f10248a.R();
    }

    @Override // com.google.android.exoplayer2.y1
    public boolean S() {
        return this.f10248a.S();
    }

    public y1 T() {
        return this.f10248a;
    }

    @Override // com.google.android.exoplayer2.y1
    public x1 b() {
        return this.f10248a.b();
    }

    @Override // com.google.android.exoplayer2.y1
    public boolean c() {
        return this.f10248a.c();
    }

    @Override // com.google.android.exoplayer2.y1
    public void d(x1 x1Var) {
        this.f10248a.d(x1Var);
    }

    @Override // com.google.android.exoplayer2.y1
    public long e() {
        return this.f10248a.e();
    }

    @Override // com.google.android.exoplayer2.y1
    public void g(y1.d dVar) {
        this.f10248a.g(new a(this, dVar));
    }

    @Override // com.google.android.exoplayer2.y1
    public int getCurrentMediaItemIndex() {
        return this.f10248a.getCurrentMediaItemIndex();
    }

    @Override // com.google.android.exoplayer2.y1
    public long getCurrentPosition() {
        return this.f10248a.getCurrentPosition();
    }

    @Override // com.google.android.exoplayer2.y1
    public int getPlaybackState() {
        return this.f10248a.getPlaybackState();
    }

    @Override // com.google.android.exoplayer2.y1
    public int getRepeatMode() {
        return this.f10248a.getRepeatMode();
    }

    @Override // com.google.android.exoplayer2.y1
    public w74 getVideoSize() {
        return this.f10248a.getVideoSize();
    }

    @Override // com.google.android.exoplayer2.y1
    public void h(@Nullable SurfaceView surfaceView) {
        this.f10248a.h(surfaceView);
    }

    @Override // com.google.android.exoplayer2.y1
    public void i() {
        this.f10248a.i();
    }

    @Override // com.google.android.exoplayer2.y1
    public boolean isPlaying() {
        return this.f10248a.isPlaying();
    }

    @Override // com.google.android.exoplayer2.y1
    @Nullable
    public PlaybackException j() {
        return this.f10248a.j();
    }

    @Override // com.google.android.exoplayer2.y1
    public i2 m() {
        return this.f10248a.m();
    }

    @Override // com.google.android.exoplayer2.y1
    public boolean n() {
        return this.f10248a.n();
    }

    @Override // com.google.android.exoplayer2.y1
    public int o() {
        return this.f10248a.o();
    }

    @Override // com.google.android.exoplayer2.y1
    public boolean p(int i) {
        return this.f10248a.p(i);
    }

    @Override // com.google.android.exoplayer2.y1
    public void pause() {
        this.f10248a.pause();
    }

    @Override // com.google.android.exoplayer2.y1
    public void play() {
        this.f10248a.play();
    }

    @Override // com.google.android.exoplayer2.y1
    public void prepare() {
        this.f10248a.prepare();
    }

    @Override // com.google.android.exoplayer2.y1
    public boolean q() {
        return this.f10248a.q();
    }

    @Override // com.google.android.exoplayer2.y1
    public int r() {
        return this.f10248a.r();
    }

    @Override // com.google.android.exoplayer2.y1
    public h2 s() {
        return this.f10248a.s();
    }

    @Override // com.google.android.exoplayer2.y1
    public void setRepeatMode(int i) {
        this.f10248a.setRepeatMode(i);
    }

    @Override // com.google.android.exoplayer2.y1
    public Looper t() {
        return this.f10248a.t();
    }

    @Override // com.google.android.exoplayer2.y1
    public void u() {
        this.f10248a.u();
    }

    @Override // com.google.android.exoplayer2.y1
    public void v(@Nullable TextureView textureView) {
        this.f10248a.v(textureView);
    }

    @Override // com.google.android.exoplayer2.y1
    public void x(int i, long j) {
        this.f10248a.x(i, j);
    }

    @Override // com.google.android.exoplayer2.y1
    public boolean z() {
        return this.f10248a.z();
    }
}
