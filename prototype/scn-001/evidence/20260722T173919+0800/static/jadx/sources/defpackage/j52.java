package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.cntrust.securecore.bean.Algorithm;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.a1;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.UnsupportedDrmException;
import com.google.android.exoplayer2.h2;
import com.google.android.exoplayer2.i2;
import com.google.android.exoplayer2.j;
import com.google.android.exoplayer2.mediacodec.MediaCodecDecoderException;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.o;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidContentTypeException;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException;
import com.google.android.exoplayer2.upstream.UdpDataSource;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.x1;
import com.google.android.exoplayer2.y1;
import com.google.android.exoplayer2.z0;
import com.google.common.collect.ImmutableList;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.b6;
import defpackage.jx2;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi(31)
public final class j52 implements b6, jx2.a {
    private boolean A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f22952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final jx2 f22953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PlaybackSession f22954c;

    @Nullable
    private String i;

    @Nullable
    private PlaybackMetrics.Builder j;
    private int k;

    @Nullable
    private PlaybackException n;

    @Nullable
    private b o;

    @Nullable
    private b p;

    @Nullable
    private b q;

    @Nullable
    private v0 r;

    @Nullable
    private v0 s;

    @Nullable
    private v0 t;
    private boolean u;
    private int v;
    private boolean w;
    private int x;
    private int y;
    private int z;
    private final h2.d e = new h2.d();
    private final h2.b f = new h2.b();
    private final HashMap<String, Long> h = new HashMap<>();
    private final HashMap<String, Long> g = new HashMap<>();
    private final long d = SystemClock.elapsedRealtime();
    private int l = 0;
    private int m = 0;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f22955a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f22956b;

        public a(int i, int i2) {
            this.f22955a = i;
            this.f22956b = i2;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final v0 f22957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f22958b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f22959c;

        public b(v0 v0Var, int i, String str) {
            this.f22957a = v0Var;
            this.f22958b = i;
            this.f22959c = str;
        }
    }

    private j52(Context context, PlaybackSession playbackSession) {
        this.f22952a = context.getApplicationContext();
        this.f22954c = playbackSession;
        cg0 cg0Var = new cg0();
        this.f22953b = cg0Var;
        cg0Var.g(this);
    }

    @Nullable
    public static j52 A0(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new j52(context, mediaMetricsManager.createPlaybackSession());
    }

    private void B0() {
        PlaybackMetrics.Builder builder = this.j;
        if (builder != null && this.A) {
            builder.setAudioUnderrunCount(this.z);
            this.j.setVideoFramesDropped(this.x);
            this.j.setVideoFramesPlayed(this.y);
            Long l = this.g.get(this.i);
            this.j.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l2 = this.h.get(this.i);
            this.j.setNetworkBytesRead(l2 == null ? 0L : l2.longValue());
            this.j.setStreamSource((l2 == null || l2.longValue() <= 0) ? 0 : 1);
            this.f22954c.reportPlaybackMetrics(this.j.build());
        }
        this.j = null;
        this.i = null;
        this.z = 0;
        this.x = 0;
        this.y = 0;
        this.r = null;
        this.s = null;
        this.t = null;
        this.A = false;
    }

    @SuppressLint({"SwitchIntDef"})
    private static int C0(int i) {
        switch (p54.V(i)) {
            case 6002:
                return 24;
            case 6003:
                return 28;
            case 6004:
                return 25;
            case 6005:
                return 26;
            default:
                return 27;
        }
    }

    @Nullable
    private static DrmInitData D0(ImmutableList<i2.a> immutableList) {
        DrmInitData drmInitData;
        r34<i2.a> it = immutableList.iterator();
        while (it.hasNext()) {
            i2.a next = it.next();
            for (int i = 0; i < next.f9473a; i++) {
                if (next.d(i) && (drmInitData = next.b(i).o) != null) {
                    return drmInitData;
                }
            }
        }
        return null;
    }

    private static int E0(DrmInitData drmInitData) {
        for (int i = 0; i < drmInitData.d; i++) {
            UUID uuid = drmInitData.e(i).f9385b;
            if (uuid.equals(or.d)) {
                return 3;
            }
            if (uuid.equals(or.e)) {
                return 2;
            }
            if (uuid.equals(or.f24914c)) {
                return 6;
            }
        }
        return 1;
    }

    private static a F0(PlaybackException playbackException, Context context, boolean z) {
        int i;
        boolean z2;
        if (playbackException.errorCode == 1001) {
            return new a(20, 0);
        }
        if (playbackException instanceof ExoPlaybackException) {
            ExoPlaybackException exoPlaybackException = (ExoPlaybackException) playbackException;
            z2 = exoPlaybackException.type == 1;
            i = exoPlaybackException.rendererFormatSupport;
        } else {
            i = 0;
            z2 = false;
        }
        Throwable th = (Throwable) mf.e(playbackException.getCause());
        if (!(th instanceof IOException)) {
            if (z2 && (i == 0 || i == 1)) {
                return new a(35, 0);
            }
            if (z2 && i == 3) {
                return new a(15, 0);
            }
            if (z2 && i == 2) {
                return new a(23, 0);
            }
            if (th instanceof MediaCodecRenderer.DecoderInitializationException) {
                return new a(13, p54.W(((MediaCodecRenderer.DecoderInitializationException) th).diagnosticInfo));
            }
            if (th instanceof MediaCodecDecoderException) {
                return new a(14, p54.W(((MediaCodecDecoderException) th).diagnosticInfo));
            }
            if (th instanceof OutOfMemoryError) {
                return new a(14, 0);
            }
            if (th instanceof AudioSink.InitializationException) {
                return new a(17, ((AudioSink.InitializationException) th).audioTrackState);
            }
            if (th instanceof AudioSink.WriteException) {
                return new a(18, ((AudioSink.WriteException) th).errorCode);
            }
            if (p54.f25124a < 16 || !(th instanceof MediaCodec.CryptoException)) {
                return new a(22, 0);
            }
            int errorCode = ((MediaCodec.CryptoException) th).getErrorCode();
            return new a(C0(errorCode), errorCode);
        }
        if (th instanceof HttpDataSource$InvalidResponseCodeException) {
            return new a(5, ((HttpDataSource$InvalidResponseCodeException) th).responseCode);
        }
        if ((th instanceof HttpDataSource$InvalidContentTypeException) || (th instanceof ParserException)) {
            return new a(z ? 10 : 11, 0);
        }
        if ((th instanceof HttpDataSource$HttpDataSourceException) || (th instanceof UdpDataSource.UdpDataSourceException)) {
            if (ke2.d(context).f() == 1) {
                return new a(3, 0);
            }
            Throwable cause = th.getCause();
            return cause instanceof UnknownHostException ? new a(6, 0) : cause instanceof SocketTimeoutException ? new a(7, 0) : ((th instanceof HttpDataSource$HttpDataSourceException) && ((HttpDataSource$HttpDataSourceException) th).type == 1) ? new a(4, 0) : new a(8, 0);
        }
        if (playbackException.errorCode == 1002) {
            return new a(21, 0);
        }
        if (!(th instanceof DrmSession.DrmSessionException)) {
            if (!(th instanceof FileDataSource.FileDataSourceException) || !(th.getCause() instanceof FileNotFoundException)) {
                return new a(9, 0);
            }
            Throwable cause2 = ((Throwable) mf.e(th.getCause())).getCause();
            return (p54.f25124a >= 21 && (cause2 instanceof ErrnoException) && ((ErrnoException) cause2).errno == OsConstants.EACCES) ? new a(32, 0) : new a(31, 0);
        }
        Throwable th2 = (Throwable) mf.e(th.getCause());
        int i2 = p54.f25124a;
        if (i2 < 21 || !(th2 instanceof MediaDrm.MediaDrmStateException)) {
            return (i2 < 23 || !(th2 instanceof MediaDrmResetException)) ? (i2 < 18 || !(th2 instanceof NotProvisionedException)) ? (i2 < 18 || !(th2 instanceof DeniedByServerException)) ? th2 instanceof UnsupportedDrmException ? new a(23, 0) : th2 instanceof DefaultDrmSessionManager.MissingSchemeDataException ? new a(28, 0) : new a(30, 0) : new a(29, 0) : new a(24, 0) : new a(27, 0);
        }
        int iW = p54.W(((MediaDrm.MediaDrmStateException) th2).getDiagnosticInfo());
        return new a(C0(iW), iW);
    }

    private static Pair<String, String> G0(String str) {
        String[] strArrW0 = p54.W0(str, Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        return Pair.create(strArrW0[0], strArrW0.length >= 2 ? strArrW0[1] : null);
    }

    private static int I0(Context context) {
        switch (ke2.d(context).f()) {
            case 0:
                return 0;
            case 1:
                return 9;
            case 2:
                return 2;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
            case 8:
            default:
                return 1;
            case 7:
                return 3;
            case 9:
                return 8;
            case 10:
                return 7;
        }
    }

    private static int J0(z0 z0Var) {
        z0.h hVar = z0Var.f10272b;
        if (hVar == null) {
            return 0;
        }
        int iR0 = p54.r0(hVar.f10295a, hVar.f10296b);
        if (iR0 == 0) {
            return 3;
        }
        if (iR0 != 1) {
            return iR0 != 2 ? 1 : 4;
        }
        return 5;
    }

    private static int K0(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 1 : 4;
        }
        return 3;
    }

    private void L0(b6.b bVar) {
        for (int i = 0; i < bVar.d(); i++) {
            int iB = bVar.b(i);
            b6.a aVarC = bVar.c(iB);
            if (iB == 0) {
                this.f22953b.b(aVarC);
            } else if (iB == 11) {
                this.f22953b.d(aVarC, this.k);
            } else {
                this.f22953b.c(aVarC);
            }
        }
    }

    private void M0(long j) {
        int iI0 = I0(this.f22952a);
        if (iI0 != this.m) {
            this.m = iI0;
            this.f22954c.reportNetworkEvent(new NetworkEvent.Builder().setNetworkType(iI0).setTimeSinceCreatedMillis(j - this.d).build());
        }
    }

    private void N0(long j) {
        PlaybackException playbackException = this.n;
        if (playbackException == null) {
            return;
        }
        a aVarF0 = F0(playbackException, this.f22952a, this.v == 4);
        this.f22954c.reportPlaybackErrorEvent(new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(j - this.d).setErrorCode(aVarF0.f22955a).setSubErrorCode(aVarF0.f22956b).setException(playbackException).build());
        this.A = true;
        this.n = null;
    }

    private void O0(y1 y1Var, b6.b bVar, long j) {
        if (y1Var.getPlaybackState() != 2) {
            this.u = false;
        }
        if (y1Var.j() == null) {
            this.w = false;
        } else if (bVar.a(10)) {
            this.w = true;
        }
        int iW0 = W0(y1Var);
        if (this.l != iW0) {
            this.l = iW0;
            this.A = true;
            this.f22954c.reportPlaybackStateEvent(new PlaybackStateEvent.Builder().setState(this.l).setTimeSinceCreatedMillis(j - this.d).build());
        }
    }

    private void P0(y1 y1Var, b6.b bVar, long j) {
        if (bVar.a(2)) {
            i2 i2VarM = y1Var.m();
            boolean zC = i2VarM.c(2);
            boolean zC2 = i2VarM.c(1);
            boolean zC3 = i2VarM.c(3);
            if (zC || zC2 || zC3) {
                if (!zC) {
                    U0(j, null, 0);
                }
                if (!zC2) {
                    Q0(j, null, 0);
                }
                if (!zC3) {
                    S0(j, null, 0);
                }
            }
        }
        if (z0(this.o)) {
            b bVar2 = this.o;
            v0 v0Var = bVar2.f22957a;
            if (v0Var.r != -1) {
                U0(j, v0Var, bVar2.f22958b);
                this.o = null;
            }
        }
        if (z0(this.p)) {
            b bVar3 = this.p;
            Q0(j, bVar3.f22957a, bVar3.f22958b);
            this.p = null;
        }
        if (z0(this.q)) {
            b bVar4 = this.q;
            S0(j, bVar4.f22957a, bVar4.f22958b);
            this.q = null;
        }
    }

    private void Q0(long j, @Nullable v0 v0Var, int i) {
        if (p54.c(this.s, v0Var)) {
            return;
        }
        int i2 = (this.s == null && i == 0) ? 1 : i;
        this.s = v0Var;
        V0(0, j, v0Var, i2);
    }

    private void R0(y1 y1Var, b6.b bVar) {
        DrmInitData drmInitDataD0;
        if (bVar.a(0)) {
            b6.a aVarC = bVar.c(0);
            if (this.j != null) {
                T0(aVarC.f2006b, aVarC.d);
            }
        }
        if (bVar.a(2) && this.j != null && (drmInitDataD0 = D0(y1Var.m().b())) != null) {
            ((PlaybackMetrics.Builder) p54.j(this.j)).setDrmType(E0(drmInitDataD0));
        }
        if (bVar.a(1011)) {
            this.z++;
        }
    }

    private void S0(long j, @Nullable v0 v0Var, int i) {
        if (p54.c(this.t, v0Var)) {
            return;
        }
        int i2 = (this.t == null && i == 0) ? 1 : i;
        this.t = v0Var;
        V0(2, j, v0Var, i2);
    }

    @RequiresNonNull({"metricsBuilder"})
    private void T0(h2 h2Var, @Nullable o.b bVar) {
        int iF;
        PlaybackMetrics.Builder builder = this.j;
        if (bVar == null || (iF = h2Var.f(bVar.f23244a)) == -1) {
            return;
        }
        h2Var.j(iF, this.f);
        h2Var.r(this.f.f9460c, this.e);
        builder.setStreamType(J0(this.e.f9463c));
        h2.d dVar = this.e;
        if (dVar.n != -9223372036854775807L && !dVar.l && !dVar.i && !dVar.h()) {
            builder.setMediaDurationMillis(this.e.f());
        }
        builder.setPlaybackType(this.e.h() ? 2 : 1);
        this.A = true;
    }

    private void U0(long j, @Nullable v0 v0Var, int i) {
        if (p54.c(this.r, v0Var)) {
            return;
        }
        int i2 = (this.r == null && i == 0) ? 1 : i;
        this.r = v0Var;
        V0(1, j, v0Var, i2);
    }

    private void V0(int i, long j, @Nullable v0 v0Var, int i2) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.d);
        if (v0Var != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(K0(i2));
            String str = v0Var.k;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = v0Var.l;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = v0Var.i;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i3 = v0Var.h;
            if (i3 != -1) {
                timeSinceCreatedMillis.setBitrate(i3);
            }
            int i4 = v0Var.q;
            if (i4 != -1) {
                timeSinceCreatedMillis.setWidth(i4);
            }
            int i5 = v0Var.r;
            if (i5 != -1) {
                timeSinceCreatedMillis.setHeight(i5);
            }
            int i6 = v0Var.y;
            if (i6 != -1) {
                timeSinceCreatedMillis.setChannelCount(i6);
            }
            int i7 = v0Var.z;
            if (i7 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i7);
            }
            String str4 = v0Var.f10201c;
            if (str4 != null) {
                Pair<String, String> pairG0 = G0(str4);
                timeSinceCreatedMillis.setLanguage((String) pairG0.first);
                Object obj = pairG0.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = v0Var.s;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.A = true;
        this.f22954c.reportTrackChangeEvent(timeSinceCreatedMillis.build());
    }

    private int W0(y1 y1Var) {
        int playbackState = y1Var.getPlaybackState();
        if (this.u) {
            return 5;
        }
        if (this.w) {
            return 13;
        }
        if (playbackState == 4) {
            return 11;
        }
        if (playbackState == 2) {
            int i = this.l;
            if (i == 0 || i == 2) {
                return 2;
            }
            if (y1Var.z()) {
                return y1Var.r() != 0 ? 10 : 6;
            }
            return 7;
        }
        if (playbackState == 3) {
            if (y1Var.z()) {
                return y1Var.r() != 0 ? 9 : 3;
            }
            return 4;
        }
        if (playbackState != 1 || this.l == 0) {
            return this.l;
        }
        return 12;
    }

    @EnsuresNonNullIf(expression = {"#1"}, result = true)
    private boolean z0(@Nullable b bVar) {
        return bVar != null && bVar.f22959c.equals(this.f22953b.a());
    }

    @Override // defpackage.b6
    public /* synthetic */ void A(b6.a aVar, l60 l60Var) {
        a6.n(this, aVar, l60Var);
    }

    @Override // defpackage.b6
    public /* synthetic */ void B(b6.a aVar, sv1 sv1Var, n32 n32Var) {
        a6.F(this, aVar, sv1Var, n32Var);
    }

    @Override // defpackage.b6
    public /* synthetic */ void C(b6.a aVar, int i) {
        a6.T(this, aVar, i);
    }

    @Override // defpackage.b6
    public /* synthetic */ void D(b6.a aVar, String str, long j) {
        a6.e0(this, aVar, str, j);
    }

    @Override // defpackage.b6
    public /* synthetic */ void E(b6.a aVar, a1 a1Var) {
        a6.K(this, aVar, a1Var);
    }

    @Override // defpackage.b6
    public void F(b6.a aVar, y1.e eVar, y1.e eVar2, int i) {
        if (i == 1) {
            this.u = true;
        }
        this.k = i;
    }

    @Override // jx2.a
    public void G(b6.a aVar, String str) {
    }

    @Override // defpackage.b6
    public /* synthetic */ void H(b6.a aVar) {
        a6.w(this, aVar);
    }

    public LogSessionId H0() {
        return this.f22954c.getSessionId();
    }

    @Override // defpackage.b6
    public /* synthetic */ void I(b6.a aVar, String str) {
        a6.e(this, aVar, str);
    }

    @Override // jx2.a
    public void J(b6.a aVar, String str, boolean z) {
        o.b bVar = aVar.d;
        if ((bVar == null || !bVar.b()) && str.equals(this.i)) {
            B0();
        }
        this.g.remove(str);
        this.h.remove(str);
    }

    @Override // defpackage.b6
    public /* synthetic */ void K(b6.a aVar, int i) {
        a6.O(this, aVar, i);
    }

    @Override // defpackage.b6
    public /* synthetic */ void L(b6.a aVar, v0 v0Var) {
        a6.h(this, aVar, v0Var);
    }

    @Override // defpackage.b6
    public /* synthetic */ void M(b6.a aVar) {
        a6.y(this, aVar);
    }

    @Override // defpackage.b6
    public /* synthetic */ void N(b6.a aVar) {
        a6.X(this, aVar);
    }

    @Override // defpackage.b6
    public /* synthetic */ void O(b6.a aVar, v0 v0Var) {
        a6.j0(this, aVar, v0Var);
    }

    @Override // defpackage.b6
    public /* synthetic */ void P(b6.a aVar, String str, long j, long j2) {
        a6.d(this, aVar, str, j, j2);
    }

    @Override // defpackage.b6
    public /* synthetic */ void Q(b6.a aVar, int i) {
        a6.V(this, aVar, i);
    }

    @Override // defpackage.b6
    public /* synthetic */ void R(b6.a aVar, com.google.android.exoplayer2.audio.a aVar2) {
        a6.a(this, aVar, aVar2);
    }

    @Override // defpackage.b6
    public /* synthetic */ void S(b6.a aVar, Exception exc) {
        a6.d0(this, aVar, exc);
    }

    @Override // defpackage.b6
    public /* synthetic */ void T(b6.a aVar, int i) {
        a6.a0(this, aVar, i);
    }

    @Override // defpackage.b6
    public /* synthetic */ void U(b6.a aVar, x1 x1Var) {
        a6.N(this, aVar, x1Var);
    }

    @Override // defpackage.b6
    public /* synthetic */ void V(b6.a aVar, String str, long j, long j2) {
        a6.f0(this, aVar, str, j, j2);
    }

    @Override // defpackage.b6
    public /* synthetic */ void W(b6.a aVar, y90 y90Var) {
        a6.g(this, aVar, y90Var);
    }

    @Override // defpackage.b6
    public /* synthetic */ void X(b6.a aVar, boolean z, int i) {
        a6.S(this, aVar, z, i);
    }

    @Override // defpackage.b6
    public /* synthetic */ void Y(b6.a aVar) {
        a6.W(this, aVar);
    }

    @Override // defpackage.b6
    public /* synthetic */ void Z(b6.a aVar, String str) {
        a6.g0(this, aVar, str);
    }

    @Override // defpackage.b6
    public /* synthetic */ void a(b6.a aVar) {
        a6.v(this, aVar);
    }

    @Override // defpackage.b6
    public /* synthetic */ void a0(b6.a aVar, String str, long j) {
        a6.c(this, aVar, str, j);
    }

    @Override // defpackage.b6
    public /* synthetic */ void b(b6.a aVar, boolean z) {
        a6.E(this, aVar, z);
    }

    @Override // defpackage.b6
    public /* synthetic */ void b0(b6.a aVar, y90 y90Var) {
        a6.h0(this, aVar, y90Var);
    }

    @Override // defpackage.b6
    public /* synthetic */ void c(b6.a aVar, Exception exc) {
        a6.b(this, aVar, exc);
    }

    @Override // defpackage.b6
    public /* synthetic */ void c0(b6.a aVar, int i) {
        a6.z(this, aVar, i);
    }

    @Override // defpackage.b6
    public /* synthetic */ void d(b6.a aVar, Exception exc) {
        a6.k(this, aVar, exc);
    }

    @Override // defpackage.b6
    public /* synthetic */ void d0(b6.a aVar, Metadata metadata) {
        a6.L(this, aVar, metadata);
    }

    @Override // defpackage.b6
    public /* synthetic */ void e(b6.a aVar, int i, y90 y90Var) {
        a6.p(this, aVar, i, y90Var);
    }

    @Override // defpackage.b6
    public /* synthetic */ void e0(b6.a aVar, sv1 sv1Var, n32 n32Var) {
        a6.G(this, aVar, sv1Var, n32Var);
    }

    @Override // defpackage.b6
    public /* synthetic */ void f(b6.a aVar, List list) {
        a6.o(this, aVar, list);
    }

    @Override // defpackage.b6
    public /* synthetic */ void f0(b6.a aVar, float f) {
        a6.m0(this, aVar, f);
    }

    @Override // defpackage.b6
    public /* synthetic */ void g(b6.a aVar, boolean z) {
        a6.Y(this, aVar, z);
    }

    @Override // defpackage.b6
    public /* synthetic */ void g0(b6.a aVar, int i, long j, long j2) {
        a6.l(this, aVar, i, j, j2);
    }

    @Override // defpackage.b6
    public void h(b6.a aVar, sv1 sv1Var, n32 n32Var, IOException iOException, boolean z) {
        this.v = n32Var.f24472a;
    }

    @Override // defpackage.b6
    public void h0(b6.a aVar, int i, long j, long j2) {
        o.b bVar = aVar.d;
        if (bVar != null) {
            String strF = this.f22953b.f(aVar.f2006b, (o.b) mf.e(bVar));
            Long l = this.h.get(strF);
            Long l2 = this.g.get(strF);
            this.h.put(strF, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            this.g.put(strF, Long.valueOf((l2 != null ? l2.longValue() : 0L) + ((long) i)));
        }
    }

    @Override // defpackage.b6
    public /* synthetic */ void i(b6.a aVar, long j, int i) {
        a6.i0(this, aVar, j, i);
    }

    @Override // defpackage.b6
    public void i0(b6.a aVar, n32 n32Var) {
        if (aVar.d == null) {
            return;
        }
        b bVar = new b((v0) mf.e(n32Var.f24474c), n32Var.d, this.f22953b.f(aVar.f2006b, (o.b) mf.e(aVar.d)));
        int i = n32Var.f24473b;
        if (i != 0) {
            if (i == 1) {
                this.p = bVar;
                return;
            } else if (i != 2) {
                if (i != 3) {
                    return;
                }
                this.q = bVar;
                return;
            }
        }
        this.o = bVar;
    }

    @Override // defpackage.b6
    public /* synthetic */ void j(b6.a aVar, long j) {
        a6.j(this, aVar, j);
    }

    @Override // defpackage.b6
    public /* synthetic */ void j0(b6.a aVar, j jVar) {
        a6.t(this, aVar, jVar);
    }

    @Override // defpackage.b6
    public /* synthetic */ void k(b6.a aVar, sv1 sv1Var, n32 n32Var) {
        a6.H(this, aVar, sv1Var, n32Var);
    }

    @Override // defpackage.b6
    public /* synthetic */ void k0(b6.a aVar, int i, boolean z) {
        a6.u(this, aVar, i, z);
    }

    @Override // defpackage.b6
    public /* synthetic */ void l(b6.a aVar) {
        a6.R(this, aVar);
    }

    @Override // defpackage.b6
    public /* synthetic */ void l0(b6.a aVar) {
        a6.B(this, aVar);
    }

    @Override // defpackage.b6
    public /* synthetic */ void m(b6.a aVar, n32 n32Var) {
        a6.c0(this, aVar, n32Var);
    }

    @Override // defpackage.b6
    public /* synthetic */ void m0(b6.a aVar, int i, long j) {
        a6.C(this, aVar, i, j);
    }

    @Override // defpackage.b6
    public /* synthetic */ void n(b6.a aVar, int i, int i2) {
        a6.Z(this, aVar, i, i2);
    }

    @Override // defpackage.b6
    public /* synthetic */ void n0(b6.a aVar, v0 v0Var, ea0 ea0Var) {
        a6.k0(this, aVar, v0Var, ea0Var);
    }

    @Override // jx2.a
    public void o(b6.a aVar, String str) {
        o.b bVar = aVar.d;
        if (bVar == null || !bVar.b()) {
            B0();
            this.i = str;
            this.j = new PlaybackMetrics.Builder().setPlayerName("ExoPlayerLib").setPlayerVersion("2.18.5");
            T0(aVar.f2006b, aVar.d);
        }
    }

    @Override // defpackage.b6
    public /* synthetic */ void o0(b6.a aVar, int i, v0 v0Var) {
        a6.s(this, aVar, i, v0Var);
    }

    @Override // defpackage.b6
    public void p(b6.a aVar, w74 w74Var) {
        b bVar = this.o;
        if (bVar != null) {
            v0 v0Var = bVar.f22957a;
            if (v0Var.r == -1) {
                this.o = new b(v0Var.b().n0(w74Var.f27313a).S(w74Var.f27314b).G(), bVar.f22958b, bVar.f22959c);
            }
        }
    }

    @Override // defpackage.b6
    public /* synthetic */ void p0(b6.a aVar, boolean z) {
        a6.D(this, aVar, z);
    }

    @Override // defpackage.b6
    public /* synthetic */ void q(b6.a aVar, int i, int i2, int i3, float f) {
        a6.l0(this, aVar, i, i2, i3, f);
    }

    @Override // defpackage.b6
    public /* synthetic */ void q0(b6.a aVar, y1.b bVar) {
        a6.m(this, aVar, bVar);
    }

    @Override // defpackage.b6
    public /* synthetic */ void r(b6.a aVar, PlaybackException playbackException) {
        a6.Q(this, aVar, playbackException);
    }

    @Override // defpackage.b6
    public /* synthetic */ void r0(b6.a aVar, boolean z, int i) {
        a6.M(this, aVar, z, i);
    }

    @Override // defpackage.b6
    public /* synthetic */ void s(b6.a aVar, int i, String str, long j) {
        a6.r(this, aVar, i, str, j);
    }

    @Override // defpackage.b6
    public /* synthetic */ void s0(b6.a aVar, z0 z0Var, int i) {
        a6.J(this, aVar, z0Var, i);
    }

    @Override // defpackage.b6
    public /* synthetic */ void t(b6.a aVar, v0 v0Var, ea0 ea0Var) {
        a6.i(this, aVar, v0Var, ea0Var);
    }

    @Override // defpackage.b6
    public /* synthetic */ void t0(b6.a aVar, y90 y90Var) {
        a6.f(this, aVar, y90Var);
    }

    @Override // defpackage.b6
    public /* synthetic */ void u(b6.a aVar, Object obj, long j) {
        a6.U(this, aVar, obj, j);
    }

    @Override // defpackage.b6
    public /* synthetic */ void u0(b6.a aVar, Exception exc) {
        a6.A(this, aVar, exc);
    }

    @Override // defpackage.b6
    public void v(b6.a aVar, PlaybackException playbackException) {
        this.n = playbackException;
    }

    @Override // defpackage.b6
    public /* synthetic */ void v0(b6.a aVar, boolean z) {
        a6.I(this, aVar, z);
    }

    @Override // jx2.a
    public void w(b6.a aVar, String str, String str2) {
    }

    @Override // defpackage.b6
    public /* synthetic */ void w0(b6.a aVar, int i) {
        a6.P(this, aVar, i);
    }

    @Override // defpackage.b6
    public void x(b6.a aVar, y90 y90Var) {
        this.x += y90Var.g;
        this.y += y90Var.e;
    }

    @Override // defpackage.b6
    public /* synthetic */ void x0(b6.a aVar) {
        a6.x(this, aVar);
    }

    @Override // defpackage.b6
    public /* synthetic */ void y(b6.a aVar, i2 i2Var) {
        a6.b0(this, aVar, i2Var);
    }

    @Override // defpackage.b6
    public void y0(y1 y1Var, b6.b bVar) {
        if (bVar.d() == 0) {
            return;
        }
        L0(bVar);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        R0(y1Var, bVar);
        N0(jElapsedRealtime);
        P0(y1Var, bVar, jElapsedRealtime);
        M0(jElapsedRealtime);
        O0(y1Var, bVar, jElapsedRealtime);
        if (bVar.a(Algorithm.SGD_SM4_CFB_ID)) {
            this.f22953b.e(bVar.c(Algorithm.SGD_SM4_CFB_ID));
        }
    }

    @Override // defpackage.b6
    public /* synthetic */ void z(b6.a aVar, int i, y90 y90Var) {
        a6.q(this, aVar, i, y90Var);
    }
}
