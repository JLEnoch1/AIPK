package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.a1;
import com.google.android.exoplayer2.h2;
import com.google.android.exoplayer2.i2;
import com.google.android.exoplayer2.j;
import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.x1;
import com.google.android.exoplayer2.y1;
import com.google.android.exoplayer2.z0;
import com.simform.audio_waveforms.DurationType;
import com.simform.audio_waveforms.FinishMode;
import com.umeng.analytics.pro.f;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class mh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f24228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Runnable f24229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MethodChannel f24230c;
    private Context d;
    private k e;
    private y1.d f;
    private boolean g;
    private FinishMode h;
    private String i;

    public static final class a implements y1.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Float f24232b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MethodChannel.Result f24233c;

        /* JADX INFO: renamed from: mh$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0707a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f24234a;

            static {
                int[] iArr = new int[FinishMode.values().length];
                try {
                    iArr[FinishMode.Loop.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[FinishMode.Pause.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f24234a = iArr;
            }
        }

        a(Float f, MethodChannel.Result result) {
            this.f24232b = f;
            this.f24233c = result;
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
        public /* synthetic */ void onPlaybackStateChanged(int i) {
            nx2.r(this, i);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
            nx2.s(this, i);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onPlayerError(PlaybackException playbackException) {
            nx2.t(this, playbackException);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public /* synthetic */ void onPlayerErrorChanged(PlaybackException playbackException) {
            nx2.u(this, playbackException);
        }

        @Override // com.google.android.exoplayer2.y1.d
        public void onPlayerStateChanged(boolean z, int i) {
            if (!mh.this.g && i == 3) {
                k kVar = mh.this.e;
                if (kVar != null) {
                    Float f = this.f24232b;
                    kVar.setVolume(f != null ? f.floatValue() : 1.0f);
                }
                mh.this.g = true;
                this.f24233c.success(Boolean.TRUE);
            }
            if (i == 4) {
                HashMap map = new HashMap();
                int i2 = C0707a.f24234a[mh.this.h.ordinal()];
                if (i2 == 1) {
                    k kVar2 = mh.this.e;
                    if (kVar2 != null) {
                        kVar2.seekTo(0L);
                    }
                    k kVar3 = mh.this.e;
                    if (kVar3 != null) {
                        kVar3.play();
                    }
                    map.put("finishType", 0);
                } else if (i2 != 2) {
                    k kVar4 = mh.this.e;
                    if (kVar4 != null) {
                        kVar4.stop();
                    }
                    k kVar5 = mh.this.e;
                    if (kVar5 != null) {
                        kVar5.release();
                    }
                    mh.this.e = null;
                    mh.this.r();
                    map.put("finishType", 2);
                } else {
                    k kVar6 = mh.this.e;
                    if (kVar6 != null) {
                        kVar6.seekTo(0L);
                    }
                    k kVar7 = mh.this.e;
                    if (kVar7 != null) {
                        kVar7.k(false);
                    }
                    mh.this.r();
                    map.put("finishType", 1);
                }
                map.put("playerKey", mh.this.i);
                mh.this.f24230c.invokeMethod("onDidFinishPlayingAudio", map);
            }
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
    }

    public static final class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MethodChannel.Result f24236b;

        b(MethodChannel.Result result) {
            this.f24236b = result;
        }

        @Override // java.lang.Runnable
        public void run() {
            k kVar = mh.this.e;
            Long lValueOf = kVar != null ? Long.valueOf(kVar.getCurrentPosition()) : null;
            if (lValueOf == null) {
                this.f24236b.error("AudioWaveforms", "Can't get current Position of player", "");
                return;
            }
            HashMap map = new HashMap();
            map.put("current", lValueOf);
            map.put("playerKey", mh.this.i);
            mh.this.f24230c.invokeMethod("onCurrentDuration", map);
            mh.this.f24228a.postDelayed(this, 200L);
        }
    }

    public mh(Context context, MethodChannel methodChannel, String str) {
        pn1.f(context, f.X);
        pn1.f(methodChannel, "channel");
        pn1.f(str, "playerKey");
        this.f24228a = new Handler(Looper.getMainLooper());
        this.f24230c = methodChannel;
        this.d = context;
        this.h = FinishMode.Stop;
        this.i = str;
    }

    private final void p(MethodChannel.Result result) {
        b bVar = new b(result);
        this.f24229b = bVar;
        Handler handler = this.f24228a;
        pn1.c(bVar);
        handler.post(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r() {
        Runnable runnable = this.f24229b;
        if (runnable != null) {
            this.f24228a.removeCallbacks(runnable);
        }
    }

    public final void j(MethodChannel.Result result, DurationType durationType) {
        pn1.f(result, "result");
        pn1.f(durationType, "durationType");
        try {
            if (durationType == DurationType.Current) {
                k kVar = this.e;
                result.success(kVar != null ? Long.valueOf(kVar.getCurrentPosition()) : null);
            } else {
                k kVar2 = this.e;
                result.success(kVar2 != null ? Long.valueOf(kVar2.getDuration()) : null);
            }
        } catch (Exception e) {
            result.error("AudioWaveforms", "Can not get duration", e.toString());
        }
    }

    public final void k(MethodChannel.Result result) {
        pn1.f(result, "result");
        try {
            r();
            k kVar = this.e;
            if (kVar != null) {
                kVar.pause();
            }
            result.success(Boolean.TRUE);
        } catch (Exception e) {
            result.error("AudioWaveforms", "Failed to pause the player", e.toString());
        }
    }

    public final void l(MethodChannel.Result result, String str, Float f) {
        pn1.f(result, "result");
        if (str == null) {
            result.error("AudioWaveforms", "path to audio file or unique key can't be null", "");
            return;
        }
        z0 z0VarE = z0.e(str);
        pn1.e(z0VarE, "fromUri(path)");
        k kVarE = new k.b(this.d).e();
        this.e = kVarE;
        if (kVarE != null) {
            kVarE.C(z0VarE);
        }
        k kVar = this.e;
        if (kVar != null) {
            kVar.prepare();
        }
        a aVar = new a(f, result);
        this.f = aVar;
        k kVar2 = this.e;
        if (kVar2 != null) {
            pn1.c(aVar);
            kVar2.I(aVar);
        }
    }

    public final void m(MethodChannel.Result result, Long l) {
        pn1.f(result, "result");
        if (l == null) {
            result.success(Boolean.FALSE);
            return;
        }
        k kVar = this.e;
        if (kVar != null) {
            kVar.seekTo(l.longValue());
        }
        result.success(Boolean.TRUE);
    }

    public final void n(Float f, MethodChannel.Result result) {
        pn1.f(result, "result");
        try {
            if (f == null) {
                result.success(Boolean.FALSE);
                return;
            }
            k kVar = this.e;
            if (kVar != null) {
                kVar.setVolume(f.floatValue());
            }
            result.success(Boolean.TRUE);
        } catch (Exception unused) {
            result.success(Boolean.FALSE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o(io.flutter.plugin.common.MethodChannel.Result r3, java.lang.Integer r4) {
        /*
            r2 = this;
            java.lang.String r0 = "result"
            defpackage.pn1.f(r3, r0)
            r0 = 1
            if (r4 == 0) goto L15
            int r1 = r4.intValue()     // Catch: java.lang.Exception -> L13
            if (r1 != 0) goto L15
            com.simform.audio_waveforms.FinishMode r4 = com.simform.audio_waveforms.FinishMode.Loop     // Catch: java.lang.Exception -> L13
            r2.h = r4     // Catch: java.lang.Exception -> L13
            goto L26
        L13:
            r4 = move-exception
            goto L3e
        L15:
            if (r4 == 0) goto L22
            int r4 = r4.intValue()     // Catch: java.lang.Exception -> L13
            if (r4 != r0) goto L22
            com.simform.audio_waveforms.FinishMode r4 = com.simform.audio_waveforms.FinishMode.Pause     // Catch: java.lang.Exception -> L13
            r2.h = r4     // Catch: java.lang.Exception -> L13
            goto L26
        L22:
            com.simform.audio_waveforms.FinishMode r4 = com.simform.audio_waveforms.FinishMode.Stop     // Catch: java.lang.Exception -> L13
            r2.h = r4     // Catch: java.lang.Exception -> L13
        L26:
            com.google.android.exoplayer2.k r4 = r2.e     // Catch: java.lang.Exception -> L13
            if (r4 != 0) goto L2b
            goto L2e
        L2b:
            r4.k(r0)     // Catch: java.lang.Exception -> L13
        L2e:
            com.google.android.exoplayer2.k r4 = r2.e     // Catch: java.lang.Exception -> L13
            if (r4 == 0) goto L35
            r4.play()     // Catch: java.lang.Exception -> L13
        L35:
            java.lang.Boolean r4 = java.lang.Boolean.TRUE     // Catch: java.lang.Exception -> L13
            r3.success(r4)     // Catch: java.lang.Exception -> L13
            r2.p(r3)     // Catch: java.lang.Exception -> L13
            goto L49
        L3e:
            java.lang.String r0 = "Can not start the player"
            java.lang.String r4 = r4.toString()
            java.lang.String r1 = "AudioWaveforms"
            r3.error(r1, r0, r4)
        L49:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mh.o(io.flutter.plugin.common.MethodChannel$Result, java.lang.Integer):void");
    }

    public final void q(MethodChannel.Result result) {
        k kVar;
        pn1.f(result, "result");
        r();
        y1.d dVar = this.f;
        if (dVar != null && (kVar = this.e) != null) {
            pn1.c(dVar);
            kVar.g(dVar);
        }
        this.g = false;
        k kVar2 = this.e;
        if (kVar2 != null) {
            kVar2.stop();
        }
        k kVar3 = this.e;
        if (kVar3 != null) {
            kVar3.release();
        }
        result.success(Boolean.TRUE);
    }
}
