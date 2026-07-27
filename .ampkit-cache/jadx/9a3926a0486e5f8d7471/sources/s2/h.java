package s2;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import com.google.android.exoplayer2.mediacodec.x;
import com.google.android.exoplayer2.mediacodec.y;
import com.google.android.exoplayer2.o1;
import com.google.android.exoplayer2.t0;
import com.google.android.exoplayer2.util.l0;
import com.google.android.exoplayer2.util.s0;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import s2.u;

/* JADX INFO: loaded from: classes.dex */
public class h extends com.google.android.exoplayer2.mediacodec.m {

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    private static final int[] f13459t1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    private static final Method f13460u1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private static boolean f13461v1;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    private static boolean f13462w1;
    private final Context H0;
    private final k I0;
    private final u.a J0;
    private final long K0;
    private final int L0;
    private final boolean M0;
    private a N0;
    private boolean O0;
    private boolean P0;
    private Surface Q0;
    private float R0;
    private Surface S0;
    private boolean T0;
    private int U0;
    private boolean V0;
    private boolean W0;
    private boolean X0;
    private long Y0;
    private long Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private long f13463a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f13464b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private int f13465c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private int f13466d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private long f13467e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private long f13468f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private int f13469g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private int f13470h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private int f13471i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    private int f13472j1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private float f13473k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private float f13474l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    private int f13475m1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    private int f13476n1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    private int f13477o1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private float f13478p1;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    private boolean f13479q1;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    private int f13480r1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    b f13481s1;

    protected static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f13482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f13483b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f13484c;

        public a(int i6, int i7, int i8) {
            this.f13482a = i6;
            this.f13483b = i7;
            this.f13484c = i8;
        }
    }

    private final class b implements MediaCodec.OnFrameRenderedListener, Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f13485a;

        public b(MediaCodec mediaCodec) {
            Handler handlerY = s0.y(this);
            this.f13485a = handlerY;
            mediaCodec.setOnFrameRenderedListener(this, handlerY);
        }

        private void a(long j6) {
            h hVar = h.this;
            if (this != hVar.f13481s1) {
                return;
            }
            if (j6 == Long.MAX_VALUE) {
                hVar.S1();
                return;
            }
            try {
                hVar.R1(j6);
            } catch (com.google.android.exoplayer2.t e6) {
                h.this.h1(e6);
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            a(s0.R0(message.arg1, message.arg2));
            return true;
        }

        @Override // android.media.MediaCodec.OnFrameRenderedListener
        public void onFrameRendered(MediaCodec mediaCodec, long j6, long j7) {
            if (s0.f4801a >= 30) {
                a(j6);
            } else {
                this.f13485a.sendMessageAtFrontOfQueue(Message.obtain(this.f13485a, 0, (int) (j6 >> 32), (int) j6));
            }
        }
    }

    static {
        Method method;
        if (s0.f4801a >= 30) {
            try {
                method = Surface.class.getMethod("setFrameRate", Float.TYPE, Integer.TYPE);
            } catch (NoSuchMethodException unused) {
                method = null;
            }
        } else {
            method = null;
        }
        f13460u1 = method;
    }

    public h(Context context, com.google.android.exoplayer2.mediacodec.o oVar, long j6, boolean z5, Handler handler, u uVar, int i6) {
        super(2, oVar, z5, 30.0f);
        this.K0 = j6;
        this.L0 = i6;
        Context applicationContext = context.getApplicationContext();
        this.H0 = applicationContext;
        this.I0 = new k(applicationContext);
        this.J0 = new u.a(handler, uVar);
        this.M0 = y1();
        this.Z0 = -9223372036854775807L;
        this.f13470h1 = -1;
        this.f13471i1 = -1;
        this.f13473k1 = -1.0f;
        this.U0 = 1;
        u1();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x0811  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0018  */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean A1() {
        /*
            Method dump skipped, instruction units count: 3010
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s2.h.A1():boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int B1(com.google.android.exoplayer2.mediacodec.j jVar, String str, int i6, int i7) {
        int i8;
        int iL;
        if (i6 == -1 || i7 == -1) {
            return -1;
        }
        str.hashCode();
        i8 = 4;
        switch (str) {
            case "video/3gpp":
            case "video/mp4v-es":
            case "video/x-vnd.on2.vp8":
                iL = i6 * i7;
                i8 = 2;
                break;
            case "video/hevc":
            case "video/x-vnd.on2.vp9":
                iL = i6 * i7;
                break;
            case "video/avc":
                String str2 = s0.f4804d;
                if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(s0.f4803c) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !jVar.f3995g)))) {
                    iL = s0.l(i6, 16) * s0.l(i7, 16) * 16 * 16;
                    i8 = 2;
                    break;
                }
                break;
        }
        return -1;
    }

    private static Point C1(com.google.android.exoplayer2.mediacodec.j jVar, com.google.android.exoplayer2.s0 s0Var) {
        int i6 = s0Var.f4190t;
        int i7 = s0Var.f4189s;
        boolean z5 = i6 > i7;
        int i8 = z5 ? i6 : i7;
        if (z5) {
            i6 = i7;
        }
        float f6 = i6 / i8;
        for (int i9 : f13459t1) {
            int i10 = (int) (i9 * f6);
            if (i9 <= i8 || i10 <= i6) {
                break;
            }
            if (s0.f4801a >= 21) {
                int i11 = z5 ? i10 : i9;
                if (!z5) {
                    i9 = i10;
                }
                Point pointB = jVar.b(i11, i9);
                if (jVar.t(pointB.x, pointB.y, s0Var.f4191u)) {
                    return pointB;
                }
            } else {
                try {
                    int iL = s0.l(i9, 16) * 16;
                    int iL2 = s0.l(i10, 16) * 16;
                    if (iL * iL2 <= x.N()) {
                        int i12 = z5 ? iL2 : iL;
                        if (!z5) {
                            iL = iL2;
                        }
                        return new Point(i12, iL);
                    }
                } catch (x.c unused) {
                }
            }
        }
        return null;
    }

    private static List E1(com.google.android.exoplayer2.mediacodec.o oVar, com.google.android.exoplayer2.s0 s0Var, boolean z5, boolean z6) {
        Pair pairQ;
        String str;
        String str2 = s0Var.f4184n;
        if (str2 == null) {
            return Collections.emptyList();
        }
        List listU = x.u(oVar.a(str2, z5, z6), s0Var);
        if ("video/dolby-vision".equals(str2) && (pairQ = x.q(s0Var)) != null) {
            int iIntValue = ((Integer) pairQ.first).intValue();
            if (iIntValue != 16 && iIntValue != 256) {
                str = iIntValue == 512 ? "video/avc" : "video/hevc";
            }
            listU.addAll(oVar.a(str, z5, z6));
        }
        return Collections.unmodifiableList(listU);
    }

    protected static int F1(com.google.android.exoplayer2.mediacodec.j jVar, com.google.android.exoplayer2.s0 s0Var) {
        if (s0Var.f4185o == -1) {
            return B1(jVar, s0Var.f4184n, s0Var.f4189s, s0Var.f4190t);
        }
        int size = s0Var.f4186p.size();
        int length = 0;
        for (int i6 = 0; i6 < size; i6++) {
            length += ((byte[]) s0Var.f4186p.get(i6)).length;
        }
        return s0Var.f4185o + length;
    }

    private static boolean H1(long j6) {
        return j6 < -30000;
    }

    private static boolean I1(long j6) {
        return j6 < -500000;
    }

    private void K1() {
        if (this.f13464b1 > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.J0.k(this.f13464b1, jElapsedRealtime - this.f13463a1);
            this.f13464b1 = 0;
            this.f13463a1 = jElapsedRealtime;
        }
    }

    private void M1() {
        int i6 = this.f13469g1;
        if (i6 != 0) {
            this.J0.w(this.f13468f1, i6);
            this.f13468f1 = 0L;
            this.f13469g1 = 0;
        }
    }

    private void N1() {
        int i6 = this.f13470h1;
        if (i6 == -1 && this.f13471i1 == -1) {
            return;
        }
        if (this.f13475m1 == i6 && this.f13476n1 == this.f13471i1 && this.f13477o1 == this.f13472j1 && this.f13478p1 == this.f13473k1) {
            return;
        }
        this.J0.x(i6, this.f13471i1, this.f13472j1, this.f13473k1);
        this.f13475m1 = this.f13470h1;
        this.f13476n1 = this.f13471i1;
        this.f13477o1 = this.f13472j1;
        this.f13478p1 = this.f13473k1;
    }

    private void O1() {
        if (this.T0) {
            this.J0.v(this.Q0);
        }
    }

    private void P1() {
        int i6 = this.f13475m1;
        if (i6 == -1 && this.f13476n1 == -1) {
            return;
        }
        this.J0.x(i6, this.f13476n1, this.f13477o1, this.f13478p1);
    }

    private void Q1(long j6, long j7, com.google.android.exoplayer2.s0 s0Var) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S1() {
        g1();
    }

    private static void V1(MediaCodec mediaCodec, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        mediaCodec.setParameters(bundle);
    }

    private void W1() {
        this.Z0 = this.K0 > 0 ? SystemClock.elapsedRealtime() + this.K0 : -9223372036854775807L;
    }

    private void Y1(Surface surface) throws com.google.android.exoplayer2.t {
        if (surface == null) {
            Surface surface2 = this.S0;
            if (surface2 != null) {
                surface = surface2;
            } else {
                com.google.android.exoplayer2.mediacodec.j jVarO0 = o0();
                if (jVarO0 != null && d2(jVarO0)) {
                    surface = d.g(this.H0, jVarO0.f3995g);
                    this.S0 = surface;
                }
            }
        }
        if (this.Q0 == surface) {
            if (surface == null || surface == this.S0) {
                return;
            }
            P1();
            O1();
            return;
        }
        v1();
        this.Q0 = surface;
        this.T0 = false;
        g2(true);
        int state = getState();
        MediaCodec mediaCodecM0 = m0();
        if (mediaCodecM0 != null) {
            if (s0.f4801a < 23 || surface == null || this.O0) {
                Y0();
                I0();
            } else {
                X1(mediaCodecM0, surface);
            }
        }
        if (surface == null || surface == this.S0) {
            u1();
            t1();
            return;
        }
        P1();
        t1();
        if (state == 2) {
            W1();
        }
    }

    private void Z1(Surface surface, float f6) {
        Method method = f13460u1;
        if (method == null) {
            com.google.android.exoplayer2.util.n.c("MediaCodecVideoRenderer", "Failed to call Surface.setFrameRate (method does not exist)");
        }
        try {
            method.invoke(surface, Float.valueOf(f6), Integer.valueOf(f6 == 0.0f ? 0 : 1));
        } catch (Exception e6) {
            com.google.android.exoplayer2.util.n.d("MediaCodecVideoRenderer", "Failed to call Surface.setFrameRate", e6);
        }
    }

    private boolean d2(com.google.android.exoplayer2.mediacodec.j jVar) {
        return s0.f4801a >= 23 && !this.f13479q1 && !w1(jVar.f3989a) && (!jVar.f3995g || d.f(this.H0));
    }

    private void g2(boolean z5) {
        Surface surface;
        if (s0.f4801a < 30 || (surface = this.Q0) == null || surface == this.S0) {
            return;
        }
        float fW0 = getState() == 2 && (this.f13474l1 > (-1.0f) ? 1 : (this.f13474l1 == (-1.0f) ? 0 : -1)) != 0 ? this.f13474l1 * w0() : 0.0f;
        if (this.R0 != fW0 || z5) {
            this.R0 = fW0;
            Z1(this.Q0, fW0);
        }
    }

    private void t1() {
        MediaCodec mediaCodecM0;
        this.V0 = false;
        if (s0.f4801a < 23 || !this.f13479q1 || (mediaCodecM0 = m0()) == null) {
            return;
        }
        this.f13481s1 = new b(mediaCodecM0);
    }

    private void u1() {
        this.f13475m1 = -1;
        this.f13476n1 = -1;
        this.f13478p1 = -1.0f;
        this.f13477o1 = -1;
    }

    private void v1() {
        Surface surface;
        if (s0.f4801a < 30 || (surface = this.Q0) == null || surface == this.S0 || this.R0 == 0.0f) {
            return;
        }
        this.R0 = 0.0f;
        Z1(surface, 0.0f);
    }

    private static void x1(MediaFormat mediaFormat, int i6) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i6);
    }

    private static boolean y1() {
        return "NVIDIA".equals(s0.f4803c);
    }

    @Override // com.google.android.exoplayer2.mediacodec.m
    protected void A0(com.google.android.exoplayer2.decoder.j jVar) {
        if (this.P0) {
            ByteBuffer byteBuffer = (ByteBuffer) com.google.android.exoplayer2.util.a.e(jVar.f3731e);
            if (byteBuffer.remaining() >= 7) {
                byte b6 = byteBuffer.get();
                short s5 = byteBuffer.getShort();
                short s6 = byteBuffer.getShort();
                byte b7 = byteBuffer.get();
                byte b8 = byteBuffer.get();
                byteBuffer.position(0);
                if (b6 == -75 && s5 == 60 && s6 == 1 && b7 == 4 && b8 == 0) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    V1(m0(), bArr);
                }
            }
        }
    }

    protected a D1(com.google.android.exoplayer2.mediacodec.j jVar, com.google.android.exoplayer2.s0 s0Var, com.google.android.exoplayer2.s0[] s0VarArr) {
        int iB1;
        int iMax = s0Var.f4189s;
        int iMax2 = s0Var.f4190t;
        int iF1 = F1(jVar, s0Var);
        if (s0VarArr.length == 1) {
            if (iF1 != -1 && (iB1 = B1(jVar, s0Var.f4184n, s0Var.f4189s, s0Var.f4190t)) != -1) {
                iF1 = Math.min((int) (iF1 * 1.5f), iB1);
            }
            return new a(iMax, iMax2, iF1);
        }
        boolean z5 = false;
        for (com.google.android.exoplayer2.s0 s0Var2 : s0VarArr) {
            if (jVar.o(s0Var, s0Var2, false)) {
                int i6 = s0Var2.f4189s;
                z5 |= i6 == -1 || s0Var2.f4190t == -1;
                iMax = Math.max(iMax, i6);
                iMax2 = Math.max(iMax2, s0Var2.f4190t);
                iF1 = Math.max(iF1, F1(jVar, s0Var2));
            }
        }
        if (z5) {
            StringBuilder sb = new StringBuilder(66);
            sb.append("Resolutions unknown. Codec max resolution: ");
            sb.append(iMax);
            sb.append("x");
            sb.append(iMax2);
            com.google.android.exoplayer2.util.n.h("MediaCodecVideoRenderer", sb.toString());
            Point pointC1 = C1(jVar, s0Var);
            if (pointC1 != null) {
                iMax = Math.max(iMax, pointC1.x);
                iMax2 = Math.max(iMax2, pointC1.y);
                iF1 = Math.max(iF1, B1(jVar, s0Var.f4184n, iMax, iMax2));
                StringBuilder sb2 = new StringBuilder(57);
                sb2.append("Codec max resolution adjusted to: ");
                sb2.append(iMax);
                sb2.append("x");
                sb2.append(iMax2);
                com.google.android.exoplayer2.util.n.h("MediaCodecVideoRenderer", sb2.toString());
            }
        }
        return new a(iMax, iMax2, iF1);
    }

    @Override // com.google.android.exoplayer2.mediacodec.m, com.google.android.exoplayer2.o
    protected void G() {
        u1();
        t1();
        this.T0 = false;
        this.I0.d();
        this.f13481s1 = null;
        try {
            super.G();
        } finally {
            this.J0.j(this.C0);
        }
    }

    protected MediaFormat G1(com.google.android.exoplayer2.s0 s0Var, String str, a aVar, float f6, boolean z5, int i6) {
        Pair pairQ;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", s0Var.f4189s);
        mediaFormat.setInteger("height", s0Var.f4190t);
        y.e(mediaFormat, s0Var.f4186p);
        y.c(mediaFormat, "frame-rate", s0Var.f4191u);
        y.d(mediaFormat, "rotation-degrees", s0Var.f4192v);
        y.b(mediaFormat, s0Var.f4196z);
        if ("video/dolby-vision".equals(s0Var.f4184n) && (pairQ = x.q(s0Var)) != null) {
            y.d(mediaFormat, "profile", ((Integer) pairQ.first).intValue());
        }
        mediaFormat.setInteger("max-width", aVar.f13482a);
        mediaFormat.setInteger("max-height", aVar.f13483b);
        y.d(mediaFormat, "max-input-size", aVar.f13484c);
        if (s0.f4801a >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f6 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f6);
            }
        }
        if (z5) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i6 != 0) {
            x1(mediaFormat, i6);
        }
        return mediaFormat;
    }

    @Override // com.google.android.exoplayer2.mediacodec.m, com.google.android.exoplayer2.o
    protected void H(boolean z5, boolean z6) {
        super.H(z5, z6);
        int i6 = this.f13480r1;
        int i7 = B().f4153a;
        this.f13480r1 = i7;
        this.f13479q1 = i7 != 0;
        if (i7 != i6) {
            Y0();
        }
        this.J0.l(this.C0);
        this.I0.e();
        this.W0 = z6;
        this.X0 = false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.m, com.google.android.exoplayer2.o
    protected void I(long j6, boolean z5) throws com.google.android.exoplayer2.t {
        super.I(j6, z5);
        t1();
        this.Y0 = -9223372036854775807L;
        this.f13465c1 = 0;
        if (z5) {
            W1();
        } else {
            this.Z0 = -9223372036854775807L;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.m, com.google.android.exoplayer2.o
    protected void J() {
        try {
            super.J();
            Surface surface = this.S0;
            if (surface != null) {
                if (this.Q0 == surface) {
                    this.Q0 = null;
                }
                surface.release();
                this.S0 = null;
            }
        } catch (Throwable th) {
            if (this.S0 != null) {
                Surface surface2 = this.Q0;
                Surface surface3 = this.S0;
                if (surface2 == surface3) {
                    this.Q0 = null;
                }
                surface3.release();
                this.S0 = null;
            }
            throw th;
        }
    }

    protected boolean J1(MediaCodec mediaCodec, int i6, long j6, long j7, boolean z5) throws com.google.android.exoplayer2.t {
        int iO = O(j7);
        if (iO == 0) {
            return false;
        }
        com.google.android.exoplayer2.decoder.h hVar = this.C0;
        hVar.f3724i++;
        int i7 = this.f13466d1 + iO;
        if (z5) {
            hVar.f3721f += i7;
        } else {
            f2(i7);
        }
        j0();
        return true;
    }

    @Override // com.google.android.exoplayer2.mediacodec.m, com.google.android.exoplayer2.o
    protected void K() {
        super.K();
        this.f13464b1 = 0;
        this.f13463a1 = SystemClock.elapsedRealtime();
        this.f13467e1 = SystemClock.elapsedRealtime() * 1000;
        this.f13468f1 = 0L;
        this.f13469g1 = 0;
        g2(false);
    }

    @Override // com.google.android.exoplayer2.mediacodec.m, com.google.android.exoplayer2.o
    protected void L() {
        this.Z0 = -9223372036854775807L;
        K1();
        M1();
        v1();
        super.L();
    }

    @Override // com.google.android.exoplayer2.mediacodec.m
    protected void L0(String str, long j6, long j7) {
        this.J0.i(str, j6, j7);
        this.O0 = w1(str);
        this.P0 = ((com.google.android.exoplayer2.mediacodec.j) com.google.android.exoplayer2.util.a.e(o0())).m();
    }

    void L1() {
        this.X0 = true;
        if (this.V0) {
            return;
        }
        this.V0 = true;
        this.J0.v(this.Q0);
        this.T0 = true;
    }

    @Override // com.google.android.exoplayer2.mediacodec.m
    protected void M0(t0 t0Var) throws com.google.android.exoplayer2.t {
        super.M0(t0Var);
        this.J0.m(t0Var.f4569b);
    }

    @Override // com.google.android.exoplayer2.mediacodec.m
    protected void N0(com.google.android.exoplayer2.s0 s0Var, MediaFormat mediaFormat) {
        MediaCodec mediaCodecM0 = m0();
        if (mediaCodecM0 != null) {
            mediaCodecM0.setVideoScalingMode(this.U0);
        }
        if (this.f13479q1) {
            this.f13470h1 = s0Var.f4189s;
            this.f13471i1 = s0Var.f4190t;
        } else {
            com.google.android.exoplayer2.util.a.e(mediaFormat);
            boolean z5 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            this.f13470h1 = z5 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            this.f13471i1 = z5 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        }
        float f6 = s0Var.f4193w;
        this.f13473k1 = f6;
        if (s0.f4801a >= 21) {
            int i6 = s0Var.f4192v;
            if (i6 == 90 || i6 == 270) {
                int i7 = this.f13470h1;
                this.f13470h1 = this.f13471i1;
                this.f13471i1 = i7;
                this.f13473k1 = 1.0f / f6;
            }
        } else {
            this.f13472j1 = s0Var.f4192v;
        }
        this.f13474l1 = s0Var.f4191u;
        g2(false);
    }

    @Override // com.google.android.exoplayer2.mediacodec.m
    protected void O0(long j6) {
        super.O0(j6);
        if (this.f13479q1) {
            return;
        }
        this.f13466d1--;
    }

    @Override // com.google.android.exoplayer2.mediacodec.m
    protected void P0() {
        super.P0();
        t1();
    }

    @Override // com.google.android.exoplayer2.mediacodec.m
    protected int Q(MediaCodec mediaCodec, com.google.android.exoplayer2.mediacodec.j jVar, com.google.android.exoplayer2.s0 s0Var, com.google.android.exoplayer2.s0 s0Var2) {
        if (!jVar.o(s0Var, s0Var2, true)) {
            return 0;
        }
        int i6 = s0Var2.f4189s;
        a aVar = this.N0;
        if (i6 > aVar.f13482a || s0Var2.f4190t > aVar.f13483b || F1(jVar, s0Var2) > this.N0.f13484c) {
            return 0;
        }
        return s0Var.h(s0Var2) ? 3 : 2;
    }

    @Override // com.google.android.exoplayer2.mediacodec.m
    protected void Q0(com.google.android.exoplayer2.decoder.j jVar) {
        boolean z5 = this.f13479q1;
        if (!z5) {
            this.f13466d1++;
        }
        if (s0.f4801a >= 23 || !z5) {
            return;
        }
        R1(jVar.f3730d);
    }

    protected void R1(long j6) {
        q1(j6);
        N1();
        this.C0.f3720e++;
        L1();
        O0(j6);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x008f  */
    @Override // com.google.android.exoplayer2.mediacodec.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected boolean S0(long j6, long j7, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i6, int i7, int i8, long j8, boolean z5, boolean z6, com.google.android.exoplayer2.s0 s0Var) {
        long j9;
        boolean z7;
        long j10;
        boolean z8;
        long j11;
        com.google.android.exoplayer2.util.a.e(mediaCodec);
        if (this.Y0 == -9223372036854775807L) {
            this.Y0 = j6;
        }
        long jZ0 = z0();
        long j12 = j8 - jZ0;
        if (z5 && !z6) {
            e2(mediaCodec, i6, j12);
            return true;
        }
        long j13 = j8 - j6;
        if (this.Q0 == this.S0) {
            if (!H1(j13)) {
                return false;
            }
            e2(mediaCodec, i6, j12);
            h2(j13);
            return true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        long j14 = jElapsedRealtime - this.f13467e1;
        boolean z9 = getState() == 2;
        if (this.X0 ? this.V0 : !(z9 || this.W0)) {
            j9 = jElapsedRealtime;
            z7 = false;
        } else {
            j9 = jElapsedRealtime;
            z7 = true;
        }
        if (this.Z0 != -9223372036854775807L || j6 < jZ0) {
            j10 = j13;
            z8 = false;
        } else {
            if (z7) {
                j10 = j13;
            } else {
                if (z9) {
                    j10 = j13;
                    if (c2(j10, j14)) {
                    }
                }
                z8 = false;
            }
            z8 = true;
        }
        if (z8) {
            long jNanoTime = System.nanoTime();
            Q1(j12, jNanoTime, s0Var);
            if (s0.f4801a >= 21) {
                U1(mediaCodec, i6, j12, jNanoTime);
            } else {
                T1(mediaCodec, i6, j12);
            }
            h2(j10);
            return true;
        }
        if (z9 && j6 != this.Y0) {
            long jNanoTime2 = System.nanoTime();
            long jB = this.I0.b(j8, ((j10 - (j9 - j7)) * 1000) + jNanoTime2);
            long j15 = (jB - jNanoTime2) / 1000;
            boolean z10 = this.Z0 != -9223372036854775807L;
            if (a2(j15, j7, z6) && J1(mediaCodec, i6, j12, j6, z10)) {
                return false;
            }
            if (b2(j15, j7, z6)) {
                if (z10) {
                    e2(mediaCodec, i6, j12);
                } else {
                    z1(mediaCodec, i6, j12);
                }
                j11 = j15;
            } else {
                j11 = j15;
                if (s0.f4801a >= 21) {
                    if (j11 < 50000) {
                        Q1(j12, jB, s0Var);
                        U1(mediaCodec, i6, j12, jB);
                    }
                } else if (j11 < 30000) {
                    if (j11 > 11000) {
                        try {
                            Thread.sleep((j11 - 10000) / 1000);
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            return false;
                        }
                    }
                    Q1(j12, jB, s0Var);
                    T1(mediaCodec, i6, j12);
                }
            }
            h2(j11);
            return true;
        }
        return false;
    }

    protected void T1(MediaCodec mediaCodec, int i6, long j6) {
        N1();
        l0.a("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i6, true);
        l0.c();
        this.f13467e1 = SystemClock.elapsedRealtime() * 1000;
        this.C0.f3720e++;
        this.f13465c1 = 0;
        L1();
    }

    protected void U1(MediaCodec mediaCodec, int i6, long j6, long j7) {
        N1();
        l0.a("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i6, j7);
        l0.c();
        this.f13467e1 = SystemClock.elapsedRealtime() * 1000;
        this.C0.f3720e++;
        this.f13465c1 = 0;
        L1();
    }

    protected void X1(MediaCodec mediaCodec, Surface surface) {
        mediaCodec.setOutputSurface(surface);
    }

    @Override // com.google.android.exoplayer2.mediacodec.m
    protected void a0(com.google.android.exoplayer2.mediacodec.j jVar, com.google.android.exoplayer2.mediacodec.g gVar, com.google.android.exoplayer2.s0 s0Var, MediaCrypto mediaCrypto, float f6) {
        String str = jVar.f3991c;
        a aVarD1 = D1(jVar, s0Var, E());
        this.N0 = aVarD1;
        MediaFormat mediaFormatG1 = G1(s0Var, str, aVarD1, f6, this.M0, this.f13480r1);
        if (this.Q0 == null) {
            if (!d2(jVar)) {
                throw new IllegalStateException();
            }
            if (this.S0 == null) {
                this.S0 = d.g(this.H0, jVar.f3995g);
            }
            this.Q0 = this.S0;
        }
        gVar.e(mediaFormatG1, this.Q0, mediaCrypto, 0);
        if (s0.f4801a < 23 || !this.f13479q1) {
            return;
        }
        this.f13481s1 = new b(gVar.h());
    }

    protected boolean a2(long j6, long j7, boolean z5) {
        return I1(j6) && !z5;
    }

    @Override // com.google.android.exoplayer2.mediacodec.m
    protected com.google.android.exoplayer2.mediacodec.i b0(Throwable th, com.google.android.exoplayer2.mediacodec.j jVar) {
        return new f(th, jVar, this.Q0);
    }

    @Override // com.google.android.exoplayer2.mediacodec.m
    protected void b1() {
        super.b1();
        this.f13466d1 = 0;
    }

    protected boolean b2(long j6, long j7, boolean z5) {
        return H1(j6) && !z5;
    }

    protected boolean c2(long j6, long j7) {
        return H1(j6) && j7 > 100000;
    }

    protected void e2(MediaCodec mediaCodec, int i6, long j6) {
        l0.a("skipVideoBuffer");
        mediaCodec.releaseOutputBuffer(i6, false);
        l0.c();
        this.C0.f3721f++;
    }

    @Override // com.google.android.exoplayer2.n1, com.google.android.exoplayer2.p1
    public String f() {
        return "MediaCodecVideoRenderer";
    }

    protected void f2(int i6) {
        com.google.android.exoplayer2.decoder.h hVar = this.C0;
        hVar.f3722g += i6;
        this.f13464b1 += i6;
        int i7 = this.f13465c1 + i6;
        this.f13465c1 = i7;
        hVar.f3723h = Math.max(i7, hVar.f3723h);
        int i8 = this.L0;
        if (i8 <= 0 || this.f13464b1 < i8) {
            return;
        }
        K1();
    }

    @Override // com.google.android.exoplayer2.mediacodec.m, com.google.android.exoplayer2.n1
    public boolean g() {
        Surface surface;
        if (super.g() && (this.V0 || (((surface = this.S0) != null && this.Q0 == surface) || m0() == null || this.f13479q1))) {
            this.Z0 = -9223372036854775807L;
            return true;
        }
        if (this.Z0 == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.Z0) {
            return true;
        }
        this.Z0 = -9223372036854775807L;
        return false;
    }

    protected void h2(long j6) {
        this.C0.a(j6);
        this.f13468f1 += j6;
        this.f13469g1++;
    }

    @Override // com.google.android.exoplayer2.mediacodec.m
    protected boolean k1(com.google.android.exoplayer2.mediacodec.j jVar) {
        return this.Q0 != null || d2(jVar);
    }

    @Override // com.google.android.exoplayer2.mediacodec.m
    protected int m1(com.google.android.exoplayer2.mediacodec.o oVar, com.google.android.exoplayer2.s0 s0Var) {
        int i6 = 0;
        if (!com.google.android.exoplayer2.util.q.q(s0Var.f4184n)) {
            return o1.a(0);
        }
        boolean z5 = s0Var.f4187q != null;
        List listE1 = E1(oVar, s0Var, z5, false);
        if (z5 && listE1.isEmpty()) {
            listE1 = E1(oVar, s0Var, false, false);
        }
        if (listE1.isEmpty()) {
            return o1.a(1);
        }
        if (!com.google.android.exoplayer2.mediacodec.m.n1(s0Var)) {
            return o1.a(2);
        }
        com.google.android.exoplayer2.mediacodec.j jVar = (com.google.android.exoplayer2.mediacodec.j) listE1.get(0);
        boolean zL = jVar.l(s0Var);
        int i7 = jVar.n(s0Var) ? 16 : 8;
        if (zL) {
            List listE12 = E1(oVar, s0Var, z5, true);
            if (!listE12.isEmpty()) {
                com.google.android.exoplayer2.mediacodec.j jVar2 = (com.google.android.exoplayer2.mediacodec.j) listE12.get(0);
                if (jVar2.l(s0Var) && jVar2.n(s0Var)) {
                    i6 = 32;
                }
            }
        }
        return o1.b(zL ? 4 : 3, i7, i6);
    }

    @Override // com.google.android.exoplayer2.o, com.google.android.exoplayer2.k1.b
    public void p(int i6, Object obj) throws com.google.android.exoplayer2.t {
        if (i6 == 1) {
            Y1((Surface) obj);
            return;
        }
        if (i6 != 4) {
            if (i6 == 6) {
                android.support.v4.media.a.a(obj);
                return;
            } else {
                super.p(i6, obj);
                return;
            }
        }
        this.U0 = ((Integer) obj).intValue();
        MediaCodec mediaCodecM0 = m0();
        if (mediaCodecM0 != null) {
            mediaCodecM0.setVideoScalingMode(this.U0);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.m
    protected boolean p0() {
        return this.f13479q1 && s0.f4801a < 23;
    }

    @Override // com.google.android.exoplayer2.mediacodec.m
    protected float q0(float f6, com.google.android.exoplayer2.s0 s0Var, com.google.android.exoplayer2.s0[] s0VarArr) {
        float fMax = -1.0f;
        for (com.google.android.exoplayer2.s0 s0Var2 : s0VarArr) {
            float f7 = s0Var2.f4191u;
            if (f7 != -1.0f) {
                fMax = Math.max(fMax, f7);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f6;
    }

    @Override // com.google.android.exoplayer2.mediacodec.m, com.google.android.exoplayer2.o, com.google.android.exoplayer2.n1
    public void r(float f6) throws com.google.android.exoplayer2.t {
        super.r(f6);
        g2(false);
    }

    @Override // com.google.android.exoplayer2.mediacodec.m
    protected List r0(com.google.android.exoplayer2.mediacodec.o oVar, com.google.android.exoplayer2.s0 s0Var, boolean z5) {
        return E1(oVar, s0Var, z5, this.f13479q1);
    }

    protected boolean w1(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (h.class) {
            if (!f13461v1) {
                f13462w1 = A1();
                f13461v1 = true;
            }
        }
        return f13462w1;
    }

    protected void z1(MediaCodec mediaCodec, int i6, long j6) {
        l0.a("dropVideoBuffer");
        mediaCodec.releaseOutputBuffer(i6, false);
        l0.c();
        f2(1);
    }
}
