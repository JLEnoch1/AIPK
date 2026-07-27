package defpackage;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import androidx.core.location.LocationRequestCompat;
import androidx.core.view.InputDeviceCompat;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.icinfo.fastjson.asm.Opcodes;
import com.umeng.analytics.pro.ei;
import com.umeng.analytics.pro.q;
import defpackage.h60;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class lv extends pv {
    private final int h;
    private final int i;
    private final int j;
    private final long k;

    @Nullable
    private List<h60> n;

    @Nullable
    private List<h60> o;
    private int p;
    private int q;
    private boolean r;
    private boolean s;
    private byte t;
    private byte u;
    private boolean w;
    private long x;
    private static final int[] y = {11, 1, 3, 12, 14, 5, 7, 9};
    private static final int[] z = {0, 4, 8, 12, 16, 20, 24, 28};
    private static final int[] A = {-1, -16711936, -16776961, -16711681, SupportMenu.CATEGORY_MASK, InputDeviceCompat.SOURCE_ANY, -65281};
    private static final int[] B = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_SIZE, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, MediaPlayer.MEDIA_PLAYER_OPTION_ALOG_WRITE_FUNC_ADDR, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_LOOPER_TIMEOUT, 209, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_INDEX_CACHE, 9632};
    private static final int[] C = {MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVERAGE_BITRATE, 176, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SHARP, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_SIZE, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_PROCESSOR_ADDR};
    private static final int[] D = {193, 201, 211, 218, MediaPlayer.MEDIA_PLAYER_OPTION_FASTOPEN_LIVE_STREAM, MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF, AVMDLDataLoader.KeyIsLoaderFactoryP2PLevel, 161, 42, 39, q.a.D, Opcodes.RET, 8480, 8226, 8220, 8221, 192, MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, MediaPlayer.MEDIA_PLAYER_OPTION_TT_HLS_DRM_TOKEN, 219, MediaPlayer.MEDIA_PLAYER_OPTION_BIT_RATE, 187};
    private static final int[] E = {MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO, 227, 205, 204, 236, 210, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAG_RANGE, 213, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RENDER_ERROR, 123, 125, 92, 94, 95, 124, 126, MediaPlayer.MEDIA_PLAYER_OPTION_PRE_DECODE_AUTO_PAUSE, 228, 214, MediaPlayer.MEDIA_PLAYER_OPTION_HIJACK_EXIT, MediaPlayer.MEDIA_PLAYER_OPTION_OUTPUT_LOG, 165, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_REAL_TIME, 9474, MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY, 229, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIACODEC_DROP_NONREF, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT, 9484, 9488, 9492, 9496};
    private static final boolean[] F = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};
    private final cq2 g = new cq2();
    private final ArrayList<a> l = new ArrayList<>();
    private a m = new a(0, 4);
    private int v = 0;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<C0706a> f24028a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<SpannableString> f24029b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final StringBuilder f24030c = new StringBuilder();
        private int d;
        private int e;
        private int f;
        private int g;
        private int h;

        /* JADX INFO: renamed from: lv$a$a, reason: collision with other inner class name */
        private static class C0706a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f24031a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final boolean f24032b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f24033c;

            public C0706a(int i, boolean z, int i2) {
                this.f24031a = i;
                this.f24032b = z;
                this.f24033c = i2;
            }
        }

        public a(int i, int i2) {
            j(i);
            this.h = i2;
        }

        private SpannableString h() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f24030c);
            int length = spannableStringBuilder.length();
            int i = 0;
            int i2 = -1;
            int i3 = -1;
            int i4 = 0;
            int i5 = -1;
            int i6 = -1;
            boolean z = false;
            while (i < this.f24028a.size()) {
                C0706a c0706a = this.f24028a.get(i);
                boolean z2 = c0706a.f24032b;
                int i7 = c0706a.f24031a;
                if (i7 != 8) {
                    boolean z3 = i7 == 7;
                    if (i7 != 7) {
                        i6 = lv.A[i7];
                    }
                    z = z3;
                }
                int i8 = c0706a.f24033c;
                i++;
                if (i8 != (i < this.f24028a.size() ? this.f24028a.get(i).f24033c : length)) {
                    if (i2 != -1 && !z2) {
                        q(spannableStringBuilder, i2, i8);
                        i2 = -1;
                    } else if (i2 == -1 && z2) {
                        i2 = i8;
                    }
                    if (i3 != -1 && !z) {
                        o(spannableStringBuilder, i3, i8);
                        i3 = -1;
                    } else if (i3 == -1 && z) {
                        i3 = i8;
                    }
                    if (i6 != i5) {
                        n(spannableStringBuilder, i4, i8, i5);
                        i5 = i6;
                        i4 = i8;
                    }
                }
            }
            if (i2 != -1 && i2 != length) {
                q(spannableStringBuilder, i2, length);
            }
            if (i3 != -1 && i3 != length) {
                o(spannableStringBuilder, i3, length);
            }
            if (i4 != length) {
                n(spannableStringBuilder, i4, length, i5);
            }
            return new SpannableString(spannableStringBuilder);
        }

        private static void n(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3) {
            if (i3 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i3), i, i2, 33);
        }

        private static void o(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i, i2, 33);
        }

        private static void q(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }

        public void e(char c2) {
            if (this.f24030c.length() < 32) {
                this.f24030c.append(c2);
            }
        }

        public void f() {
            int length = this.f24030c.length();
            if (length > 0) {
                this.f24030c.delete(length - 1, length);
                for (int size = this.f24028a.size() - 1; size >= 0; size--) {
                    C0706a c0706a = this.f24028a.get(size);
                    int i = c0706a.f24033c;
                    if (i != length) {
                        return;
                    }
                    c0706a.f24033c = i - 1;
                }
            }
        }

        @Nullable
        public h60 g(int i) {
            float f;
            int i2 = this.e + this.f;
            int i3 = 32 - i2;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i4 = 0; i4 < this.f24029b.size(); i4++) {
                spannableStringBuilder.append(p54.g1(this.f24029b.get(i4), i3));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append(p54.g1(h(), i3));
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int length = i3 - spannableStringBuilder.length();
            int i5 = i2 - length;
            if (i == Integer.MIN_VALUE) {
                i = (this.g != 2 || (Math.abs(i5) >= 3 && length >= 0)) ? (this.g != 2 || i5 <= 0) ? 0 : 2 : 1;
            }
            if (i != 1) {
                if (i == 2) {
                    i2 = 32 - length;
                }
                f = ((i2 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f = 0.5f;
            }
            int i6 = this.d;
            if (i6 > 7) {
                i6 = (i6 - 15) - 2;
            } else if (this.g == 1) {
                i6 -= this.h - 1;
            }
            return new h60.b().o(spannableStringBuilder).p(Layout.Alignment.ALIGN_NORMAL).h(i6, 1).k(f).l(i).a();
        }

        public boolean i() {
            return this.f24028a.isEmpty() && this.f24029b.isEmpty() && this.f24030c.length() == 0;
        }

        public void j(int i) {
            this.g = i;
            this.f24028a.clear();
            this.f24029b.clear();
            this.f24030c.setLength(0);
            this.d = 15;
            this.e = 0;
            this.f = 0;
        }

        public void k() {
            this.f24029b.add(h());
            this.f24030c.setLength(0);
            this.f24028a.clear();
            int iMin = Math.min(this.h, this.d);
            while (this.f24029b.size() >= iMin) {
                this.f24029b.remove(0);
            }
        }

        public void l(int i) {
            this.g = i;
        }

        public void m(int i) {
            this.h = i;
        }

        public void p(int i, boolean z) {
            this.f24028a.add(new C0706a(i, z, this.f24030c.length()));
        }
    }

    public lv(String str, int i, long j) {
        this.k = j > 0 ? j * 1000 : -9223372036854775807L;
        this.h = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i == 1) {
            this.j = 0;
            this.i = 0;
        } else if (i == 2) {
            this.j = 1;
            this.i = 0;
        } else if (i == 3) {
            this.j = 0;
            this.i = 1;
        } else if (i != 4) {
            yy1.i("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.j = 0;
            this.i = 0;
        } else {
            this.j = 1;
            this.i = 1;
        }
        M(0);
        L();
        this.w = true;
        this.x = -9223372036854775807L;
    }

    private static boolean A(byte b2, byte b3) {
        return (b2 & 246) == 18 && (b3 & 224) == 32;
    }

    private static boolean B(byte b2, byte b3) {
        return (b2 & 247) == 17 && (b3 & 240) == 32;
    }

    private static boolean C(byte b2, byte b3) {
        return (b2 & 246) == 20 && (b3 & 240) == 32;
    }

    private static boolean D(byte b2, byte b3) {
        return (b2 & 240) == 16 && (b3 & 192) == 64;
    }

    private static boolean E(byte b2) {
        return (b2 & 240) == 16;
    }

    private boolean F(boolean z2, byte b2, byte b3) {
        if (!z2 || !E(b2)) {
            this.s = false;
        } else {
            if (this.s && this.t == b2 && this.u == b3) {
                this.s = false;
                return true;
            }
            this.s = true;
            this.t = b2;
            this.u = b3;
        }
        return false;
    }

    private static boolean G(byte b2) {
        return (b2 & 246) == 20;
    }

    private static boolean H(byte b2, byte b3) {
        return (b2 & 247) == 17 && (b3 & 240) == 48;
    }

    private static boolean I(byte b2, byte b3) {
        return (b2 & 247) == 23 && b3 >= 33 && b3 <= 35;
    }

    private static boolean J(byte b2) {
        return 1 <= b2 && b2 <= 15;
    }

    private void K(byte b2, byte b3) {
        if (J(b2)) {
            this.w = false;
            return;
        }
        if (G(b2)) {
            if (b3 != 32 && b3 != 47) {
                switch (b3) {
                    case 37:
                    case 38:
                    case 39:
                        break;
                    default:
                        switch (b3) {
                            case 42:
                            case 43:
                                this.w = false;
                                break;
                        }
                }
            }
            this.w = true;
        }
    }

    private void L() {
        this.m.j(this.p);
        this.l.clear();
        this.l.add(this.m);
    }

    private void M(int i) {
        int i2 = this.p;
        if (i2 == i) {
            return;
        }
        this.p = i;
        if (i == 3) {
            for (int i3 = 0; i3 < this.l.size(); i3++) {
                this.l.get(i3).l(i);
            }
            return;
        }
        L();
        if (i2 == 3 || i == 1 || i == 0) {
            this.n = Collections.emptyList();
        }
    }

    private void N(int i) {
        this.q = i;
        this.m.m(i);
    }

    private boolean O() {
        return (this.k == -9223372036854775807L || this.x == -9223372036854775807L || j() - this.x < this.k) ? false : true;
    }

    private boolean P(byte b2) {
        if (z(b2)) {
            this.v = q(b2);
        }
        return this.v == this.j;
    }

    private static char p(byte b2) {
        return (char) B[(b2 & 127) - 32];
    }

    private static int q(byte b2) {
        return (b2 >> 3) & 1;
    }

    private List<h60> r() {
        int size = this.l.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i = 0; i < size; i++) {
            h60 h60VarG = this.l.get(i).g(Integer.MIN_VALUE);
            arrayList.add(h60VarG);
            if (h60VarG != null) {
                iMin = Math.min(iMin, h60VarG.i);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            h60 h60Var = (h60) arrayList.get(i2);
            if (h60Var != null) {
                if (h60Var.i != iMin) {
                    h60Var = (h60) mf.e(this.l.get(i2).g(iMin));
                }
                arrayList2.add(h60Var);
            }
        }
        return arrayList2;
    }

    private static char s(byte b2) {
        return (char) D[b2 & 31];
    }

    private static char t(byte b2) {
        return (char) E[b2 & 31];
    }

    private static char u(byte b2, byte b3) {
        return (b2 & 1) == 0 ? s(b3) : t(b3);
    }

    private static char v(byte b2) {
        return (char) C[b2 & ei.m];
    }

    private void w(byte b2) {
        this.m.e(' ');
        this.m.p((b2 >> 1) & 7, (b2 & 1) == 1);
    }

    private void x(byte b2) {
        if (b2 == 32) {
            M(2);
            return;
        }
        if (b2 == 41) {
            M(3);
            return;
        }
        switch (b2) {
            case 37:
                M(1);
                N(2);
                break;
            case 38:
                M(1);
                N(3);
                break;
            case 39:
                M(1);
                N(4);
                break;
            default:
                int i = this.p;
                if (i != 0) {
                    if (b2 != 33) {
                        switch (b2) {
                            case 44:
                                this.n = Collections.emptyList();
                                int i2 = this.p;
                                if (i2 == 1 || i2 == 3) {
                                    L();
                                }
                                break;
                            case 45:
                                if (i == 1 && !this.m.i()) {
                                    this.m.k();
                                    break;
                                }
                                break;
                            case 46:
                                L();
                                break;
                            case 47:
                                this.n = r();
                                L();
                                break;
                        }
                    } else {
                        this.m.f();
                        break;
                    }
                }
                break;
        }
    }

    private void y(byte b2, byte b3) {
        int i = y[b2 & 7];
        if ((b3 & 32) != 0) {
            i++;
        }
        if (i != this.m.d) {
            if (this.p != 1 && !this.m.i()) {
                a aVar = new a(this.p, this.q);
                this.m = aVar;
                this.l.add(aVar);
            }
            this.m.d = i;
        }
        boolean z2 = (b3 & 16) == 16;
        boolean z3 = (b3 & 1) == 1;
        int i2 = (b3 >> 1) & 7;
        this.m.p(z2 ? 8 : i2, z3);
        if (z2) {
            this.m.e = z[i2];
        }
    }

    private static boolean z(byte b2) {
        return (b2 & 224) == 0;
    }

    @Override // defpackage.pv, defpackage.vq3
    public /* bridge */ /* synthetic */ void a(long j) {
        super.a(j);
    }

    @Override // defpackage.pv
    protected uq3 e() {
        List<h60> list = this.n;
        this.o = list;
        return new qv((List) mf.e(list));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    @Override // defpackage.pv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void f(yq3 yq3Var) {
        ByteBuffer byteBuffer = (ByteBuffer) mf.e(yq3Var.f9360c);
        this.g.Q(byteBuffer.array(), byteBuffer.limit());
        boolean z2 = false;
        while (true) {
            int iA = this.g.a();
            int i = this.h;
            if (iA < i) {
                break;
            }
            int iF = i == 2 ? -4 : this.g.F();
            int iF2 = this.g.F();
            int iF3 = this.g.F();
            if ((iF & 2) == 0 && (iF & 1) == this.i) {
                byte b2 = (byte) (iF2 & 127);
                byte b3 = (byte) (iF3 & 127);
                if (b2 != 0 || b3 != 0) {
                    boolean z3 = this.r;
                    if ((iF & 4) == 4) {
                        boolean[] zArr = F;
                        boolean z4 = zArr[iF2] && zArr[iF3];
                        this.r = z4;
                        if (!F(z4, b2, b3)) {
                            if (this.r) {
                                K(b2, b3);
                                if (this.w && P(b2)) {
                                    if (!z(b2)) {
                                        this.m.e(p(b2));
                                        if ((b3 & 224) != 0) {
                                            this.m.e(p(b3));
                                        }
                                    } else if (H(b2, b3)) {
                                        this.m.e(v(b3));
                                    } else if (A(b2, b3)) {
                                        this.m.f();
                                        this.m.e(u(b2, b3));
                                    } else if (B(b2, b3)) {
                                        w(b3);
                                    } else if (D(b2, b3)) {
                                        y(b2, b3);
                                    } else if (I(b2, b3)) {
                                        this.m.f = b3 - 32;
                                    } else if (C(b2, b3)) {
                                        x(b3);
                                    }
                                    z2 = true;
                                }
                            } else if (z3) {
                                L();
                                z2 = true;
                            }
                        }
                    }
                }
            }
        }
        if (z2) {
            int i2 = this.p;
            if (i2 == 1 || i2 == 3) {
                this.n = r();
                this.x = j();
            }
        }
    }

    @Override // defpackage.pv, defpackage.x90
    public void flush() {
        super.flush();
        this.n = null;
        this.o = null;
        M(0);
        N(4);
        L();
        this.r = false;
        this.s = false;
        this.t = (byte) 0;
        this.u = (byte) 0;
        this.v = 0;
        this.w = true;
        this.x = -9223372036854775807L;
    }

    @Override // defpackage.pv
    @Nullable
    /* JADX INFO: renamed from: g */
    public /* bridge */ /* synthetic */ yq3 d() throws SubtitleDecoderException {
        return super.d();
    }

    @Override // defpackage.pv, defpackage.x90
    @Nullable
    /* JADX INFO: renamed from: h */
    public zq3 b() throws SubtitleDecoderException {
        zq3 zq3VarI;
        zq3 zq3VarB = super.b();
        if (zq3VarB != null) {
            return zq3VarB;
        }
        if (!O() || (zq3VarI = i()) == null) {
            return null;
        }
        this.n = Collections.emptyList();
        this.x = -9223372036854775807L;
        zq3VarI.q(j(), e(), LocationRequestCompat.PASSIVE_INTERVAL);
        return zq3VarI;
    }

    @Override // defpackage.pv
    protected boolean k() {
        return this.n != this.o;
    }

    @Override // defpackage.pv
    /* JADX INFO: renamed from: l */
    public /* bridge */ /* synthetic */ void c(yq3 yq3Var) throws SubtitleDecoderException {
        super.c(yq3Var);
    }

    @Override // defpackage.pv, defpackage.x90
    public void release() {
    }
}
