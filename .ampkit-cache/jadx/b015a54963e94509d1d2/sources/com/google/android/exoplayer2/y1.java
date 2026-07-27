package com.google.android.exoplayer2;

import android.os.Bundle;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import com.baidu.mapapi.map.WeightedLatLng;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.y1;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.gy0;
import defpackage.h60;
import defpackage.l60;
import defpackage.p54;
import defpackage.sl2;
import defpackage.w74;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface y1 {

    public static final class b implements g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f10260b = new a().e();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f10261c = p54.t0(0);
        public static final g.a<b> d = new g.a() { // from class: mx2
            @Override // com.google.android.exoplayer2.g.a
            public final g a(Bundle bundle) {
                return y1.b.d(bundle);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final gy0 f10262a;

        public static final class a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final int[] f10263b = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 31, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30};

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final gy0.b f10264a = new gy0.b();

            @CanIgnoreReturnValue
            public a a(int i) {
                this.f10264a.a(i);
                return this;
            }

            @CanIgnoreReturnValue
            public a b(b bVar) {
                this.f10264a.b(bVar.f10262a);
                return this;
            }

            @CanIgnoreReturnValue
            public a c(int... iArr) {
                this.f10264a.c(iArr);
                return this;
            }

            @CanIgnoreReturnValue
            public a d(int i, boolean z) {
                this.f10264a.d(i, z);
                return this;
            }

            public b e() {
                return new b(this.f10264a.e());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b d(Bundle bundle) {
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(f10261c);
            if (integerArrayList == null) {
                return f10260b;
            }
            a aVar = new a();
            for (int i = 0; i < integerArrayList.size(); i++) {
                aVar.a(integerArrayList.get(i).intValue());
            }
            return aVar.e();
        }

        public boolean c(int i) {
            return this.f10262a.a(i);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return this.f10262a.equals(((b) obj).f10262a);
            }
            return false;
        }

        public int hashCode() {
            return this.f10262a.hashCode();
        }

        @Override // com.google.android.exoplayer2.g
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            ArrayList<Integer> arrayList = new ArrayList<>();
            for (int i = 0; i < this.f10262a.c(); i++) {
                arrayList.add(Integer.valueOf(this.f10262a.b(i)));
            }
            bundle.putIntegerArrayList(f10261c, arrayList);
            return bundle;
        }

        private b(gy0 gy0Var) {
            this.f10262a = gy0Var;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final gy0 f10265a;

        public c(gy0 gy0Var) {
            this.f10265a = gy0Var;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                return this.f10265a.equals(((c) obj).f10265a);
            }
            return false;
        }

        public int hashCode() {
            return this.f10265a.hashCode();
        }
    }

    public interface d {
        void onAudioAttributesChanged(com.google.android.exoplayer2.audio.a aVar);

        void onAvailableCommandsChanged(b bVar);

        @Deprecated
        void onCues(List<h60> list);

        void onCues(l60 l60Var);

        void onDeviceInfoChanged(j jVar);

        void onDeviceVolumeChanged(int i, boolean z);

        void onEvents(y1 y1Var, c cVar);

        void onIsLoadingChanged(boolean z);

        void onIsPlayingChanged(boolean z);

        @Deprecated
        void onLoadingChanged(boolean z);

        void onMediaItemTransition(@Nullable z0 z0Var, int i);

        void onMediaMetadataChanged(a1 a1Var);

        void onMetadata(Metadata metadata);

        void onPlayWhenReadyChanged(boolean z, int i);

        void onPlaybackParametersChanged(x1 x1Var);

        void onPlaybackStateChanged(int i);

        void onPlaybackSuppressionReasonChanged(int i);

        void onPlayerError(PlaybackException playbackException);

        void onPlayerErrorChanged(@Nullable PlaybackException playbackException);

        @Deprecated
        void onPlayerStateChanged(boolean z, int i);

        @Deprecated
        void onPositionDiscontinuity(int i);

        void onPositionDiscontinuity(e eVar, e eVar2, int i);

        void onRenderedFirstFrame();

        void onRepeatModeChanged(int i);

        @Deprecated
        void onSeekProcessed();

        void onSkipSilenceEnabledChanged(boolean z);

        void onSurfaceSizeChanged(int i, int i2);

        void onTimelineChanged(h2 h2Var, int i);

        void onTracksChanged(i2 i2Var);

        void onVideoSizeChanged(w74 w74Var);

        void onVolumeChanged(float f);
    }

    public static final class e implements g {
        private static final String k = p54.t0(0);
        private static final String l = p54.t0(1);
        private static final String m = p54.t0(2);
        private static final String n = p54.t0(3);
        private static final String o = p54.t0(4);
        private static final String p = p54.t0(5);
        private static final String q = p54.t0(6);
        public static final g.a<e> r = new g.a() { // from class: ox2
            @Override // com.google.android.exoplayer2.g.a
            public final g a(Bundle bundle) {
                return y1.e.b(bundle);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final Object f10266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public final int f10267b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10268c;

        @Nullable
        public final z0 d;

        @Nullable
        public final Object e;
        public final int f;
        public final long g;
        public final long h;
        public final int i;
        public final int j;

        public e(@Nullable Object obj, int i, @Nullable z0 z0Var, @Nullable Object obj2, int i2, long j, long j2, int i3, int i4) {
            this.f10266a = obj;
            this.f10267b = i;
            this.f10268c = i;
            this.d = z0Var;
            this.e = obj2;
            this.f = i2;
            this.g = j;
            this.h = j2;
            this.i = i3;
            this.j = i4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static e b(Bundle bundle) {
            int i = bundle.getInt(k, 0);
            Bundle bundle2 = bundle.getBundle(l);
            return new e(null, i, bundle2 == null ? null : (z0) z0.o.a(bundle2), null, bundle.getInt(m, 0), bundle.getLong(n, 0L), bundle.getLong(o, 0L), bundle.getInt(p, -1), bundle.getInt(q, -1));
        }

        public Bundle c(boolean z, boolean z2) {
            Bundle bundle = new Bundle();
            bundle.putInt(k, z2 ? this.f10268c : 0);
            z0 z0Var = this.d;
            if (z0Var != null && z) {
                bundle.putBundle(l, z0Var.toBundle());
            }
            bundle.putInt(m, z2 ? this.f : 0);
            bundle.putLong(n, z ? this.g : 0L);
            bundle.putLong(o, z ? this.h : 0L);
            bundle.putInt(p, z ? this.i : -1);
            bundle.putInt(q, z ? this.j : -1);
            return bundle;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || e.class != obj.getClass()) {
                return false;
            }
            e eVar = (e) obj;
            return this.f10268c == eVar.f10268c && this.f == eVar.f && this.g == eVar.g && this.h == eVar.h && this.i == eVar.i && this.j == eVar.j && sl2.a(this.f10266a, eVar.f10266a) && sl2.a(this.e, eVar.e) && sl2.a(this.d, eVar.d);
        }

        public int hashCode() {
            return sl2.b(this.f10266a, Integer.valueOf(this.f10268c), this.d, this.e, Integer.valueOf(this.f), Long.valueOf(this.g), Long.valueOf(this.h), Integer.valueOf(this.i), Integer.valueOf(this.j));
        }

        @Override // com.google.android.exoplayer2.g
        public Bundle toBundle() {
            return c(true, true);
        }
    }

    long A();

    int B();

    void C(z0 z0Var);

    void D(@Nullable TextureView textureView);

    boolean E();

    int F();

    long G();

    long H();

    void I(d dVar);

    void J(int i, List<z0> list);

    boolean K();

    void L(@Nullable SurfaceView surfaceView);

    boolean M();

    long N();

    void O();

    void P();

    a1 Q();

    long R();

    boolean S();

    void a(@Nullable Surface surface);

    x1 b();

    boolean c();

    void d(x1 x1Var);

    long e();

    void g(d dVar);

    long getBufferedPosition();

    int getCurrentMediaItemIndex();

    long getCurrentPosition();

    long getDuration();

    int getPlaybackState();

    int getRepeatMode();

    w74 getVideoSize();

    void h(@Nullable SurfaceView surfaceView);

    void i();

    boolean isPlaying();

    @Nullable
    PlaybackException j();

    void k(boolean z);

    i2 m();

    boolean n();

    int o();

    boolean p(int i);

    void pause();

    void play();

    void prepare();

    boolean q();

    int r();

    void release();

    h2 s();

    void seekTo(long j);

    void setRepeatMode(int i);

    void setVolume(@FloatRange(from = 0.0d, to = WeightedLatLng.DEFAULT_INTENSITY) float f);

    void stop();

    Looper t();

    void u();

    void v(@Nullable TextureView textureView);

    void x(int i, long j);

    b y();

    boolean z();
}
