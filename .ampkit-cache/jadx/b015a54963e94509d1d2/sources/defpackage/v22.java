package defpackage;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Display;
import android.view.Surface;
import androidx.annotation.CallSuper;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.location.LocationRequestCompat;
import com.baidu.idl.face.platform.FaceEnvironment;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.facebook.stetho.dumpapp.Framer;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.mediacodec.MediaCodecDecoderException;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.mediacodec.j;
import com.google.android.exoplayer2.mediacodec.k;
import com.google.android.exoplayer2.mediacodec.l;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.video.MediaCodecVideoDecoderException;
import com.google.android.exoplayer2.video.PlaceholderSurface;
import com.google.common.collect.ImmutableList;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.umeng.analytics.pro.ei;
import defpackage.u74;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class v22 extends MediaCodecRenderer {
    private static boolean A1;
    private static boolean B1;
    private static final int[] z1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, FaceEnvironment.VALUE_CROP_WIDTH};
    private final Context P0;
    private final g74 Q0;
    private final u74.a R0;
    private final long S0;
    private final int T0;
    private final boolean U0;
    private b V0;
    private boolean W0;
    private boolean X0;

    @Nullable
    private Surface Y0;

    @Nullable
    private PlaceholderSurface Z0;
    private boolean a1;
    private int b1;
    private boolean c1;
    private boolean d1;
    private boolean e1;
    private long f1;
    private long g1;
    private long h1;
    private int i1;
    private int j1;
    private int k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private long f26972l1;
    private long m1;
    private long n1;
    private int o1;
    private long p1;
    private int q1;
    private int r1;
    private int s1;
    private float t1;

    @Nullable
    private w74 u1;
    private boolean v1;
    private int w1;

    @Nullable
    c x1;

    @Nullable
    private d74 y1;

    @RequiresApi(26)
    private static final class a {
        @DoNotInline
        public static boolean a(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            Display display = displayManager != null ? displayManager.getDisplay(0) : null;
            if (display == null || !display.isHdr()) {
                return false;
            }
            for (int i : display.getHdrCapabilities().getSupportedHdrTypes()) {
                if (i == 1) {
                    return true;
                }
            }
            return false;
        }
    }

    protected static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f26974b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f26975c;

        public b(int i, int i2, int i3) {
            this.f26973a = i;
            this.f26974b = i2;
            this.f26975c = i3;
        }
    }

    @RequiresApi(23)
    private final class c implements j.c, Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f26976a;

        public c(j jVar) {
            Handler handlerX = p54.x(this);
            this.f26976a = handlerX;
            jVar.b(this, handlerX);
        }

        private void b(long j) {
            v22 v22Var = v22.this;
            if (this != v22Var.x1 || v22Var.n0() == null) {
                return;
            }
            if (j == LocationRequestCompat.PASSIVE_INTERVAL) {
                v22.this.R1();
                return;
            }
            try {
                v22.this.Q1(j);
            } catch (ExoPlaybackException e) {
                v22.this.e1(e);
            }
        }

        @Override // com.google.android.exoplayer2.mediacodec.j.c
        public void a(j jVar, long j, long j2) {
            if (p54.f25124a >= 30) {
                b(j);
            } else {
                this.f26976a.sendMessageAtFrontOfQueue(Message.obtain(this.f26976a, 0, (int) (j >> 32), (int) j));
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            b(p54.e1(message.arg1, message.arg2));
            return true;
        }
    }

    public v22(Context context, j.b bVar, l lVar, long j, boolean z, @Nullable Handler handler, @Nullable u74 u74Var, int i) {
        this(context, bVar, lVar, j, z, handler, u74Var, i, 30.0f);
    }

    @Nullable
    private static Point A1(k kVar, v0 v0Var) {
        int i = v0Var.r;
        int i2 = v0Var.q;
        boolean z = i > i2;
        int i3 = z ? i : i2;
        if (z) {
            i = i2;
        }
        float f = i / i3;
        for (int i4 : z1) {
            int i5 = (int) (i4 * f);
            if (i4 <= i3 || i5 <= i) {
                break;
            }
            if (p54.f25124a >= 21) {
                int i6 = z ? i5 : i4;
                if (!z) {
                    i4 = i5;
                }
                Point pointC = kVar.c(i6, i4);
                if (kVar.w(pointC.x, pointC.y, v0Var.s)) {
                    return pointC;
                }
            } else {
                try {
                    int iL = p54.l(i4, 16) * 16;
                    int iL2 = p54.l(i5, 16) * 16;
                    if (iL * iL2 <= MediaCodecUtil.N()) {
                        int i7 = z ? iL2 : iL;
                        if (!z) {
                            iL = iL2;
                        }
                        return new Point(i7, iL);
                    }
                } catch (MediaCodecUtil.DecoderQueryException unused) {
                }
            }
        }
        return null;
    }

    private static List<k> C1(Context context, l lVar, v0 v0Var, boolean z, boolean z2) throws MediaCodecUtil.DecoderQueryException {
        String str = v0Var.l;
        if (str == null) {
            return ImmutableList.of();
        }
        List<k> listA = lVar.a(str, z, z2);
        String strM = MediaCodecUtil.m(v0Var);
        if (strM == null) {
            return ImmutableList.copyOf((Collection) listA);
        }
        List<k> listA2 = lVar.a(strM, z, z2);
        return (p54.f25124a < 26 || !"video/dolby-vision".equals(v0Var.l) || listA2.isEmpty() || a.a(context)) ? ImmutableList.builder().j(listA).j(listA2).l() : ImmutableList.copyOf((Collection) listA2);
    }

    protected static int D1(k kVar, v0 v0Var) {
        if (v0Var.m == -1) {
            return z1(kVar, v0Var);
        }
        int size = v0Var.n.size();
        int length = 0;
        for (int i = 0; i < size; i++) {
            length += v0Var.n.get(i).length;
        }
        return v0Var.m + length;
    }

    private static int E1(int i, int i2) {
        return (i * 3) / (i2 * 2);
    }

    private static boolean G1(long j) {
        return j < -30000;
    }

    private static boolean H1(long j) {
        return j < -500000;
    }

    private void J1() {
        if (this.i1 > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.R0.n(this.i1, jElapsedRealtime - this.h1);
            this.i1 = 0;
            this.h1 = jElapsedRealtime;
        }
    }

    private void L1() {
        int i = this.o1;
        if (i != 0) {
            this.R0.B(this.n1, i);
            this.n1 = 0L;
            this.o1 = 0;
        }
    }

    private void M1() {
        int i = this.q1;
        if (i == -1 && this.r1 == -1) {
            return;
        }
        w74 w74Var = this.u1;
        if (w74Var != null && w74Var.f27313a == i && w74Var.f27314b == this.r1 && w74Var.f27315c == this.s1 && w74Var.d == this.t1) {
            return;
        }
        w74 w74Var2 = new w74(this.q1, this.r1, this.s1, this.t1);
        this.u1 = w74Var2;
        this.R0.D(w74Var2);
    }

    private void N1() {
        if (this.a1) {
            this.R0.A(this.Y0);
        }
    }

    private void O1() {
        w74 w74Var = this.u1;
        if (w74Var != null) {
            this.R0.D(w74Var);
        }
    }

    private void P1(long j, long j2, v0 v0Var) {
        d74 d74Var = this.y1;
        if (d74Var != null) {
            d74Var.a(j, j2, v0Var, r0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R1() {
        d1();
    }

    @RequiresApi(17)
    private void S1() {
        Surface surface = this.Y0;
        PlaceholderSurface placeholderSurface = this.Z0;
        if (surface == placeholderSurface) {
            this.Y0 = null;
        }
        placeholderSurface.release();
        this.Z0 = null;
    }

    @RequiresApi(29)
    private static void V1(j jVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        jVar.i(bundle);
    }

    private void W1() {
        this.g1 = this.S0 > 0 ? SystemClock.elapsedRealtime() + this.S0 : -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [g74] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.google.android.exoplayer2.f, com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, v22] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.google.android.exoplayer2.video.PlaceholderSurface] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void X1(@Nullable Object obj) throws ExoPlaybackException {
        ?? C = obj instanceof Surface ? (Surface) obj : 0;
        if (C == 0) {
            PlaceholderSurface placeholderSurface = this.Z0;
            if (placeholderSurface != null) {
                C = placeholderSurface;
            } else {
                k kVarO0 = o0();
                if (kVarO0 != null && c2(kVarO0)) {
                    C = PlaceholderSurface.c(this.P0, kVarO0.g);
                    this.Z0 = C;
                }
            }
        }
        if (this.Y0 == C) {
            if (C == 0 || C == this.Z0) {
                return;
            }
            O1();
            N1();
            return;
        }
        this.Y0 = C;
        this.Q0.m(C);
        this.a1 = false;
        int state = getState();
        j jVarN0 = n0();
        if (jVarN0 != null) {
            if (p54.f25124a < 23 || C == 0 || this.W0) {
                V0();
                F0();
            } else {
                Y1(jVarN0, C);
            }
        }
        if (C == 0 || C == this.Z0) {
            t1();
            s1();
            return;
        }
        O1();
        s1();
        if (state == 2) {
            W1();
        }
    }

    private boolean c2(k kVar) {
        return p54.f25124a >= 23 && !this.v1 && !u1(kVar.f9554a) && (!kVar.g || PlaceholderSurface.b(this.P0));
    }

    private void s1() {
        j jVarN0;
        this.c1 = false;
        if (p54.f25124a < 23 || !this.v1 || (jVarN0 = n0()) == null) {
            return;
        }
        this.x1 = new c(jVarN0);
    }

    private void t1() {
        this.u1 = null;
    }

    @RequiresApi(21)
    private static void v1(MediaFormat mediaFormat, int i) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i);
    }

    private static boolean w1() {
        return "NVIDIA".equals(p54.f25126c);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean y1() {
        String str;
        int i = p54.f25124a;
        byte b2 = 7;
        if (i <= 28) {
            String str2 = p54.f25125b;
            str2.hashCode();
            switch (str2) {
            }
            return true;
        }
        if (i <= 27 && "HWEML".equals(p54.f25125b)) {
            return true;
        }
        str = p54.d;
        str.hashCode();
        switch (str) {
            case "AFTJMST12":
            case "AFTKMST12":
            case "AFTA":
            case "AFTN":
            case "AFTR":
            case "AFTEU011":
            case "AFTEU014":
            case "AFTSO001":
            case "AFTEUFF014":
                break;
            default:
                if (i <= 26) {
                    String str3 = p54.f25125b;
                    str3.hashCode();
                    switch (str3.hashCode()) {
                        case -2144781245:
                            b2 = !str3.equals("GIONEE_SWW1609") ? (byte) -1 : (byte) 0;
                            break;
                        case -2144781185:
                            if (str3.equals("GIONEE_SWW1627")) {
                                b2 = 1;
                                break;
                            }
                            break;
                        case -2144781160:
                            if (str3.equals("GIONEE_SWW1631")) {
                                b2 = 2;
                                break;
                            }
                            break;
                        case -2097309513:
                            if (str3.equals("K50a40")) {
                                b2 = 3;
                                break;
                            }
                            break;
                        case -2022874474:
                            if (str3.equals("CP8676_I02")) {
                                b2 = 4;
                                break;
                            }
                            break;
                        case -1978993182:
                            if (str3.equals("NX541J")) {
                                b2 = 5;
                                break;
                            }
                            break;
                        case -1978990237:
                            if (str3.equals("NX573J")) {
                                b2 = 6;
                                break;
                            }
                            break;
                        case -1936688988:
                            if (!str3.equals("PGN528")) {
                            }
                            break;
                        case -1936688066:
                            if (str3.equals("PGN610")) {
                                b2 = 8;
                                break;
                            }
                            break;
                        case -1936688065:
                            if (str3.equals("PGN611")) {
                                b2 = 9;
                                break;
                            }
                            break;
                        case -1931988508:
                            if (str3.equals("AquaPowerM")) {
                                b2 = 10;
                                break;
                            }
                            break;
                        case -1885099851:
                            if (str3.equals("RAIJIN")) {
                                b2 = 11;
                                break;
                            }
                            break;
                        case -1696512866:
                            if (str3.equals("XT1663")) {
                                b2 = 12;
                                break;
                            }
                            break;
                        case -1680025915:
                            if (str3.equals("ComioS1")) {
                                b2 = ei.k;
                                break;
                            }
                            break;
                        case -1615810839:
                            if (str3.equals("Phantom6")) {
                                b2 = ei.l;
                                break;
                            }
                            break;
                        case -1600724499:
                            if (str3.equals("pacificrim")) {
                                b2 = ei.m;
                                break;
                            }
                            break;
                        case -1554255044:
                            if (str3.equals("vernee_M5")) {
                                b2 = 16;
                                break;
                            }
                            break;
                        case -1481772737:
                            if (str3.equals("panell_dl")) {
                                b2 = 17;
                                break;
                            }
                            break;
                        case -1481772730:
                            if (str3.equals("panell_ds")) {
                                b2 = 18;
                                break;
                            }
                            break;
                        case -1481772729:
                            if (str3.equals("panell_dt")) {
                                b2 = 19;
                                break;
                            }
                            break;
                        case -1320080169:
                            if (str3.equals("GiONEE_GBL7319")) {
                                b2 = 20;
                                break;
                            }
                            break;
                        case -1217592143:
                            if (str3.equals("BRAVIA_ATV2")) {
                                b2 = 21;
                                break;
                            }
                            break;
                        case -1180384755:
                            if (str3.equals("iris60")) {
                                b2 = 22;
                                break;
                            }
                            break;
                        case -1139198265:
                            if (str3.equals("Slate_Pro")) {
                                b2 = 23;
                                break;
                            }
                            break;
                        case -1052835013:
                            if (str3.equals("namath")) {
                                b2 = 24;
                                break;
                            }
                            break;
                        case -993250464:
                            if (str3.equals("A10-70F")) {
                                b2 = 25;
                                break;
                            }
                            break;
                        case -993250458:
                            if (str3.equals("A10-70L")) {
                                b2 = 26;
                                break;
                            }
                            break;
                        case -965403638:
                            if (str3.equals("s905x018")) {
                                b2 = 27;
                                break;
                            }
                            break;
                        case -958336948:
                            if (str3.equals("ELUGA_Ray_X")) {
                                b2 = 28;
                                break;
                            }
                            break;
                        case -879245230:
                            if (str3.equals("tcl_eu")) {
                                b2 = 29;
                                break;
                            }
                            break;
                        case -842500323:
                            if (str3.equals("nicklaus_f")) {
                                b2 = 30;
                                break;
                            }
                            break;
                        case -821392978:
                            if (str3.equals("A7000-a")) {
                                b2 = 31;
                                break;
                            }
                            break;
                        case -797483286:
                            if (str3.equals("SVP-DTV15")) {
                                b2 = 32;
                                break;
                            }
                            break;
                        case -794946968:
                            if (str3.equals("watson")) {
                                b2 = Framer.ENTER_FRAME_PREFIX;
                                break;
                            }
                            break;
                        case -788334647:
                            if (str3.equals("whyred")) {
                                b2 = 34;
                                break;
                            }
                            break;
                        case -782144577:
                            if (str3.equals("OnePlus5T")) {
                                b2 = 35;
                                break;
                            }
                            break;
                        case -575125681:
                            if (str3.equals("GiONEE_CBL7513")) {
                                b2 = 36;
                                break;
                            }
                            break;
                        case -521118391:
                            if (str3.equals("GIONEE_GBL7360")) {
                                b2 = 37;
                                break;
                            }
                            break;
                        case -430914369:
                            if (str3.equals("Pixi4-7_3G")) {
                                b2 = 38;
                                break;
                            }
                            break;
                        case -290434366:
                            if (str3.equals("taido_row")) {
                                b2 = 39;
                                break;
                            }
                            break;
                        case -282781963:
                            if (str3.equals("BLACK-1X")) {
                                b2 = 40;
                                break;
                            }
                            break;
                        case -277133239:
                            if (str3.equals("Z12_PRO")) {
                                b2 = 41;
                                break;
                            }
                            break;
                        case -173639913:
                            if (str3.equals("ELUGA_A3_Pro")) {
                                b2 = 42;
                                break;
                            }
                            break;
                        case -56598463:
                            if (str3.equals("woods_fn")) {
                                b2 = 43;
                                break;
                            }
                            break;
                        case 2126:
                            if (str3.equals("C1")) {
                                b2 = 44;
                                break;
                            }
                            break;
                        case 2564:
                            if (str3.equals("Q5")) {
                                b2 = Framer.STDIN_FRAME_PREFIX;
                                break;
                            }
                            break;
                        case 2715:
                            if (str3.equals("V1")) {
                                b2 = 46;
                                break;
                            }
                            break;
                        case 2719:
                            if (str3.equals("V5")) {
                                b2 = 47;
                                break;
                            }
                            break;
                        case 3091:
                            if (str3.equals("b5")) {
                                b2 = 48;
                                break;
                            }
                            break;
                        case 3483:
                            if (str3.equals("mh")) {
                                b2 = Framer.STDOUT_FRAME_PREFIX;
                                break;
                            }
                            break;
                        case 73405:
                            if (str3.equals("JGZ")) {
                                b2 = Framer.STDERR_FRAME_PREFIX;
                                break;
                            }
                            break;
                        case 75537:
                            if (str3.equals("M04")) {
                                b2 = 51;
                                break;
                            }
                            break;
                        case 75739:
                            if (str3.equals("M5c")) {
                                b2 = 52;
                                break;
                            }
                            break;
                        case 76779:
                            if (str3.equals("MX6")) {
                                b2 = 53;
                                break;
                            }
                            break;
                        case 78669:
                            if (str3.equals("P85")) {
                                b2 = 54;
                                break;
                            }
                            break;
                        case 79305:
                            if (str3.equals("PLE")) {
                                b2 = 55;
                                break;
                            }
                            break;
                        case 80618:
                            if (str3.equals("QX1")) {
                                b2 = 56;
                                break;
                            }
                            break;
                        case 88274:
                            if (str3.equals("Z80")) {
                                b2 = 57;
                                break;
                            }
                            break;
                        case 98846:
                            if (str3.equals("cv1")) {
                                b2 = 58;
                                break;
                            }
                            break;
                        case 98848:
                            if (str3.equals("cv3")) {
                                b2 = 59;
                                break;
                            }
                            break;
                        case 99329:
                            if (str3.equals("deb")) {
                                b2 = 60;
                                break;
                            }
                            break;
                        case 101481:
                            if (str3.equals("flo")) {
                                b2 = 61;
                                break;
                            }
                            break;
                        case 1513190:
                            if (str3.equals("1601")) {
                                b2 = 62;
                                break;
                            }
                            break;
                        case 1514184:
                            if (str3.equals("1713")) {
                                b2 = 63;
                                break;
                            }
                            break;
                        case 1514185:
                            if (str3.equals("1714")) {
                                b2 = 64;
                                break;
                            }
                            break;
                        case 2133089:
                            if (str3.equals("F01H")) {
                                b2 = 65;
                                break;
                            }
                            break;
                        case 2133091:
                            if (str3.equals("F01J")) {
                                b2 = 66;
                                break;
                            }
                            break;
                        case 2133120:
                            if (str3.equals("F02H")) {
                                b2 = 67;
                                break;
                            }
                            break;
                        case 2133151:
                            if (str3.equals("F03H")) {
                                b2 = 68;
                                break;
                            }
                            break;
                        case 2133182:
                            if (str3.equals("F04H")) {
                                b2 = 69;
                                break;
                            }
                            break;
                        case 2133184:
                            if (str3.equals("F04J")) {
                                b2 = 70;
                                break;
                            }
                            break;
                        case 2436959:
                            if (str3.equals("P681")) {
                                b2 = 71;
                                break;
                            }
                            break;
                        case 2463773:
                            if (str3.equals("Q350")) {
                                b2 = 72;
                                break;
                            }
                            break;
                        case 2464648:
                            if (str3.equals("Q427")) {
                                b2 = 73;
                                break;
                            }
                            break;
                        case 2689555:
                            if (str3.equals("XE2X")) {
                                b2 = 74;
                                break;
                            }
                            break;
                        case 3154429:
                            if (str3.equals("fugu")) {
                                b2 = 75;
                                break;
                            }
                            break;
                        case 3284551:
                            if (str3.equals("kate")) {
                                b2 = 76;
                                break;
                            }
                            break;
                        case 3351335:
                            if (str3.equals("mido")) {
                                b2 = 77;
                                break;
                            }
                            break;
                        case 3386211:
                            if (str3.equals("p212")) {
                                b2 = 78;
                                break;
                            }
                            break;
                        case 41325051:
                            if (str3.equals("MEIZU_M5")) {
                                b2 = 79;
                                break;
                            }
                            break;
                        case 51349633:
                            if (str3.equals("601LV")) {
                                b2 = 80;
                                break;
                            }
                            break;
                        case 51350594:
                            if (str3.equals("602LV")) {
                                b2 = 81;
                                break;
                            }
                            break;
                        case 55178625:
                            if (str3.equals("Aura_Note_2")) {
                                b2 = 82;
                                break;
                            }
                            break;
                        case 61542055:
                            if (str3.equals("A1601")) {
                                b2 = 83;
                                break;
                            }
                            break;
                        case 65355429:
                            if (str3.equals("E5643")) {
                                b2 = 84;
                                break;
                            }
                            break;
                        case 66214468:
                            if (str3.equals("F3111")) {
                                b2 = 85;
                                break;
                            }
                            break;
                        case 66214470:
                            if (str3.equals("F3113")) {
                                b2 = 86;
                                break;
                            }
                            break;
                        case 66214473:
                            if (str3.equals("F3116")) {
                                b2 = 87;
                                break;
                            }
                            break;
                        case 66215429:
                            if (str3.equals("F3211")) {
                                b2 = 88;
                                break;
                            }
                            break;
                        case 66215431:
                            if (str3.equals("F3213")) {
                                b2 = 89;
                                break;
                            }
                            break;
                        case 66215433:
                            if (str3.equals("F3215")) {
                                b2 = 90;
                                break;
                            }
                            break;
                        case 66216390:
                            if (str3.equals("F3311")) {
                                b2 = 91;
                                break;
                            }
                            break;
                        case 76402249:
                            if (str3.equals("PRO7S")) {
                                b2 = 92;
                                break;
                            }
                            break;
                        case 76404105:
                            if (str3.equals("Q4260")) {
                                b2 = 93;
                                break;
                            }
                            break;
                        case 76404911:
                            if (str3.equals("Q4310")) {
                                b2 = 94;
                                break;
                            }
                            break;
                        case 80963634:
                            if (str3.equals("V23GB")) {
                                b2 = Framer.STDIN_REQUEST_FRAME_PREFIX;
                                break;
                            }
                            break;
                        case 82882791:
                            if (str3.equals("X3_HK")) {
                                b2 = 96;
                                break;
                            }
                            break;
                        case 98715550:
                            if (str3.equals("i9031")) {
                                b2 = 97;
                                break;
                            }
                            break;
                        case 101370885:
                            if (str3.equals("l5460")) {
                                b2 = 98;
                                break;
                            }
                            break;
                        case 102844228:
                            if (str3.equals("le_x6")) {
                                b2 = 99;
                                break;
                            }
                            break;
                        case 165221241:
                            if (str3.equals("A2016a40")) {
                                b2 = 100;
                                break;
                            }
                            break;
                        case 182191441:
                            if (str3.equals("CPY83_I00")) {
                                b2 = 101;
                                break;
                            }
                            break;
                        case 245388979:
                            if (str3.equals("marino_f")) {
                                b2 = 102;
                                break;
                            }
                            break;
                        case 287431619:
                            if (str3.equals("griffin")) {
                                b2 = 103;
                                break;
                            }
                            break;
                        case 307593612:
                            if (str3.equals("A7010a48")) {
                                b2 = 104;
                                break;
                            }
                            break;
                        case 308517133:
                            if (str3.equals("A7020a48")) {
                                b2 = 105;
                                break;
                            }
                            break;
                        case 316215098:
                            if (str3.equals("TB3-730F")) {
                                b2 = 106;
                                break;
                            }
                            break;
                        case 316215116:
                            if (str3.equals("TB3-730X")) {
                                b2 = 107;
                                break;
                            }
                            break;
                        case 316246811:
                            if (str3.equals("TB3-850F")) {
                                b2 = 108;
                                break;
                            }
                            break;
                        case 316246818:
                            if (str3.equals("TB3-850M")) {
                                b2 = 109;
                                break;
                            }
                            break;
                        case 407160593:
                            if (str3.equals("Pixi5-10_4G")) {
                                b2 = 110;
                                break;
                            }
                            break;
                        case 507412548:
                            if (str3.equals("QM16XE_U")) {
                                b2 = 111;
                                break;
                            }
                            break;
                        case 793982701:
                            if (str3.equals("GIONEE_WBL5708")) {
                                b2 = 112;
                                break;
                            }
                            break;
                        case 794038622:
                            if (str3.equals("GIONEE_WBL7365")) {
                                b2 = 113;
                                break;
                            }
                            break;
                        case 794040393:
                            if (str3.equals("GIONEE_WBL7519")) {
                                b2 = 114;
                                break;
                            }
                            break;
                        case 835649806:
                            if (str3.equals("manning")) {
                                b2 = 115;
                                break;
                            }
                            break;
                        case 917340916:
                            if (str3.equals("A7000plus")) {
                                b2 = 116;
                                break;
                            }
                            break;
                        case 958008161:
                            if (str3.equals("j2xlteins")) {
                                b2 = 117;
                                break;
                            }
                            break;
                        case 1060579533:
                            if (str3.equals("panell_d")) {
                                b2 = 118;
                                break;
                            }
                            break;
                        case 1150207623:
                            if (str3.equals("LS-5017")) {
                                b2 = 119;
                                break;
                            }
                            break;
                        case 1176899427:
                            if (str3.equals("itel_S41")) {
                                b2 = Framer.EXIT_FRAME_PREFIX;
                                break;
                            }
                            break;
                        case 1280332038:
                            if (str3.equals("hwALE-H")) {
                                b2 = 121;
                                break;
                            }
                            break;
                        case 1306947716:
                            if (str3.equals("EverStar_S")) {
                                b2 = 122;
                                break;
                            }
                            break;
                        case 1349174697:
                            if (str3.equals("htc_e56ml_dtul")) {
                                b2 = 123;
                                break;
                            }
                            break;
                        case 1522194893:
                            if (str3.equals("woods_f")) {
                                b2 = 124;
                                break;
                            }
                            break;
                        case 1691543273:
                            if (str3.equals("CPH1609")) {
                                b2 = 125;
                                break;
                            }
                            break;
                        case 1691544261:
                            if (str3.equals("CPH1715")) {
                                b2 = 126;
                                break;
                            }
                            break;
                        case 1709443163:
                            if (str3.equals("iball8735_9806")) {
                                b2 = 127;
                                break;
                            }
                            break;
                        case 1865889110:
                            if (str3.equals("santoni")) {
                                b2 = 128;
                                break;
                            }
                            break;
                        case 1906253259:
                            if (str3.equals("PB2-670M")) {
                                b2 = 129;
                                break;
                            }
                            break;
                        case 1977196784:
                            if (str3.equals("Infinix-X572")) {
                                b2 = 130;
                                break;
                            }
                            break;
                        case 2006372676:
                            if (str3.equals("BRAVIA_ATV3_4K")) {
                                b2 = 131;
                                break;
                            }
                            break;
                        case 2019281702:
                            if (str3.equals("DM-01K")) {
                                b2 = 132;
                                break;
                            }
                            break;
                        case 2029784656:
                            if (str3.equals("HWBLN-H")) {
                                b2 = 133;
                                break;
                            }
                            break;
                        case 2030379515:
                            if (str3.equals("HWCAM-H")) {
                                b2 = 134;
                                break;
                            }
                            break;
                        case 2033393791:
                            if (str3.equals("ASUS_X00AD_2")) {
                                b2 = 135;
                                break;
                            }
                            break;
                        case 2047190025:
                            if (str3.equals("ELUGA_Note")) {
                                b2 = 136;
                                break;
                            }
                            break;
                        case 2047252157:
                            if (str3.equals("ELUGA_Prim")) {
                                b2 = 137;
                                break;
                            }
                            break;
                        case 2048319463:
                            if (str3.equals("HWVNS-H")) {
                                b2 = 138;
                                break;
                            }
                            break;
                        case 2048855701:
                            if (str3.equals("HWWAS-H")) {
                                b2 = 139;
                                break;
                            }
                            break;
                    }
                    switch (b2) {
                        default:
                            str.hashCode();
                            if (!str.equals("JSN-L21")) {
                            }
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                        case 50:
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                        case 58:
                        case 59:
                        case 60:
                        case 61:
                        case 62:
                        case 63:
                        case 64:
                        case 65:
                        case 66:
                        case 67:
                        case 68:
                        case 69:
                        case 70:
                        case 71:
                        case 72:
                        case 73:
                        case 74:
                        case 75:
                        case 76:
                        case 77:
                        case 78:
                        case 79:
                        case 80:
                        case 81:
                        case 82:
                        case 83:
                        case 84:
                        case 85:
                        case 86:
                        case 87:
                        case 88:
                        case 89:
                        case 90:
                        case 91:
                        case 92:
                        case 93:
                        case 94:
                        case 95:
                        case 96:
                        case 97:
                        case 98:
                        case 99:
                        case 100:
                        case 101:
                        case 102:
                        case 103:
                        case 104:
                        case 105:
                        case 106:
                        case 107:
                        case 108:
                        case 109:
                        case 110:
                        case 111:
                        case 112:
                        case 113:
                        case 114:
                        case 115:
                        case 116:
                        case 117:
                        case 118:
                        case 119:
                        case 120:
                        case 121:
                        case 122:
                        case 123:
                        case 124:
                        case 125:
                        case 126:
                        case 127:
                        case 128:
                        case 129:
                        case 130:
                        case 131:
                        case MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA /* 132 */:
                        case MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START /* 133 */:
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS /* 134 */:
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET /* 135 */:
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH /* 136 */:
                        case MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME /* 137 */:
                        case MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME /* 138 */:
                        case MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE /* 139 */:
                            return true;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int z1(k kVar, v0 v0Var) {
        int iIntValue;
        int i = v0Var.q;
        int i2 = v0Var.r;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        String str = v0Var.l;
        if ("video/dolby-vision".equals(str)) {
            Pair<Integer, Integer> pairQ = MediaCodecUtil.q(v0Var);
            str = (pairQ == null || !((iIntValue = ((Integer) pairQ.first).intValue()) == 512 || iIntValue == 1 || iIntValue == 2)) ? "video/hevc" : "video/avc";
        }
        str.hashCode();
        switch (str) {
            case "video/3gpp":
            case "video/av01":
            case "video/mp4v-es":
            case "video/x-vnd.on2.vp8":
                return E1(i * i2, 2);
            case "video/hevc":
                return Math.max(2097152, E1(i * i2, 2));
            case "video/avc":
                String str2 = p54.d;
                if ("BRAVIA 4K 2015".equals(str2) || ("Amazon".equals(p54.f25126c) && ("KFSOWI".equals(str2) || ("AFTS".equals(str2) && kVar.g)))) {
                    return -1;
                }
                return E1(p54.l(i, 16) * p54.l(i2, 16) * 16 * 16, 2);
            case "video/x-vnd.on2.vp9":
                return E1(i * i2, 4);
            default:
                return -1;
        }
    }

    protected b B1(k kVar, v0 v0Var, v0[] v0VarArr) {
        int iZ1;
        int iMax = v0Var.q;
        int iMax2 = v0Var.r;
        int iD1 = D1(kVar, v0Var);
        if (v0VarArr.length == 1) {
            if (iD1 != -1 && (iZ1 = z1(kVar, v0Var)) != -1) {
                iD1 = Math.min((int) (iD1 * 1.5f), iZ1);
            }
            return new b(iMax, iMax2, iD1);
        }
        int length = v0VarArr.length;
        boolean z = false;
        for (int i = 0; i < length; i++) {
            v0 v0VarG = v0VarArr[i];
            if (v0Var.x != null && v0VarG.x == null) {
                v0VarG = v0VarG.b().L(v0Var.x).G();
            }
            if (kVar.f(v0Var, v0VarG).d != 0) {
                int i2 = v0VarG.q;
                z |= i2 == -1 || v0VarG.r == -1;
                iMax = Math.max(iMax, i2);
                iMax2 = Math.max(iMax2, v0VarG.r);
                iD1 = Math.max(iD1, D1(kVar, v0VarG));
            }
        }
        if (z) {
            yy1.i("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
            Point pointA1 = A1(kVar, v0Var);
            if (pointA1 != null) {
                iMax = Math.max(iMax, pointA1.x);
                iMax2 = Math.max(iMax2, pointA1.y);
                iD1 = Math.max(iD1, z1(kVar, v0Var.b().n0(iMax).S(iMax2).G()));
                yy1.i("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
            }
        }
        return new b(iMax, iMax2, iD1);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.f
    protected void F() {
        t1();
        s1();
        this.a1 = false;
        this.x1 = null;
        try {
            super.F();
        } finally {
            this.R0.m(this.K0);
        }
    }

    @SuppressLint({"InlinedApi"})
    @TargetApi(21)
    protected MediaFormat F1(v0 v0Var, String str, b bVar, float f, boolean z, int i) {
        Pair<Integer, Integer> pairQ;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger(com.bykv.vk.component.ttvideo.player.MediaFormat.KEY_WIDTH, v0Var.q);
        mediaFormat.setInteger(com.bykv.vk.component.ttvideo.player.MediaFormat.KEY_HEIGHT, v0Var.r);
        i32.e(mediaFormat, v0Var.n);
        i32.c(mediaFormat, "frame-rate", v0Var.s);
        i32.d(mediaFormat, "rotation-degrees", v0Var.t);
        i32.b(mediaFormat, v0Var.x);
        if ("video/dolby-vision".equals(v0Var.l) && (pairQ = MediaCodecUtil.q(v0Var)) != null) {
            i32.d(mediaFormat, "profile", ((Integer) pairQ.first).intValue());
        }
        mediaFormat.setInteger("max-width", bVar.f26973a);
        mediaFormat.setInteger("max-height", bVar.f26974b);
        i32.d(mediaFormat, "max-input-size", bVar.f26975c);
        if (p54.f25124a >= 23) {
            mediaFormat.setInteger(RemoteMessageConst.Notification.PRIORITY, 0);
            if (f != -1.0f) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (z) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i != 0) {
            v1(mediaFormat, i);
        }
        return mediaFormat;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.f
    protected void G(boolean z, boolean z2) throws ExoPlaybackException {
        super.G(z, z2);
        boolean z3 = z().f28302a;
        mf.g((z3 && this.w1 == 0) ? false : true);
        if (this.v1 != z3) {
            this.v1 = z3;
            V0();
        }
        this.R0.o(this.K0);
        this.d1 = z2;
        this.e1 = false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.f
    protected void H(long j, boolean z) throws ExoPlaybackException {
        super.H(j, z);
        s1();
        this.Q0.j();
        this.f26972l1 = -9223372036854775807L;
        this.f1 = -9223372036854775807L;
        this.j1 = 0;
        if (z) {
            W1();
        } else {
            this.g1 = -9223372036854775807L;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void H0(Exception exc) {
        yy1.d("MediaCodecVideoRenderer", "Video codec error", exc);
        this.R0.C(exc);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.f
    @TargetApi(17)
    protected void I() {
        try {
            super.I();
        } finally {
            if (this.Z0 != null) {
                S1();
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void I0(String str, j.a aVar, long j, long j2) {
        this.R0.k(str, j, j2);
        this.W0 = u1(str);
        this.X0 = ((k) mf.e(o0())).p();
        if (p54.f25124a < 23 || !this.v1) {
            return;
        }
        this.x1 = new c((j) mf.e(n0()));
    }

    protected boolean I1(long j, boolean z) throws ExoPlaybackException {
        int iO = O(j);
        if (iO == 0) {
            return false;
        }
        if (z) {
            y90 y90Var = this.K0;
            y90Var.d += iO;
            y90Var.f += this.k1;
        } else {
            this.K0.j++;
            e2(iO, this.k1);
        }
        k0();
        return true;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.f
    protected void J() {
        super.J();
        this.i1 = 0;
        this.h1 = SystemClock.elapsedRealtime();
        this.m1 = SystemClock.elapsedRealtime() * 1000;
        this.n1 = 0L;
        this.o1 = 0;
        this.Q0.k();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void J0(String str) {
        this.R0.l(str);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.f
    protected void K() {
        this.g1 = -9223372036854775807L;
        J1();
        L1();
        this.Q0.l();
        super.K();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @Nullable
    protected ea0 K0(w11 w11Var) throws ExoPlaybackException {
        ea0 ea0VarK0 = super.K0(w11Var);
        this.R0.p(w11Var.f27270b, ea0VarK0);
        return ea0VarK0;
    }

    void K1() {
        this.e1 = true;
        if (this.c1) {
            return;
        }
        this.c1 = true;
        this.R0.A(this.Y0);
        this.a1 = true;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void L0(v0 v0Var, @Nullable MediaFormat mediaFormat) {
        j jVarN0 = n0();
        if (jVarN0 != null) {
            jVarN0.c(this.b1);
        }
        if (this.v1) {
            this.q1 = v0Var.q;
            this.r1 = v0Var.r;
        } else {
            mf.e(mediaFormat);
            boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            this.q1 = z ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger(com.bykv.vk.component.ttvideo.player.MediaFormat.KEY_WIDTH);
            this.r1 = z ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger(com.bykv.vk.component.ttvideo.player.MediaFormat.KEY_HEIGHT);
        }
        float f = v0Var.u;
        this.t1 = f;
        if (p54.f25124a >= 21) {
            int i = v0Var.t;
            if (i == 90 || i == 270) {
                int i2 = this.q1;
                this.q1 = this.r1;
                this.r1 = i2;
                this.t1 = 1.0f / f;
            }
        } else {
            this.s1 = v0Var.t;
        }
        this.Q0.g(v0Var.s);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    protected void N0(long j) {
        super.N0(j);
        if (this.v1) {
            return;
        }
        this.k1--;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void O0() {
        super.O0();
        s1();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    protected void P0(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
        boolean z = this.v1;
        if (!z) {
            this.k1++;
        }
        if (p54.f25124a >= 23 || !z) {
            return;
        }
        Q1(decoderInputBuffer.e);
    }

    protected void Q1(long j) throws ExoPlaybackException {
        o1(j);
        M1();
        this.K0.e++;
        K1();
        N0(j);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected ea0 R(k kVar, v0 v0Var, v0 v0Var2) {
        ea0 ea0VarF = kVar.f(v0Var, v0Var2);
        int i = ea0VarF.e;
        int i2 = v0Var2.q;
        b bVar = this.V0;
        if (i2 > bVar.f26973a || v0Var2.r > bVar.f26974b) {
            i |= 256;
        }
        if (D1(kVar, v0Var2) > this.V0.f26975c) {
            i |= 64;
        }
        int i3 = i;
        return new ea0(kVar.f9554a, v0Var, v0Var2, i3 != 0 ? 0 : ea0VarF.d, i3);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected boolean R0(long j, long j2, @Nullable j jVar, @Nullable ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, v0 v0Var) throws ExoPlaybackException {
        long j4;
        boolean z3;
        mf.e(jVar);
        if (this.f1 == -9223372036854775807L) {
            this.f1 = j;
        }
        if (j3 != this.f26972l1) {
            this.Q0.h(j3);
            this.f26972l1 = j3;
        }
        long jV0 = v0();
        long j5 = j3 - jV0;
        if (z && !z2) {
            d2(jVar, i, j5);
            return true;
        }
        double dW0 = w0();
        boolean z4 = getState() == 2;
        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        long j6 = (long) ((j3 - j) / dW0);
        if (z4) {
            j6 -= jElapsedRealtime - j2;
        }
        if (this.Y0 == this.Z0) {
            if (!G1(j6)) {
                return false;
            }
            d2(jVar, i, j5);
            f2(j6);
            return true;
        }
        long j7 = jElapsedRealtime - this.m1;
        if (this.e1 ? this.c1 : !(z4 || this.d1)) {
            j4 = j7;
            z3 = false;
        } else {
            j4 = j7;
            z3 = true;
        }
        if (this.g1 == -9223372036854775807L && j >= jV0 && (z3 || (z4 && b2(j6, j4)))) {
            long jNanoTime = System.nanoTime();
            P1(j5, jNanoTime, v0Var);
            if (p54.f25124a >= 21) {
                U1(jVar, i, j5, jNanoTime);
            } else {
                T1(jVar, i, j5);
            }
            f2(j6);
            return true;
        }
        if (z4 && j != this.f1) {
            long jNanoTime2 = System.nanoTime();
            long jB = this.Q0.b((j6 * 1000) + jNanoTime2);
            long j8 = (jB - jNanoTime2) / 1000;
            boolean z5 = this.g1 != -9223372036854775807L;
            if (Z1(j8, j2, z2) && I1(j, z5)) {
                return false;
            }
            if (a2(j8, j2, z2)) {
                if (z5) {
                    d2(jVar, i, j5);
                } else {
                    x1(jVar, i, j5);
                }
                f2(j8);
                return true;
            }
            if (p54.f25124a >= 21) {
                if (j8 < 50000) {
                    if (jB == this.p1) {
                        d2(jVar, i, j5);
                    } else {
                        P1(j5, jB, v0Var);
                        U1(jVar, i, j5, jB);
                    }
                    f2(j8);
                    this.p1 = jB;
                    return true;
                }
            } else if (j8 < 30000) {
                if (j8 > 11000) {
                    try {
                        Thread.sleep((j8 - ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT) / 1000);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        return false;
                    }
                }
                P1(j5, jB, v0Var);
                T1(jVar, i, j5);
                f2(j8);
                return true;
            }
        }
        return false;
    }

    protected void T1(j jVar, int i, long j) {
        M1();
        ny3.a("releaseOutputBuffer");
        jVar.m(i, true);
        ny3.c();
        this.m1 = SystemClock.elapsedRealtime() * 1000;
        this.K0.e++;
        this.j1 = 0;
        K1();
    }

    @RequiresApi(21)
    protected void U1(j jVar, int i, long j, long j2) {
        M1();
        ny3.a("releaseOutputBuffer");
        jVar.j(i, j2);
        ny3.c();
        this.m1 = SystemClock.elapsedRealtime() * 1000;
        this.K0.e++;
        this.j1 = 0;
        K1();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    protected void X0() {
        super.X0();
        this.k1 = 0;
    }

    @RequiresApi(23)
    protected void Y1(j jVar, Surface surface) {
        jVar.e(surface);
    }

    protected boolean Z1(long j, long j2, boolean z) {
        return H1(j) && !z;
    }

    protected boolean a2(long j, long j2, boolean z) {
        return G1(j) && !z;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected MediaCodecDecoderException b0(Throwable th, @Nullable k kVar) {
        return new MediaCodecVideoDecoderException(th, kVar, this.Y0);
    }

    protected boolean b2(long j, long j2) {
        return G1(j) && j2 > 100000;
    }

    protected void d2(j jVar, int i, long j) {
        ny3.a("skipVideoBuffer");
        jVar.m(i, false);
        ny3.c();
        this.K0.f++;
    }

    protected void e2(int i, int i2) {
        y90 y90Var = this.K0;
        y90Var.h += i;
        int i3 = i + i2;
        y90Var.g += i3;
        this.i1 += i3;
        int i4 = this.j1 + i3;
        this.j1 = i4;
        y90Var.i = Math.max(i4, y90Var.i);
        int i5 = this.T0;
        if (i5 <= 0 || this.i1 < i5) {
            return;
        }
        J1();
    }

    protected void f2(long j) {
        this.K0.a(j);
        this.n1 += j;
        this.o1++;
    }

    @Override // com.google.android.exoplayer2.c2, defpackage.x53
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected boolean h1(k kVar) {
        return this.Y0 != null || c2(kVar);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.c2
    public boolean isReady() {
        PlaceholderSurface placeholderSurface;
        if (super.isReady() && (this.c1 || (((placeholderSurface = this.Z0) != null && this.Y0 == placeholderSurface) || n0() == null || this.v1))) {
            this.g1 = -9223372036854775807L;
            return true;
        }
        if (this.g1 == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.g1) {
            return true;
        }
        this.g1 = -9223372036854775807L;
        return false;
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.z1.b
    public void j(int i, @Nullable Object obj) throws ExoPlaybackException {
        if (i == 1) {
            X1(obj);
            return;
        }
        if (i == 7) {
            this.y1 = (d74) obj;
            return;
        }
        if (i == 10) {
            int iIntValue = ((Integer) obj).intValue();
            if (this.w1 != iIntValue) {
                this.w1 = iIntValue;
                if (this.v1) {
                    V0();
                    return;
                }
                return;
            }
            return;
        }
        if (i != 4) {
            if (i != 5) {
                super.j(i, obj);
                return;
            } else {
                this.Q0.o(((Integer) obj).intValue());
                return;
            }
        }
        this.b1 = ((Integer) obj).intValue();
        j jVarN0 = n0();
        if (jVarN0 != null) {
            jVarN0.c(this.b1);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected int k1(l lVar, v0 v0Var) throws MediaCodecUtil.DecoderQueryException {
        boolean z;
        int i = 0;
        if (!eb2.s(v0Var.l)) {
            return w53.a(0);
        }
        boolean z2 = v0Var.o != null;
        List<k> listC1 = C1(this.P0, lVar, v0Var, z2, false);
        if (z2 && listC1.isEmpty()) {
            listC1 = C1(this.P0, lVar, v0Var, false, false);
        }
        if (listC1.isEmpty()) {
            return w53.a(1);
        }
        if (!MediaCodecRenderer.l1(v0Var)) {
            return w53.a(2);
        }
        k kVar = listC1.get(0);
        boolean zO = kVar.o(v0Var);
        if (zO) {
            z = true;
        } else {
            for (int i2 = 1; i2 < listC1.size(); i2++) {
                k kVar2 = listC1.get(i2);
                if (kVar2.o(v0Var)) {
                    kVar = kVar2;
                    z = false;
                    zO = true;
                    break;
                }
            }
            z = true;
        }
        int i3 = zO ? 4 : 3;
        int i4 = kVar.r(v0Var) ? 16 : 8;
        int i5 = kVar.h ? 64 : 0;
        int i6 = z ? 128 : 0;
        if (p54.f25124a >= 26 && "video/dolby-vision".equals(v0Var.l) && !a.a(this.P0)) {
            i6 = 256;
        }
        if (zO) {
            List<k> listC12 = C1(this.P0, lVar, v0Var, z2, true);
            if (!listC12.isEmpty()) {
                k kVar3 = MediaCodecUtil.u(listC12, v0Var).get(0);
                if (kVar3.o(v0Var) && kVar3.r(v0Var)) {
                    i = 32;
                }
            }
        }
        return w53.c(i3, i4, i, i5, i6);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.f, com.google.android.exoplayer2.c2
    public void p(float f, float f2) throws ExoPlaybackException {
        super.p(f, f2);
        this.Q0.i(f);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected boolean p0() {
        return this.v1 && p54.f25124a < 23;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected float q0(float f, v0 v0Var, v0[] v0VarArr) {
        float fMax = -1.0f;
        for (v0 v0Var2 : v0VarArr) {
            float f2 = v0Var2.s;
            if (f2 != -1.0f) {
                fMax = Math.max(fMax, f2);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected List<k> s0(l lVar, v0 v0Var, boolean z) throws MediaCodecUtil.DecoderQueryException {
        return MediaCodecUtil.u(C1(this.P0, lVar, v0Var, z, this.v1), v0Var);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @TargetApi(17)
    protected j.a u0(k kVar, v0 v0Var, @Nullable MediaCrypto mediaCrypto, float f) {
        PlaceholderSurface placeholderSurface = this.Z0;
        if (placeholderSurface != null && placeholderSurface.f10205a != kVar.g) {
            S1();
        }
        String str = kVar.f9556c;
        b bVarB1 = B1(kVar, v0Var, D());
        this.V0 = bVarB1;
        MediaFormat mediaFormatF1 = F1(v0Var, str, bVarB1, f, this.U0, this.v1 ? this.w1 : 0);
        if (this.Y0 == null) {
            if (!c2(kVar)) {
                throw new IllegalStateException();
            }
            if (this.Z0 == null) {
                this.Z0 = PlaceholderSurface.c(this.P0, kVar.g);
            }
            this.Y0 = this.Z0;
        }
        return j.a.b(kVar, mediaFormatF1, v0Var, this.Y0, mediaCrypto);
    }

    protected boolean u1(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (v22.class) {
            if (!A1) {
                B1 = y1();
                A1 = true;
            }
        }
        return B1;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @TargetApi(29)
    protected void x0(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
        if (this.X0) {
            ByteBuffer byteBuffer = (ByteBuffer) mf.e(decoderInputBuffer.f);
            if (byteBuffer.remaining() >= 7) {
                byte b2 = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b3 = byteBuffer.get();
                byte b4 = byteBuffer.get();
                byteBuffer.position(0);
                if (b2 == -75 && s == 60 && s2 == 1 && b3 == 4) {
                    if (b4 == 0 || b4 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        V1(n0(), bArr);
                    }
                }
            }
        }
    }

    protected void x1(j jVar, int i, long j) {
        ny3.a("dropVideoBuffer");
        jVar.m(i, false);
        ny3.c();
        e2(0, 1);
    }

    public v22(Context context, j.b bVar, l lVar, long j, boolean z, @Nullable Handler handler, @Nullable u74 u74Var, int i, float f) {
        super(2, bVar, lVar, z, f);
        this.S0 = j;
        this.T0 = i;
        Context applicationContext = context.getApplicationContext();
        this.P0 = applicationContext;
        this.Q0 = new g74(applicationContext);
        this.R0 = new u74.a(handler, u74Var);
        this.U0 = w1();
        this.g1 = -9223372036854775807L;
        this.q1 = -1;
        this.r1 = -1;
        this.t1 = -1.0f;
        this.b1 = 1;
        this.w1 = 0;
        t1();
    }
}
