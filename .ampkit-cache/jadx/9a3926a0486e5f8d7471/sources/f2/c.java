package f2;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.x;
import com.google.android.exoplayer2.util.y;
import e2.b;
import e2.j;
import e2.k;
import f2.c;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import okhttp3.internal.ws.WebSocketProtocol;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class c extends e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final y f10033g = new y();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final x f10034h = new x();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f10035i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f10036j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final b[] f10037k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b f10038l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List f10039m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List f10040n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private C0164c f10041o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f10042p;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e2.b f10043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10044b;

        public a(CharSequence charSequence, Layout.Alignment alignment, float f6, int i6, int i7, float f7, int i8, float f8, boolean z5, int i9, int i10) {
            b.C0158b c0158bL = new b.C0158b().m(charSequence).n(alignment).h(f6, i6).i(i7).j(f7).k(i8).l(f8);
            if (z5) {
                c0158bL.q(i9);
            }
            this.f10043a = c0158bL.a();
            this.f10044b = i10;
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

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final int f10045w = h(2, 2, 2, 0);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final int f10046x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final int f10047y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final int[] f10048z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f10049a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SpannableStringBuilder f10050b = new SpannableStringBuilder();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f10051c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f10052d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f10053e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f10054f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f10055g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f10056h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f10057i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f10058j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f10059k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f10060l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f10061m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f10062n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f10063o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f10064p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f10065q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f10066r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f10067s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f10068t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f10069u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f10070v;

        static {
            int iH = h(0, 0, 0, 0);
            f10046x = iH;
            int iH2 = h(0, 0, 0, 3);
            f10047y = iH2;
            f10048z = new int[]{0, 0, 0, 0, 0, 2, 0};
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

        public static int g(int i6, int i7, int i8) {
            return h(i6, i7, i8, 0);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static int h(int i6, int i7, int i8, int i9) {
            int i10;
            com.google.android.exoplayer2.util.a.c(i6, 0, 4);
            com.google.android.exoplayer2.util.a.c(i7, 0, 4);
            com.google.android.exoplayer2.util.a.c(i8, 0, 4);
            com.google.android.exoplayer2.util.a.c(i9, 0, 4);
            if (i9 == 0 || i9 == 1) {
                i10 = 255;
            } else if (i9 == 2) {
                i10 = 127;
            } else if (i9 == 3) {
                i10 = 0;
            }
            return Color.argb(i10, i6 > 1 ? 255 : 0, i7 > 1 ? 255 : 0, i8 > 1 ? 255 : 0);
        }

        public void a(char c6) {
            if (c6 != '\n') {
                this.f10050b.append(c6);
                return;
            }
            this.f10049a.add(d());
            this.f10050b.clear();
            if (this.f10064p != -1) {
                this.f10064p = 0;
            }
            if (this.f10065q != -1) {
                this.f10065q = 0;
            }
            if (this.f10066r != -1) {
                this.f10066r = 0;
            }
            if (this.f10068t != -1) {
                this.f10068t = 0;
            }
            while (true) {
                if ((!this.f10059k || this.f10049a.size() < this.f10058j) && this.f10049a.size() < 15) {
                    return;
                } else {
                    this.f10049a.remove(0);
                }
            }
        }

        public void b() {
            int length = this.f10050b.length();
            if (length > 0) {
                this.f10050b.delete(length - 1, length);
            }
        }

        public a c() {
            Layout.Alignment alignment;
            float f6;
            float f7;
            if (j()) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i6 = 0; i6 < this.f10049a.size(); i6++) {
                spannableStringBuilder.append((CharSequence) this.f10049a.get(i6));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) d());
            int i7 = this.f10060l;
            if (i7 == 0) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i7 == 1) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (i7 != 2) {
                if (i7 != 3) {
                    int i8 = this.f10060l;
                    StringBuilder sb = new StringBuilder(43);
                    sb.append("Unexpected justification value: ");
                    sb.append(i8);
                    throw new IllegalArgumentException(sb.toString());
                }
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            Layout.Alignment alignment2 = alignment;
            if (this.f10054f) {
                f6 = this.f10056h / 99.0f;
                f7 = this.f10055g / 99.0f;
            } else {
                f6 = this.f10056h / 209.0f;
                f7 = this.f10055g / 74.0f;
            }
            float f8 = (f6 * 0.9f) + 0.05f;
            float f9 = (f7 * 0.9f) + 0.05f;
            int i9 = this.f10057i;
            int i10 = i9 % 3 == 0 ? 0 : i9 % 3 == 1 ? 1 : 2;
            int i11 = i9 / 3 == 0 ? 0 : i9 / 3 == 1 ? 1 : 2;
            int i12 = this.f10063o;
            return new a(spannableStringBuilder, alignment2, f9, 0, i10, f8, i11, -3.4028235E38f, i12 != f10046x, i12, this.f10053e);
        }

        public SpannableString d() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f10050b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f10064p != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f10064p, length, 33);
                }
                if (this.f10065q != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f10065q, length, 33);
                }
                if (this.f10066r != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f10067s), this.f10066r, length, 33);
                }
                if (this.f10068t != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f10069u), this.f10068t, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        public void e() {
            this.f10049a.clear();
            this.f10050b.clear();
            this.f10064p = -1;
            this.f10065q = -1;
            this.f10066r = -1;
            this.f10068t = -1;
            this.f10070v = 0;
        }

        public void f(boolean z5, boolean z6, boolean z7, int i6, boolean z8, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
            this.f10051c = true;
            this.f10052d = z5;
            this.f10059k = z6;
            this.f10053e = i6;
            this.f10054f = z8;
            this.f10055g = i7;
            this.f10056h = i8;
            this.f10057i = i11;
            int i14 = i9 + 1;
            if (this.f10058j != i14) {
                this.f10058j = i14;
                while (true) {
                    if ((!z6 || this.f10049a.size() < this.f10058j) && this.f10049a.size() < 15) {
                        break;
                    } else {
                        this.f10049a.remove(0);
                    }
                }
            }
            if (i12 != 0 && this.f10061m != i12) {
                this.f10061m = i12;
                int i15 = i12 - 1;
                q(D[i15], f10047y, C[i15], 0, A[i15], B[i15], f10048z[i15]);
            }
            if (i13 == 0 || this.f10062n == i13) {
                return;
            }
            this.f10062n = i13;
            int i16 = i13 - 1;
            m(0, 1, 1, false, false, F[i16], E[i16]);
            n(f10045w, G[i16], f10046x);
        }

        public boolean i() {
            return this.f10051c;
        }

        public boolean j() {
            return !i() || (this.f10049a.isEmpty() && this.f10050b.length() == 0);
        }

        public boolean k() {
            return this.f10052d;
        }

        public void l() {
            e();
            this.f10051c = false;
            this.f10052d = false;
            this.f10053e = 4;
            this.f10054f = false;
            this.f10055g = 0;
            this.f10056h = 0;
            this.f10057i = 0;
            this.f10058j = 15;
            this.f10059k = true;
            this.f10060l = 0;
            this.f10061m = 0;
            this.f10062n = 0;
            int i6 = f10046x;
            this.f10063o = i6;
            this.f10067s = f10045w;
            this.f10069u = i6;
        }

        public void m(int i6, int i7, int i8, boolean z5, boolean z6, int i9, int i10) {
            if (this.f10064p != -1) {
                if (!z5) {
                    this.f10050b.setSpan(new StyleSpan(2), this.f10064p, this.f10050b.length(), 33);
                    this.f10064p = -1;
                }
            } else if (z5) {
                this.f10064p = this.f10050b.length();
            }
            if (this.f10065q == -1) {
                if (z6) {
                    this.f10065q = this.f10050b.length();
                }
            } else {
                if (z6) {
                    return;
                }
                this.f10050b.setSpan(new UnderlineSpan(), this.f10065q, this.f10050b.length(), 33);
                this.f10065q = -1;
            }
        }

        public void n(int i6, int i7, int i8) {
            if (this.f10066r != -1 && this.f10067s != i6) {
                this.f10050b.setSpan(new ForegroundColorSpan(this.f10067s), this.f10066r, this.f10050b.length(), 33);
            }
            if (i6 != f10045w) {
                this.f10066r = this.f10050b.length();
                this.f10067s = i6;
            }
            if (this.f10068t != -1 && this.f10069u != i7) {
                this.f10050b.setSpan(new BackgroundColorSpan(this.f10069u), this.f10068t, this.f10050b.length(), 33);
            }
            if (i7 != f10046x) {
                this.f10068t = this.f10050b.length();
                this.f10069u = i7;
            }
        }

        public void o(int i6, int i7) {
            if (this.f10070v != i6) {
                a('\n');
            }
            this.f10070v = i6;
        }

        public void p(boolean z5) {
            this.f10052d = z5;
        }

        public void q(int i6, int i7, boolean z5, int i8, int i9, int i10, int i11) {
            this.f10063o = i6;
            this.f10060l = i11;
        }
    }

    /* JADX INFO: renamed from: f2.c$c, reason: collision with other inner class name */
    private static final class C0164c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10072b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f10073c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f10074d = 0;

        public C0164c(int i6, int i7) {
            this.f10071a = i6;
            this.f10072b = i7;
            this.f10073c = new byte[(i7 * 2) - 1];
        }
    }

    public c(int i6, List list) {
        this.f10036j = i6 == -1 ? 1 : i6;
        this.f10035i = list != null && com.google.android.exoplayer2.util.d.g(list);
        this.f10037k = new b[8];
        for (int i7 = 0; i7 < 8; i7++) {
            this.f10037k[i7] = new b();
        }
        this.f10038l = this.f10037k[0];
    }

    private void A(int i6) {
        b bVar;
        char c6;
        if (i6 == 160) {
            bVar = this.f10038l;
            c6 = 13252;
        } else {
            StringBuilder sb = new StringBuilder(33);
            sb.append("Invalid G3 character: ");
            sb.append(i6);
            n.h("Cea708Decoder", sb.toString());
            bVar = this.f10038l;
            c6 = '_';
        }
        bVar.a(c6);
    }

    private void B() {
        this.f10038l.m(this.f10034h.h(4), this.f10034h.h(2), this.f10034h.h(2), this.f10034h.g(), this.f10034h.g(), this.f10034h.h(3), this.f10034h.h(3));
    }

    private void C() {
        int iH = b.h(this.f10034h.h(2), this.f10034h.h(2), this.f10034h.h(2), this.f10034h.h(2));
        int iH2 = b.h(this.f10034h.h(2), this.f10034h.h(2), this.f10034h.h(2), this.f10034h.h(2));
        this.f10034h.r(2);
        this.f10038l.n(iH, iH2, b.g(this.f10034h.h(2), this.f10034h.h(2), this.f10034h.h(2)));
    }

    private void D() {
        this.f10034h.r(4);
        int iH = this.f10034h.h(4);
        this.f10034h.r(2);
        this.f10038l.o(iH, this.f10034h.h(6));
    }

    private void E() {
        int iH = b.h(this.f10034h.h(2), this.f10034h.h(2), this.f10034h.h(2), this.f10034h.h(2));
        int iH2 = this.f10034h.h(2);
        int iG = b.g(this.f10034h.h(2), this.f10034h.h(2), this.f10034h.h(2));
        if (this.f10034h.g()) {
            iH2 |= 4;
        }
        boolean zG = this.f10034h.g();
        int iH3 = this.f10034h.h(2);
        int iH4 = this.f10034h.h(2);
        int iH5 = this.f10034h.h(2);
        this.f10034h.r(8);
        this.f10038l.q(iH, iG, zG, iH2, iH3, iH4, iH5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int F(a aVar, a aVar2) {
        return Integer.compare(aVar.f10044b, aVar2.f10044b);
    }

    private void G() {
        StringBuilder sb;
        String str;
        C0164c c0164c = this.f10041o;
        int i6 = c0164c.f10074d;
        int i7 = c0164c.f10072b;
        if (i6 != (i7 * 2) - 1) {
            int i8 = c0164c.f10071a;
            StringBuilder sb2 = new StringBuilder(131);
            sb2.append("DtvCcPacket ended prematurely; size is ");
            sb2.append((i7 * 2) - 1);
            sb2.append(", but current index is ");
            sb2.append(i6);
            sb2.append(" (sequence number ");
            sb2.append(i8);
            sb2.append("); ignoring packet");
            n.h("Cea708Decoder", sb2.toString());
            return;
        }
        this.f10034h.o(c0164c.f10073c, i6);
        int iH = this.f10034h.h(3);
        int iH2 = this.f10034h.h(5);
        if (iH == 7) {
            this.f10034h.r(2);
            iH = this.f10034h.h(6);
            if (iH < 7) {
                StringBuilder sb3 = new StringBuilder(44);
                sb3.append("Invalid extended service number: ");
                sb3.append(iH);
                n.h("Cea708Decoder", sb3.toString());
            }
        }
        if (iH2 == 0) {
            if (iH != 0) {
                StringBuilder sb4 = new StringBuilder(59);
                sb4.append("serviceNumber is non-zero (");
                sb4.append(iH);
                sb4.append(") when blockSize is 0");
                n.h("Cea708Decoder", sb4.toString());
                return;
            }
            return;
        }
        if (iH != this.f10036j) {
            return;
        }
        boolean z5 = false;
        while (this.f10034h.b() > 0) {
            int iH3 = this.f10034h.h(8);
            if (iH3 == 16) {
                iH3 = this.f10034h.h(8);
                if (iH3 <= 31) {
                    u(iH3);
                } else {
                    if (iH3 <= 127) {
                        z(iH3);
                    } else if (iH3 <= 159) {
                        v(iH3);
                    } else if (iH3 <= 255) {
                        A(iH3);
                    } else {
                        sb = new StringBuilder(37);
                        str = "Invalid extended command: ";
                        sb.append(str);
                        sb.append(iH3);
                        n.h("Cea708Decoder", sb.toString());
                    }
                    z5 = true;
                }
            } else if (iH3 <= 31) {
                s(iH3);
            } else {
                if (iH3 <= 127) {
                    x(iH3);
                } else if (iH3 <= 159) {
                    t(iH3);
                } else if (iH3 <= 255) {
                    y(iH3);
                } else {
                    sb = new StringBuilder(33);
                    str = "Invalid base command: ";
                    sb.append(str);
                    sb.append(iH3);
                    n.h("Cea708Decoder", sb.toString());
                }
                z5 = true;
            }
        }
        if (z5) {
            this.f10039m = r();
        }
    }

    private void H() {
        for (int i6 = 0; i6 < 8; i6++) {
            this.f10037k[i6].l();
        }
    }

    private void q() {
        if (this.f10041o == null) {
            return;
        }
        G();
        this.f10041o = null;
    }

    private List r() {
        a aVarC;
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < 8; i6++) {
            if (!this.f10037k[i6].j() && this.f10037k[i6].k() && (aVarC = this.f10037k[i6].c()) != null) {
                arrayList.add(aVarC);
            }
        }
        Collections.sort(arrayList, new Comparator() { // from class: f2.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return c.F((c.a) obj, (c.a) obj2);
            }
        });
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            arrayList2.add(((a) arrayList.get(i7)).f10043a);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    private void s(int i6) {
        x xVar;
        if (i6 != 0) {
            if (i6 == 3) {
                this.f10039m = r();
            }
            int i7 = 8;
            if (i6 == 8) {
                this.f10038l.b();
                return;
            }
            switch (i6) {
                case 12:
                    H();
                    break;
                case 13:
                    this.f10038l.a('\n');
                    break;
                case 14:
                    break;
                default:
                    if (i6 >= 17 && i6 <= 23) {
                        StringBuilder sb = new StringBuilder(55);
                        sb.append("Currently unsupported COMMAND_EXT1 Command: ");
                        sb.append(i6);
                        n.h("Cea708Decoder", sb.toString());
                        xVar = this.f10034h;
                    } else if (i6 < 24 || i6 > 31) {
                        StringBuilder sb2 = new StringBuilder(31);
                        sb2.append("Invalid C0 command: ");
                        sb2.append(i6);
                        n.h("Cea708Decoder", sb2.toString());
                    } else {
                        StringBuilder sb3 = new StringBuilder(54);
                        sb3.append("Currently unsupported COMMAND_P16 Command: ");
                        sb3.append(i6);
                        n.h("Cea708Decoder", sb3.toString());
                        xVar = this.f10034h;
                        i7 = 16;
                    }
                    xVar.r(i7);
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void t(int i6) {
        b bVar;
        x xVar;
        int i7 = 16;
        int i8 = 1;
        switch (i6) {
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
                int i9 = i6 - 128;
                if (this.f10042p != i9) {
                    this.f10042p = i9;
                    bVar = this.f10037k[i9];
                    this.f10038l = bVar;
                }
                break;
            case 136:
                while (i8 <= 8) {
                    if (this.f10034h.g()) {
                        this.f10037k[8 - i8].e();
                    }
                    i8++;
                }
                break;
            case 137:
                for (int i10 = 1; i10 <= 8; i10++) {
                    if (this.f10034h.g()) {
                        this.f10037k[8 - i10].p(true);
                    }
                }
                break;
            case 138:
                while (i8 <= 8) {
                    if (this.f10034h.g()) {
                        this.f10037k[8 - i8].p(false);
                    }
                    i8++;
                }
                break;
            case 139:
                for (int i11 = 1; i11 <= 8; i11++) {
                    if (this.f10034h.g()) {
                        this.f10037k[8 - i11].p(!r0.k());
                    }
                }
                break;
            case 140:
                while (i8 <= 8) {
                    if (this.f10034h.g()) {
                        this.f10037k[8 - i8].l();
                    }
                    i8++;
                }
                break;
            case 141:
                this.f10034h.r(8);
                break;
            case 142:
                break;
            case 143:
                H();
                break;
            case 144:
                if (this.f10038l.i()) {
                    B();
                }
                xVar = this.f10034h;
                xVar.r(i7);
                break;
            case 145:
                if (this.f10038l.i()) {
                    C();
                } else {
                    xVar = this.f10034h;
                    i7 = 24;
                    xVar.r(i7);
                }
                break;
            case 146:
                if (this.f10038l.i()) {
                    D();
                }
                xVar = this.f10034h;
                xVar.r(i7);
                break;
            case 147:
            case 148:
            case 149:
            case 150:
            default:
                StringBuilder sb = new StringBuilder(31);
                sb.append("Invalid C1 command: ");
                sb.append(i6);
                n.h("Cea708Decoder", sb.toString());
                break;
            case 151:
                if (this.f10038l.i()) {
                    E();
                } else {
                    xVar = this.f10034h;
                    i7 = 32;
                    xVar.r(i7);
                }
                break;
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 159:
                int i12 = i6 - 152;
                w(i12);
                if (this.f10042p != i12) {
                    this.f10042p = i12;
                    bVar = this.f10037k[i12];
                    this.f10038l = bVar;
                }
                break;
        }
    }

    private void u(int i6) {
        x xVar;
        int i7;
        if (i6 <= 7) {
            return;
        }
        if (i6 <= 15) {
            xVar = this.f10034h;
            i7 = 8;
        } else if (i6 <= 23) {
            xVar = this.f10034h;
            i7 = 16;
        } else {
            if (i6 > 31) {
                return;
            }
            xVar = this.f10034h;
            i7 = 24;
        }
        xVar.r(i7);
    }

    private void v(int i6) {
        x xVar;
        int i7;
        if (i6 <= 135) {
            xVar = this.f10034h;
            i7 = 32;
        } else {
            if (i6 > 143) {
                if (i6 <= 159) {
                    this.f10034h.r(2);
                    this.f10034h.r(this.f10034h.h(6) * 8);
                    return;
                }
                return;
            }
            xVar = this.f10034h;
            i7 = 40;
        }
        xVar.r(i7);
    }

    private void w(int i6) {
        b bVar = this.f10037k[i6];
        this.f10034h.r(2);
        boolean zG = this.f10034h.g();
        boolean zG2 = this.f10034h.g();
        boolean zG3 = this.f10034h.g();
        int iH = this.f10034h.h(3);
        boolean zG4 = this.f10034h.g();
        int iH2 = this.f10034h.h(7);
        int iH3 = this.f10034h.h(8);
        int iH4 = this.f10034h.h(4);
        int iH5 = this.f10034h.h(4);
        this.f10034h.r(2);
        int iH6 = this.f10034h.h(6);
        this.f10034h.r(2);
        bVar.f(zG, zG2, zG3, iH, zG4, iH2, iH3, iH5, iH6, iH4, this.f10034h.h(3), this.f10034h.h(3));
    }

    private void x(int i6) {
        if (i6 == 127) {
            this.f10038l.a((char) 9835);
        } else {
            this.f10038l.a((char) (i6 & 255));
        }
    }

    private void y(int i6) {
        this.f10038l.a((char) (i6 & 255));
    }

    private void z(int i6) {
        b bVar;
        char c6 = ' ';
        if (i6 == 32) {
            bVar = this.f10038l;
        } else if (i6 == 33) {
            bVar = this.f10038l;
            c6 = 160;
        } else if (i6 == 37) {
            bVar = this.f10038l;
            c6 = 8230;
        } else if (i6 == 42) {
            bVar = this.f10038l;
            c6 = 352;
        } else if (i6 == 44) {
            bVar = this.f10038l;
            c6 = 338;
        } else if (i6 == 63) {
            bVar = this.f10038l;
            c6 = 376;
        } else if (i6 == 57) {
            bVar = this.f10038l;
            c6 = 8482;
        } else if (i6 == 58) {
            bVar = this.f10038l;
            c6 = 353;
        } else if (i6 == 60) {
            bVar = this.f10038l;
            c6 = 339;
        } else if (i6 != 61) {
            switch (i6) {
                case 48:
                    bVar = this.f10038l;
                    c6 = 9608;
                    break;
                case 49:
                    bVar = this.f10038l;
                    c6 = 8216;
                    break;
                case 50:
                    bVar = this.f10038l;
                    c6 = 8217;
                    break;
                case 51:
                    bVar = this.f10038l;
                    c6 = 8220;
                    break;
                case 52:
                    bVar = this.f10038l;
                    c6 = 8221;
                    break;
                case 53:
                    bVar = this.f10038l;
                    c6 = 8226;
                    break;
                default:
                    switch (i6) {
                        case 118:
                            bVar = this.f10038l;
                            c6 = 8539;
                            break;
                        case 119:
                            bVar = this.f10038l;
                            c6 = 8540;
                            break;
                        case 120:
                            bVar = this.f10038l;
                            c6 = 8541;
                            break;
                        case 121:
                            bVar = this.f10038l;
                            c6 = 8542;
                            break;
                        case 122:
                            bVar = this.f10038l;
                            c6 = 9474;
                            break;
                        case 123:
                            bVar = this.f10038l;
                            c6 = 9488;
                            break;
                        case 124:
                            bVar = this.f10038l;
                            c6 = 9492;
                            break;
                        case 125:
                            bVar = this.f10038l;
                            c6 = 9472;
                            break;
                        case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                            bVar = this.f10038l;
                            c6 = 9496;
                            break;
                        case 127:
                            bVar = this.f10038l;
                            c6 = 9484;
                            break;
                        default:
                            StringBuilder sb = new StringBuilder(33);
                            sb.append("Invalid G2 character: ");
                            sb.append(i6);
                            n.h("Cea708Decoder", sb.toString());
                            return;
                    }
                    break;
            }
        } else {
            bVar = this.f10038l;
            c6 = 8480;
        }
        bVar.a(c6);
    }

    @Override // f2.e, com.google.android.exoplayer2.decoder.g
    public /* bridge */ /* synthetic */ void a() {
        super.a();
    }

    @Override // f2.e, e2.g
    public /* bridge */ /* synthetic */ void b(long j6) {
        super.b(j6);
    }

    @Override // f2.e
    protected e2.f f() {
        List list = this.f10039m;
        this.f10040n = list;
        return new f((List) com.google.android.exoplayer2.util.a.e(list));
    }

    @Override // f2.e, com.google.android.exoplayer2.decoder.g
    public void flush() {
        super.flush();
        this.f10039m = null;
        this.f10040n = null;
        this.f10042p = 0;
        this.f10038l = this.f10037k[0];
        H();
        this.f10041o = null;
    }

    @Override // f2.e
    protected void g(j jVar) {
        ByteBuffer byteBuffer = (ByteBuffer) com.google.android.exoplayer2.util.a.e(jVar.f3728b);
        this.f10033g.K(byteBuffer.array(), byteBuffer.limit());
        while (this.f10033g.a() >= 3) {
            int iA = this.f10033g.A() & 7;
            int i6 = iA & 3;
            boolean z5 = (iA & 4) == 4;
            byte bA = (byte) this.f10033g.A();
            byte bA2 = (byte) this.f10033g.A();
            if (i6 == 2 || i6 == 3) {
                if (z5) {
                    if (i6 == 3) {
                        q();
                        int i7 = (bA & 192) >> 6;
                        int i8 = bA & Utf8.REPLACEMENT_BYTE;
                        if (i8 == 0) {
                            i8 = 64;
                        }
                        C0164c c0164c = new C0164c(i7, i8);
                        this.f10041o = c0164c;
                        byte[] bArr = c0164c.f10073c;
                        int i9 = c0164c.f10074d;
                        c0164c.f10074d = i9 + 1;
                        bArr[i9] = bA2;
                    } else {
                        com.google.android.exoplayer2.util.a.a(i6 == 2);
                        C0164c c0164c2 = this.f10041o;
                        if (c0164c2 == null) {
                            n.c("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = c0164c2.f10073c;
                            int i10 = c0164c2.f10074d;
                            int i11 = i10 + 1;
                            bArr2[i10] = bA;
                            c0164c2.f10074d = i11 + 1;
                            bArr2[i11] = bA2;
                        }
                    }
                    C0164c c0164c3 = this.f10041o;
                    if (c0164c3.f10074d == (c0164c3.f10072b * 2) - 1) {
                        q();
                    }
                }
            }
        }
    }

    @Override // f2.e
    /* JADX INFO: renamed from: h */
    public /* bridge */ /* synthetic */ j e() {
        return super.e();
    }

    @Override // f2.e
    /* JADX INFO: renamed from: i */
    public /* bridge */ /* synthetic */ k d() {
        return super.d();
    }

    @Override // f2.e
    protected boolean l() {
        return this.f10039m != this.f10040n;
    }

    @Override // f2.e
    /* JADX INFO: renamed from: m */
    public /* bridge */ /* synthetic */ void c(j jVar) {
        super.c(jVar);
    }
}
