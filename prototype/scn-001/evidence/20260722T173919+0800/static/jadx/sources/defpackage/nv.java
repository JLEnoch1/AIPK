package defpackage;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.icinfo.fastjson.asm.Opcodes;
import defpackage.h60;
import defpackage.nv;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class nv extends pv {
    private final cq2 g = new cq2();
    private final bq2 h = new bq2();
    private int i = -1;
    private final boolean j;
    private final int k;
    private final b[] l;
    private b m;

    @Nullable
    private List<h60> n;

    @Nullable
    private List<h60> o;

    @Nullable
    private c p;
    private int q;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Comparator<a> f24650c = new Comparator() { // from class: mv
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return nv.a.c((nv.a) obj, (nv.a) obj2);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h60 f24651a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f24652b;

        public a(CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3, boolean z, int i4, int i5) {
            h60.b bVarN = new h60.b().o(charSequence).p(alignment).h(f, i).i(i2).k(f2).l(i3).n(f3);
            if (z) {
                bVarN.s(i4);
            }
            this.f24651a = bVarN.a();
            this.f24652b = i5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int c(a aVar, a aVar2) {
            return Integer.compare(aVar2.f24652b, aVar.f24652b);
        }
    }

    private static final class b {
        private static final int[] A;
        private static final int[] B;
        private static final boolean[] C;
        private static final int[] D;
        private static final int[] E;
        private static final int[] F;
        private static final int[] G;
        public static final int w = h(2, 2, 2, 0);
        public static final int x;
        public static final int y;
        private static final int[] z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<SpannableString> f24653a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SpannableStringBuilder f24654b = new SpannableStringBuilder();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f24655c;
        private boolean d;
        private int e;
        private boolean f;
        private int g;
        private int h;
        private int i;
        private int j;
        private boolean k;
        private int l;
        private int m;
        private int n;
        private int o;
        private int p;
        private int q;
        private int r;
        private int s;
        private int t;
        private int u;
        private int v;

        static {
            int iH = h(0, 0, 0, 0);
            x = iH;
            int iH2 = h(0, 0, 0, 3);
            y = iH2;
            z = new int[]{0, 0, 0, 0, 0, 2, 0};
            A = new int[]{0, 0, 0, 0, 0, 0, 2};
            B = new int[]{3, 3, 3, 3, 3, 3, 1};
            C = new boolean[]{false, false, false, true, true, true, false};
            D = new int[]{iH, iH2, iH, iH, iH2, iH, iH};
            E = new int[]{0, 1, 2, 3, 4, 3, 4};
            F = new int[]{0, 0, 0, 0, 0, 3, 3};
            G = new int[]{iH, iH, iH, iH, iH, iH2, iH2};
        }

        public b() {
            l();
        }

        public static int g(int i, int i2, int i3) {
            return h(i, i2, i3, 0);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static int h(int r4, int r5, int r6, int r7) {
            /*
                r0 = 0
                r1 = 4
                defpackage.mf.c(r4, r0, r1)
                defpackage.mf.c(r5, r0, r1)
                defpackage.mf.c(r6, r0, r1)
                defpackage.mf.c(r7, r0, r1)
                r1 = 1
                r2 = 255(0xff, float:3.57E-43)
                if (r7 == 0) goto L21
                if (r7 == r1) goto L21
                r3 = 2
                if (r7 == r3) goto L1e
                r3 = 3
                if (r7 == r3) goto L1c
                goto L21
            L1c:
                r7 = 0
                goto L23
            L1e:
                r7 = 127(0x7f, float:1.78E-43)
                goto L23
            L21:
                r7 = 255(0xff, float:3.57E-43)
            L23:
                if (r4 <= r1) goto L28
                r4 = 255(0xff, float:3.57E-43)
                goto L29
            L28:
                r4 = 0
            L29:
                if (r5 <= r1) goto L2e
                r5 = 255(0xff, float:3.57E-43)
                goto L2f
            L2e:
                r5 = 0
            L2f:
                if (r6 <= r1) goto L33
                r0 = 255(0xff, float:3.57E-43)
            L33:
                int r4 = android.graphics.Color.argb(r7, r4, r5, r0)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: nv.b.h(int, int, int, int):int");
        }

        public void a(char c2) {
            if (c2 != '\n') {
                this.f24654b.append(c2);
                return;
            }
            this.f24653a.add(d());
            this.f24654b.clear();
            if (this.p != -1) {
                this.p = 0;
            }
            if (this.q != -1) {
                this.q = 0;
            }
            if (this.r != -1) {
                this.r = 0;
            }
            if (this.t != -1) {
                this.t = 0;
            }
            while (true) {
                if ((!this.k || this.f24653a.size() < this.j) && this.f24653a.size() < 15) {
                    return;
                } else {
                    this.f24653a.remove(0);
                }
            }
        }

        public void b() {
            int length = this.f24654b.length();
            if (length > 0) {
                this.f24654b.delete(length - 1, length);
            }
        }

        @Nullable
        public a c() {
            Layout.Alignment alignment;
            float f;
            float f2;
            if (j()) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i = 0; i < this.f24653a.size(); i++) {
                spannableStringBuilder.append((CharSequence) this.f24653a.get(i));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) d());
            int i2 = this.l;
            if (i2 == 0) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i2 == 1) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalArgumentException("Unexpected justification value: " + this.l);
                }
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            Layout.Alignment alignment2 = alignment;
            if (this.f) {
                f = this.h / 99.0f;
                f2 = this.g / 99.0f;
            } else {
                f = this.h / 209.0f;
                f2 = this.g / 74.0f;
            }
            float f3 = (f * 0.9f) + 0.05f;
            float f4 = (f2 * 0.9f) + 0.05f;
            int i3 = this.i;
            return new a(spannableStringBuilder, alignment2, f4, 0, i3 / 3 == 0 ? 0 : i3 / 3 == 1 ? 1 : 2, f3, i3 % 3 == 0 ? 0 : i3 % 3 == 1 ? 1 : 2, -3.4028235E38f, this.o != x, this.o, this.e);
        }

        public SpannableString d() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f24654b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.p != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.p, length, 33);
                }
                if (this.q != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.q, length, 33);
                }
                if (this.r != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.s), this.r, length, 33);
                }
                if (this.t != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.u), this.t, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        public void e() {
            this.f24653a.clear();
            this.f24654b.clear();
            this.p = -1;
            this.q = -1;
            this.r = -1;
            this.t = -1;
            this.v = 0;
        }

        public void f(boolean z2, boolean z3, boolean z4, int i, boolean z5, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.f24655c = true;
            this.d = z2;
            this.k = z3;
            this.e = i;
            this.f = z5;
            this.g = i2;
            this.h = i3;
            this.i = i6;
            int i9 = i4 + 1;
            if (this.j != i9) {
                this.j = i9;
                while (true) {
                    if ((!z3 || this.f24653a.size() < this.j) && this.f24653a.size() < 15) {
                        break;
                    } else {
                        this.f24653a.remove(0);
                    }
                }
            }
            if (i7 != 0 && this.m != i7) {
                this.m = i7;
                int i10 = i7 - 1;
                q(D[i10], y, C[i10], 0, A[i10], B[i10], z[i10]);
            }
            if (i8 == 0 || this.n == i8) {
                return;
            }
            this.n = i8;
            int i11 = i8 - 1;
            m(0, 1, 1, false, false, F[i11], E[i11]);
            n(w, G[i11], x);
        }

        public boolean i() {
            return this.f24655c;
        }

        public boolean j() {
            return !i() || (this.f24653a.isEmpty() && this.f24654b.length() == 0);
        }

        public boolean k() {
            return this.d;
        }

        public void l() {
            e();
            this.f24655c = false;
            this.d = false;
            this.e = 4;
            this.f = false;
            this.g = 0;
            this.h = 0;
            this.i = 0;
            this.j = 15;
            this.k = true;
            this.l = 0;
            this.m = 0;
            this.n = 0;
            int i = x;
            this.o = i;
            this.s = w;
            this.u = i;
        }

        public void m(int i, int i2, int i3, boolean z2, boolean z3, int i4, int i5) {
            if (this.p != -1) {
                if (!z2) {
                    this.f24654b.setSpan(new StyleSpan(2), this.p, this.f24654b.length(), 33);
                    this.p = -1;
                }
            } else if (z2) {
                this.p = this.f24654b.length();
            }
            if (this.q == -1) {
                if (z3) {
                    this.q = this.f24654b.length();
                }
            } else {
                if (z3) {
                    return;
                }
                this.f24654b.setSpan(new UnderlineSpan(), this.q, this.f24654b.length(), 33);
                this.q = -1;
            }
        }

        public void n(int i, int i2, int i3) {
            if (this.r != -1 && this.s != i) {
                this.f24654b.setSpan(new ForegroundColorSpan(this.s), this.r, this.f24654b.length(), 33);
            }
            if (i != w) {
                this.r = this.f24654b.length();
                this.s = i;
            }
            if (this.t != -1 && this.u != i2) {
                this.f24654b.setSpan(new BackgroundColorSpan(this.u), this.t, this.f24654b.length(), 33);
            }
            if (i2 != x) {
                this.t = this.f24654b.length();
                this.u = i2;
            }
        }

        public void o(int i, int i2) {
            if (this.v != i) {
                a('\n');
            }
            this.v = i;
        }

        public void p(boolean z2) {
            this.d = z2;
        }

        public void q(int i, int i2, boolean z2, int i3, int i4, int i5, int i6) {
            this.o = i;
            this.l = i6;
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f24656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f24657b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f24658c;
        int d = 0;

        public c(int i, int i2) {
            this.f24656a = i;
            this.f24657b = i2;
            this.f24658c = new byte[(i2 * 2) - 1];
        }
    }

    public nv(int i, @Nullable List<byte[]> list) {
        this.k = i == -1 ? 1 : i;
        this.j = list != null && ky.h(list);
        this.l = new b[8];
        for (int i2 = 0; i2 < 8; i2++) {
            this.l[i2] = new b();
        }
        this.m = this.l[0];
    }

    private void A() {
        int iH = b.h(this.h.h(2), this.h.h(2), this.h.h(2), this.h.h(2));
        int iH2 = b.h(this.h.h(2), this.h.h(2), this.h.h(2), this.h.h(2));
        this.h.r(2);
        this.m.n(iH, iH2, b.g(this.h.h(2), this.h.h(2), this.h.h(2)));
    }

    private void B() {
        this.h.r(4);
        int iH = this.h.h(4);
        this.h.r(2);
        this.m.o(iH, this.h.h(6));
    }

    private void C() {
        int iH = b.h(this.h.h(2), this.h.h(2), this.h.h(2), this.h.h(2));
        int iH2 = this.h.h(2);
        int iG = b.g(this.h.h(2), this.h.h(2), this.h.h(2));
        if (this.h.g()) {
            iH2 |= 4;
        }
        boolean zG = this.h.g();
        int iH3 = this.h.h(2);
        int iH4 = this.h.h(2);
        int iH5 = this.h.h(2);
        this.h.r(8);
        this.m.q(iH, iG, zG, iH2, iH3, iH4, iH5);
    }

    @RequiresNonNull({"currentDtvCcPacket"})
    private void D() {
        c cVar = this.p;
        if (cVar.d != (cVar.f24657b * 2) - 1) {
            yy1.b("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.p.f24657b * 2) - 1) + ", but current index is " + this.p.d + " (sequence number " + this.p.f24656a + ");");
        }
        bq2 bq2Var = this.h;
        c cVar2 = this.p;
        bq2Var.o(cVar2.f24658c, cVar2.d);
        boolean z = false;
        while (true) {
            if (this.h.b() <= 0) {
                break;
            }
            int iH = this.h.h(3);
            int iH2 = this.h.h(5);
            if (iH == 7) {
                this.h.r(2);
                iH = this.h.h(6);
                if (iH < 7) {
                    yy1.i("Cea708Decoder", "Invalid extended service number: " + iH);
                }
            }
            if (iH2 == 0) {
                if (iH != 0) {
                    yy1.i("Cea708Decoder", "serviceNumber is non-zero (" + iH + ") when blockSize is 0");
                }
            } else if (iH != this.k) {
                this.h.s(iH2);
            } else {
                int iE = this.h.e() + (iH2 * 8);
                while (this.h.e() < iE) {
                    int iH3 = this.h.h(8);
                    if (iH3 == 16) {
                        int iH4 = this.h.h(8);
                        if (iH4 <= 31) {
                            s(iH4);
                        } else {
                            if (iH4 <= 127) {
                                x(iH4);
                            } else if (iH4 <= 159) {
                                t(iH4);
                            } else if (iH4 <= 255) {
                                y(iH4);
                            } else {
                                yy1.i("Cea708Decoder", "Invalid extended command: " + iH4);
                            }
                            z = true;
                        }
                    } else if (iH3 <= 31) {
                        q(iH3);
                    } else {
                        if (iH3 <= 127) {
                            v(iH3);
                        } else if (iH3 <= 159) {
                            r(iH3);
                        } else if (iH3 <= 255) {
                            w(iH3);
                        } else {
                            yy1.i("Cea708Decoder", "Invalid base command: " + iH3);
                        }
                        z = true;
                    }
                }
            }
        }
        if (z) {
            this.n = p();
        }
    }

    private void E() {
        for (int i = 0; i < 8; i++) {
            this.l[i].l();
        }
    }

    private void o() {
        if (this.p == null) {
            return;
        }
        D();
        this.p = null;
    }

    private List<h60> p() {
        a aVarC;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8; i++) {
            if (!this.l[i].j() && this.l[i].k() && (aVarC = this.l[i].c()) != null) {
                arrayList.add(aVarC);
            }
        }
        Collections.sort(arrayList, a.f24650c);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList2.add(((a) arrayList.get(i2)).f24651a);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    private void q(int i) {
        if (i != 0) {
            if (i == 3) {
                this.n = p();
            }
            if (i == 8) {
                this.m.b();
                return;
            }
            switch (i) {
                case 12:
                    E();
                    break;
                case 13:
                    this.m.a('\n');
                    break;
                case 14:
                    break;
                default:
                    if (i >= 17 && i <= 23) {
                        yy1.i("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i);
                        this.h.r(8);
                    } else if (i >= 24 && i <= 31) {
                        yy1.i("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i);
                        this.h.r(16);
                    } else {
                        yy1.i("Cea708Decoder", "Invalid C0 command: " + i);
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void r(int i) {
        int i2 = 1;
        switch (i) {
            case 128:
            case 129:
            case 130:
            case 131:
            case MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA /* 132 */:
            case MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START /* 133 */:
            case MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS /* 134 */:
            case MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET /* 135 */:
                int i3 = i - 128;
                if (this.q != i3) {
                    this.q = i3;
                    this.m = this.l[i3];
                }
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH /* 136 */:
                while (i2 <= 8) {
                    if (this.h.g()) {
                        this.l[8 - i2].e();
                    }
                    i2++;
                }
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME /* 137 */:
                for (int i4 = 1; i4 <= 8; i4++) {
                    if (this.h.g()) {
                        this.l[8 - i4].p(true);
                    }
                }
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME /* 138 */:
                while (i2 <= 8) {
                    if (this.h.g()) {
                        this.l[8 - i2].p(false);
                    }
                    i2++;
                }
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE /* 139 */:
                for (int i5 = 1; i5 <= 8; i5++) {
                    if (this.h.g()) {
                        this.l[8 - i5].p(!r0.k());
                    }
                }
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CODEC_ID /* 140 */:
                while (i2 <= 8) {
                    if (this.h.g()) {
                        this.l[8 - i2].l();
                    }
                    i2++;
                }
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CODEC_ID /* 141 */:
                this.h.r(8);
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO /* 142 */:
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE /* 143 */:
                E();
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_SPADE /* 144 */:
                if (this.m.i()) {
                    z();
                } else {
                    this.h.r(16);
                }
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_SINGLE_PLAY_DOWNLOAD_BYTES /* 145 */:
                if (this.m.i()) {
                    A();
                } else {
                    this.h.r(24);
                }
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_LAZY_SEEK /* 146 */:
                if (this.m.i()) {
                    B();
                } else {
                    this.h.r(16);
                }
                break;
            case 147:
            case 148:
            case Opcodes.FCMPL /* 149 */:
            case MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_OUTPUT_FPS /* 150 */:
            default:
                yy1.i("Cea708Decoder", "Invalid C1 command: " + i);
                break;
            case 151:
                if (this.m.i()) {
                    C();
                } else {
                    this.h.r(32);
                }
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_GET_CLOCK_DIFF /* 152 */:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 159:
                int i6 = i - 152;
                u(i6);
                if (this.q != i6) {
                    this.q = i6;
                    this.m = this.l[i6];
                }
                break;
        }
    }

    private void s(int i) {
        if (i <= 7) {
            return;
        }
        if (i <= 15) {
            this.h.r(8);
        } else if (i <= 23) {
            this.h.r(16);
        } else if (i <= 31) {
            this.h.r(24);
        }
    }

    private void t(int i) {
        if (i <= 135) {
            this.h.r(32);
            return;
        }
        if (i <= 143) {
            this.h.r(40);
        } else if (i <= 159) {
            this.h.r(2);
            this.h.r(this.h.h(6) * 8);
        }
    }

    private void u(int i) {
        b bVar = this.l[i];
        this.h.r(2);
        boolean zG = this.h.g();
        boolean zG2 = this.h.g();
        boolean zG3 = this.h.g();
        int iH = this.h.h(3);
        boolean zG4 = this.h.g();
        int iH2 = this.h.h(7);
        int iH3 = this.h.h(8);
        int iH4 = this.h.h(4);
        int iH5 = this.h.h(4);
        this.h.r(2);
        int iH6 = this.h.h(6);
        this.h.r(2);
        bVar.f(zG, zG2, zG3, iH, zG4, iH2, iH3, iH5, iH6, iH4, this.h.h(3), this.h.h(3));
    }

    private void v(int i) {
        if (i == 127) {
            this.m.a((char) 9835);
        } else {
            this.m.a((char) (i & 255));
        }
    }

    private void w(int i) {
        this.m.a((char) (i & 255));
    }

    private void x(int i) {
        if (i == 32) {
            this.m.a(' ');
        }
        if (i == 33) {
            this.m.a((char) 160);
            return;
        }
        if (i == 37) {
            this.m.a((char) 8230);
            return;
        }
        if (i == 42) {
            this.m.a((char) 352);
            return;
        }
        if (i == 44) {
            this.m.a((char) 338);
            return;
        }
        if (i == 63) {
            this.m.a((char) 376);
            return;
        }
        if (i == 57) {
            this.m.a((char) 8482);
            return;
        }
        if (i == 58) {
            this.m.a((char) 353);
            return;
        }
        if (i == 60) {
            this.m.a((char) 339);
            return;
        }
        if (i == 61) {
            this.m.a((char) 8480);
            return;
        }
        switch (i) {
            case 48:
                this.m.a((char) 9608);
                break;
            case 49:
                this.m.a((char) 8216);
                break;
            case 50:
                this.m.a((char) 8217);
                break;
            case 51:
                this.m.a((char) 8220);
                break;
            case 52:
                this.m.a((char) 8221);
                break;
            case 53:
                this.m.a((char) 8226);
                break;
            default:
                switch (i) {
                    case 118:
                        this.m.a((char) 8539);
                        break;
                    case 119:
                        this.m.a((char) 8540);
                        break;
                    case 120:
                        this.m.a((char) 8541);
                        break;
                    case 121:
                        this.m.a((char) 8542);
                        break;
                    case 122:
                        this.m.a((char) 9474);
                        break;
                    case 123:
                        this.m.a((char) 9488);
                        break;
                    case 124:
                        this.m.a((char) 9492);
                        break;
                    case 125:
                        this.m.a((char) 9472);
                        break;
                    case 126:
                        this.m.a((char) 9496);
                        break;
                    case 127:
                        this.m.a((char) 9484);
                        break;
                    default:
                        yy1.i("Cea708Decoder", "Invalid G2 character: " + i);
                        break;
                }
                break;
        }
    }

    private void y(int i) {
        if (i == 160) {
            this.m.a((char) 13252);
            return;
        }
        yy1.i("Cea708Decoder", "Invalid G3 character: " + i);
        this.m.a('_');
    }

    private void z() {
        this.m.m(this.h.h(4), this.h.h(2), this.h.h(2), this.h.g(), this.h.g(), this.h.h(3), this.h.h(3));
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

    @Override // defpackage.pv
    protected void f(yq3 yq3Var) {
        ByteBuffer byteBuffer = (ByteBuffer) mf.e(yq3Var.f9360c);
        this.g.Q(byteBuffer.array(), byteBuffer.limit());
        while (this.g.a() >= 3) {
            int iF = this.g.F() & 7;
            int i = iF & 3;
            boolean z = (iF & 4) == 4;
            byte bF = (byte) this.g.F();
            byte bF2 = (byte) this.g.F();
            if (i == 2 || i == 3) {
                if (z) {
                    if (i == 3) {
                        o();
                        int i2 = (bF & 192) >> 6;
                        int i3 = this.i;
                        if (i3 != -1 && i2 != (i3 + 1) % 4) {
                            E();
                            yy1.i("Cea708Decoder", "Sequence number discontinuity. previous=" + this.i + " current=" + i2);
                        }
                        this.i = i2;
                        int i4 = bF & 63;
                        if (i4 == 0) {
                            i4 = 64;
                        }
                        c cVar = new c(i2, i4);
                        this.p = cVar;
                        byte[] bArr = cVar.f24658c;
                        int i5 = cVar.d;
                        cVar.d = i5 + 1;
                        bArr[i5] = bF2;
                    } else {
                        mf.a(i == 2);
                        c cVar2 = this.p;
                        if (cVar2 == null) {
                            yy1.c("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = cVar2.f24658c;
                            int i6 = cVar2.d;
                            int i7 = i6 + 1;
                            bArr2[i6] = bF;
                            cVar2.d = i7 + 1;
                            bArr2[i7] = bF2;
                        }
                    }
                    c cVar3 = this.p;
                    if (cVar3.d == (cVar3.f24657b * 2) - 1) {
                        o();
                    }
                }
            }
        }
    }

    @Override // defpackage.pv, defpackage.x90
    public void flush() {
        super.flush();
        this.n = null;
        this.o = null;
        this.q = 0;
        this.m = this.l[0];
        E();
        this.p = null;
    }

    @Override // defpackage.pv
    @Nullable
    /* JADX INFO: renamed from: g */
    public /* bridge */ /* synthetic */ yq3 d() throws SubtitleDecoderException {
        return super.d();
    }

    @Override // defpackage.pv
    @Nullable
    /* JADX INFO: renamed from: h */
    public /* bridge */ /* synthetic */ zq3 b() throws SubtitleDecoderException {
        return super.b();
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
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }
}
