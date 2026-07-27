package defpackage;

import android.content.Context;
import android.net.Uri;
import android.view.Surface;
import androidx.annotation.NonNull;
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
import defpackage.he0;
import defpackage.x70;
import io.flutter.plugin.common.EventChannel;
import io.flutter.view.TextureRegistry;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class ks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private k f23703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Surface f23704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TextureRegistry.SurfaceTextureEntry f23705c;
    private final EventChannel e;
    private final h74 g;
    private i33 d = new i33();
    private boolean f = false;

    class a implements EventChannel.StreamHandler {
        a() {
        }

        @Override // io.flutter.plugin.common.EventChannel.StreamHandler
        public void onCancel(Object obj) {
            ks.this.d.c(null);
        }

        @Override // io.flutter.plugin.common.EventChannel.StreamHandler
        public void onListen(Object obj, EventChannel.EventSink eventSink) {
            ks.this.d.c(eventSink);
        }
    }

    class b implements y1.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f23707a = false;

        b() {
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onAudioAttributesChanged(com.google.android.exoplayer2.audio.a aVar) {
            nx2.a(this, aVar);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onAvailableCommandsChanged(y1.b bVar) {
            nx2.c(this, bVar);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onCues(List list) {
            nx2.e(this, list);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onCues(l60 l60Var) {
            nx2.d(this, l60Var);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onDeviceInfoChanged(j jVar) {
            nx2.f(this, jVar);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onDeviceVolumeChanged(int i, boolean z) {
            nx2.g(this, i, z);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onEvents(y1 y1Var, y1.c cVar) {
            nx2.h(this, y1Var, cVar);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onIsLoadingChanged(boolean z) {
            nx2.i(this, z);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onIsPlayingChanged(boolean z) {
            nx2.j(this, z);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onLoadingChanged(boolean z) {
            nx2.k(this, z);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onMediaItemTransition(z0 z0Var, int i) {
            nx2.m(this, z0Var, i);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onMediaMetadataChanged(a1 a1Var) {
            nx2.n(this, a1Var);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onMetadata(Metadata metadata) {
            nx2.o(this, metadata);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
            nx2.p(this, z, i);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onPlaybackParametersChanged(x1 x1Var) {
            nx2.q(this, x1Var);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onPlaybackStateChanged(int i) {
            if (i == 2) {
                s(true);
                ks.this.l();
            } else if (i == 3) {
                if (!ks.this.f) {
                    ks.this.f = true;
                    ks.this.m();
                }
            } else if (i == 4) {
                HashMap map = new HashMap();
                map.put(NotificationCompat.CATEGORY_EVENT, "completed");
                ks.this.d.success(map);
            }
            if (i != 2) {
                s(false);
            }
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
            nx2.s(this, i);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onPlayerError(@NonNull PlaybackException playbackException) {
            s(false);
            if (ks.this.d != null) {
                ks.this.d.error("VideoError", "Video player had error " + playbackException, null);
            }
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onPlayerErrorChanged(PlaybackException playbackException) {
            nx2.u(this, playbackException);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
            nx2.v(this, z, i);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onPositionDiscontinuity(int i) {
            nx2.x(this, i);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onPositionDiscontinuity(y1.e eVar, y1.e eVar2, int i) {
            nx2.y(this, eVar, eVar2, i);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onRenderedFirstFrame() {
            nx2.z(this);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onRepeatModeChanged(int i) {
            nx2.A(this, i);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onSeekProcessed() {
            nx2.D(this);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
            nx2.F(this, z);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
            nx2.G(this, i, i2);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onTimelineChanged(h2 h2Var, int i) {
            nx2.H(this, h2Var, i);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onTracksChanged(i2 i2Var) {
            nx2.J(this, i2Var);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onVideoSizeChanged(w74 w74Var) {
            nx2.K(this, w74Var);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onVolumeChanged(float f) {
            nx2.L(this, f);
        }

        public void s(boolean z) {
            if (this.f23707a != z) {
                this.f23707a = z;
                HashMap map = new HashMap();
                map.put(NotificationCompat.CATEGORY_EVENT, this.f23707a ? "bufferingStart" : "bufferingEnd");
                ks.this.d.success(map);
            }
        }
    }

    ks(Context context, EventChannel eventChannel, TextureRegistry.SurfaceTextureEntry surfaceTextureEntry, String str, String str2, Map<String, String> map, h74 h74Var) {
        x70.a aVar;
        this.e = eventChannel;
        this.f23705c = surfaceTextureEntry;
        this.g = h74Var;
        this.f23703a = new k.b(context).e();
        Uri uri = Uri.parse(str);
        if (h(uri)) {
            wr wrVar = new wr(context, 1073741824L, 104857600L);
            aVar = wrVar;
            if (map != null) {
                aVar = wrVar;
                if (!map.isEmpty()) {
                    wrVar.b(map);
                    aVar = wrVar;
                }
            }
        } else {
            aVar = new he0.a(context);
        }
        this.f23703a.f(e(uri, aVar, str2, context));
        this.f23703a.prepare();
        r(eventChannel, surfaceTextureEntry);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private o e(Uri uri, x70.a aVar, String str, Context context) {
        int iP0;
        if (str != null) {
            switch (str) {
                case "ss":
                    iP0 = 1;
                    break;
                case "hls":
                    iP0 = 2;
                    break;
                case "dash":
                    iP0 = 0;
                    break;
                case "other":
                    iP0 = 4;
                    break;
                default:
                    iP0 = -1;
                    break;
            }
        } else {
            iP0 = p54.p0(uri.getLastPathSegment());
        }
        if (iP0 == 0) {
            return new DashMediaSource.Factory(new c.a(aVar), new he0.a(context, aVar)).a(z0.d(uri));
        }
        if (iP0 == 1) {
            return new SsMediaSource.Factory(new a.C0434a(aVar), new he0.a(context, aVar)).a(z0.d(uri));
        }
        if (iP0 == 2) {
            return new HlsMediaSource.Factory(aVar).a(z0.d(uri));
        }
        if (iP0 == 4) {
            return new x.b(aVar).a(z0.d(uri));
        }
        throw new IllegalStateException("Unsupported type: " + iP0);
    }

    private static boolean h(Uri uri) {
        if (uri == null || uri.getScheme() == null) {
            return false;
        }
        String scheme = uri.getScheme();
        return scheme.equals("http") || scheme.equals("https");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        if (this.f) {
            HashMap map = new HashMap();
            map.put(NotificationCompat.CATEGORY_EVENT, "initialized");
            map.put("duration", Long.valueOf(this.f23703a.getDuration()));
            if (this.f23703a.l() != null) {
                v0 v0VarL = this.f23703a.l();
                int i = v0VarL.q;
                int i2 = v0VarL.r;
                int i3 = v0VarL.t;
                if (i3 == 90 || i3 == 270) {
                    i = this.f23703a.l().r;
                    i2 = this.f23703a.l().q;
                }
                map.put(MediaFormat.KEY_WIDTH, Integer.valueOf(i));
                map.put(MediaFormat.KEY_HEIGHT, Integer.valueOf(i2));
            }
            this.d.success(map);
        }
    }

    private static void n(k kVar, boolean z) {
        kVar.w(new a.e().c(3).a(), !z);
    }

    private void r(EventChannel eventChannel, TextureRegistry.SurfaceTextureEntry surfaceTextureEntry) {
        eventChannel.setStreamHandler(new a());
        Surface surface = new Surface(surfaceTextureEntry.surfaceTexture());
        this.f23704b = surface;
        this.f23703a.a(surface);
        n(this.f23703a, this.g.f21767a);
        this.f23703a.I(new b());
    }

    void f() {
        if (this.f) {
            this.f23703a.stop();
        }
        this.f23705c.release();
        this.e.setStreamHandler(null);
        Surface surface = this.f23704b;
        if (surface != null) {
            surface.release();
        }
        k kVar = this.f23703a;
        if (kVar != null) {
            kVar.release();
        }
    }

    long g() {
        return this.f23703a.getCurrentPosition();
    }

    void i() {
        this.f23703a.k(false);
    }

    void j() {
        this.f23703a.k(true);
    }

    void k(int i) {
        this.f23703a.seekTo(i);
    }

    void l() {
        HashMap map = new HashMap();
        map.put(NotificationCompat.CATEGORY_EVENT, "bufferingUpdate");
        map.put("values", Collections.singletonList(Arrays.asList(0, Long.valueOf(this.f23703a.getBufferedPosition()))));
        this.d.success(map);
    }

    void o(boolean z) {
        this.f23703a.setRepeatMode(z ? 2 : 0);
    }

    void p(double d) {
        this.f23703a.d(new x1((float) d));
    }

    void q(double d) {
        this.f23703a.setVolume((float) Math.max(0.0d, Math.min(1.0d, d)));
    }
}
