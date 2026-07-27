package com.google.android.exoplayer2.mediacodec;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.CallSuper;
import androidx.annotation.CheckResult;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.facebook.stetho.dumpapp.Framer;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.mediacodec.j;
import com.google.android.exoplayer2.v0;
import com.umeng.analytics.pro.ei;
import defpackage.ea0;
import defpackage.jd2;
import defpackage.mf;
import defpackage.ny3;
import defpackage.o21;
import defpackage.or;
import defpackage.p54;
import defpackage.qx2;
import defpackage.s50;
import defpackage.sx3;
import defpackage.w11;
import defpackage.y90;
import defpackage.yy1;
import defpackage.zl0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public abstract class MediaCodecRenderer extends com.google.android.exoplayer2.f {
    private static final byte[] O0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, ei.m, 19, 32, 0, 0, 1, 101, -120, -124, ei.k, -50, 113, 24, -96, 0, 47, -65, 28, Framer.STDOUT_FRAME_PREFIX, -61, 39, 93, Framer.EXIT_FRAME_PREFIX};

    @Nullable
    private DrmSession A;
    private boolean A0;

    @Nullable
    private DrmSession B;
    private boolean B0;

    @Nullable
    private MediaCrypto C;
    private boolean C0;
    private boolean D;
    private long D0;
    private long E;
    private long E0;
    private float F;
    private boolean F0;
    private float G;
    private boolean G0;

    @Nullable
    private j H;
    private boolean H0;

    @Nullable
    private v0 I;
    private boolean I0;

    @Nullable
    private MediaFormat J;

    @Nullable
    private ExoPlaybackException J0;
    private boolean K;
    protected y90 K0;
    private float L;
    private b L0;

    @Nullable
    private ArrayDeque<k> M;
    private long M0;

    @Nullable
    private DecoderInitializationException N;
    private boolean N0;

    @Nullable
    private k O;
    private int P;
    private boolean Q;
    private boolean R;
    private boolean S;
    private boolean T;
    private boolean U;
    private boolean V;
    private boolean W;
    private boolean X;
    private boolean Y;
    private boolean Z;

    @Nullable
    private g k0;
    private final j.b n;
    private long n0;
    private final l o;
    private int o0;
    private final boolean p;
    private int p0;
    private final float q;

    @Nullable
    private ByteBuffer q0;
    private final DecoderInputBuffer r;
    private boolean r0;
    private final DecoderInputBuffer s;
    private boolean s0;
    private final DecoderInputBuffer t;
    private boolean t0;
    private final f u;
    private boolean u0;
    private final ArrayList<Long> v;
    private boolean v0;
    private final MediaCodec.BufferInfo w;
    private boolean w0;
    private final ArrayDeque<b> x;
    private int x0;

    @Nullable
    private v0 y;
    private int y0;

    @Nullable
    private v0 z;
    private int z0;

    @RequiresApi(31)
    private static final class a {
        @DoNotInline
        public static void a(j.a aVar, qx2 qx2Var) {
            LogSessionId logSessionIdA = qx2Var.a();
            if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            aVar.f9552b.setString("log-session-id", logSessionIdA.getStringId());
        }
    }

    private static final class b {
        public static final b e = new b(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f9513a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f9514b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f9515c;
        public final sx3<v0> d = new sx3<>();

        public b(long j, long j2, long j3) {
            this.f9513a = j;
            this.f9514b = j2;
            this.f9515c = j3;
        }
    }

    public MediaCodecRenderer(int i, j.b bVar, l lVar, boolean z, float f) {
        super(i);
        this.n = bVar;
        this.o = (l) mf.e(lVar);
        this.p = z;
        this.q = f;
        this.r = DecoderInputBuffer.t();
        this.s = new DecoderInputBuffer(0);
        this.t = new DecoderInputBuffer(2);
        f fVar = new f();
        this.u = fVar;
        this.v = new ArrayList<>();
        this.w = new MediaCodec.BufferInfo();
        this.F = 1.0f;
        this.G = 1.0f;
        this.E = -9223372036854775807L;
        this.x = new ArrayDeque<>();
        c1(b.e);
        fVar.q(0);
        fVar.f9360c.order(ByteOrder.nativeOrder());
        this.L = -1.0f;
        this.P = 0;
        this.x0 = 0;
        this.o0 = -1;
        this.p0 = -1;
        this.n0 = -9223372036854775807L;
        this.D0 = -9223372036854775807L;
        this.E0 = -9223372036854775807L;
        this.M0 = -9223372036854775807L;
        this.y0 = 0;
        this.z0 = 0;
    }

    private void A0(k kVar, MediaCrypto mediaCrypto) throws Exception {
        String str = kVar.f9554a;
        int i = p54.f25124a;
        float fQ0 = i < 23 ? -1.0f : q0(this.G, this.y, D());
        float f = fQ0 > this.q ? fQ0 : -1.0f;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        j.a aVarU0 = u0(kVar, this.y, mediaCrypto, f);
        if (i >= 31) {
            a.a(aVarU0, C());
        }
        try {
            ny3.a("createCodec:" + str);
            this.H = this.n.a(aVarU0);
            ny3.c();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!kVar.o(this.y)) {
                yy1.i("MediaCodecRenderer", p54.C("Format exceeds selected codec's capabilities [%s, %s]", v0.j(this.y), str));
            }
            this.O = kVar;
            this.L = f;
            this.I = this.y;
            this.P = S(str);
            this.Q = T(str, this.I);
            this.R = Y(str);
            this.S = a0(str);
            this.T = V(str);
            this.U = W(str);
            this.V = U(str);
            this.W = Z(str, this.I);
            this.Z = X(kVar) || p0();
            if (this.H.h()) {
                this.w0 = true;
                this.x0 = 1;
                this.X = this.P != 0;
            }
            if ("c2.android.mp3.decoder".equals(kVar.f9554a)) {
                this.k0 = new g();
            }
            if (getState() == 2) {
                this.n0 = SystemClock.elapsedRealtime() + 1000;
            }
            this.K0.f28326a++;
            I0(str, aVarU0, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
        } catch (Throwable th) {
            ny3.c();
            throw th;
        }
    }

    private boolean B0(long j) {
        int size = this.v.size();
        for (int i = 0; i < size; i++) {
            if (this.v.get(i).longValue() == j) {
                this.v.remove(i);
                return true;
            }
        }
        return false;
    }

    private static boolean C0(IllegalStateException illegalStateException) {
        if (p54.f25124a >= 21 && D0(illegalStateException)) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    @RequiresApi(21)
    private static boolean D0(IllegalStateException illegalStateException) {
        return illegalStateException instanceof MediaCodec.CodecException;
    }

    @RequiresApi(21)
    private static boolean E0(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) illegalStateException).isRecoverable();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0049 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void G0(android.media.MediaCrypto r8, boolean r9) throws com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.DecoderInitializationException {
        /*
            r7 = this;
            java.util.ArrayDeque<com.google.android.exoplayer2.mediacodec.k> r0 = r7.M
            r1 = 0
            if (r0 != 0) goto L39
            java.util.List r0 = r7.m0(r9)     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L2d
            java.util.ArrayDeque r2 = new java.util.ArrayDeque     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L2d
            r2.<init>()     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L2d
            r7.M = r2     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L2d
            boolean r3 = r7.p     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L2d
            if (r3 == 0) goto L18
            r2.addAll(r0)     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L2d
            goto L2a
        L18:
            boolean r2 = r0.isEmpty()     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L2d
            if (r2 != 0) goto L2a
            java.util.ArrayDeque<com.google.android.exoplayer2.mediacodec.k> r2 = r7.M     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L2d
            r3 = 0
            java.lang.Object r0 = r0.get(r3)     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L2d
            com.google.android.exoplayer2.mediacodec.k r0 = (com.google.android.exoplayer2.mediacodec.k) r0     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L2d
            r2.add(r0)     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L2d
        L2a:
            r7.N = r1     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L2d
            goto L39
        L2d:
            r8 = move-exception
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException r0 = new com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException
            com.google.android.exoplayer2.v0 r1 = r7.y
            r2 = -49998(0xffffffffffff3cb2, float:NaN)
            r0.<init>(r1, r8, r9, r2)
            throw r0
        L39:
            java.util.ArrayDeque<com.google.android.exoplayer2.mediacodec.k> r0 = r7.M
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lb4
            java.util.ArrayDeque<com.google.android.exoplayer2.mediacodec.k> r0 = r7.M
            java.lang.Object r0 = r0.peekFirst()
            com.google.android.exoplayer2.mediacodec.k r0 = (com.google.android.exoplayer2.mediacodec.k) r0
        L49:
            com.google.android.exoplayer2.mediacodec.j r2 = r7.H
            if (r2 != 0) goto Lb1
            java.util.ArrayDeque<com.google.android.exoplayer2.mediacodec.k> r2 = r7.M
            java.lang.Object r2 = r2.peekFirst()
            com.google.android.exoplayer2.mediacodec.k r2 = (com.google.android.exoplayer2.mediacodec.k) r2
            boolean r3 = r7.h1(r2)
            if (r3 != 0) goto L5c
            return
        L5c:
            r7.A0(r2, r8)     // Catch: java.lang.Exception -> L60
            goto L49
        L60:
            r3 = move-exception
            java.lang.String r4 = "MediaCodecRenderer"
            if (r2 != r0) goto L73
            java.lang.String r3 = "Preferred decoder instantiation failed. Sleeping for 50ms then retrying."
            defpackage.yy1.i(r4, r3)     // Catch: java.lang.Exception -> L74
            r5 = 50
            java.lang.Thread.sleep(r5)     // Catch: java.lang.Exception -> L74
            r7.A0(r2, r8)     // Catch: java.lang.Exception -> L74
            goto L49
        L73:
            throw r3     // Catch: java.lang.Exception -> L74
        L74:
            r3 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Failed to initialize decoder: "
            r5.append(r6)
            r5.append(r2)
            java.lang.String r5 = r5.toString()
            defpackage.yy1.j(r4, r5, r3)
            java.util.ArrayDeque<com.google.android.exoplayer2.mediacodec.k> r4 = r7.M
            r4.removeFirst()
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException r4 = new com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException
            com.google.android.exoplayer2.v0 r5 = r7.y
            r4.<init>(r5, r3, r9, r2)
            r7.H0(r4)
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException r2 = r7.N
            if (r2 != 0) goto L9f
            r7.N = r4
            goto La5
        L9f:
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException r2 = com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.DecoderInitializationException.access$000(r2, r4)
            r7.N = r2
        La5:
            java.util.ArrayDeque<com.google.android.exoplayer2.mediacodec.k> r2 = r7.M
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto Lae
            goto L49
        Lae:
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException r8 = r7.N
            throw r8
        Lb1:
            r7.M = r1
            return
        Lb4:
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException r8 = new com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException
            com.google.android.exoplayer2.v0 r0 = r7.y
            r2 = -49999(0xffffffffffff3cb1, float:NaN)
            r8.<init>(r0, r1, r9, r2)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.G0(android.media.MediaCrypto, boolean):void");
    }

    private void P() throws ExoPlaybackException {
        mf.g(!this.F0);
        w11 w11VarA = A();
        this.t.g();
        do {
            this.t.g();
            int iM = M(w11VarA, this.t, 0);
            if (iM == -5) {
                K0(w11VarA);
                return;
            }
            if (iM != -4) {
                if (iM != -3) {
                    throw new IllegalStateException();
                }
                return;
            } else {
                if (this.t.l()) {
                    this.F0 = true;
                    return;
                }
                if (this.H0) {
                    v0 v0Var = (v0) mf.e(this.y);
                    this.z = v0Var;
                    L0(v0Var, null);
                    this.H0 = false;
                }
                this.t.r();
            }
        } while (this.u.v(this.t));
        this.u0 = true;
    }

    private boolean Q(long j, long j2) throws ExoPlaybackException {
        mf.g(!this.G0);
        if (this.u.A()) {
            f fVar = this.u;
            if (!R0(j, j2, null, fVar.f9360c, this.p0, 0, fVar.z(), this.u.x(), this.u.k(), this.u.l(), this.z)) {
                return false;
            }
            N0(this.u.y());
            this.u.g();
        }
        if (this.F0) {
            this.G0 = true;
            return false;
        }
        if (this.u0) {
            mf.g(this.u.v(this.t));
            this.u0 = false;
        }
        if (this.v0) {
            if (this.u.A()) {
                return true;
            }
            c0();
            this.v0 = false;
            F0();
            if (!this.t0) {
                return false;
            }
        }
        P();
        if (this.u.A()) {
            this.u.r();
        }
        return this.u.A() || this.F0 || this.v0;
    }

    @TargetApi(23)
    private void Q0() throws ExoPlaybackException {
        int i = this.z0;
        if (i == 1) {
            j0();
            return;
        }
        if (i == 2) {
            j0();
            n1();
        } else if (i == 3) {
            U0();
        } else {
            this.G0 = true;
            W0();
        }
    }

    private int S(String str) {
        int i = p54.f25124a;
        if (i <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
            String str2 = p54.d;
            if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                return 2;
            }
        }
        if (i >= 24) {
            return 0;
        }
        if (!"OMX.Nvidia.h264.decode".equals(str) && !"OMX.Nvidia.h264.decode.secure".equals(str)) {
            return 0;
        }
        String str3 = p54.f25125b;
        return ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) ? 1 : 0;
    }

    private void S0() {
        this.C0 = true;
        MediaFormat mediaFormatF = this.H.f();
        if (this.P != 0 && mediaFormatF.getInteger(com.bykv.vk.component.ttvideo.player.MediaFormat.KEY_WIDTH) == 32 && mediaFormatF.getInteger(com.bykv.vk.component.ttvideo.player.MediaFormat.KEY_HEIGHT) == 32) {
            this.Y = true;
            return;
        }
        if (this.W) {
            mediaFormatF.setInteger(com.bykv.vk.component.ttvideo.player.MediaFormat.KEY_CHANNEL_COUNT, 1);
        }
        this.J = mediaFormatF;
        this.K = true;
    }

    private static boolean T(String str, v0 v0Var) {
        return p54.f25124a < 21 && v0Var.n.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    private boolean T0(int i) throws ExoPlaybackException {
        w11 w11VarA = A();
        this.r.g();
        int iM = M(w11VarA, this.r, i | 4);
        if (iM == -5) {
            K0(w11VarA);
            return true;
        }
        if (iM != -4 || !this.r.l()) {
            return false;
        }
        this.F0 = true;
        Q0();
        return false;
    }

    private static boolean U(String str) {
        if (p54.f25124a < 21 && "OMX.SEC.mp3.dec".equals(str) && "samsung".equals(p54.f25126c)) {
            String str2 = p54.f25125b;
            if (str2.startsWith("baffin") || str2.startsWith("grand") || str2.startsWith("fortuna") || str2.startsWith("gprimelte") || str2.startsWith("j2y18lte") || str2.startsWith("ms01")) {
                return true;
            }
        }
        return false;
    }

    private void U0() throws ExoPlaybackException {
        V0();
        F0();
    }

    private static boolean V(String str) {
        int i = p54.f25124a;
        if (i > 23 || !"OMX.google.vorbis.decoder".equals(str)) {
            if (i <= 19) {
                String str2 = p54.f25125b;
                if (("hb2000".equals(str2) || "stvm8".equals(str2)) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str))) {
                }
            }
            return false;
        }
        return true;
    }

    private static boolean W(String str) {
        return p54.f25124a == 21 && "OMX.google.aac.decoder".equals(str);
    }

    private static boolean X(k kVar) {
        String str = kVar.f9554a;
        int i = p54.f25124a;
        return (i <= 25 && "OMX.rk.video_decoder.avc".equals(str)) || (i <= 17 && "OMX.allwinner.video.decoder.avc".equals(str)) || ((i <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str) || "OMX.bcm.vdec.avc.tunnel".equals(str) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str) || "OMX.bcm.vdec.hevc.tunnel".equals(str) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str))) || ("Amazon".equals(p54.f25126c) && "AFTS".equals(p54.d) && kVar.g));
    }

    private static boolean Y(String str) {
        int i = p54.f25124a;
        return i < 18 || (i == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (i == 19 && p54.d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
    }

    private static boolean Z(String str, v0 v0Var) {
        return p54.f25124a <= 18 && v0Var.y == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
    }

    private void Z0() {
        this.o0 = -1;
        this.s.f9360c = null;
    }

    private static boolean a0(String str) {
        return p54.f25124a == 29 && "c2.android.aac.decoder".equals(str);
    }

    private void a1() {
        this.p0 = -1;
        this.q0 = null;
    }

    private void b1(@Nullable DrmSession drmSession) {
        zl0.a(this.A, drmSession);
        this.A = drmSession;
    }

    private void c0() {
        this.v0 = false;
        this.u.g();
        this.t.g();
        this.u0 = false;
        this.t0 = false;
    }

    private void c1(b bVar) {
        this.L0 = bVar;
        long j = bVar.f9515c;
        if (j != -9223372036854775807L) {
            this.N0 = true;
            M0(j);
        }
    }

    private boolean d0() {
        if (this.A0) {
            this.y0 = 1;
            if (this.R || this.T) {
                this.z0 = 3;
                return false;
            }
            this.z0 = 1;
        }
        return true;
    }

    private void e0() throws ExoPlaybackException {
        if (!this.A0) {
            U0();
        } else {
            this.y0 = 1;
            this.z0 = 3;
        }
    }

    @TargetApi(23)
    private boolean f0() throws ExoPlaybackException {
        if (this.A0) {
            this.y0 = 1;
            if (this.R || this.T) {
                this.z0 = 3;
                return false;
            }
            this.z0 = 2;
        } else {
            n1();
        }
        return true;
    }

    private void f1(@Nullable DrmSession drmSession) {
        zl0.a(this.B, drmSession);
        this.B = drmSession;
    }

    private boolean g0(long j, long j2) throws ExoPlaybackException {
        boolean z;
        boolean zR0;
        j jVar;
        ByteBuffer byteBuffer;
        int i;
        MediaCodec.BufferInfo bufferInfo;
        int iL;
        if (!y0()) {
            if (this.U && this.B0) {
                try {
                    iL = this.H.l(this.w);
                } catch (IllegalStateException unused) {
                    Q0();
                    if (this.G0) {
                        V0();
                    }
                    return false;
                }
            } else {
                iL = this.H.l(this.w);
            }
            if (iL < 0) {
                if (iL == -2) {
                    S0();
                    return true;
                }
                if (this.Z && (this.F0 || this.y0 == 2)) {
                    Q0();
                }
                return false;
            }
            if (this.Y) {
                this.Y = false;
                this.H.m(iL, false);
                return true;
            }
            MediaCodec.BufferInfo bufferInfo2 = this.w;
            if (bufferInfo2.size == 0 && (bufferInfo2.flags & 4) != 0) {
                Q0();
                return false;
            }
            this.p0 = iL;
            ByteBuffer byteBufferN = this.H.n(iL);
            this.q0 = byteBufferN;
            if (byteBufferN != null) {
                byteBufferN.position(this.w.offset);
                ByteBuffer byteBuffer2 = this.q0;
                MediaCodec.BufferInfo bufferInfo3 = this.w;
                byteBuffer2.limit(bufferInfo3.offset + bufferInfo3.size);
            }
            if (this.V) {
                MediaCodec.BufferInfo bufferInfo4 = this.w;
                if (bufferInfo4.presentationTimeUs == 0 && (bufferInfo4.flags & 4) != 0) {
                    long j3 = this.D0;
                    if (j3 != -9223372036854775807L) {
                        bufferInfo4.presentationTimeUs = j3;
                    }
                }
            }
            this.r0 = B0(this.w.presentationTimeUs);
            long j4 = this.E0;
            long j5 = this.w.presentationTimeUs;
            this.s0 = j4 == j5;
            o1(j5);
        }
        if (this.U && this.B0) {
            try {
                jVar = this.H;
                byteBuffer = this.q0;
                i = this.p0;
                bufferInfo = this.w;
                z = false;
            } catch (IllegalStateException unused2) {
                z = false;
            }
            try {
                zR0 = R0(j, j2, jVar, byteBuffer, i, bufferInfo.flags, 1, bufferInfo.presentationTimeUs, this.r0, this.s0, this.z);
            } catch (IllegalStateException unused3) {
                Q0();
                if (this.G0) {
                    V0();
                }
                return z;
            }
        } else {
            z = false;
            j jVar2 = this.H;
            ByteBuffer byteBuffer3 = this.q0;
            int i2 = this.p0;
            MediaCodec.BufferInfo bufferInfo5 = this.w;
            zR0 = R0(j, j2, jVar2, byteBuffer3, i2, bufferInfo5.flags, 1, bufferInfo5.presentationTimeUs, this.r0, this.s0, this.z);
        }
        if (zR0) {
            N0(this.w.presentationTimeUs);
            boolean z2 = (this.w.flags & 4) != 0;
            a1();
            if (!z2) {
                return true;
            }
            Q0();
        }
        return z;
    }

    private boolean g1(long j) {
        return this.E == -9223372036854775807L || SystemClock.elapsedRealtime() - j < this.E;
    }

    private boolean h0(k kVar, v0 v0Var, @Nullable DrmSession drmSession, @Nullable DrmSession drmSession2) throws ExoPlaybackException {
        o21 o21VarT0;
        if (drmSession == drmSession2) {
            return false;
        }
        if (drmSession2 == null || drmSession == null || !drmSession2.c().equals(drmSession.c()) || p54.f25124a < 23) {
            return true;
        }
        UUID uuid = or.e;
        if (uuid.equals(drmSession.c()) || uuid.equals(drmSession2.c()) || (o21VarT0 = t0(drmSession2)) == null) {
            return true;
        }
        return !kVar.g && (o21VarT0.f24709c ? false : drmSession2.g(v0Var.l));
    }

    private boolean i0() throws ExoPlaybackException {
        int i;
        if (this.H == null || (i = this.y0) == 2 || this.F0) {
            return false;
        }
        if (i == 0 && i1()) {
            e0();
        }
        if (this.o0 < 0) {
            int iK = this.H.k();
            this.o0 = iK;
            if (iK < 0) {
                return false;
            }
            this.s.f9360c = this.H.d(iK);
            this.s.g();
        }
        if (this.y0 == 1) {
            if (!this.Z) {
                this.B0 = true;
                this.H.g(this.o0, 0, 0, 0L, 4);
                Z0();
            }
            this.y0 = 2;
            return false;
        }
        if (this.X) {
            this.X = false;
            ByteBuffer byteBuffer = this.s.f9360c;
            byte[] bArr = O0;
            byteBuffer.put(bArr);
            this.H.g(this.o0, 0, bArr.length, 0L, 0);
            Z0();
            this.A0 = true;
            return true;
        }
        if (this.x0 == 1) {
            for (int i2 = 0; i2 < this.I.n.size(); i2++) {
                this.s.f9360c.put(this.I.n.get(i2));
            }
            this.x0 = 2;
        }
        int iPosition = this.s.f9360c.position();
        w11 w11VarA = A();
        try {
            int iM = M(w11VarA, this.s, 0);
            if (g()) {
                this.E0 = this.D0;
            }
            if (iM == -3) {
                return false;
            }
            if (iM == -5) {
                if (this.x0 == 2) {
                    this.s.g();
                    this.x0 = 1;
                }
                K0(w11VarA);
                return true;
            }
            if (this.s.l()) {
                if (this.x0 == 2) {
                    this.s.g();
                    this.x0 = 1;
                }
                this.F0 = true;
                if (!this.A0) {
                    Q0();
                    return false;
                }
                try {
                    if (!this.Z) {
                        this.B0 = true;
                        this.H.g(this.o0, 0, 0, 0L, 4);
                        Z0();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e) {
                    throw x(e, this.y, p54.V(e.getErrorCode()));
                }
            }
            if (!this.A0 && !this.s.n()) {
                this.s.g();
                if (this.x0 == 2) {
                    this.x0 = 1;
                }
                return true;
            }
            boolean zS = this.s.s();
            if (zS) {
                this.s.f9359b.b(iPosition);
            }
            if (this.Q && !zS) {
                jd2.b(this.s.f9360c);
                if (this.s.f9360c.position() == 0) {
                    return true;
                }
                this.Q = false;
            }
            DecoderInputBuffer decoderInputBuffer = this.s;
            long jD = decoderInputBuffer.e;
            g gVar = this.k0;
            if (gVar != null) {
                jD = gVar.d(this.y, decoderInputBuffer);
                this.D0 = Math.max(this.D0, this.k0.b(this.y));
            }
            long j = jD;
            if (this.s.k()) {
                this.v.add(Long.valueOf(j));
            }
            if (this.H0) {
                if (this.x.isEmpty()) {
                    this.L0.d.a(j, this.y);
                } else {
                    this.x.peekLast().d.a(j, this.y);
                }
                this.H0 = false;
            }
            this.D0 = Math.max(this.D0, j);
            this.s.r();
            if (this.s.j()) {
                x0(this.s);
            }
            P0(this.s);
            try {
                if (zS) {
                    this.H.a(this.o0, 0, this.s.f9359b, j, 0);
                } else {
                    this.H.g(this.o0, 0, this.s.f9360c.limit(), j, 0);
                }
                Z0();
                this.A0 = true;
                this.x0 = 0;
                this.K0.f28328c++;
                return true;
            } catch (MediaCodec.CryptoException e2) {
                throw x(e2, this.y, p54.V(e2.getErrorCode()));
            }
        } catch (DecoderInputBuffer.InsufficientCapacityException e3) {
            H0(e3);
            T0(0);
            j0();
            return true;
        }
    }

    private void j0() {
        try {
            this.H.flush();
        } finally {
            X0();
        }
    }

    protected static boolean l1(v0 v0Var) {
        int i = v0Var.G;
        return i == 0 || i == 2;
    }

    private List<k> m0(boolean z) throws MediaCodecUtil.DecoderQueryException {
        List<k> listS0 = s0(this.o, this.y, z);
        if (listS0.isEmpty() && z) {
            listS0 = s0(this.o, this.y, false);
            if (!listS0.isEmpty()) {
                yy1.i("MediaCodecRenderer", "Drm session requires secure decoder for " + this.y.l + ", but no secure decoder available. Trying to proceed with " + listS0 + ".");
            }
        }
        return listS0;
    }

    private boolean m1(v0 v0Var) throws ExoPlaybackException {
        if (p54.f25124a >= 23 && this.H != null && this.z0 != 3 && getState() != 0) {
            float fQ0 = q0(this.G, v0Var, D());
            float f = this.L;
            if (f == fQ0) {
                return true;
            }
            if (fQ0 == -1.0f) {
                e0();
                return false;
            }
            if (f == -1.0f && fQ0 <= this.q) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fQ0);
            this.H.i(bundle);
            this.L = fQ0;
        }
        return true;
    }

    @RequiresApi(23)
    private void n1() throws ExoPlaybackException {
        try {
            this.C.setMediaDrmSession(t0(this.B).f24708b);
            b1(this.B);
            this.y0 = 0;
            this.z0 = 0;
        } catch (MediaCryptoException e) {
            throw x(e, this.y, 6006);
        }
    }

    @Nullable
    private o21 t0(DrmSession drmSession) throws ExoPlaybackException {
        s50 s50VarE = drmSession.e();
        if (s50VarE == null || (s50VarE instanceof o21)) {
            return (o21) s50VarE;
        }
        throw x(new IllegalArgumentException("Expecting FrameworkCryptoConfig but found: " + s50VarE), this.y, 6001);
    }

    private boolean y0() {
        return this.p0 >= 0;
    }

    private void z0(v0 v0Var) {
        c0();
        String str = v0Var.l;
        if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
            this.u.B(32);
        } else {
            this.u.B(1);
        }
        this.t0 = true;
    }

    @Override // com.google.android.exoplayer2.f
    protected void F() {
        this.y = null;
        c1(b.e);
        this.x.clear();
        l0();
    }

    protected final void F0() throws ExoPlaybackException {
        v0 v0Var;
        if (this.H != null || this.t0 || (v0Var = this.y) == null) {
            return;
        }
        if (this.B == null && j1(v0Var)) {
            z0(this.y);
            return;
        }
        b1(this.B);
        String str = this.y.l;
        DrmSession drmSession = this.A;
        if (drmSession != null) {
            if (this.C == null) {
                o21 o21VarT0 = t0(drmSession);
                if (o21VarT0 != null) {
                    try {
                        MediaCrypto mediaCrypto = new MediaCrypto(o21VarT0.f24707a, o21VarT0.f24708b);
                        this.C = mediaCrypto;
                        this.D = !o21VarT0.f24709c && mediaCrypto.requiresSecureDecoderComponent(str);
                    } catch (MediaCryptoException e) {
                        throw x(e, this.y, 6006);
                    }
                } else if (this.A.getError() == null) {
                    return;
                }
            }
            if (o21.d) {
                int state = this.A.getState();
                if (state == 1) {
                    DrmSession.DrmSessionException drmSessionException = (DrmSession.DrmSessionException) mf.e(this.A.getError());
                    throw x(drmSessionException, this.y, drmSessionException.errorCode);
                }
                if (state != 4) {
                    return;
                }
            }
        }
        try {
            G0(this.C, this.D);
        } catch (DecoderInitializationException e2) {
            throw x(e2, this.y, 4001);
        }
    }

    @Override // com.google.android.exoplayer2.f
    protected void G(boolean z, boolean z2) throws ExoPlaybackException {
        this.K0 = new y90();
    }

    @Override // com.google.android.exoplayer2.f
    protected void H(long j, boolean z) throws ExoPlaybackException {
        this.F0 = false;
        this.G0 = false;
        this.I0 = false;
        if (this.t0) {
            this.u.g();
            this.t.g();
            this.u0 = false;
        } else {
            k0();
        }
        if (this.L0.d.l() > 0) {
            this.H0 = true;
        }
        this.L0.d.c();
        this.x.clear();
    }

    protected abstract void H0(Exception exc);

    @Override // com.google.android.exoplayer2.f
    protected void I() {
        try {
            c0();
            V0();
        } finally {
            f1(null);
        }
    }

    protected abstract void I0(String str, j.a aVar, long j, long j2);

    @Override // com.google.android.exoplayer2.f
    protected void J() {
    }

    protected abstract void J0(String str);

    @Override // com.google.android.exoplayer2.f
    protected void K() {
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00cf  */
    @androidx.annotation.Nullable
    @androidx.annotation.CallSuper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected defpackage.ea0 K0(defpackage.w11 r12) throws com.google.android.exoplayer2.ExoPlaybackException {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.K0(w11):ea0");
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
    
        if (r1 >= r17.D0) goto L12;
     */
    @Override // com.google.android.exoplayer2.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void L(com.google.android.exoplayer2.v0[] r18, long r19, long r21) throws com.google.android.exoplayer2.ExoPlaybackException {
        /*
            r17 = this;
            r0 = r17
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$b r1 = r0.L0
            long r1 = r1.f9515c
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L36
            java.util.ArrayDeque<com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$b> r1 = r0.x
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L24
            long r1 = r0.M0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L24
            long r3 = r0.D0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 < 0) goto L24
            goto L36
        L24:
            java.util.ArrayDeque<com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$b> r1 = r0.x
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$b r9 = new com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$b
            long r3 = r0.D0
            r2 = r9
            r5 = r19
            r7 = r21
            r2.<init>(r3, r5, r7)
            r1.add(r9)
            goto L48
        L36:
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$b r1 = new com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$b
            r11 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r10 = r1
            r13 = r19
            r15 = r21
            r10.<init>(r11, r13, r15)
            r0.c1(r1)
        L48:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.L(com.google.android.exoplayer2.v0[], long, long):void");
    }

    protected abstract void L0(v0 v0Var, @Nullable MediaFormat mediaFormat) throws ExoPlaybackException;

    protected void M0(long j) {
    }

    @CallSuper
    protected void N0(long j) {
        this.M0 = j;
        if (this.x.isEmpty() || j < this.x.peek().f9513a) {
            return;
        }
        c1(this.x.poll());
        O0();
    }

    protected void O0() {
    }

    protected abstract void P0(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException;

    protected abstract ea0 R(k kVar, v0 v0Var, v0 v0Var2);

    protected abstract boolean R0(long j, long j2, @Nullable j jVar, @Nullable ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, v0 v0Var) throws ExoPlaybackException;

    /* JADX WARN: Multi-variable type inference failed */
    protected void V0() {
        try {
            j jVar = this.H;
            if (jVar != null) {
                jVar.release();
                this.K0.f28327b++;
                J0(this.O.f9554a);
            }
            this.H = null;
            try {
                MediaCrypto mediaCrypto = this.C;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th) {
            this.H = null;
            try {
                MediaCrypto mediaCrypto2 = this.C;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
            }
        }
    }

    protected void W0() throws ExoPlaybackException {
    }

    @CallSuper
    protected void X0() {
        Z0();
        a1();
        this.n0 = -9223372036854775807L;
        this.B0 = false;
        this.A0 = false;
        this.X = false;
        this.Y = false;
        this.r0 = false;
        this.s0 = false;
        this.v.clear();
        this.D0 = -9223372036854775807L;
        this.E0 = -9223372036854775807L;
        this.M0 = -9223372036854775807L;
        g gVar = this.k0;
        if (gVar != null) {
            gVar.c();
        }
        this.y0 = 0;
        this.z0 = 0;
        this.x0 = this.w0 ? 1 : 0;
    }

    @CallSuper
    protected void Y0() {
        X0();
        this.J0 = null;
        this.k0 = null;
        this.M = null;
        this.O = null;
        this.I = null;
        this.J = null;
        this.K = false;
        this.C0 = false;
        this.L = -1.0f;
        this.P = 0;
        this.Q = false;
        this.R = false;
        this.S = false;
        this.T = false;
        this.U = false;
        this.V = false;
        this.W = false;
        this.Z = false;
        this.w0 = false;
        this.x0 = 0;
        this.D = false;
    }

    @Override // defpackage.x53
    public final int a(v0 v0Var) throws ExoPlaybackException {
        try {
            return k1(this.o, v0Var);
        } catch (MediaCodecUtil.DecoderQueryException e) {
            throw x(e, v0Var, 4002);
        }
    }

    protected MediaCodecDecoderException b0(Throwable th, @Nullable k kVar) {
        return new MediaCodecDecoderException(th, kVar);
    }

    @Override // com.google.android.exoplayer2.c2
    public boolean c() {
        return this.G0;
    }

    protected final void d1() {
        this.I0 = true;
    }

    protected final void e1(ExoPlaybackException exoPlaybackException) {
        this.J0 = exoPlaybackException;
    }

    protected boolean h1(k kVar) {
        return true;
    }

    protected boolean i1() {
        return false;
    }

    @Override // com.google.android.exoplayer2.c2
    public boolean isReady() {
        return this.y != null && (E() || y0() || (this.n0 != -9223372036854775807L && SystemClock.elapsedRealtime() < this.n0));
    }

    protected boolean j1(v0 v0Var) {
        return false;
    }

    protected final boolean k0() throws ExoPlaybackException {
        boolean zL0 = l0();
        if (zL0) {
            F0();
        }
        return zL0;
    }

    protected abstract int k1(l lVar, v0 v0Var) throws MediaCodecUtil.DecoderQueryException;

    protected boolean l0() {
        if (this.H == null) {
            return false;
        }
        int i = this.z0;
        if (i == 3 || this.R || ((this.S && !this.C0) || (this.T && this.B0))) {
            V0();
            return true;
        }
        if (i == 2) {
            int i2 = p54.f25124a;
            mf.g(i2 >= 23);
            if (i2 >= 23) {
                try {
                    n1();
                } catch (ExoPlaybackException e) {
                    yy1.j("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
                    V0();
                    return true;
                }
            }
        }
        j0();
        return false;
    }

    @Nullable
    protected final j n0() {
        return this.H;
    }

    @Nullable
    protected final k o0() {
        return this.O;
    }

    protected final void o1(long j) throws ExoPlaybackException {
        boolean z;
        v0 v0VarJ = this.L0.d.j(j);
        if (v0VarJ == null && this.N0 && this.J != null) {
            v0VarJ = this.L0.d.i();
        }
        if (v0VarJ != null) {
            this.z = v0VarJ;
            z = true;
        } else {
            z = false;
        }
        if (z || (this.K && this.z != null)) {
            L0(this.z, this.J);
            this.K = false;
            this.N0 = false;
        }
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.c2
    public void p(float f, float f2) throws ExoPlaybackException {
        this.F = f;
        this.G = f2;
        m1(this.I);
    }

    protected boolean p0() {
        return false;
    }

    protected abstract float q0(float f, v0 v0Var, v0[] v0VarArr);

    @Override // com.google.android.exoplayer2.f, defpackage.x53
    public final int r() {
        return 8;
    }

    @Nullable
    protected final MediaFormat r0() {
        return this.J;
    }

    @Override // com.google.android.exoplayer2.c2
    public void s(long j, long j2) throws ExoPlaybackException {
        boolean z = false;
        if (this.I0) {
            this.I0 = false;
            Q0();
        }
        ExoPlaybackException exoPlaybackException = this.J0;
        if (exoPlaybackException != null) {
            this.J0 = null;
            throw exoPlaybackException;
        }
        try {
            if (this.G0) {
                W0();
                return;
            }
            if (this.y != null || T0(2)) {
                F0();
                if (this.t0) {
                    ny3.a("bypassRender");
                    while (Q(j, j2)) {
                    }
                    ny3.c();
                } else if (this.H != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    ny3.a("drainAndFeed");
                    while (g0(j, j2) && g1(jElapsedRealtime)) {
                    }
                    while (i0() && g1(jElapsedRealtime)) {
                    }
                    ny3.c();
                } else {
                    this.K0.d += O(j);
                    T0(1);
                }
                this.K0.c();
            }
        } catch (IllegalStateException e) {
            if (!C0(e)) {
                throw e;
            }
            H0(e);
            if (p54.f25124a >= 21 && E0(e)) {
                z = true;
            }
            if (z) {
                V0();
            }
            throw y(b0(e, o0()), this.y, z, 4003);
        }
    }

    protected abstract List<k> s0(l lVar, v0 v0Var, boolean z) throws MediaCodecUtil.DecoderQueryException;

    protected abstract j.a u0(k kVar, v0 v0Var, @Nullable MediaCrypto mediaCrypto, float f);

    protected final long v0() {
        return this.L0.f9515c;
    }

    protected float w0() {
        return this.F;
    }

    protected void x0(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
    }

    public static class DecoderInitializationException extends Exception {
        private static final int CUSTOM_ERROR_CODE_BASE = -50000;
        private static final int DECODER_QUERY_ERROR = -49998;
        private static final int NO_SUITABLE_DECODER_ERROR = -49999;

        @Nullable
        public final k codecInfo;

        @Nullable
        public final String diagnosticInfo;

        @Nullable
        public final DecoderInitializationException fallbackDecoderInitializationException;
        public final String mimeType;
        public final boolean secureDecoderRequired;

        public DecoderInitializationException(v0 v0Var, @Nullable Throwable th, boolean z, int i) {
            this("Decoder init failed: [" + i + "], " + v0Var, th, v0Var.l, z, null, buildCustomDiagnosticInfo(i), null);
        }

        private static String buildCustomDiagnosticInfo(int i) {
            return "com.google.android.exoplayer2.mediacodec.MediaCodecRenderer_" + (i < 0 ? "neg_" : "") + Math.abs(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @CheckResult
        public DecoderInitializationException copyWithFallbackException(DecoderInitializationException decoderInitializationException) {
            return new DecoderInitializationException(getMessage(), getCause(), this.mimeType, this.secureDecoderRequired, this.codecInfo, this.diagnosticInfo, decoderInitializationException);
        }

        @Nullable
        @RequiresApi(21)
        private static String getDiagnosticInfoV21(@Nullable Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }

        public DecoderInitializationException(v0 v0Var, @Nullable Throwable th, boolean z, k kVar) {
            this("Decoder init failed: " + kVar.f9554a + ", " + v0Var, th, v0Var.l, z, kVar, p54.f25124a >= 21 ? getDiagnosticInfoV21(th) : null, null);
        }

        private DecoderInitializationException(String str, @Nullable Throwable th, String str2, boolean z, @Nullable k kVar, @Nullable String str3, @Nullable DecoderInitializationException decoderInitializationException) {
            super(str, th);
            this.mimeType = str2;
            this.secureDecoderRequired = z;
            this.codecInfo = kVar;
            this.diagnosticInfo = str3;
            this.fallbackDecoderInitializationException = decoderInitializationException;
        }
    }
}
