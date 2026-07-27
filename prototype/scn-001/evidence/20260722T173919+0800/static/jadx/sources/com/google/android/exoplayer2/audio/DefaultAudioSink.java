package com.google.android.exoplayer2.audio;

import android.annotation.SuppressLint;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.DoNotInline;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bykv.vk.component.ttvideo.player.C;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.audio.DefaultAudioSink;
import com.google.android.exoplayer2.audio.d;
import com.google.android.exoplayer2.audio.g;
import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.x1;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.d20;
import defpackage.dh;
import defpackage.di;
import defpackage.eb2;
import defpackage.gj;
import defpackage.mf;
import defpackage.mm0;
import defpackage.nc2;
import defpackage.nh;
import defpackage.p54;
import defpackage.px;
import defpackage.qx2;
import defpackage.to2;
import defpackage.u0;
import defpackage.x10;
import defpackage.y0;
import defpackage.yy1;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class DefaultAudioSink implements AudioSink {
    public static boolean e0 = false;
    private static final Object f0 = new Object();

    @Nullable
    @GuardedBy("releaseExecutorLock")
    private static ExecutorService g0;

    @GuardedBy("releaseExecutorLock")
    private static int h0;

    @Nullable
    private ByteBuffer A;
    private int B;
    private long C;
    private long D;
    private long E;
    private long F;
    private int G;
    private boolean H;
    private boolean I;
    private long J;
    private float K;
    private AudioProcessor[] L;
    private ByteBuffer[] M;

    @Nullable
    private ByteBuffer N;
    private int O;

    @Nullable
    private ByteBuffer P;
    private byte[] Q;
    private int R;
    private int S;
    private boolean T;
    private boolean U;
    private boolean V;
    private boolean W;
    private int X;
    private gj Y;

    @Nullable
    private d Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dh f9275a;
    private boolean a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final nh f9276b;
    private long b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f9277c;
    private boolean c0;
    private final com.google.android.exoplayer2.audio.f d;
    private boolean d0;
    private final n e;
    private final AudioProcessor[] f;
    private final AudioProcessor[] g;
    private final d20 h;
    private final com.google.android.exoplayer2.audio.d i;
    private final ArrayDeque<i> j;
    private final boolean k;
    private final int l;
    private l m;
    private final j<AudioSink.InitializationException> n;
    private final j<AudioSink.WriteException> o;
    private final e p;

    @Nullable
    private final k.a q;

    @Nullable
    private qx2 r;

    @Nullable
    private AudioSink.a s;

    @Nullable
    private g t;
    private g u;

    @Nullable
    private AudioTrack v;
    private com.google.android.exoplayer2.audio.a w;

    @Nullable
    private i x;
    private i y;
    private x1 z;

    public static final class InvalidAudioTrackTimestampException extends RuntimeException {
        private InvalidAudioTrackTimestampException(String str) {
            super(str);
        }
    }

    @RequiresApi(23)
    private static final class b {
        @DoNotInline
        public static void a(AudioTrack audioTrack, @Nullable d dVar) {
            audioTrack.setPreferredDevice(dVar == null ? null : dVar.f9278a);
        }
    }

    @RequiresApi(31)
    private static final class c {
        @DoNotInline
        public static void a(AudioTrack audioTrack, qx2 qx2Var) {
            LogSessionId logSessionIdA = qx2Var.a();
            if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            audioTrack.setLogSessionId(logSessionIdA);
        }
    }

    @RequiresApi(23)
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AudioDeviceInfo f9278a;

        public d(AudioDeviceInfo audioDeviceInfo) {
            this.f9278a = audioDeviceInfo;
        }
    }

    public interface e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f9279a = new g.a().g();

        int a(int i, int i2, int i3, int i4, int i5, int i6, double d);
    }

    public static final class f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private nh f9281b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f9282c;
        private boolean d;

        @Nullable
        k.a g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private dh f9280a = dh.f20166c;
        private int e = 0;
        e f = e.f9279a;

        public DefaultAudioSink f() {
            if (this.f9281b == null) {
                this.f9281b = new h(new AudioProcessor[0]);
            }
            return new DefaultAudioSink(this);
        }

        @CanIgnoreReturnValue
        public f g(dh dhVar) {
            mf.e(dhVar);
            this.f9280a = dhVar;
            return this;
        }

        @CanIgnoreReturnValue
        public f h(boolean z) {
            this.d = z;
            return this;
        }

        @CanIgnoreReturnValue
        public f i(boolean z) {
            this.f9282c = z;
            return this;
        }

        @CanIgnoreReturnValue
        public f j(int i) {
            this.e = i;
            return this;
        }
    }

    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final v0 f9283a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f9284b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f9285c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final AudioProcessor[] i;

        public g(v0 v0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, AudioProcessor[] audioProcessorArr) {
            this.f9283a = v0Var;
            this.f9284b = i;
            this.f9285c = i2;
            this.d = i3;
            this.e = i4;
            this.f = i5;
            this.g = i6;
            this.h = i7;
            this.i = audioProcessorArr;
        }

        private AudioTrack d(boolean z, com.google.android.exoplayer2.audio.a aVar, int i) {
            int i2 = p54.f25124a;
            return i2 >= 29 ? f(z, aVar, i) : i2 >= 21 ? e(z, aVar, i) : g(aVar, i);
        }

        @RequiresApi(21)
        private AudioTrack e(boolean z, com.google.android.exoplayer2.audio.a aVar, int i) {
            return new AudioTrack(i(aVar, z), DefaultAudioSink.K(this.e, this.f, this.g), this.h, 1, i);
        }

        @RequiresApi(29)
        private AudioTrack f(boolean z, com.google.android.exoplayer2.audio.a aVar, int i) {
            return new AudioTrack.Builder().setAudioAttributes(i(aVar, z)).setAudioFormat(DefaultAudioSink.K(this.e, this.f, this.g)).setTransferMode(1).setBufferSizeInBytes(this.h).setSessionId(i).setOffloadedPlayback(this.f9285c == 1).build();
        }

        private AudioTrack g(com.google.android.exoplayer2.audio.a aVar, int i) {
            int iG0 = p54.g0(aVar.f9303c);
            return i == 0 ? new AudioTrack(iG0, this.e, this.f, this.g, this.h, 1) : new AudioTrack(iG0, this.e, this.f, this.g, this.h, 1, i);
        }

        @RequiresApi(21)
        private static AudioAttributes i(com.google.android.exoplayer2.audio.a aVar, boolean z) {
            return z ? j() : aVar.b().f9304a;
        }

        @RequiresApi(21)
        private static AudioAttributes j() {
            return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        }

        public AudioTrack a(boolean z, com.google.android.exoplayer2.audio.a aVar, int i) throws AudioSink.InitializationException {
            try {
                AudioTrack audioTrackD = d(z, aVar, i);
                int state = audioTrackD.getState();
                if (state == 1) {
                    return audioTrackD;
                }
                try {
                    audioTrackD.release();
                } catch (Exception unused) {
                }
                throw new AudioSink.InitializationException(state, this.e, this.f, this.h, this.f9283a, l(), null);
            } catch (IllegalArgumentException | UnsupportedOperationException e) {
                throw new AudioSink.InitializationException(0, this.e, this.f, this.h, this.f9283a, l(), e);
            }
        }

        public boolean b(g gVar) {
            return gVar.f9285c == this.f9285c && gVar.g == this.g && gVar.e == this.e && gVar.f == this.f && gVar.d == this.d;
        }

        public g c(int i) {
            return new g(this.f9283a, this.f9284b, this.f9285c, this.d, this.e, this.f, this.g, i, this.i);
        }

        public long h(long j) {
            return (j * C.MICROS_PER_SECOND) / ((long) this.e);
        }

        public long k(long j) {
            return (j * C.MICROS_PER_SECOND) / ((long) this.f9283a.z);
        }

        public boolean l() {
            return this.f9285c == 1;
        }
    }

    public static class h implements nh {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AudioProcessor[] f9286a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.android.exoplayer2.audio.k f9287b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final m f9288c;

        public h(AudioProcessor... audioProcessorArr) {
            this(audioProcessorArr, new com.google.android.exoplayer2.audio.k(), new m());
        }

        @Override // defpackage.nh
        public long a(long j) {
            return this.f9288c.f(j);
        }

        @Override // defpackage.nh
        public AudioProcessor[] b() {
            return this.f9286a;
        }

        @Override // defpackage.nh
        public x1 c(x1 x1Var) {
            this.f9288c.h(x1Var.f10256a);
            this.f9288c.g(x1Var.f10257b);
            return x1Var;
        }

        @Override // defpackage.nh
        public long d() {
            return this.f9287b.o();
        }

        @Override // defpackage.nh
        public boolean e(boolean z) {
            this.f9287b.u(z);
            return z;
        }

        public h(AudioProcessor[] audioProcessorArr, com.google.android.exoplayer2.audio.k kVar, m mVar) {
            AudioProcessor[] audioProcessorArr2 = new AudioProcessor[audioProcessorArr.length + 2];
            this.f9286a = audioProcessorArr2;
            System.arraycopy(audioProcessorArr, 0, audioProcessorArr2, 0, audioProcessorArr.length);
            this.f9287b = kVar;
            this.f9288c = mVar;
            audioProcessorArr2[audioProcessorArr.length] = kVar;
            audioProcessorArr2[audioProcessorArr.length + 1] = mVar;
        }
    }

    private static final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final x1 f9289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f9290b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f9291c;
        public final long d;

        private i(x1 x1Var, boolean z, long j, long j2) {
            this.f9289a = x1Var;
            this.f9290b = z;
            this.f9291c = j;
            this.d = j2;
        }
    }

    private static final class j<T extends Exception> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f9292a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private T f9293b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f9294c;

        public j(long j) {
            this.f9292a = j;
        }

        public void a() {
            this.f9293b = null;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: T extends java.lang.Exception */
        public void b(T t) throws Exception {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f9293b == null) {
                this.f9293b = t;
                this.f9294c = this.f9292a + jElapsedRealtime;
            }
            if (jElapsedRealtime >= this.f9294c) {
                T t2 = this.f9293b;
                if (t2 != t) {
                    t2.addSuppressed(t);
                }
                T t3 = this.f9293b;
                a();
                throw t3;
            }
        }
    }

    private final class k implements d.a {
        private k() {
        }

        @Override // com.google.android.exoplayer2.audio.d.a
        public void b(long j) {
            if (DefaultAudioSink.this.s != null) {
                DefaultAudioSink.this.s.b(j);
            }
        }

        @Override // com.google.android.exoplayer2.audio.d.a
        public void onInvalidLatency(long j) {
            yy1.i("DefaultAudioSink", "Ignoring impossibly large audio latency: " + j);
        }

        @Override // com.google.android.exoplayer2.audio.d.a
        public void onPositionFramesMismatch(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + DefaultAudioSink.this.R() + ", " + DefaultAudioSink.this.S();
            if (DefaultAudioSink.e0) {
                throw new InvalidAudioTrackTimestampException(str);
            }
            yy1.i("DefaultAudioSink", str);
        }

        @Override // com.google.android.exoplayer2.audio.d.a
        public void onSystemTimeUsMismatch(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + DefaultAudioSink.this.R() + ", " + DefaultAudioSink.this.S();
            if (DefaultAudioSink.e0) {
                throw new InvalidAudioTrackTimestampException(str);
            }
            yy1.i("DefaultAudioSink", str);
        }

        @Override // com.google.android.exoplayer2.audio.d.a
        public void onUnderrun(int i, long j) {
            if (DefaultAudioSink.this.s != null) {
                DefaultAudioSink.this.s.d(i, j, SystemClock.elapsedRealtime() - DefaultAudioSink.this.b0);
            }
        }
    }

    @RequiresApi(29)
    private final class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f9296a = new Handler(Looper.myLooper());

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AudioTrack.StreamEventCallback f9297b;

        class a extends AudioTrack.StreamEventCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ DefaultAudioSink f9299a;

            a(DefaultAudioSink defaultAudioSink) {
                this.f9299a = defaultAudioSink;
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public void onDataRequest(AudioTrack audioTrack, int i) {
                if (audioTrack.equals(DefaultAudioSink.this.v) && DefaultAudioSink.this.s != null && DefaultAudioSink.this.V) {
                    DefaultAudioSink.this.s.f();
                }
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public void onTearDown(AudioTrack audioTrack) {
                if (audioTrack.equals(DefaultAudioSink.this.v) && DefaultAudioSink.this.s != null && DefaultAudioSink.this.V) {
                    DefaultAudioSink.this.s.f();
                }
            }
        }

        public l() {
            this.f9297b = new a(DefaultAudioSink.this);
        }

        public void a(AudioTrack audioTrack) {
            Handler handler = this.f9296a;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new x10(handler), this.f9297b);
        }

        public void b(AudioTrack audioTrack) {
            audioTrack.unregisterStreamEventCallback(this.f9297b);
            this.f9296a.removeCallbacksAndMessages(null);
        }
    }

    private void D(long j2) {
        x1 x1VarC = k0() ? this.f9276b.c(L()) : x1.d;
        boolean zE = k0() ? this.f9276b.e(Q()) : false;
        this.j.add(new i(x1VarC, zE, Math.max(0L, j2), this.u.h(S())));
        j0();
        AudioSink.a aVar = this.s;
        if (aVar != null) {
            aVar.onSkipSilenceEnabledChanged(zE);
        }
    }

    private long E(long j2) {
        while (!this.j.isEmpty() && j2 >= this.j.getFirst().d) {
            this.y = this.j.remove();
        }
        i iVar = this.y;
        long j3 = j2 - iVar.d;
        if (iVar.f9289a.equals(x1.d)) {
            return this.y.f9291c + j3;
        }
        if (this.j.isEmpty()) {
            return this.y.f9291c + this.f9276b.a(j3);
        }
        i first = this.j.getFirst();
        return first.f9291c - p54.a0(first.d - j2, this.y.f9289a.f10256a);
    }

    private long F(long j2) {
        return j2 + this.u.h(this.f9276b.d());
    }

    private AudioTrack G(g gVar) throws AudioSink.InitializationException {
        try {
            AudioTrack audioTrackA = gVar.a(this.a0, this.w, this.X);
            k.a aVar = this.q;
            if (aVar != null) {
                aVar.y(W(audioTrackA));
            }
            return audioTrackA;
        } catch (AudioSink.InitializationException e2) {
            AudioSink.a aVar2 = this.s;
            if (aVar2 != null) {
                aVar2.a(e2);
            }
            throw e2;
        }
    }

    private AudioTrack H() throws AudioSink.InitializationException {
        try {
            return G((g) mf.e(this.u));
        } catch (AudioSink.InitializationException e2) {
            g gVar = this.u;
            if (gVar.h > 1000000) {
                g gVarC = gVar.c(1000000);
                try {
                    AudioTrack audioTrackG = G(gVarC);
                    this.u = gVarC;
                    return audioTrackG;
                } catch (AudioSink.InitializationException e3) {
                    e2.addSuppressed(e3);
                    Y();
                    throw e2;
                }
            }
            Y();
            throw e2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0029 -> B:5:0x0009). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean I() throws java.lang.Exception {
        /*
            r9 = this;
            int r0 = r9.S
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 != r3) goto Lb
            r9.S = r2
        L9:
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            int r4 = r9.S
            com.google.android.exoplayer2.audio.AudioProcessor[] r5 = r9.L
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L2f
            r4 = r5[r4]
            if (r0 == 0) goto L1f
            r4.e()
        L1f:
            r9.a0(r7)
            boolean r0 = r4.c()
            if (r0 != 0) goto L29
            return r2
        L29:
            int r0 = r9.S
            int r0 = r0 + r1
            r9.S = r0
            goto L9
        L2f:
            java.nio.ByteBuffer r0 = r9.P
            if (r0 == 0) goto L3b
            r9.n0(r0, r7)
            java.nio.ByteBuffer r0 = r9.P
            if (r0 == 0) goto L3b
            return r2
        L3b:
            r9.S = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.DefaultAudioSink.I():boolean");
    }

    private void J() {
        int i2 = 0;
        while (true) {
            AudioProcessor[] audioProcessorArr = this.L;
            if (i2 >= audioProcessorArr.length) {
                return;
            }
            AudioProcessor audioProcessor = audioProcessorArr[i2];
            audioProcessor.flush();
            this.M[i2] = audioProcessor.a();
            i2++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresApi(21)
    public static AudioFormat K(int i2, int i3, int i4) {
        return new AudioFormat.Builder().setSampleRate(i2).setChannelMask(i3).setEncoding(i4).build();
    }

    private x1 L() {
        return O().f9289a;
    }

    private static int M(int i2, int i3, int i4) {
        int minBufferSize = AudioTrack.getMinBufferSize(i2, i3, i4);
        mf.g(minBufferSize != -2);
        return minBufferSize;
    }

    private static int N(int i2, ByteBuffer byteBuffer) {
        switch (i2) {
            case 5:
            case 6:
            case 18:
                return u0.e(byteBuffer);
            case 7:
            case 8:
                return mm0.e(byteBuffer);
            case 9:
                int iM = nc2.m(p54.I(byteBuffer, byteBuffer.position()));
                if (iM != -1) {
                    return iM;
                }
                throw new IllegalArgumentException();
            case 10:
                return 1024;
            case 11:
            case 12:
                return 2048;
            case 13:
            case 19:
            default:
                throw new IllegalStateException("Unexpected audio encoding: " + i2);
            case 14:
                int iB = u0.b(byteBuffer);
                if (iB == -1) {
                    return 0;
                }
                return u0.i(byteBuffer, iB) * 16;
            case 15:
                return 512;
            case 16:
                return 1024;
            case 17:
                return y0.c(byteBuffer);
            case 20:
                return to2.g(byteBuffer);
        }
    }

    private i O() {
        i iVar = this.x;
        return iVar != null ? iVar : !this.j.isEmpty() ? this.j.getLast() : this.y;
    }

    @RequiresApi(29)
    @SuppressLint({"InlinedApi"})
    private int P(AudioFormat audioFormat, AudioAttributes audioAttributes) {
        int i2 = p54.f25124a;
        if (i2 >= 31) {
            return AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
        }
        if (AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes)) {
            return (i2 == 30 && p54.d.startsWith("Pixel")) ? 2 : 1;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long R() {
        g gVar = this.u;
        return gVar.f9285c == 0 ? this.C / ((long) gVar.f9284b) : this.D;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long S() {
        g gVar = this.u;
        return gVar.f9285c == 0 ? this.E / ((long) gVar.d) : this.F;
    }

    private boolean T() throws AudioSink.InitializationException {
        qx2 qx2Var;
        if (!this.h.d()) {
            return false;
        }
        AudioTrack audioTrackH = H();
        this.v = audioTrackH;
        if (W(audioTrackH)) {
            b0(this.v);
            if (this.l != 3) {
                AudioTrack audioTrack = this.v;
                v0 v0Var = this.u.f9283a;
                audioTrack.setOffloadDelayPadding(v0Var.B, v0Var.C);
            }
        }
        int i2 = p54.f25124a;
        if (i2 >= 31 && (qx2Var = this.r) != null) {
            c.a(this.v, qx2Var);
        }
        this.X = this.v.getAudioSessionId();
        com.google.android.exoplayer2.audio.d dVar = this.i;
        AudioTrack audioTrack2 = this.v;
        g gVar = this.u;
        dVar.s(audioTrack2, gVar.f9285c == 2, gVar.g, gVar.d, gVar.h);
        g0();
        int i3 = this.Y.f21582a;
        if (i3 != 0) {
            this.v.attachAuxEffect(i3);
            this.v.setAuxEffectSendLevel(this.Y.f21583b);
        }
        d dVar2 = this.Z;
        if (dVar2 != null && i2 >= 23) {
            b.a(this.v, dVar2);
        }
        this.I = true;
        return true;
    }

    private static boolean U(int i2) {
        return (p54.f25124a >= 24 && i2 == -6) || i2 == -32;
    }

    private boolean V() {
        return this.v != null;
    }

    private static boolean W(AudioTrack audioTrack) {
        return p54.f25124a >= 29 && audioTrack.isOffloadedPlayback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void X(AudioTrack audioTrack, d20 d20Var) {
        try {
            audioTrack.flush();
            audioTrack.release();
            d20Var.e();
            synchronized (f0) {
                int i2 = h0 - 1;
                h0 = i2;
                if (i2 == 0) {
                    g0.shutdown();
                    g0 = null;
                }
            }
        } catch (Throwable th) {
            d20Var.e();
            synchronized (f0) {
                int i3 = h0 - 1;
                h0 = i3;
                if (i3 == 0) {
                    g0.shutdown();
                    g0 = null;
                }
                throw th;
            }
        }
    }

    private void Y() {
        if (this.u.l()) {
            this.c0 = true;
        }
    }

    private void Z() {
        if (this.U) {
            return;
        }
        this.U = true;
        this.i.g(S());
        this.v.stop();
        this.B = 0;
    }

    private void a0(long j2) throws Exception {
        ByteBuffer byteBuffer;
        int length = this.L.length;
        int i2 = length;
        while (i2 >= 0) {
            if (i2 > 0) {
                byteBuffer = this.M[i2 - 1];
            } else {
                byteBuffer = this.N;
                if (byteBuffer == null) {
                    byteBuffer = AudioProcessor.f9271a;
                }
            }
            if (i2 == length) {
                n0(byteBuffer, j2);
            } else {
                AudioProcessor audioProcessor = this.L[i2];
                if (i2 > this.S) {
                    audioProcessor.b(byteBuffer);
                }
                ByteBuffer byteBufferA = audioProcessor.a();
                this.M[i2] = byteBufferA;
                if (byteBufferA.hasRemaining()) {
                    i2++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            } else {
                i2--;
            }
        }
    }

    @RequiresApi(29)
    private void b0(AudioTrack audioTrack) {
        if (this.m == null) {
            this.m = new l();
        }
        this.m.a(audioTrack);
    }

    private static void c0(final AudioTrack audioTrack, final d20 d20Var) {
        d20Var.c();
        synchronized (f0) {
            if (g0 == null) {
                g0 = p54.F0("ExoPlayer:AudioTrackReleaseThread");
            }
            h0++;
            g0.execute(new Runnable() { // from class: fd0
                @Override // java.lang.Runnable
                public final void run() {
                    DefaultAudioSink.X(audioTrack, d20Var);
                }
            });
        }
    }

    private void d0() {
        this.C = 0L;
        this.D = 0L;
        this.E = 0L;
        this.F = 0L;
        this.d0 = false;
        this.G = 0;
        this.y = new i(L(), Q(), 0L, 0L);
        this.J = 0L;
        this.x = null;
        this.j.clear();
        this.N = null;
        this.O = 0;
        this.P = null;
        this.U = false;
        this.T = false;
        this.S = -1;
        this.A = null;
        this.B = 0;
        this.e.m();
        J();
    }

    private void e0(x1 x1Var, boolean z) {
        i iVarO = O();
        if (x1Var.equals(iVarO.f9289a) && z == iVarO.f9290b) {
            return;
        }
        i iVar = new i(x1Var, z, -9223372036854775807L, -9223372036854775807L);
        if (V()) {
            this.x = iVar;
        } else {
            this.y = iVar;
        }
    }

    @RequiresApi(23)
    private void f0(x1 x1Var) {
        if (V()) {
            try {
                this.v.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(x1Var.f10256a).setPitch(x1Var.f10257b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e2) {
                yy1.j("DefaultAudioSink", "Failed to set playback params", e2);
            }
            x1Var = new x1(this.v.getPlaybackParams().getSpeed(), this.v.getPlaybackParams().getPitch());
            this.i.t(x1Var.f10256a);
        }
        this.z = x1Var;
    }

    private void g0() {
        if (V()) {
            if (p54.f25124a >= 21) {
                h0(this.v, this.K);
            } else {
                i0(this.v, this.K);
            }
        }
    }

    @RequiresApi(21)
    private static void h0(AudioTrack audioTrack, float f2) {
        audioTrack.setVolume(f2);
    }

    private static void i0(AudioTrack audioTrack, float f2) {
        audioTrack.setStereoVolume(f2, f2);
    }

    private void j0() {
        AudioProcessor[] audioProcessorArr = this.u.i;
        ArrayList arrayList = new ArrayList();
        for (AudioProcessor audioProcessor : audioProcessorArr) {
            if (audioProcessor.isActive()) {
                arrayList.add(audioProcessor);
            } else {
                audioProcessor.flush();
            }
        }
        int size = arrayList.size();
        this.L = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[size]);
        this.M = new ByteBuffer[size];
        J();
    }

    private boolean k0() {
        return (this.a0 || !"audio/raw".equals(this.u.f9283a.l) || l0(this.u.f9283a.A)) ? false : true;
    }

    private boolean l0(int i2) {
        return this.f9277c && p54.v0(i2);
    }

    private boolean m0(v0 v0Var, com.google.android.exoplayer2.audio.a aVar) {
        int iF;
        int iG;
        int iP;
        if (p54.f25124a < 29 || this.l == 0 || (iF = eb2.f((String) mf.e(v0Var.l), v0Var.i)) == 0 || (iG = p54.G(v0Var.y)) == 0 || (iP = P(K(v0Var.z, iG, iF), aVar.b().f9304a)) == 0) {
            return false;
        }
        if (iP == 1) {
            return ((v0Var.B != 0 || v0Var.C != 0) && (this.l == 1)) ? false : true;
        }
        if (iP == 2) {
            return true;
        }
        throw new IllegalStateException();
    }

    private void n0(ByteBuffer byteBuffer, long j2) throws Exception {
        int iO0;
        AudioSink.a aVar;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer2 = this.P;
            if (byteBuffer2 != null) {
                mf.a(byteBuffer2 == byteBuffer);
            } else {
                this.P = byteBuffer;
                if (p54.f25124a < 21) {
                    int iRemaining = byteBuffer.remaining();
                    byte[] bArr = this.Q;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.Q = new byte[iRemaining];
                    }
                    int iPosition = byteBuffer.position();
                    byteBuffer.get(this.Q, 0, iRemaining);
                    byteBuffer.position(iPosition);
                    this.R = 0;
                }
            }
            int iRemaining2 = byteBuffer.remaining();
            if (p54.f25124a < 21) {
                int iC = this.i.c(this.E);
                if (iC > 0) {
                    iO0 = this.v.write(this.Q, this.R, Math.min(iRemaining2, iC));
                    if (iO0 > 0) {
                        this.R += iO0;
                        byteBuffer.position(byteBuffer.position() + iO0);
                    }
                } else {
                    iO0 = 0;
                }
            } else if (this.a0) {
                mf.g(j2 != -9223372036854775807L);
                iO0 = p0(this.v, byteBuffer, iRemaining2, j2);
            } else {
                iO0 = o0(this.v, byteBuffer, iRemaining2);
            }
            this.b0 = SystemClock.elapsedRealtime();
            if (iO0 < 0) {
                AudioSink.WriteException writeException = new AudioSink.WriteException(iO0, this.u.f9283a, U(iO0) && this.F > 0);
                AudioSink.a aVar2 = this.s;
                if (aVar2 != null) {
                    aVar2.a(writeException);
                }
                if (writeException.isRecoverable) {
                    throw writeException;
                }
                this.o.b(writeException);
                return;
            }
            this.o.a();
            if (W(this.v)) {
                if (this.F > 0) {
                    this.d0 = false;
                }
                if (this.V && (aVar = this.s) != null && iO0 < iRemaining2 && !this.d0) {
                    aVar.c();
                }
            }
            int i2 = this.u.f9285c;
            if (i2 == 0) {
                this.E += (long) iO0;
            }
            if (iO0 == iRemaining2) {
                if (i2 != 0) {
                    mf.g(byteBuffer == this.N);
                    this.F += ((long) this.G) * ((long) this.O);
                }
                this.P = null;
            }
        }
    }

    @RequiresApi(21)
    private static int o0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i2) {
        return audioTrack.write(byteBuffer, i2, 1);
    }

    @RequiresApi(21)
    private int p0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i2, long j2) {
        if (p54.f25124a >= 26) {
            return audioTrack.write(byteBuffer, i2, 1, j2 * 1000);
        }
        if (this.A == null) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            this.A = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
            this.A.putInt(1431633921);
        }
        if (this.B == 0) {
            this.A.putInt(4, i2);
            this.A.putLong(8, j2 * 1000);
            this.A.position(0);
            this.B = i2;
        }
        int iRemaining = this.A.remaining();
        if (iRemaining > 0) {
            int iWrite = audioTrack.write(this.A, iRemaining, 1);
            if (iWrite < 0) {
                this.B = 0;
                return iWrite;
            }
            if (iWrite < iRemaining) {
                return 0;
            }
        }
        int iO0 = o0(audioTrack, byteBuffer, i2);
        if (iO0 < 0) {
            this.B = 0;
            return iO0;
        }
        this.B -= iO0;
        return iO0;
    }

    public boolean Q() {
        return O().f9290b;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean a(v0 v0Var) {
        return l(v0Var) != 0;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public x1 b() {
        return this.k ? this.z : L();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean c() {
        return !V() || (this.T && !e());
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void d(x1 x1Var) {
        x1 x1Var2 = new x1(p54.p(x1Var.f10256a, 0.1f, 8.0f), p54.p(x1Var.f10257b, 0.1f, 8.0f));
        if (!this.k || p54.f25124a < 23) {
            e0(x1Var2, Q());
        } else {
            f0(x1Var2);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean e() {
        return V() && this.i.h(S());
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void f(int i2) {
        if (this.X != i2) {
            this.X = i2;
            this.W = i2 != 0;
            flush();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void flush() {
        if (V()) {
            d0();
            if (this.i.i()) {
                this.v.pause();
            }
            if (W(this.v)) {
                ((l) mf.e(this.m)).b(this.v);
            }
            if (p54.f25124a < 21 && !this.W) {
                this.X = 0;
            }
            g gVar = this.t;
            if (gVar != null) {
                this.u = gVar;
                this.t = null;
            }
            this.i.q();
            c0(this.v, this.h);
            this.v = null;
        }
        this.o.a();
        this.n.a();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void g() {
        if (this.a0) {
            this.a0 = false;
            flush();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void h(com.google.android.exoplayer2.audio.a aVar) {
        if (this.w.equals(aVar)) {
            return;
        }
        this.w = aVar;
        if (this.a0) {
            return;
        }
        flush();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void i(gj gjVar) {
        if (this.Y.equals(gjVar)) {
            return;
        }
        int i2 = gjVar.f21582a;
        float f2 = gjVar.f21583b;
        AudioTrack audioTrack = this.v;
        if (audioTrack != null) {
            if (this.Y.f21582a != i2) {
                audioTrack.attachAuxEffect(i2);
            }
            if (i2 != 0) {
                this.v.setAuxEffectSendLevel(f2);
            }
        }
        this.Y = gjVar;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean j(ByteBuffer byteBuffer, long j2, int i2) throws Exception {
        ByteBuffer byteBuffer2 = this.N;
        mf.a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.t != null) {
            if (!I()) {
                return false;
            }
            if (this.t.b(this.u)) {
                this.u = this.t;
                this.t = null;
                if (W(this.v) && this.l != 3) {
                    if (this.v.getPlayState() == 3) {
                        this.v.setOffloadEndOfStream();
                    }
                    AudioTrack audioTrack = this.v;
                    v0 v0Var = this.u.f9283a;
                    audioTrack.setOffloadDelayPadding(v0Var.B, v0Var.C);
                    this.d0 = true;
                }
            } else {
                Z();
                if (e()) {
                    return false;
                }
                flush();
            }
            D(j2);
        }
        if (!V()) {
            try {
                if (!T()) {
                    return false;
                }
            } catch (AudioSink.InitializationException e2) {
                if (e2.isRecoverable) {
                    throw e2;
                }
                this.n.b(e2);
                return false;
            }
        }
        this.n.a();
        if (this.I) {
            this.J = Math.max(0L, j2);
            this.H = false;
            this.I = false;
            if (this.k && p54.f25124a >= 23) {
                f0(this.z);
            }
            D(j2);
            if (this.V) {
                play();
            }
        }
        if (!this.i.k(S())) {
            return false;
        }
        if (this.N == null) {
            mf.a(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            g gVar = this.u;
            if (gVar.f9285c != 0 && this.G == 0) {
                int iN = N(gVar.g, byteBuffer);
                this.G = iN;
                if (iN == 0) {
                    return true;
                }
            }
            if (this.x != null) {
                if (!I()) {
                    return false;
                }
                D(j2);
                this.x = null;
            }
            long jK = this.J + this.u.k(R() - this.e.l());
            if (!this.H && Math.abs(jK - j2) > 200000) {
                AudioSink.a aVar = this.s;
                if (aVar != null) {
                    aVar.a(new AudioSink.UnexpectedDiscontinuityException(j2, jK));
                }
                this.H = true;
            }
            if (this.H) {
                if (!I()) {
                    return false;
                }
                long j3 = j2 - jK;
                this.J += j3;
                this.H = false;
                D(j2);
                AudioSink.a aVar2 = this.s;
                if (aVar2 != null && j3 != 0) {
                    aVar2.e();
                }
            }
            if (this.u.f9285c == 0) {
                this.C += (long) byteBuffer.remaining();
            } else {
                this.D += ((long) this.G) * ((long) i2);
            }
            this.N = byteBuffer;
            this.O = i2;
        }
        a0(j2);
        if (!this.N.hasRemaining()) {
            this.N = null;
            this.O = 0;
            return true;
        }
        if (!this.i.j(S())) {
            return false;
        }
        yy1.i("DefaultAudioSink", "Resetting stalled audio track");
        flush();
        return true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void k(AudioSink.a aVar) {
        this.s = aVar;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public int l(v0 v0Var) {
        if (!"audio/raw".equals(v0Var.l)) {
            return ((this.c0 || !m0(v0Var, this.w)) && !this.f9275a.h(v0Var)) ? 0 : 2;
        }
        if (p54.w0(v0Var.A)) {
            int i2 = v0Var.A;
            return (i2 == 2 || (this.f9277c && i2 == 4)) ? 2 : 1;
        }
        yy1.i("DefaultAudioSink", "Invalid PCM encoding: " + v0Var.A);
        return 0;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void m() {
        if (p54.f25124a < 25) {
            flush();
            return;
        }
        this.o.a();
        this.n.a();
        if (V()) {
            d0();
            if (this.i.i()) {
                this.v.pause();
            }
            this.v.flush();
            this.i.q();
            com.google.android.exoplayer2.audio.d dVar = this.i;
            AudioTrack audioTrack = this.v;
            g gVar = this.u;
            dVar.s(audioTrack, gVar.f9285c == 2, gVar.g, gVar.d, gVar.h);
            this.I = true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void n() throws AudioSink.WriteException {
        if (!this.T && V() && I()) {
            Z();
            this.T = true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public long o(boolean z) {
        if (!V() || this.I) {
            return Long.MIN_VALUE;
        }
        return F(E(Math.min(this.i.d(z), this.u.h(S()))));
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public /* synthetic */ void p(long j2) {
        di.a(this, j2);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void pause() {
        this.V = false;
        if (V() && this.i.p()) {
            this.v.pause();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void play() {
        this.V = true;
        if (V()) {
            this.i.u();
            this.v.play();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void q() {
        this.H = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void r(@Nullable qx2 qx2Var) {
        this.r = qx2Var;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void reset() {
        flush();
        for (AudioProcessor audioProcessor : this.f) {
            audioProcessor.reset();
        }
        for (AudioProcessor audioProcessor2 : this.g) {
            audioProcessor2.reset();
        }
        this.V = false;
        this.c0 = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void s() {
        mf.g(p54.f25124a >= 21);
        mf.g(this.W);
        if (this.a0) {
            return;
        }
        this.a0 = true;
        flush();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    @RequiresApi(23)
    public void setPreferredDevice(@Nullable AudioDeviceInfo audioDeviceInfo) {
        d dVar = audioDeviceInfo == null ? null : new d(audioDeviceInfo);
        this.Z = dVar;
        AudioTrack audioTrack = this.v;
        if (audioTrack != null) {
            b.a(audioTrack, dVar);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setVolume(float f2) {
        if (this.K != f2) {
            this.K = f2;
            g0();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void t(v0 v0Var, int i2, @Nullable int[] iArr) throws AudioSink.ConfigurationException {
        AudioProcessor[] audioProcessorArr;
        int i3;
        int iIntValue;
        int iF;
        int iE0;
        int iE02;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int iA;
        int[] iArr2;
        if ("audio/raw".equals(v0Var.l)) {
            mf.a(p54.w0(v0Var.A));
            iE0 = p54.e0(v0Var.A, v0Var.y);
            AudioProcessor[] audioProcessorArr2 = l0(v0Var.A) ? this.g : this.f;
            this.e.n(v0Var.B, v0Var.C);
            if (p54.f25124a < 21 && v0Var.y == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i9 = 0; i9 < 6; i9++) {
                    iArr2[i9] = i9;
                }
            } else {
                iArr2 = iArr;
            }
            this.d.l(iArr2);
            AudioProcessor.a aVar = new AudioProcessor.a(v0Var.z, v0Var.y, v0Var.A);
            for (AudioProcessor audioProcessor : audioProcessorArr2) {
                try {
                    AudioProcessor.a aVarD = audioProcessor.d(aVar);
                    if (audioProcessor.isActive()) {
                        aVar = aVarD;
                    }
                } catch (AudioProcessor.UnhandledAudioFormatException e2) {
                    throw new AudioSink.ConfigurationException(e2, v0Var);
                }
            }
            int i10 = aVar.f9274c;
            int i11 = aVar.f9272a;
            int iG = p54.G(aVar.f9273b);
            audioProcessorArr = audioProcessorArr2;
            iE02 = p54.e0(i10, aVar.f9273b);
            iF = i10;
            i3 = i11;
            iIntValue = iG;
            i4 = 0;
        } else {
            AudioProcessor[] audioProcessorArr3 = new AudioProcessor[0];
            int i12 = v0Var.z;
            if (m0(v0Var, this.w)) {
                audioProcessorArr = audioProcessorArr3;
                i3 = i12;
                iF = eb2.f((String) mf.e(v0Var.l), v0Var.i);
                iIntValue = p54.G(v0Var.y);
                iE0 = -1;
                iE02 = -1;
                i4 = 1;
            } else {
                Pair<Integer, Integer> pairF = this.f9275a.f(v0Var);
                if (pairF == null) {
                    throw new AudioSink.ConfigurationException("Unable to configure passthrough for: " + v0Var, v0Var);
                }
                int iIntValue2 = ((Integer) pairF.first).intValue();
                audioProcessorArr = audioProcessorArr3;
                i3 = i12;
                iIntValue = ((Integer) pairF.second).intValue();
                iF = iIntValue2;
                iE0 = -1;
                iE02 = -1;
                i4 = 2;
            }
        }
        if (iF == 0) {
            throw new AudioSink.ConfigurationException("Invalid output encoding (mode=" + i4 + ") for: " + v0Var, v0Var);
        }
        if (iIntValue == 0) {
            throw new AudioSink.ConfigurationException("Invalid output channel config (mode=" + i4 + ") for: " + v0Var, v0Var);
        }
        if (i2 != 0) {
            iA = i2;
            i5 = iF;
            i6 = iIntValue;
            i7 = iE02;
            i8 = i3;
        } else {
            i5 = iF;
            i6 = iIntValue;
            i7 = iE02;
            i8 = i3;
            iA = this.p.a(M(i3, iIntValue, iF), iF, i4, iE02 != -1 ? iE02 : 1, i3, v0Var.h, this.k ? 8.0d : 1.0d);
        }
        this.c0 = false;
        g gVar = new g(v0Var, iE0, i4, i7, i8, i6, i5, iA, audioProcessorArr);
        if (V()) {
            this.t = gVar;
        } else {
            this.u = gVar;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void u(boolean z) {
        e0(L(), z);
    }

    @RequiresNonNull({"#1.audioProcessorChain"})
    private DefaultAudioSink(f fVar) {
        this.f9275a = fVar.f9280a;
        nh nhVar = fVar.f9281b;
        this.f9276b = nhVar;
        int i2 = p54.f25124a;
        this.f9277c = i2 >= 21 && fVar.f9282c;
        this.k = i2 >= 23 && fVar.d;
        this.l = i2 >= 29 ? fVar.e : 0;
        this.p = fVar.f;
        d20 d20Var = new d20(px.f25364a);
        this.h = d20Var;
        d20Var.e();
        this.i = new com.google.android.exoplayer2.audio.d(new k());
        com.google.android.exoplayer2.audio.f fVar2 = new com.google.android.exoplayer2.audio.f();
        this.d = fVar2;
        n nVar = new n();
        this.e = nVar;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new com.google.android.exoplayer2.audio.j(), fVar2, nVar);
        Collections.addAll(arrayList, nhVar.b());
        this.f = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[0]);
        this.g = new AudioProcessor[]{new com.google.android.exoplayer2.audio.h()};
        this.K = 1.0f;
        this.w = com.google.android.exoplayer2.audio.a.g;
        this.X = 0;
        this.Y = new gj(0, 0.0f);
        x1 x1Var = x1.d;
        this.y = new i(x1Var, false, 0L, 0L);
        this.z = x1Var;
        this.S = -1;
        this.L = new AudioProcessor[0];
        this.M = new ByteBuffer[0];
        this.j = new ArrayDeque<>();
        this.n = new j<>(100L);
        this.o = new j<>(100L);
        this.q = fVar.g;
    }
}
