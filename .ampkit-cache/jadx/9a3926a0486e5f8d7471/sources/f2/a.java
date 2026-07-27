package f2;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.y;
import e2.b;
import e2.j;
import e2.k;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes.dex */
public final class a extends e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f10005h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f10006i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f10007j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f10008k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List f10011n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List f10012o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f10013p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f10014q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f10015r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f10016s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private byte f10017t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private byte f10018u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f10020w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f10021x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int[] f10002y = {11, 1, 3, 12, 14, 5, 7, 9};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int[] f10003z = {0, 4, 8, 12, 16, 20, 24, 28};
    private static final int[] A = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
    private static final int[] B = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};
    private static final int[] C = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};
    private static final int[] D = {193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};
    private static final int[] E = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, WebSocketProtocol.PAYLOAD_SHORT, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
    private static final boolean[] F = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final y f10004g = new y();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ArrayList f10009l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private C0162a f10010m = new C0162a(0, 4);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f10019v = 0;

    /* JADX INFO: renamed from: f2.a$a, reason: collision with other inner class name */
    private static final class C0162a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f10022a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f10023b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final StringBuilder f10024c = new StringBuilder();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f10025d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f10026e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f10027f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f10028g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f10029h;

        /* JADX INFO: renamed from: f2.a$a$a, reason: collision with other inner class name */
        private static class C0163a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f10030a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final boolean f10031b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f10032c;

            public C0163a(int i6, boolean z5, int i7) {
                this.f10030a = i6;
                this.f10031b = z5;
                this.f10032c = i7;
            }
        }

        public C0162a(int i6, int i7) {
            j(i6);
            this.f10029h = i7;
        }

        private SpannableString h() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f10024c);
            int length = spannableStringBuilder.length();
            int i6 = 0;
            int i7 = -1;
            int i8 = -1;
            int i9 = 0;
            int i10 = -1;
            int i11 = -1;
            boolean z5 = false;
            while (i6 < this.f10022a.size()) {
                C0163a c0163a = (C0163a) this.f10022a.get(i6);
                boolean z6 = c0163a.f10031b;
                int i12 = c0163a.f10030a;
                if (i12 != 8) {
                    boolean z7 = i12 == 7;
                    if (i12 != 7) {
                        i11 = a.A[i12];
                    }
                    z5 = z7;
                }
                int i13 = c0163a.f10032c;
                i6++;
                if (i13 != (i6 < this.f10022a.size() ? ((C0163a) this.f10022a.get(i6)).f10032c : length)) {
                    if (i7 != -1 && !z6) {
                        q(spannableStringBuilder, i7, i13);
                        i7 = -1;
                    } else if (i7 == -1 && z6) {
                        i7 = i13;
                    }
                    if (i8 != -1 && !z5) {
                        o(spannableStringBuilder, i8, i13);
                        i8 = -1;
                    } else if (i8 == -1 && z5) {
                        i8 = i13;
                    }
                    if (i11 != i10) {
                        n(spannableStringBuilder, i9, i13, i10);
                        i10 = i11;
                        i9 = i13;
                    }
                }
            }
            if (i7 != -1 && i7 != length) {
                q(spannableStringBuilder, i7, length);
            }
            if (i8 != -1 && i8 != length) {
                o(spannableStringBuilder, i8, length);
            }
            if (i9 != length) {
                n(spannableStringBuilder, i9, length, i10);
            }
            return new SpannableString(spannableStringBuilder);
        }

        private static void n(SpannableStringBuilder spannableStringBuilder, int i6, int i7, int i8) {
            if (i8 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i8), i6, i7, 33);
        }

        private static void o(SpannableStringBuilder spannableStringBuilder, int i6, int i7) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i6, i7, 33);
        }

        private static void q(SpannableStringBuilder spannableStringBuilder, int i6, int i7) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i6, i7, 33);
        }

        public void e(char c6) {
            if (this.f10024c.length() < 32) {
                this.f10024c.append(c6);
            }
        }

        public void f() {
            int length = this.f10024c.length();
            if (length > 0) {
                this.f10024c.delete(length - 1, length);
                for (int size = this.f10022a.size() - 1; size >= 0; size--) {
                    C0163a c0163a = (C0163a) this.f10022a.get(size);
                    int i6 = c0163a.f10032c;
                    if (i6 != length) {
                        return;
                    }
                    c0163a.f10032c = i6 - 1;
                }
            }
        }

        public e2.b g(int i6) {
            float f6;
            int i7 = this.f10026e + this.f10027f;
            int i8 = 32 - i7;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i9 = 0; i9 < this.f10023b.size(); i9++) {
                spannableStringBuilder.append(s0.V0((CharSequence) this.f10023b.get(i9), i8));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append(s0.V0(h(), i8));
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int length = i8 - spannableStringBuilder.length();
            int i10 = i7 - length;
            if (i6 == Integer.MIN_VALUE) {
                i6 = (this.f10028g != 2 || (Math.abs(i10) >= 3 && length >= 0)) ? (this.f10028g != 2 || i10 <= 0) ? 0 : 2 : 1;
            }
            if (i6 != 1) {
                if (i6 == 2) {
                    i7 = 32 - length;
                }
                f6 = ((i7 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f6 = 0.5f;
            }
            int i11 = this.f10025d;
            if (i11 > 7) {
                i11 = (i11 - 15) - 2;
            } else if (this.f10028g == 1) {
                i11 -= this.f10029h - 1;
            }
            return new b.C0158b().m(spannableStringBuilder).n(Layout.Alignment.ALIGN_NORMAL).h(i11, 1).j(f6).k(i6).a();
        }

        public boolean i() {
            return this.f10022a.isEmpty() && this.f10023b.isEmpty() && this.f10024c.length() == 0;
        }

        public void j(int i6) {
            this.f10028g = i6;
            this.f10022a.clear();
            this.f10023b.clear();
            this.f10024c.setLength(0);
            this.f10025d = 15;
            this.f10026e = 0;
            this.f10027f = 0;
        }

        public void k() {
            this.f10023b.add(h());
            this.f10024c.setLength(0);
            this.f10022a.clear();
            int iMin = Math.min(this.f10029h, this.f10025d);
            while (this.f10023b.size() >= iMin) {
                this.f10023b.remove(0);
            }
        }

        public void l(int i6) {
            this.f10028g = i6;
        }

        public void m(int i6) {
            this.f10029h = i6;
        }

        public void p(int i6, boolean z5) {
            this.f10022a.add(new C0163a(i6, z5, this.f10024c.length()));
        }
    }

    public a(String str, int i6, long j6) {
        this.f10008k = j6 > 0 ? j6 * 1000 : -9223372036854775807L;
        this.f10005h = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i6 == 1) {
            this.f10007j = 0;
            this.f10006i = 0;
        } else if (i6 != 2) {
            if (i6 == 3) {
                this.f10007j = 0;
            } else if (i6 != 4) {
                n.h("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
                this.f10007j = 0;
                this.f10006i = 0;
            } else {
                this.f10007j = 1;
            }
            this.f10006i = 1;
        } else {
            this.f10007j = 1;
            this.f10006i = 0;
        }
        N(0);
        M();
        this.f10020w = true;
        this.f10021x = -9223372036854775807L;
    }

    private static boolean A(byte b6) {
        return (b6 & 224) == 0;
    }

    private static boolean B(byte b6, byte b7) {
        return (b6 & 246) == 18 && (b7 & 224) == 32;
    }

    private static boolean C(byte b6, byte b7) {
        return (b6 & 247) == 17 && (b7 & 240) == 32;
    }

    private static boolean D(byte b6, byte b7) {
        return (b6 & 246) == 20 && (b7 & 240) == 32;
    }

    private static boolean E(byte b6, byte b7) {
        return (b6 & 240) == 16 && (b7 & 192) == 64;
    }

    private static boolean F(byte b6) {
        return (b6 & 240) == 16;
    }

    private boolean G(boolean z5, byte b6, byte b7) {
        if (!z5 || !F(b6)) {
            this.f10016s = false;
        } else {
            if (this.f10016s && this.f10017t == b6 && this.f10018u == b7) {
                this.f10016s = false;
                return true;
            }
            this.f10016s = true;
            this.f10017t = b6;
            this.f10018u = b7;
        }
        return false;
    }

    private static boolean H(byte b6) {
        return (b6 & 247) == 20;
    }

    private static boolean I(byte b6, byte b7) {
        return (b6 & 247) == 17 && (b7 & 240) == 48;
    }

    private static boolean J(byte b6, byte b7) {
        return (b6 & 247) == 23 && b7 >= 33 && b7 <= 35;
    }

    private static boolean K(byte b6) {
        return 1 <= b6 && b6 <= 15;
    }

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
    private void L(byte r3, byte r4) {
        /*
            r2 = this;
            boolean r0 = K(r3)
            r1 = 0
            if (r0 == 0) goto La
        L7:
            r2.f10020w = r1
            goto L22
        La:
            boolean r3 = H(r3)
            if (r3 == 0) goto L22
            r3 = 32
            if (r4 == r3) goto L1f
            r3 = 47
            if (r4 == r3) goto L1f
            switch(r4) {
                case 37: goto L1f;
                case 38: goto L1f;
                case 39: goto L1f;
                default: goto L1b;
            }
        L1b:
            switch(r4) {
                case 41: goto L1f;
                case 42: goto L7;
                case 43: goto L7;
                default: goto L1e;
            }
        L1e:
            goto L22
        L1f:
            r3 = 1
            r2.f10020w = r3
        L22:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f2.a.L(byte, byte):void");
    }

    private void M() {
        this.f10010m.j(this.f10013p);
        this.f10009l.clear();
        this.f10009l.add(this.f10010m);
    }

    private void N(int i6) {
        int i7 = this.f10013p;
        if (i7 == i6) {
            return;
        }
        this.f10013p = i6;
        if (i6 == 3) {
            for (int i8 = 0; i8 < this.f10009l.size(); i8++) {
                ((C0162a) this.f10009l.get(i8)).l(i6);
            }
            return;
        }
        M();
        if (i7 == 3 || i6 == 1 || i6 == 0) {
            this.f10011n = Collections.emptyList();
        }
    }

    private void O(int i6) {
        this.f10014q = i6;
        this.f10010m.m(i6);
    }

    private boolean P() {
        return (this.f10008k == -9223372036854775807L || this.f10021x == -9223372036854775807L || k() - this.f10021x < this.f10008k) ? false : true;
    }

    private boolean Q(byte b6) {
        if (A(b6)) {
            this.f10019v = r(b6);
        }
        return this.f10019v == this.f10007j;
    }

    private static char q(byte b6) {
        return (char) B[(b6 & 127) - 32];
    }

    private static int r(byte b6) {
        return (b6 >> 3) & 1;
    }

    private List s() {
        int size = this.f10009l.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i6 = 0; i6 < size; i6++) {
            e2.b bVarG = ((C0162a) this.f10009l.get(i6)).g(Integer.MIN_VALUE);
            arrayList.add(bVarG);
            if (bVarG != null) {
                iMin = Math.min(iMin, bVarG.f9648h);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i7 = 0; i7 < size; i7++) {
            e2.b bVar = (e2.b) arrayList.get(i7);
            if (bVar != null) {
                if (bVar.f9648h != iMin) {
                    bVar = (e2.b) com.google.android.exoplayer2.util.a.e(((C0162a) this.f10009l.get(i7)).g(iMin));
                }
                arrayList2.add(bVar);
            }
        }
        return arrayList2;
    }

    private static char t(byte b6) {
        return (char) D[b6 & 31];
    }

    private static char u(byte b6) {
        return (char) E[b6 & 31];
    }

    private static char v(byte b6, byte b7) {
        return (b6 & 1) == 0 ? t(b7) : u(b7);
    }

    private static char w(byte b6) {
        return (char) C[b6 & 15];
    }

    private void x(byte b6) {
        this.f10010m.e(' ');
        this.f10010m.p((b6 >> 1) & 7, (b6 & 1) == 1);
    }

    private void y(byte b6) {
        if (b6 == 32) {
            N(2);
            return;
        }
        if (b6 == 41) {
            N(3);
            return;
        }
        switch (b6) {
            case 37:
                N(1);
                O(2);
                break;
            case 38:
                N(1);
                O(3);
                break;
            case 39:
                N(1);
                O(4);
                break;
            default:
                int i6 = this.f10013p;
                if (i6 != 0) {
                    if (b6 == 33) {
                        this.f10010m.f();
                    } else {
                        switch (b6) {
                            case 44:
                                this.f10011n = Collections.emptyList();
                                int i7 = this.f10013p;
                                if (i7 != 1 && i7 != 3) {
                                }
                                break;
                            case 45:
                                if (i6 == 1 && !this.f10010m.i()) {
                                    this.f10010m.k();
                                    break;
                                }
                                break;
                            case 47:
                                this.f10011n = s();
                                break;
                        }
                        M();
                    }
                    break;
                }
                break;
        }
    }

    private void z(byte b6, byte b7) {
        int i6 = f10002y[b6 & 7];
        if ((b7 & 32) != 0) {
            i6++;
        }
        if (i6 != this.f10010m.f10025d) {
            if (this.f10013p != 1 && !this.f10010m.i()) {
                C0162a c0162a = new C0162a(this.f10013p, this.f10014q);
                this.f10010m = c0162a;
                this.f10009l.add(c0162a);
            }
            this.f10010m.f10025d = i6;
        }
        boolean z5 = (b7 & 16) == 16;
        boolean z6 = (b7 & 1) == 1;
        int i7 = (b7 >> 1) & 7;
        this.f10010m.p(z5 ? 8 : i7, z6);
        if (z5) {
            this.f10010m.f10026e = f10003z[i7];
        }
    }

    @Override // f2.e, com.google.android.exoplayer2.decoder.g
    public void a() {
    }

    @Override // f2.e, e2.g
    public /* bridge */ /* synthetic */ void b(long j6) {
        super.b(j6);
    }

    @Override // f2.e
    protected e2.f f() {
        List list = this.f10011n;
        this.f10012o = list;
        return new f((List) com.google.android.exoplayer2.util.a.e(list));
    }

    @Override // f2.e, com.google.android.exoplayer2.decoder.g
    public void flush() {
        super.flush();
        this.f10011n = null;
        this.f10012o = null;
        N(0);
        O(4);
        M();
        this.f10015r = false;
        this.f10016s = false;
        this.f10017t = (byte) 0;
        this.f10018u = (byte) 0;
        this.f10019v = 0;
        this.f10020w = true;
        this.f10021x = -9223372036854775807L;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
    @Override // f2.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void g(j jVar) {
        C0162a c0162a;
        char cQ;
        ByteBuffer byteBuffer = (ByteBuffer) com.google.android.exoplayer2.util.a.e(jVar.f3728b);
        this.f10004g.K(byteBuffer.array(), byteBuffer.limit());
        boolean z5 = false;
        while (true) {
            int iA = this.f10004g.a();
            int i6 = this.f10005h;
            if (iA < i6) {
                break;
            }
            byte bA = i6 == 2 ? (byte) -4 : (byte) this.f10004g.A();
            int iA2 = this.f10004g.A();
            int iA3 = this.f10004g.A();
            if ((bA & 2) == 0 && (bA & 1) == this.f10006i) {
                byte b6 = (byte) (iA2 & 127);
                byte b7 = (byte) (iA3 & 127);
                if (b6 != 0 || b7 != 0) {
                    boolean z6 = this.f10015r;
                    if ((bA & 4) == 4) {
                        boolean[] zArr = F;
                        boolean z7 = zArr[iA2] && zArr[iA3];
                        this.f10015r = z7;
                        if (!G(z7, b6, b7)) {
                            if (this.f10015r) {
                                L(b6, b7);
                                if (this.f10020w && Q(b6)) {
                                    if (A(b6)) {
                                        if (I(b6, b7)) {
                                            c0162a = this.f10010m;
                                            cQ = w(b7);
                                        } else if (B(b6, b7)) {
                                            this.f10010m.f();
                                            c0162a = this.f10010m;
                                            cQ = v(b6, b7);
                                        } else {
                                            if (C(b6, b7)) {
                                                x(b7);
                                            } else if (E(b6, b7)) {
                                                z(b6, b7);
                                            } else if (J(b6, b7)) {
                                                this.f10010m.f10027f = b7 - 32;
                                            } else if (D(b6, b7)) {
                                                y(b7);
                                            }
                                            z5 = true;
                                        }
                                        c0162a.e(cQ);
                                        z5 = true;
                                    } else {
                                        this.f10010m.e(q(b6));
                                        if ((b7 & 224) != 0) {
                                            c0162a = this.f10010m;
                                            cQ = q(b7);
                                            c0162a.e(cQ);
                                        }
                                        z5 = true;
                                    }
                                }
                            } else if (z6) {
                                M();
                                z5 = true;
                            }
                        }
                    }
                }
            }
        }
        if (z5) {
            int i7 = this.f10013p;
            if (i7 == 1 || i7 == 3) {
                this.f10011n = s();
                this.f10021x = k();
            }
        }
    }

    @Override // f2.e
    /* JADX INFO: renamed from: h */
    public /* bridge */ /* synthetic */ j e() {
        return super.e();
    }

    @Override // f2.e, com.google.android.exoplayer2.decoder.g
    /* JADX INFO: renamed from: i */
    public k d() {
        k kVarJ;
        k kVarD = super.d();
        if (kVarD != null) {
            return kVarD;
        }
        if (!P() || (kVarJ = j()) == null) {
            return null;
        }
        this.f10011n = Collections.emptyList();
        this.f10021x = -9223372036854775807L;
        kVarJ.e(k(), f(), Long.MAX_VALUE);
        return kVarJ;
    }

    @Override // f2.e
    protected boolean l() {
        return this.f10011n != this.f10012o;
    }

    @Override // f2.e
    /* JADX INFO: renamed from: m */
    public /* bridge */ /* synthetic */ void c(j jVar) {
        super.c(jVar);
    }
}
