package io.flutter.plugins.videoplayer;

import android.content.Context;
import android.net.Uri;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.a1;
import com.google.android.exoplayer2.audio.a;
import com.google.android.exoplayer2.h2;
import com.google.android.exoplayer2.i2;
import com.google.android.exoplayer2.j;
import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.dash.DashMediaSource;
import com.google.android.exoplayer2.source.dash.c;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.source.o;
import com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource;
import com.google.android.exoplayer2.source.smoothstreaming.a;
import com.google.android.exoplayer2.source.x;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.x1;
import com.google.android.exoplayer2.y1;
import com.google.android.exoplayer2.z0;
import defpackage.ef0;
import defpackage.he0;
import defpackage.iz3;
import defpackage.l60;
import defpackage.nx2;
import defpackage.p54;
import defpackage.w74;
import defpackage.x70;
import io.flutter.plugin.common.EventChannel;
import io.flutter.view.TextureRegistry;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class VideoPlayer {
    private static final String FORMAT_DASH = "dash";
    private static final String FORMAT_HLS = "hls";
    private static final String FORMAT_OTHER = "other";
    private static final String FORMAT_SS = "ss";
    private static final String USER_AGENT = "User-Agent";
    private final EventChannel eventChannel;
    private QueuingEventSink eventSink;
    private k exoPlayer;
    private ef0.b httpDataSourceFactory;

    @VisibleForTesting
    boolean isInitialized;
    private final VideoPlayerOptions options;
    private Surface surface;
    private final TextureRegistry.SurfaceTextureEntry textureEntry;

    VideoPlayer(Context context, EventChannel eventChannel, TextureRegistry.SurfaceTextureEntry surfaceTextureEntry, String str, String str2, @NonNull Map<String, String> map, VideoPlayerOptions videoPlayerOptions) {
        this.isInitialized = false;
        this.httpDataSourceFactory = new ef0.b();
        this.eventChannel = eventChannel;
        this.textureEntry = surfaceTextureEntry;
        this.options = videoPlayerOptions;
        k kVarE = new k.b(context).e();
        Uri uri = Uri.parse(str);
        buildHttpDataSourceFactory(map);
        kVarE.f(buildMediaSource(uri, new he0.a(context, this.httpDataSourceFactory), str2, context));
        kVarE.prepare();
        setUpVideoPlayer(kVarE, new QueuingEventSink());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private o buildMediaSource(Uri uri, x70.a aVar, String str, Context context) {
        int iO0;
        if (str != null) {
            switch (str) {
                case "ss":
                    iO0 = 1;
                    break;
                case "hls":
                    iO0 = 2;
                    break;
                case "dash":
                    iO0 = 0;
                    break;
                case "other":
                    iO0 = 4;
                    break;
                default:
                    iO0 = -1;
                    break;
            }
        } else {
            iO0 = p54.o0(uri);
        }
        if (iO0 == 0) {
            return new DashMediaSource.Factory(new c.a(aVar), aVar).a(z0.d(uri));
        }
        if (iO0 == 1) {
            return new SsMediaSource.Factory(new a.C0434a(aVar), aVar).a(z0.d(uri));
        }
        if (iO0 == 2) {
            return new HlsMediaSource.Factory(aVar).a(z0.d(uri));
        }
        if (iO0 == 4) {
            return new x.b(aVar).a(z0.d(uri));
        }
        throw new IllegalStateException("Unsupported type: " + iO0);
    }

    private static void setAudioAttributes(k kVar, boolean z) {
        kVar.w(new a.e().c(3).a(), !z);
    }

    private void setUpVideoPlayer(k kVar, final QueuingEventSink queuingEventSink) {
        this.exoPlayer = kVar;
        this.eventSink = queuingEventSink;
        this.eventChannel.setStreamHandler(new EventChannel.StreamHandler() { // from class: io.flutter.plugins.videoplayer.VideoPlayer.1
            @Override // io.flutter.plugin.common.EventChannel.StreamHandler
            public void onCancel(Object obj) {
                queuingEventSink.setDelegate(null);
            }

            @Override // io.flutter.plugin.common.EventChannel.StreamHandler
            public void onListen(Object obj, EventChannel.EventSink eventSink) {
                queuingEventSink.setDelegate(eventSink);
            }
        });
        Surface surface = new Surface(this.textureEntry.surfaceTexture());
        this.surface = surface;
        kVar.a(surface);
        setAudioAttributes(kVar, this.options.mixWithOthers);
        kVar.I(new y1.d() { // from class: io.flutter.plugins.videoplayer.VideoPlayer.2
            private boolean isBuffering = false;

            @Override // com.google.android.exoplayer2.y1.d
            public /* bridge */ /* synthetic */ void onAudioAttributesChanged(com.google.android.exoplayer2.audio.a aVar) {
                nx2.a(this, aVar);
            }

            public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i) {
                nx2.b(this, i);
            }

            @Override // com.google.android.exoplayer2.y1.d
            public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(y1.b bVar) {
                nx2.c(this, bVar);
            }

            @Override // com.google.android.exoplayer2.y1.d
            @Deprecated
            public /* bridge */ /* synthetic */ void onCues(List list) {
                nx2.e(this, list);
            }

            @Override // com.google.android.exoplayer2.y1.d
            public /* bridge */ /* synthetic */ void onCues(l60 l60Var) {
                nx2.d(this, l60Var);
            }

            @Override // com.google.android.exoplayer2.y1.d
            public /* bridge */ /* synthetic */ void onDeviceInfoChanged(j jVar) {
                nx2.f(this, jVar);
            }

            @Override // com.google.android.exoplayer2.y1.d
            public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i, boolean z) {
                nx2.g(this, i, z);
            }

            @Override // com.google.android.exoplayer2.y1.d
            public /* bridge */ /* synthetic */ void onEvents(y1 y1Var, y1.c cVar) {
                nx2.h(this, y1Var, cVar);
            }

            @Override // com.google.android.exoplayer2.y1.d
            public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z) {
                nx2.i(this, z);
            }

            @Override // com.google.android.exoplayer2.y1.d
            public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z) {
                nx2.j(this, z);
            }

            @Override // com.google.android.exoplayer2.y1.d
            @Deprecated
            public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z) {
                nx2.k(this, z);
            }

            public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j) {
                nx2.l(this, j);
            }

            @Override // com.google.android.exoplayer2.y1.d
            public /* bridge */ /* synthetic */ void onMediaItemTransition(@Nullable z0 z0Var, int i) {
                nx2.m(this, z0Var, i);
            }

            @Override // com.google.android.exoplayer2.y1.d
            public /* bridge */ /* synthetic */ void onMediaMetadataChanged(a1 a1Var) {
                nx2.n(this, a1Var);
            }

            @Override // com.google.android.exoplayer2.y1.d
            public /* bridge */ /* synthetic */ void onMetadata(Metadata metadata) {
                nx2.o(this, metadata);
            }

            @Override // com.google.android.exoplayer2.y1.d
            public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
                nx2.p(this, z, i);
            }

            @Override // com.google.android.exoplayer2.y1.d
            public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(x1 x1Var) {
                nx2.q(this, x1Var);
            }

            @Override // com.google.android.exoplayer2.y1.d
            public void onPlaybackStateChanged(int i) {
                if (i == 2) {
                    setBuffering(true);
                    VideoPlayer.this.sendBufferingUpdate();
                } else if (i == 3) {
                    VideoPlayer videoPlayer = VideoPlayer.this;
                    if (!videoPlayer.isInitialized) {
                        videoPlayer.isInitialized = true;
                        videoPlayer.sendInitialized();
                    }
                } else if (i == 4) {
                    HashMap map = new HashMap();
                    map.put(NotificationCompat.CATEGORY_EVENT, "completed");
                    queuingEventSink.success(map);
                }
                if (i != 2) {
                    setBuffering(false);
                }
            }

            @Override // com.google.android.exoplayer2.y1.d
            public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
                nx2.s(this, i);
            }

            @Override // com.google.android.exoplayer2.y1.d
            public void onPlayerError(PlaybackException playbackException) {
                setBuffering(false);
                QueuingEventSink queuingEventSink2 = queuingEventSink;
                if (queuingEventSink2 != null) {
                    queuingEventSink2.error("VideoError", "Video player had error " + playbackException, null);
                }
            }

            @Override // com.google.android.exoplayer2.y1.d
            public /* bridge */ /* synthetic */ void onPlayerErrorChanged(@Nullable PlaybackException playbackException) {
                nx2.u(this, playbackException);
            }

            @Override // com.google.android.exoplayer2.y1.d
            @Deprecated
            public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
                nx2.v(this, z, i);
            }

            public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(a1 a1Var) {
                nx2.w(this, a1Var);
            }

            @Override // com.google.android.exoplayer2.y1.d
            @Deprecated
            public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i) {
                nx2.x(this, i);
            }

            @Override // com.google.android.exoplayer2.y1.d
            public /* bridge */ /* synthetic */ void onPositionDiscontinuity(y1.e eVar, y1.e eVar2, int i) {
                nx2.y(this, eVar, eVar2, i);
            }

            @Override // com.google.android.exoplayer2.y1.d
            public /* bridge */ /* synthetic */ void onRenderedFirstFrame() {
                nx2.z(this);
            }

            @Override // com.google.android.exoplayer2.y1.d
            public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i) {
                nx2.A(this, i);
            }

            public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j) {
                nx2.B(this, j);
            }

            public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j) {
                nx2.C(this, j);
            }

            @Override // com.google.android.exoplayer2.y1.d
            @Deprecated
            public /* bridge */ /* synthetic */ void onSeekProcessed() {
                nx2.D(this);
            }

            public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
                nx2.E(this, z);
            }

            @Override // com.google.android.exoplayer2.y1.d
            public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
                nx2.F(this, z);
            }

            @Override // com.google.android.exoplayer2.y1.d
            public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
                nx2.G(this, i, i2);
            }

            @Override // com.google.android.exoplayer2.y1.d
            public /* bridge */ /* synthetic */ void onTimelineChanged(h2 h2Var, int i) {
                nx2.H(this, h2Var, i);
            }

            public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(iz3 iz3Var) {
                nx2.I(this, iz3Var);
            }

            @Override // com.google.android.exoplayer2.y1.d
            public /* bridge */ /* synthetic */ void onTracksChanged(i2 i2Var) {
                nx2.J(this, i2Var);
            }

            @Override // com.google.android.exoplayer2.y1.d
            public /* bridge */ /* synthetic */ void onVideoSizeChanged(w74 w74Var) {
                nx2.K(this, w74Var);
            }

            @Override // com.google.android.exoplayer2.y1.d
            public /* bridge */ /* synthetic */ void onVolumeChanged(float f) {
                nx2.L(this, f);
            }

            public void setBuffering(boolean z) {
                if (this.isBuffering != z) {
                    this.isBuffering = z;
                    HashMap map = new HashMap();
                    map.put(NotificationCompat.CATEGORY_EVENT, this.isBuffering ? "bufferingStart" : "bufferingEnd");
                    queuingEventSink.success(map);
                }
            }
        });
    }

    @VisibleForTesting
    public void buildHttpDataSourceFactory(@NonNull Map<String, String> map) {
        boolean z = !map.isEmpty();
        this.httpDataSourceFactory.e((z && map.containsKey("User-Agent")) ? map.get("User-Agent") : "ExoPlayer").c(true);
        if (z) {
            this.httpDataSourceFactory.d(map);
        }
    }

    void dispose() {
        if (this.isInitialized) {
            this.exoPlayer.stop();
        }
        this.textureEntry.release();
        this.eventChannel.setStreamHandler(null);
        Surface surface = this.surface;
        if (surface != null) {
            surface.release();
        }
        k kVar = this.exoPlayer;
        if (kVar != null) {
            kVar.release();
        }
    }

    long getPosition() {
        return this.exoPlayer.getCurrentPosition();
    }

    void pause() {
        this.exoPlayer.k(false);
    }

    void play() {
        this.exoPlayer.k(true);
    }

    void seekTo(int i) {
        this.exoPlayer.seekTo(i);
    }

    void sendBufferingUpdate() {
        HashMap map = new HashMap();
        map.put(NotificationCompat.CATEGORY_EVENT, "bufferingUpdate");
        map.put("values", Collections.singletonList(Arrays.asList(0, Long.valueOf(this.exoPlayer.getBufferedPosition()))));
        this.eventSink.success(map);
    }

    @VisibleForTesting
    void sendInitialized() {
        if (this.isInitialized) {
            HashMap map = new HashMap();
            map.put(NotificationCompat.CATEGORY_EVENT, "initialized");
            map.put("duration", Long.valueOf(this.exoPlayer.getDuration()));
            if (this.exoPlayer.l() != null) {
                v0 v0VarL = this.exoPlayer.l();
                int i = v0VarL.q;
                int i2 = v0VarL.r;
                int i3 = v0VarL.t;
                if (i3 == 90 || i3 == 270) {
                    i = this.exoPlayer.l().r;
                    i2 = this.exoPlayer.l().q;
                }
                map.put(MediaFormat.KEY_WIDTH, Integer.valueOf(i));
                map.put(MediaFormat.KEY_HEIGHT, Integer.valueOf(i2));
                if (i3 == 180) {
                    map.put("rotationCorrection", Integer.valueOf(i3));
                }
            }
            this.eventSink.success(map);
        }
    }

    void setLooping(boolean z) {
        this.exoPlayer.setRepeatMode(z ? 2 : 0);
    }

    void setPlaybackSpeed(double d) {
        this.exoPlayer.d(new x1((float) d));
    }

    void setVolume(double d) {
        this.exoPlayer.setVolume((float) Math.max(0.0d, Math.min(1.0d, d)));
    }

    @VisibleForTesting
    VideoPlayer(k kVar, EventChannel eventChannel, TextureRegistry.SurfaceTextureEntry surfaceTextureEntry, VideoPlayerOptions videoPlayerOptions, QueuingEventSink queuingEventSink, ef0.b bVar) {
        this.isInitialized = false;
        new ef0.b();
        this.eventChannel = eventChannel;
        this.textureEntry = surfaceTextureEntry;
        this.options = videoPlayerOptions;
        this.httpDataSourceFactory = bVar;
        setUpVideoPlayer(kVar, queuingEventSink);
    }
}
