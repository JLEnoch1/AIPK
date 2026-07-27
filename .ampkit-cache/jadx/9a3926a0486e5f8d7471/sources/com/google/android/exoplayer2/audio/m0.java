package com.google.android.exoplayer2.audio;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.audio.h;
import com.google.android.exoplayer2.audio.r;
import com.google.android.exoplayer2.audio.t;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Executor;
import okhttp3.internal.ws.WebSocketProtocol;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public final class m0 implements r {
    public static boolean Y = false;
    public static boolean Z = false;
    private long A;
    private long B;
    private int C;
    private boolean D;
    private boolean E;
    private long F;
    private float G;
    private com.google.android.exoplayer2.audio.h[] H;
    private ByteBuffer[] I;
    private ByteBuffer J;
    private int K;
    private ByteBuffer L;
    private byte[] M;
    private int N;
    private int O;
    private boolean P;
    private boolean Q;
    private boolean R;
    private int S;
    private u T;
    private boolean U;
    private long V;
    private boolean W;
    private boolean X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.audio.f f3567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f3568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f3569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w f3570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i1 f3571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.exoplayer2.audio.h[] f3572f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.exoplayer2.audio.h[] f3573g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ConditionVariable f3574h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final t f3575i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ArrayDeque f3576j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f3577k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f3578l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private i f3579m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private r.c f3580n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private AudioTrack f3581o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private d f3582p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private d f3583q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private AudioTrack f3584r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private com.google.android.exoplayer2.audio.e f3585s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private g f3586t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private g f3587u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private com.google.android.exoplayer2.h1 f3588v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ByteBuffer f3589w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f3590x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f3591y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f3592z;

    class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AudioTrack f3593a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, AudioTrack audioTrack) {
            super(str);
            this.f3593a = audioTrack;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                this.f3593a.flush();
                this.f3593a.release();
            } finally {
                m0.this.f3574h.open();
            }
        }
    }

    class b extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AudioTrack f3595a;

        b(m0 m0Var, AudioTrack audioTrack) {
            this.f3595a = audioTrack;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.f3595a.release();
        }
    }

    public interface c {
        com.google.android.exoplayer2.h1 a(com.google.android.exoplayer2.h1 h1Var);

        long b();

        boolean c(boolean z5);

        long d(long j6);

        com.google.android.exoplayer2.audio.h[] e();
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.android.exoplayer2.s0 f3596a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3597b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3598c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f3599d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f3600e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f3601f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f3602g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f3603h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f3604i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final com.google.android.exoplayer2.audio.h[] f3605j;

        public d(com.google.android.exoplayer2.s0 s0Var, int i6, int i7, int i8, int i9, int i10, int i11, int i12, boolean z5, boolean z6, com.google.android.exoplayer2.audio.h[] hVarArr) {
            this.f3596a = s0Var;
            this.f3597b = i6;
            this.f3598c = i7;
            this.f3599d = i8;
            this.f3600e = i9;
            this.f3601f = i10;
            this.f3602g = i11;
            this.f3604i = z6;
            this.f3605j = hVarArr;
            this.f3603h = c(i12, z5);
        }

        private int c(int i6, boolean z5) {
            long j6;
            if (i6 != 0) {
                return i6;
            }
            int i7 = this.f3598c;
            if (i7 == 0) {
                return m(z5 ? 8.0f : 1.0f);
            }
            if (i7 == 1) {
                j6 = 50000000;
            } else {
                if (i7 != 2) {
                    throw new IllegalStateException();
                }
                j6 = 250000;
            }
            return l(j6);
        }

        private AudioTrack d(boolean z5, com.google.android.exoplayer2.audio.e eVar, int i6) {
            int i7 = com.google.android.exoplayer2.util.s0.f4801a;
            return i7 >= 29 ? f(z5, eVar, i6) : i7 >= 21 ? e(z5, eVar, i6) : g(eVar, i6);
        }

        private AudioTrack e(boolean z5, com.google.android.exoplayer2.audio.e eVar, int i6) {
            return new AudioTrack(j(eVar, z5), m0.M(this.f3600e, this.f3601f, this.f3602g), this.f3603h, 1, i6);
        }

        private AudioTrack f(boolean z5, com.google.android.exoplayer2.audio.e eVar, int i6) {
            AudioFormat audioFormatM = m0.M(this.f3600e, this.f3601f, this.f3602g);
            AudioAttributes audioAttributesJ = j(eVar, z5);
            v0.a();
            return u0.a().setAudioAttributes(audioAttributesJ).setAudioFormat(audioFormatM).setTransferMode(1).setBufferSizeInBytes(this.f3603h).setSessionId(i6).setOffloadedPlayback(this.f3598c == 1).build();
        }

        private AudioTrack g(com.google.android.exoplayer2.audio.e eVar, int i6) {
            int iC0 = com.google.android.exoplayer2.util.s0.c0(eVar.f3482c);
            int i7 = this.f3600e;
            int i8 = this.f3601f;
            int i9 = this.f3602g;
            int i10 = this.f3603h;
            return i6 == 0 ? new AudioTrack(iC0, i7, i8, i9, i10, 1) : new AudioTrack(iC0, i7, i8, i9, i10, 1, i6);
        }

        private static AudioAttributes j(com.google.android.exoplayer2.audio.e eVar, boolean z5) {
            return z5 ? k() : eVar.a();
        }

        private static AudioAttributes k() {
            return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        }

        private int l(long j6) {
            int iR = m0.R(this.f3602g);
            if (this.f3602g == 5) {
                iR *= 2;
            }
            return (int) ((j6 * ((long) iR)) / 1000000);
        }

        private int m(float f6) {
            int minBufferSize = AudioTrack.getMinBufferSize(this.f3600e, this.f3601f, this.f3602g);
            com.google.android.exoplayer2.util.a.g(minBufferSize != -2);
            int iR = com.google.android.exoplayer2.util.s0.r(minBufferSize * 4, ((int) h(250000L)) * this.f3599d, Math.max(minBufferSize, ((int) h(750000L)) * this.f3599d));
            return f6 != 1.0f ? Math.round(iR * f6) : iR;
        }

        public AudioTrack a(boolean z5, com.google.android.exoplayer2.audio.e eVar, int i6) throws r.b {
            try {
                AudioTrack audioTrackD = d(z5, eVar, i6);
                int state = audioTrackD.getState();
                if (state == 1) {
                    return audioTrackD;
                }
                try {
                    audioTrackD.release();
                } catch (Exception unused) {
                }
                throw new r.b(state, this.f3600e, this.f3601f, this.f3603h);
            } catch (UnsupportedOperationException unused2) {
                throw new r.b(0, this.f3600e, this.f3601f, this.f3603h);
            }
        }

        public boolean b(d dVar) {
            return dVar.f3598c == this.f3598c && dVar.f3602g == this.f3602g && dVar.f3600e == this.f3600e && dVar.f3601f == this.f3601f && dVar.f3599d == this.f3599d;
        }

        public long h(long j6) {
            return (j6 * ((long) this.f3600e)) / 1000000;
        }

        public long i(long j6) {
            return (j6 * 1000000) / ((long) this.f3600e);
        }

        public long n(long j6) {
            return (j6 * 1000000) / ((long) this.f3596a.B);
        }

        public boolean o() {
            return this.f3598c == 1;
        }
    }

    public static class e implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.android.exoplayer2.audio.h[] f3606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f1 f3607b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final h1 f3608c;

        public e(com.google.android.exoplayer2.audio.h... hVarArr) {
            this(hVarArr, new f1(), new h1());
        }

        @Override // com.google.android.exoplayer2.audio.m0.c
        public com.google.android.exoplayer2.h1 a(com.google.android.exoplayer2.h1 h1Var) {
            return new com.google.android.exoplayer2.h1(this.f3608c.j(h1Var.f3906a), this.f3608c.i(h1Var.f3907b));
        }

        @Override // com.google.android.exoplayer2.audio.m0.c
        public long b() {
            return this.f3607b.q();
        }

        @Override // com.google.android.exoplayer2.audio.m0.c
        public boolean c(boolean z5) {
            this.f3607b.w(z5);
            return z5;
        }

        @Override // com.google.android.exoplayer2.audio.m0.c
        public long d(long j6) {
            return this.f3608c.h(j6);
        }

        @Override // com.google.android.exoplayer2.audio.m0.c
        public com.google.android.exoplayer2.audio.h[] e() {
            return this.f3606a;
        }

        public e(com.google.android.exoplayer2.audio.h[] hVarArr, f1 f1Var, h1 h1Var) {
            com.google.android.exoplayer2.audio.h[] hVarArr2 = new com.google.android.exoplayer2.audio.h[hVarArr.length + 2];
            this.f3606a = hVarArr2;
            System.arraycopy(hVarArr, 0, hVarArr2, 0, hVarArr.length);
            this.f3607b = f1Var;
            this.f3608c = h1Var;
            hVarArr2[hVarArr.length] = f1Var;
            hVarArr2[hVarArr.length + 1] = h1Var;
        }
    }

    public static final class f extends RuntimeException {
        private f(String str) {
            super(str);
        }

        /* synthetic */ f(String str, a aVar) {
            this(str);
        }
    }

    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.android.exoplayer2.h1 f3609a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f3610b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f3611c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f3612d;

        private g(com.google.android.exoplayer2.h1 h1Var, boolean z5, long j6, long j7) {
            this.f3609a = h1Var;
            this.f3610b = z5;
            this.f3611c = j6;
            this.f3612d = j7;
        }

        /* synthetic */ g(com.google.android.exoplayer2.h1 h1Var, boolean z5, long j6, long j7, a aVar) {
            this(h1Var, z5, j6, j7);
        }
    }

    private final class h implements t.a {
        private h() {
        }

        @Override // com.google.android.exoplayer2.audio.t.a
        public void a(int i6, long j6) {
            if (m0.this.f3580n != null) {
                m0.this.f3580n.g(i6, j6, SystemClock.elapsedRealtime() - m0.this.V);
            }
        }

        @Override // com.google.android.exoplayer2.audio.t.a
        public void b(long j6, long j7, long j8, long j9) {
            long jU = m0.this.U();
            long jV = m0.this.V();
            StringBuilder sb = new StringBuilder(182);
            sb.append("Spurious audio timestamp (frame position mismatch): ");
            sb.append(j6);
            sb.append(", ");
            sb.append(j7);
            sb.append(", ");
            sb.append(j8);
            sb.append(", ");
            sb.append(j9);
            sb.append(", ");
            sb.append(jU);
            sb.append(", ");
            sb.append(jV);
            String string = sb.toString();
            if (m0.Z) {
                throw new f(string, null);
            }
            com.google.android.exoplayer2.util.n.h("AudioTrack", string);
        }

        @Override // com.google.android.exoplayer2.audio.t.a
        public void c(long j6) {
            if (m0.this.f3580n != null) {
                m0.this.f3580n.c(j6);
            }
        }

        @Override // com.google.android.exoplayer2.audio.t.a
        public void d(long j6, long j7, long j8, long j9) {
            long jU = m0.this.U();
            long jV = m0.this.V();
            StringBuilder sb = new StringBuilder(180);
            sb.append("Spurious audio timestamp (system clock mismatch): ");
            sb.append(j6);
            sb.append(", ");
            sb.append(j7);
            sb.append(", ");
            sb.append(j8);
            sb.append(", ");
            sb.append(j9);
            sb.append(", ");
            sb.append(jU);
            sb.append(", ");
            sb.append(jV);
            String string = sb.toString();
            if (m0.Z) {
                throw new f(string, null);
            }
            com.google.android.exoplayer2.util.n.h("AudioTrack", string);
        }

        @Override // com.google.android.exoplayer2.audio.t.a
        public void e(long j6) {
            StringBuilder sb = new StringBuilder(61);
            sb.append("Ignoring impossibly large audio latency: ");
            sb.append(j6);
            com.google.android.exoplayer2.util.n.h("AudioTrack", sb.toString());
        }

        /* synthetic */ h(m0 m0Var, a aVar) {
            this();
        }
    }

    private final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f3614a = new Handler();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AudioTrack.StreamEventCallback f3615b;

        class a extends AudioTrack.StreamEventCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ m0 f3617a;

            a(m0 m0Var) {
                this.f3617a = m0Var;
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public void onDataRequest(AudioTrack audioTrack, int i6) {
                com.google.android.exoplayer2.util.a.g(audioTrack == m0.this.f3584r);
                if (m0.this.f3580n != null) {
                    m0.this.f3580n.f();
                }
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public void onTearDown(AudioTrack audioTrack) {
                if (m0.this.f3580n == null || !m0.this.R) {
                    return;
                }
                m0.this.f3580n.f();
            }
        }

        public i() {
            this.f3615b = new a(m0.this);
        }

        public void a(AudioTrack audioTrack) {
            final Handler handler = this.f3614a;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new Executor() { // from class: com.google.android.exoplayer2.audio.y0
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    handler.post(runnable);
                }
            }, this.f3615b);
        }

        public void b(AudioTrack audioTrack) {
            audioTrack.unregisterStreamEventCallback(this.f3615b);
            this.f3614a.removeCallbacksAndMessages(null);
        }
    }

    public m0(com.google.android.exoplayer2.audio.f fVar, c cVar, boolean z5, boolean z6, boolean z7) {
        this.f3567a = fVar;
        this.f3568b = (c) com.google.android.exoplayer2.util.a.e(cVar);
        int i6 = com.google.android.exoplayer2.util.s0.f4801a;
        this.f3569c = i6 >= 21 && z5;
        this.f3577k = i6 >= 23 && z6;
        this.f3578l = i6 >= 29 && z7;
        this.f3574h = new ConditionVariable(true);
        this.f3575i = new t(new h(this, null));
        w wVar = new w();
        this.f3570d = wVar;
        i1 i1Var = new i1();
        this.f3571e = i1Var;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new e1(), wVar, i1Var);
        Collections.addAll(arrayList, cVar.e());
        this.f3572f = (com.google.android.exoplayer2.audio.h[]) arrayList.toArray(new com.google.android.exoplayer2.audio.h[0]);
        this.f3573g = new com.google.android.exoplayer2.audio.h[]{new a1()};
        this.G = 1.0f;
        this.f3585s = com.google.android.exoplayer2.audio.e.f3479f;
        this.S = 0;
        this.T = new u(0, 0.0f);
        com.google.android.exoplayer2.h1 h1Var = com.google.android.exoplayer2.h1.f3905d;
        this.f3587u = new g(h1Var, false, 0L, 0L, null);
        this.f3588v = h1Var;
        this.O = -1;
        this.H = new com.google.android.exoplayer2.audio.h[0];
        this.I = new ByteBuffer[0];
        this.f3576j = new ArrayDeque();
    }

    private void G(long j6) {
        com.google.android.exoplayer2.h1 h1VarA = this.f3583q.f3604i ? this.f3568b.a(N()) : com.google.android.exoplayer2.h1.f3905d;
        boolean zC = this.f3583q.f3604i ? this.f3568b.c(T()) : false;
        this.f3576j.add(new g(h1VarA, zC, Math.max(0L, j6), this.f3583q.i(V()), null));
        p0();
        r.c cVar = this.f3580n;
        if (cVar != null) {
            cVar.a(zC);
        }
    }

    private long H(long j6) {
        while (!this.f3576j.isEmpty() && j6 >= ((g) this.f3576j.getFirst()).f3612d) {
            this.f3587u = (g) this.f3576j.remove();
        }
        g gVar = this.f3587u;
        long jD = j6 - gVar.f3612d;
        if (!gVar.f3609a.equals(com.google.android.exoplayer2.h1.f3905d)) {
            jD = this.f3576j.isEmpty() ? this.f3568b.d(jD) : com.google.android.exoplayer2.util.s0.U(jD, this.f3587u.f3609a.f3906a);
        }
        return this.f3587u.f3611c + jD;
    }

    private long I(long j6) {
        return j6 + this.f3583q.i(this.f3568b.b());
    }

    private AudioTrack J() throws r.b {
        try {
            return ((d) com.google.android.exoplayer2.util.a.e(this.f3583q)).a(this.U, this.f3585s, this.S);
        } catch (r.b e6) {
            e0();
            throw e6;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0029 -> B:5:0x0009). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean K() throws r.d {
        boolean z5;
        int i6;
        com.google.android.exoplayer2.audio.h[] hVarArr;
        if (this.O == -1) {
            this.O = 0;
            z5 = true;
            i6 = this.O;
            hVarArr = this.H;
            if (i6 < hVarArr.length) {
                com.google.android.exoplayer2.audio.h hVar = hVarArr[i6];
                if (z5) {
                    hVar.b();
                }
                g0(-9223372036854775807L);
                if (!hVar.d()) {
                    return false;
                }
                this.O++;
                z5 = true;
                i6 = this.O;
                hVarArr = this.H;
                if (i6 < hVarArr.length) {
                    ByteBuffer byteBuffer = this.L;
                    if (byteBuffer != null) {
                        q0(byteBuffer, -9223372036854775807L);
                        if (this.L != null) {
                            return false;
                        }
                    }
                    this.O = -1;
                    return true;
                }
            }
        } else {
            z5 = false;
            i6 = this.O;
            hVarArr = this.H;
            if (i6 < hVarArr.length) {
            }
        }
    }

    private void L() {
        int i6 = 0;
        while (true) {
            com.google.android.exoplayer2.audio.h[] hVarArr = this.H;
            if (i6 >= hVarArr.length) {
                return;
            }
            com.google.android.exoplayer2.audio.h hVar = hVarArr[i6];
            hVar.flush();
            this.I[i6] = hVar.a();
            i6++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AudioFormat M(int i6, int i7, int i8) {
        return new AudioFormat.Builder().setSampleRate(i6).setChannelMask(i7).setEncoding(i8).build();
    }

    private com.google.android.exoplayer2.h1 N() {
        return S().f3609a;
    }

    private static int O(int i6) {
        int i7 = com.google.android.exoplayer2.util.s0.f4801a;
        if (i7 <= 28) {
            if (i6 == 7) {
                i6 = 8;
            } else if (i6 == 3 || i6 == 4 || i6 == 5) {
                i6 = 6;
            }
        }
        if (i7 <= 26 && "fugu".equals(com.google.android.exoplayer2.util.s0.f4802b) && i6 == 1) {
            i6 = 2;
        }
        return com.google.android.exoplayer2.util.s0.G(i6);
    }

    private static Pair P(com.google.android.exoplayer2.s0 s0Var, com.google.android.exoplayer2.audio.f fVar) {
        int iO;
        int iValueOf;
        if (fVar == null) {
            return null;
        }
        int iD = com.google.android.exoplayer2.util.q.d((String) com.google.android.exoplayer2.util.a.e(s0Var.f4184n), s0Var.f4181k);
        if (!(iD == 5 || iD == 6 || iD == 18 || iD == 17 || iD == 7 || iD == 8 || iD == 14)) {
            return null;
        }
        int i6 = iD == 18 ? 6 : s0Var.A;
        if (i6 > fVar.d() || (iO = O(i6)) == 0) {
            return null;
        }
        if (fVar.e(iD)) {
            iValueOf = Integer.valueOf(iD);
        } else {
            if (iD != 18 || !fVar.e(6)) {
                return null;
            }
            iValueOf = 6;
        }
        return Pair.create(iValueOf, Integer.valueOf(iO));
    }

    private static int Q(int i6, ByteBuffer byteBuffer) {
        switch (i6) {
            case 5:
            case 6:
            case 18:
                return com.google.android.exoplayer2.audio.b.d(byteBuffer);
            case 7:
            case 8:
                return z0.e(byteBuffer);
            case 9:
                int iM = c1.m(com.google.android.exoplayer2.util.s0.H(byteBuffer, byteBuffer.position()));
                if (iM != -1) {
                    return iM;
                }
                throw new IllegalArgumentException();
            case 10:
                return Segment.SHARE_MINIMUM;
            case 11:
            case 12:
                return 2048;
            case 13:
            default:
                StringBuilder sb = new StringBuilder(38);
                sb.append("Unexpected audio encoding: ");
                sb.append(i6);
                throw new IllegalStateException(sb.toString());
            case 14:
                int iA = com.google.android.exoplayer2.audio.b.a(byteBuffer);
                if (iA == -1) {
                    return 0;
                }
                return com.google.android.exoplayer2.audio.b.h(byteBuffer, iA) * 16;
            case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                return 512;
            case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                return Segment.SHARE_MINIMUM;
            case 17:
                return com.google.android.exoplayer2.audio.c.c(byteBuffer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int R(int i6) {
        switch (i6) {
            case 5:
                return 80000;
            case 6:
            case 18:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return 100000;
            case 11:
                return 16000;
            case 12:
                return 7000;
            case 13:
            default:
                throw new IllegalArgumentException();
            case 14:
                return 3062500;
            case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                return 8000;
            case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                return 256000;
            case 17:
                return 336000;
        }
    }

    private g S() {
        g gVar = this.f3586t;
        return gVar != null ? gVar : !this.f3576j.isEmpty() ? (g) this.f3576j.getLast() : this.f3587u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long U() {
        d dVar = this.f3583q;
        return dVar.f3598c == 0 ? this.f3591y / ((long) dVar.f3597b) : this.f3592z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long V() {
        d dVar = this.f3583q;
        return dVar.f3598c == 0 ? this.A / ((long) dVar.f3599d) : this.B;
    }

    private void W() throws r.b {
        this.f3574h.block();
        AudioTrack audioTrackJ = J();
        this.f3584r = audioTrackJ;
        if (b0(audioTrackJ)) {
            h0(this.f3584r);
            AudioTrack audioTrack = this.f3584r;
            com.google.android.exoplayer2.s0 s0Var = this.f3583q.f3596a;
            audioTrack.setOffloadDelayPadding(s0Var.D, s0Var.E);
        }
        int audioSessionId = this.f3584r.getAudioSessionId();
        if (Y && com.google.android.exoplayer2.util.s0.f4801a < 21) {
            AudioTrack audioTrack2 = this.f3581o;
            if (audioTrack2 != null && audioSessionId != audioTrack2.getAudioSessionId()) {
                i0();
            }
            if (this.f3581o == null) {
                this.f3581o = X(audioSessionId);
            }
        }
        if (this.S != audioSessionId) {
            this.S = audioSessionId;
            r.c cVar = this.f3580n;
            if (cVar != null) {
                cVar.b(audioSessionId);
            }
        }
        t tVar = this.f3575i;
        AudioTrack audioTrack3 = this.f3584r;
        d dVar = this.f3583q;
        tVar.t(audioTrack3, dVar.f3598c == 2, dVar.f3602g, dVar.f3599d, dVar.f3603h);
        m0();
        int i6 = this.T.f3666a;
        if (i6 != 0) {
            this.f3584r.attachAuxEffect(i6);
            this.f3584r.setAuxEffectSendLevel(this.T.f3667b);
        }
        this.E = true;
    }

    private static AudioTrack X(int i6) {
        return new AudioTrack(3, 4000, 4, 2, 2, 0, i6);
    }

    private static boolean Y(int i6) {
        return com.google.android.exoplayer2.util.s0.f4801a >= 24 && i6 == -6;
    }

    private boolean Z() {
        return this.f3584r != null;
    }

    private static boolean a0() {
        return com.google.android.exoplayer2.util.s0.f4801a >= 30 && com.google.android.exoplayer2.util.s0.f4804d.startsWith("Pixel");
    }

    private static boolean b0(AudioTrack audioTrack) {
        return com.google.android.exoplayer2.util.s0.f4801a >= 29 && audioTrack.isOffloadedPlayback();
    }

    private static boolean c0(com.google.android.exoplayer2.s0 s0Var, com.google.android.exoplayer2.audio.e eVar) {
        int iD;
        int iG;
        if (com.google.android.exoplayer2.util.s0.f4801a >= 29 && (iD = com.google.android.exoplayer2.util.q.d((String) com.google.android.exoplayer2.util.a.e(s0Var.f4184n), s0Var.f4181k)) != 0 && (iG = com.google.android.exoplayer2.util.s0.G(s0Var.A)) != 0 && AudioManager.isOffloadedPlaybackSupported(M(s0Var.B, iG, iD), eVar.a())) {
            return (s0Var.D == 0 && s0Var.E == 0) || a0();
        }
        return false;
    }

    private static boolean d0(com.google.android.exoplayer2.s0 s0Var, com.google.android.exoplayer2.audio.f fVar) {
        return P(s0Var, fVar) != null;
    }

    private void e0() {
        if (this.f3583q.o()) {
            this.W = true;
        }
    }

    private void f0() {
        if (this.Q) {
            return;
        }
        this.Q = true;
        this.f3575i.h(V());
        this.f3584r.stop();
        this.f3590x = 0;
    }

    private void g0(long j6) throws r.d {
        ByteBuffer byteBuffer;
        int length = this.H.length;
        int i6 = length;
        while (i6 >= 0) {
            if (i6 > 0) {
                byteBuffer = this.I[i6 - 1];
            } else {
                byteBuffer = this.J;
                if (byteBuffer == null) {
                    byteBuffer = com.google.android.exoplayer2.audio.h.f3527a;
                }
            }
            if (i6 == length) {
                q0(byteBuffer, j6);
            } else {
                com.google.android.exoplayer2.audio.h hVar = this.H[i6];
                hVar.f(byteBuffer);
                ByteBuffer byteBufferA = hVar.a();
                this.I[i6] = byteBufferA;
                if (byteBufferA.hasRemaining()) {
                    i6++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            } else {
                i6--;
            }
        }
    }

    private void h0(AudioTrack audioTrack) {
        if (this.f3579m == null) {
            this.f3579m = new i();
        }
        this.f3579m.a(audioTrack);
    }

    private void i0() {
        AudioTrack audioTrack = this.f3581o;
        if (audioTrack == null) {
            return;
        }
        this.f3581o = null;
        new b(this, audioTrack).start();
    }

    private void j0() {
        this.f3591y = 0L;
        this.f3592z = 0L;
        this.A = 0L;
        this.B = 0L;
        this.X = false;
        this.C = 0;
        this.f3587u = new g(N(), T(), 0L, 0L, null);
        this.F = 0L;
        this.f3586t = null;
        this.f3576j.clear();
        this.J = null;
        this.K = 0;
        this.L = null;
        this.Q = false;
        this.P = false;
        this.O = -1;
        this.f3589w = null;
        this.f3590x = 0;
        this.f3571e.o();
        L();
    }

    private void k0(com.google.android.exoplayer2.h1 h1Var, boolean z5) {
        g gVarS = S();
        if (h1Var.equals(gVarS.f3609a) && z5 == gVarS.f3610b) {
            return;
        }
        g gVar = new g(h1Var, z5, -9223372036854775807L, -9223372036854775807L, null);
        if (Z()) {
            this.f3586t = gVar;
        } else {
            this.f3587u = gVar;
        }
    }

    private void l0(com.google.android.exoplayer2.h1 h1Var) {
        if (Z()) {
            c0.a();
            try {
                this.f3584r.setPlaybackParams(b0.a().allowDefaults().setSpeed(h1Var.f3906a).setPitch(h1Var.f3907b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e6) {
                com.google.android.exoplayer2.util.n.i("AudioTrack", "Failed to set playback params", e6);
            }
            h1Var = new com.google.android.exoplayer2.h1(this.f3584r.getPlaybackParams().getSpeed(), this.f3584r.getPlaybackParams().getPitch());
            this.f3575i.u(h1Var.f3906a);
        }
        this.f3588v = h1Var;
    }

    private void m0() {
        if (Z()) {
            if (com.google.android.exoplayer2.util.s0.f4801a >= 21) {
                n0(this.f3584r, this.G);
            } else {
                o0(this.f3584r, this.G);
            }
        }
    }

    private static void n0(AudioTrack audioTrack, float f6) {
        audioTrack.setVolume(f6);
    }

    private static void o0(AudioTrack audioTrack, float f6) {
        audioTrack.setStereoVolume(f6, f6);
    }

    private void p0() {
        com.google.android.exoplayer2.audio.h[] hVarArr = this.f3583q.f3605j;
        ArrayList arrayList = new ArrayList();
        for (com.google.android.exoplayer2.audio.h hVar : hVarArr) {
            if (hVar.e()) {
                arrayList.add(hVar);
            } else {
                hVar.flush();
            }
        }
        int size = arrayList.size();
        this.H = (com.google.android.exoplayer2.audio.h[]) arrayList.toArray(new com.google.android.exoplayer2.audio.h[size]);
        this.I = new ByteBuffer[size];
        L();
    }

    private void q0(ByteBuffer byteBuffer, long j6) throws r.d {
        int iR0;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer2 = this.L;
            if (byteBuffer2 != null) {
                com.google.android.exoplayer2.util.a.a(byteBuffer2 == byteBuffer);
            } else {
                this.L = byteBuffer;
                if (com.google.android.exoplayer2.util.s0.f4801a < 21) {
                    int iRemaining = byteBuffer.remaining();
                    byte[] bArr = this.M;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.M = new byte[iRemaining];
                    }
                    int iPosition = byteBuffer.position();
                    byteBuffer.get(this.M, 0, iRemaining);
                    byteBuffer.position(iPosition);
                    this.N = 0;
                }
            }
            int iRemaining2 = byteBuffer.remaining();
            if (com.google.android.exoplayer2.util.s0.f4801a < 21) {
                int iC = this.f3575i.c(this.A);
                if (iC > 0) {
                    iR0 = this.f3584r.write(this.M, this.N, Math.min(iRemaining2, iC));
                    if (iR0 > 0) {
                        this.N += iR0;
                        byteBuffer.position(byteBuffer.position() + iR0);
                    }
                } else {
                    iR0 = 0;
                }
            } else if (this.U) {
                com.google.android.exoplayer2.util.a.g(j6 != -9223372036854775807L);
                iR0 = s0(this.f3584r, byteBuffer, iRemaining2, j6);
            } else {
                iR0 = r0(this.f3584r, byteBuffer, iRemaining2);
            }
            this.V = SystemClock.elapsedRealtime();
            if (iR0 < 0) {
                if (Y(iR0)) {
                    e0();
                }
                throw new r.d(iR0);
            }
            if (b0(this.f3584r)) {
                long j7 = this.B;
                if (j7 > 0) {
                    this.X = false;
                }
                if (this.R && this.f3580n != null && iR0 < iRemaining2 && !this.X) {
                    this.f3580n.d(this.f3575i.e(j7));
                }
            }
            int i6 = this.f3583q.f3598c;
            if (i6 == 0) {
                this.A += (long) iR0;
            }
            if (iR0 == iRemaining2) {
                if (i6 != 0) {
                    com.google.android.exoplayer2.util.a.g(byteBuffer == this.J);
                    this.B += (long) (this.C * this.K);
                }
                this.L = null;
            }
        }
    }

    private static int r0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i6) {
        return audioTrack.write(byteBuffer, i6, 1);
    }

    private int s0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i6, long j6) {
        if (com.google.android.exoplayer2.util.s0.f4801a >= 26) {
            return audioTrack.write(byteBuffer, i6, 1, j6 * 1000);
        }
        if (this.f3589w == null) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            this.f3589w = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
            this.f3589w.putInt(1431633921);
        }
        if (this.f3590x == 0) {
            this.f3589w.putInt(4, i6);
            this.f3589w.putLong(8, j6 * 1000);
            this.f3589w.position(0);
            this.f3590x = i6;
        }
        int iRemaining = this.f3589w.remaining();
        if (iRemaining > 0) {
            int iWrite = audioTrack.write(this.f3589w, iRemaining, 1);
            if (iWrite < 0) {
                this.f3590x = 0;
                return iWrite;
            }
            if (iWrite < iRemaining) {
                return 0;
            }
        }
        int iR0 = r0(audioTrack, byteBuffer, i6);
        if (iR0 < 0) {
            this.f3590x = 0;
            return iR0;
        }
        this.f3590x -= iR0;
        return iR0;
    }

    public boolean T() {
        return S().f3610b;
    }

    @Override // com.google.android.exoplayer2.audio.r
    public boolean a(com.google.android.exoplayer2.s0 s0Var) {
        return s(s0Var) != 0;
    }

    @Override // com.google.android.exoplayer2.audio.r
    public com.google.android.exoplayer2.h1 b() {
        return this.f3577k ? this.f3588v : N();
    }

    @Override // com.google.android.exoplayer2.audio.r
    public void c() {
        flush();
        i0();
        for (com.google.android.exoplayer2.audio.h hVar : this.f3572f) {
            hVar.c();
        }
        for (com.google.android.exoplayer2.audio.h hVar2 : this.f3573g) {
            hVar2.c();
        }
        this.S = 0;
        this.R = false;
        this.W = false;
    }

    @Override // com.google.android.exoplayer2.audio.r
    public boolean d() {
        return !Z() || (this.P && !j());
    }

    @Override // com.google.android.exoplayer2.audio.r
    public void flush() {
        if (Z()) {
            j0();
            if (this.f3575i.j()) {
                this.f3584r.pause();
            }
            if (b0(this.f3584r)) {
                ((i) com.google.android.exoplayer2.util.a.e(this.f3579m)).b(this.f3584r);
            }
            AudioTrack audioTrack = this.f3584r;
            this.f3584r = null;
            d dVar = this.f3582p;
            if (dVar != null) {
                this.f3583q = dVar;
                this.f3582p = null;
            }
            this.f3575i.r();
            this.f3574h.close();
            new a("ExoPlayer:AudioTrackReleaseThread", audioTrack).start();
        }
    }

    @Override // com.google.android.exoplayer2.audio.r
    public void h(com.google.android.exoplayer2.h1 h1Var) {
        com.google.android.exoplayer2.h1 h1Var2 = new com.google.android.exoplayer2.h1(com.google.android.exoplayer2.util.s0.q(h1Var.f3906a, 0.1f, 8.0f), com.google.android.exoplayer2.util.s0.q(h1Var.f3907b, 0.1f, 8.0f));
        if (!this.f3577k || com.google.android.exoplayer2.util.s0.f4801a < 23) {
            k0(h1Var2, T());
        } else {
            l0(h1Var2);
        }
    }

    @Override // com.google.android.exoplayer2.audio.r
    public void i() {
        if (!this.P && Z() && K()) {
            f0();
            this.P = true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.r
    public boolean j() {
        return Z() && this.f3575i.i(V());
    }

    @Override // com.google.android.exoplayer2.audio.r
    public void k(int i6) {
        if (this.S != i6) {
            this.S = i6;
            flush();
        }
    }

    @Override // com.google.android.exoplayer2.audio.r
    public void l() {
        this.R = true;
        if (Z()) {
            this.f3575i.v();
            this.f3584r.play();
        }
    }

    @Override // com.google.android.exoplayer2.audio.r
    public boolean m(ByteBuffer byteBuffer, long j6, int i6) throws r.d, r.b {
        ByteBuffer byteBuffer2 = this.J;
        com.google.android.exoplayer2.util.a.a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.f3582p != null) {
            if (!K()) {
                return false;
            }
            if (this.f3582p.b(this.f3583q)) {
                this.f3583q = this.f3582p;
                this.f3582p = null;
                if (b0(this.f3584r)) {
                    this.f3584r.setOffloadEndOfStream();
                    AudioTrack audioTrack = this.f3584r;
                    com.google.android.exoplayer2.s0 s0Var = this.f3583q.f3596a;
                    audioTrack.setOffloadDelayPadding(s0Var.D, s0Var.E);
                    this.X = true;
                }
            } else {
                f0();
                if (j()) {
                    return false;
                }
                flush();
            }
            G(j6);
        }
        if (!Z()) {
            W();
        }
        if (this.E) {
            this.F = Math.max(0L, j6);
            this.D = false;
            this.E = false;
            if (this.f3577k && com.google.android.exoplayer2.util.s0.f4801a >= 23) {
                l0(this.f3588v);
            }
            G(j6);
            if (this.R) {
                l();
            }
        }
        if (!this.f3575i.l(V())) {
            return false;
        }
        if (this.J == null) {
            com.google.android.exoplayer2.util.a.a(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            d dVar = this.f3583q;
            if (dVar.f3598c != 0 && this.C == 0) {
                int iQ = Q(dVar.f3602g, byteBuffer);
                this.C = iQ;
                if (iQ == 0) {
                    return true;
                }
            }
            if (this.f3586t != null) {
                if (!K()) {
                    return false;
                }
                G(j6);
                this.f3586t = null;
            }
            long jN = this.F + this.f3583q.n(U() - this.f3571e.n());
            if (!this.D && Math.abs(jN - j6) > 200000) {
                StringBuilder sb = new StringBuilder(80);
                sb.append("Discontinuity detected [expected ");
                sb.append(jN);
                sb.append(", got ");
                sb.append(j6);
                sb.append("]");
                com.google.android.exoplayer2.util.n.c("AudioTrack", sb.toString());
                this.D = true;
            }
            if (this.D) {
                if (!K()) {
                    return false;
                }
                long j7 = j6 - jN;
                this.F += j7;
                this.D = false;
                G(j6);
                r.c cVar = this.f3580n;
                if (cVar != null && j7 != 0) {
                    cVar.e();
                }
            }
            if (this.f3583q.f3598c == 0) {
                this.f3591y += (long) byteBuffer.remaining();
            } else {
                this.f3592z += (long) (this.C * i6);
            }
            this.J = byteBuffer;
            this.K = i6;
        }
        g0(j6);
        if (!this.J.hasRemaining()) {
            this.J = null;
            this.K = 0;
            return true;
        }
        if (!this.f3575i.k(V())) {
            return false;
        }
        com.google.android.exoplayer2.util.n.h("AudioTrack", "Resetting stalled audio track");
        flush();
        return true;
    }

    @Override // com.google.android.exoplayer2.audio.r
    public void n() {
        this.R = false;
        if (Z() && this.f3575i.q()) {
            this.f3584r.pause();
        }
    }

    @Override // com.google.android.exoplayer2.audio.r
    public long o(boolean z5) {
        if (!Z() || this.E) {
            return Long.MIN_VALUE;
        }
        return I(H(Math.min(this.f3575i.d(z5), this.f3583q.i(V()))));
    }

    @Override // com.google.android.exoplayer2.audio.r
    public void p() {
        if (this.U) {
            this.U = false;
            this.S = 0;
            flush();
        }
    }

    @Override // com.google.android.exoplayer2.audio.r
    public void q(r.c cVar) {
        this.f3580n = cVar;
    }

    @Override // com.google.android.exoplayer2.audio.r
    public void r(com.google.android.exoplayer2.audio.e eVar) {
        if (this.f3585s.equals(eVar)) {
            return;
        }
        this.f3585s = eVar;
        if (this.U) {
            return;
        }
        flush();
        this.S = 0;
    }

    @Override // com.google.android.exoplayer2.audio.r
    public int s(com.google.android.exoplayer2.s0 s0Var) {
        if (!"audio/raw".equals(s0Var.f4184n)) {
            return ((this.f3578l && !this.W && c0(s0Var, this.f3585s)) || d0(s0Var, this.f3567a)) ? 2 : 0;
        }
        boolean zN0 = com.google.android.exoplayer2.util.s0.n0(s0Var.C);
        int i6 = s0Var.C;
        if (zN0) {
            return (i6 == 2 || (this.f3569c && i6 == 4)) ? 2 : 1;
        }
        StringBuilder sb = new StringBuilder(33);
        sb.append("Invalid PCM encoding: ");
        sb.append(i6);
        com.google.android.exoplayer2.util.n.h("AudioTrack", sb.toString());
        return 0;
    }

    @Override // com.google.android.exoplayer2.audio.r
    public void t(com.google.android.exoplayer2.s0 s0Var, int i6, int[] iArr) throws r.a {
        int i7;
        com.google.android.exoplayer2.audio.h[] hVarArr;
        int iIntValue;
        int i8;
        int iD;
        int i9;
        int i10;
        boolean z5;
        int[] iArr2;
        if ("audio/raw".equals(s0Var.f4184n)) {
            com.google.android.exoplayer2.util.a.a(com.google.android.exoplayer2.util.s0.n0(s0Var.C));
            int iA0 = com.google.android.exoplayer2.util.s0.a0(s0Var.C, s0Var.A);
            boolean z6 = this.f3569c && com.google.android.exoplayer2.util.s0.m0(s0Var.C);
            com.google.android.exoplayer2.audio.h[] hVarArr2 = z6 ? this.f3573g : this.f3572f;
            boolean z7 = true ^ z6;
            this.f3571e.p(s0Var.D, s0Var.E);
            if (com.google.android.exoplayer2.util.s0.f4801a < 21 && s0Var.A == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i11 = 0; i11 < 6; i11++) {
                    iArr2[i11] = i11;
                }
            } else {
                iArr2 = iArr;
            }
            this.f3570d.n(iArr2);
            h.a aVar = new h.a(s0Var.B, s0Var.A, s0Var.C);
            for (com.google.android.exoplayer2.audio.h hVar : hVarArr2) {
                try {
                    h.a aVarG = hVar.g(aVar);
                    if (hVar.e()) {
                        aVar = aVarG;
                    }
                } catch (h.b e6) {
                    throw new r.a(e6);
                }
            }
            int i12 = aVar.f3531c;
            i8 = aVar.f3529a;
            iIntValue = com.google.android.exoplayer2.util.s0.G(aVar.f3530b);
            int iA02 = com.google.android.exoplayer2.util.s0.a0(i12, aVar.f3530b);
            z5 = z7;
            hVarArr = hVarArr2;
            iD = i12;
            i7 = iA0;
            i10 = iA02;
            i9 = 0;
        } else {
            com.google.android.exoplayer2.audio.h[] hVarArr3 = new com.google.android.exoplayer2.audio.h[0];
            int i13 = s0Var.B;
            i7 = -1;
            if (this.f3578l && c0(s0Var, this.f3585s)) {
                hVarArr = hVarArr3;
                iD = com.google.android.exoplayer2.util.q.d((String) com.google.android.exoplayer2.util.a.e(s0Var.f4184n), s0Var.f4181k);
                iIntValue = com.google.android.exoplayer2.util.s0.G(s0Var.A);
                i10 = -1;
                z5 = false;
                i8 = i13;
                i9 = 1;
            } else {
                Pair pairP = P(s0Var, this.f3567a);
                if (pairP == null) {
                    String strValueOf = String.valueOf(s0Var);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 37);
                    sb.append("Unable to configure passthrough for: ");
                    sb.append(strValueOf);
                    throw new r.a(sb.toString());
                }
                int iIntValue2 = ((Integer) pairP.first).intValue();
                hVarArr = hVarArr3;
                iIntValue = ((Integer) pairP.second).intValue();
                i8 = i13;
                iD = iIntValue2;
                i9 = 2;
                i10 = -1;
                z5 = false;
            }
        }
        if (iD == 0) {
            String strValueOf2 = String.valueOf(s0Var);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 48);
            sb2.append("Invalid output encoding (mode=");
            sb2.append(i9);
            sb2.append(") for: ");
            sb2.append(strValueOf2);
            throw new r.a(sb2.toString());
        }
        if (iIntValue != 0) {
            this.W = false;
            d dVar = new d(s0Var, i7, i9, i10, i8, iIntValue, iD, i6, this.f3577k, z5, hVarArr);
            if (Z()) {
                this.f3582p = dVar;
                return;
            } else {
                this.f3583q = dVar;
                return;
            }
        }
        String strValueOf3 = String.valueOf(s0Var);
        StringBuilder sb3 = new StringBuilder(strValueOf3.length() + 54);
        sb3.append("Invalid output channel config (mode=");
        sb3.append(i9);
        sb3.append(") for: ");
        sb3.append(strValueOf3);
        throw new r.a(sb3.toString());
    }

    @Override // com.google.android.exoplayer2.audio.r
    public void u() {
        if (com.google.android.exoplayer2.util.s0.f4801a < 25) {
            flush();
            return;
        }
        if (Z()) {
            j0();
            if (this.f3575i.j()) {
                this.f3584r.pause();
            }
            this.f3584r.flush();
            this.f3575i.r();
            t tVar = this.f3575i;
            AudioTrack audioTrack = this.f3584r;
            d dVar = this.f3583q;
            tVar.t(audioTrack, dVar.f3598c == 2, dVar.f3602g, dVar.f3599d, dVar.f3603h);
            this.E = true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.r
    public void v(boolean z5) {
        k0(N(), z5);
    }

    @Override // com.google.android.exoplayer2.audio.r
    public void w(u uVar) {
        if (this.T.equals(uVar)) {
            return;
        }
        int i6 = uVar.f3666a;
        float f6 = uVar.f3667b;
        AudioTrack audioTrack = this.f3584r;
        if (audioTrack != null) {
            if (this.T.f3666a != i6) {
                audioTrack.attachAuxEffect(i6);
            }
            if (i6 != 0) {
                this.f3584r.setAuxEffectSendLevel(f6);
            }
        }
        this.T = uVar;
    }

    @Override // com.google.android.exoplayer2.audio.r
    public void x() {
        this.D = true;
    }

    @Override // com.google.android.exoplayer2.audio.r
    public void y(float f6) {
        if (this.G != f6) {
            this.G = f6;
            m0();
        }
    }

    @Override // com.google.android.exoplayer2.audio.r
    public void z(int i6) {
        com.google.android.exoplayer2.util.a.g(com.google.android.exoplayer2.util.s0.f4801a >= 21);
        if (this.U && this.S == i6) {
            return;
        }
        this.U = true;
        this.S = i6;
        flush();
    }
}
