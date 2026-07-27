package com.google.android.exoplayer2;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.v0;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import defpackage.eb2;
import defpackage.lq1;
import defpackage.or;
import defpackage.p54;
import defpackage.pq;
import defpackage.ry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class v0 implements g {
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public final int G;
    private int H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f10199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f10200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f10201c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;

    @Nullable
    public final String i;

    @Nullable
    public final Metadata j;

    @Nullable
    public final String k;

    @Nullable
    public final String l;
    public final int m;
    public final List<byte[]> n;

    @Nullable
    public final DrmInitData o;
    public final long p;
    public final int q;
    public final int r;
    public final float s;
    public final int t;
    public final float u;

    @Nullable
    public final byte[] v;
    public final int w;

    @Nullable
    public final ry x;
    public final int y;
    public final int z;
    private static final v0 I = new b().G();
    private static final String J = p54.t0(0);
    private static final String K = p54.t0(1);
    private static final String L = p54.t0(2);
    private static final String M = p54.t0(3);
    private static final String N = p54.t0(4);
    private static final String O = p54.t0(5);
    private static final String P = p54.t0(6);
    private static final String Q = p54.t0(7);
    private static final String R = p54.t0(8);
    private static final String S = p54.t0(9);
    private static final String T = p54.t0(10);
    private static final String U = p54.t0(11);
    private static final String V = p54.t0(12);
    private static final String W = p54.t0(13);
    private static final String X = p54.t0(14);
    private static final String Y = p54.t0(15);
    private static final String Z = p54.t0(16);
    private static final String k0 = p54.t0(17);
    private static final String n0 = p54.t0(18);
    private static final String o0 = p54.t0(19);
    private static final String p0 = p54.t0(20);
    private static final String q0 = p54.t0(21);
    private static final String r0 = p54.t0(22);
    private static final String s0 = p54.t0(23);
    private static final String t0 = p54.t0(24);
    private static final String u0 = p54.t0(25);
    private static final String v0 = p54.t0(26);
    private static final String w0 = p54.t0(27);
    private static final String x0 = p54.t0(28);
    private static final String y0 = p54.t0(29);
    private static final String z0 = p54.t0(30);
    private static final String A0 = p54.t0(31);
    public static final g.a<v0> B0 = new g.a() { // from class: u11
        @Override // com.google.android.exoplayer2.g.a
        public final g a(Bundle bundle) {
            return v0.e(bundle);
        }
    };

    public static final class b {
        private int A;
        private int B;
        private int C;
        private int D;
        private int E;
        private int F;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private String f10202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private String f10203b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private String f10204c;
        private int d;
        private int e;
        private int f;
        private int g;

        @Nullable
        private String h;

        @Nullable
        private Metadata i;

        @Nullable
        private String j;

        @Nullable
        private String k;
        private int l;

        @Nullable
        private List<byte[]> m;

        @Nullable
        private DrmInitData n;
        private long o;
        private int p;
        private int q;
        private float r;
        private int s;
        private float t;

        @Nullable
        private byte[] u;
        private int v;

        @Nullable
        private ry w;
        private int x;
        private int y;
        private int z;

        public v0 G() {
            return new v0(this);
        }

        @CanIgnoreReturnValue
        public b H(int i) {
            this.C = i;
            return this;
        }

        @CanIgnoreReturnValue
        public b I(int i) {
            this.f = i;
            return this;
        }

        @CanIgnoreReturnValue
        public b J(int i) {
            this.x = i;
            return this;
        }

        @CanIgnoreReturnValue
        public b K(@Nullable String str) {
            this.h = str;
            return this;
        }

        @CanIgnoreReturnValue
        public b L(@Nullable ry ryVar) {
            this.w = ryVar;
            return this;
        }

        @CanIgnoreReturnValue
        public b M(@Nullable String str) {
            this.j = str;
            return this;
        }

        @CanIgnoreReturnValue
        public b N(int i) {
            this.F = i;
            return this;
        }

        @CanIgnoreReturnValue
        public b O(@Nullable DrmInitData drmInitData) {
            this.n = drmInitData;
            return this;
        }

        @CanIgnoreReturnValue
        public b P(int i) {
            this.A = i;
            return this;
        }

        @CanIgnoreReturnValue
        public b Q(int i) {
            this.B = i;
            return this;
        }

        @CanIgnoreReturnValue
        public b R(float f) {
            this.r = f;
            return this;
        }

        @CanIgnoreReturnValue
        public b S(int i) {
            this.q = i;
            return this;
        }

        @CanIgnoreReturnValue
        public b T(int i) {
            this.f10202a = Integer.toString(i);
            return this;
        }

        @CanIgnoreReturnValue
        public b U(@Nullable String str) {
            this.f10202a = str;
            return this;
        }

        @CanIgnoreReturnValue
        public b V(@Nullable List<byte[]> list) {
            this.m = list;
            return this;
        }

        @CanIgnoreReturnValue
        public b W(@Nullable String str) {
            this.f10203b = str;
            return this;
        }

        @CanIgnoreReturnValue
        public b X(@Nullable String str) {
            this.f10204c = str;
            return this;
        }

        @CanIgnoreReturnValue
        public b Y(int i) {
            this.l = i;
            return this;
        }

        @CanIgnoreReturnValue
        public b Z(@Nullable Metadata metadata) {
            this.i = metadata;
            return this;
        }

        @CanIgnoreReturnValue
        public b a0(int i) {
            this.z = i;
            return this;
        }

        @CanIgnoreReturnValue
        public b b0(int i) {
            this.g = i;
            return this;
        }

        @CanIgnoreReturnValue
        public b c0(float f) {
            this.t = f;
            return this;
        }

        @CanIgnoreReturnValue
        public b d0(@Nullable byte[] bArr) {
            this.u = bArr;
            return this;
        }

        @CanIgnoreReturnValue
        public b e0(int i) {
            this.e = i;
            return this;
        }

        @CanIgnoreReturnValue
        public b f0(int i) {
            this.s = i;
            return this;
        }

        @CanIgnoreReturnValue
        public b g0(@Nullable String str) {
            this.k = str;
            return this;
        }

        @CanIgnoreReturnValue
        public b h0(int i) {
            this.y = i;
            return this;
        }

        @CanIgnoreReturnValue
        public b i0(int i) {
            this.d = i;
            return this;
        }

        @CanIgnoreReturnValue
        public b j0(int i) {
            this.v = i;
            return this;
        }

        @CanIgnoreReturnValue
        public b k0(long j) {
            this.o = j;
            return this;
        }

        @CanIgnoreReturnValue
        public b l0(int i) {
            this.D = i;
            return this;
        }

        @CanIgnoreReturnValue
        public b m0(int i) {
            this.E = i;
            return this;
        }

        @CanIgnoreReturnValue
        public b n0(int i) {
            this.p = i;
            return this;
        }

        public b() {
            this.f = -1;
            this.g = -1;
            this.l = -1;
            this.o = LocationRequestCompat.PASSIVE_INTERVAL;
            this.p = -1;
            this.q = -1;
            this.r = -1.0f;
            this.t = 1.0f;
            this.v = -1;
            this.x = -1;
            this.y = -1;
            this.z = -1;
            this.C = -1;
            this.D = -1;
            this.E = -1;
            this.F = 0;
        }

        private b(v0 v0Var) {
            this.f10202a = v0Var.f10199a;
            this.f10203b = v0Var.f10200b;
            this.f10204c = v0Var.f10201c;
            this.d = v0Var.d;
            this.e = v0Var.e;
            this.f = v0Var.f;
            this.g = v0Var.g;
            this.h = v0Var.i;
            this.i = v0Var.j;
            this.j = v0Var.k;
            this.k = v0Var.l;
            this.l = v0Var.m;
            this.m = v0Var.n;
            this.n = v0Var.o;
            this.o = v0Var.p;
            this.p = v0Var.q;
            this.q = v0Var.r;
            this.r = v0Var.s;
            this.s = v0Var.t;
            this.t = v0Var.u;
            this.u = v0Var.v;
            this.v = v0Var.w;
            this.w = v0Var.x;
            this.x = v0Var.y;
            this.y = v0Var.z;
            this.z = v0Var.A;
            this.A = v0Var.B;
            this.B = v0Var.C;
            this.C = v0Var.D;
            this.D = v0Var.E;
            this.E = v0Var.F;
            this.F = v0Var.G;
        }
    }

    @Nullable
    private static <T> T d(@Nullable T t, @Nullable T t2) {
        return t != null ? t : t2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static v0 e(Bundle bundle) {
        b bVar = new b();
        pq.a(bundle);
        String string = bundle.getString(J);
        v0 v0Var = I;
        bVar.U((String) d(string, v0Var.f10199a)).W((String) d(bundle.getString(K), v0Var.f10200b)).X((String) d(bundle.getString(L), v0Var.f10201c)).i0(bundle.getInt(M, v0Var.d)).e0(bundle.getInt(N, v0Var.e)).I(bundle.getInt(O, v0Var.f)).b0(bundle.getInt(P, v0Var.g)).K((String) d(bundle.getString(Q), v0Var.i)).Z((Metadata) d((Metadata) bundle.getParcelable(R), v0Var.j)).M((String) d(bundle.getString(S), v0Var.k)).g0((String) d(bundle.getString(T), v0Var.l)).Y(bundle.getInt(U, v0Var.m));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            byte[] byteArray = bundle.getByteArray(h(i));
            if (byteArray == null) {
                break;
            }
            arrayList.add(byteArray);
            i++;
        }
        b bVarO = bVar.V(arrayList).O((DrmInitData) bundle.getParcelable(W));
        String str = X;
        v0 v0Var2 = I;
        bVarO.k0(bundle.getLong(str, v0Var2.p)).n0(bundle.getInt(Y, v0Var2.q)).S(bundle.getInt(Z, v0Var2.r)).R(bundle.getFloat(k0, v0Var2.s)).f0(bundle.getInt(n0, v0Var2.t)).c0(bundle.getFloat(o0, v0Var2.u)).d0(bundle.getByteArray(p0)).j0(bundle.getInt(q0, v0Var2.w));
        Bundle bundle2 = bundle.getBundle(r0);
        if (bundle2 != null) {
            bVar.L((ry) ry.k.a(bundle2));
        }
        bVar.J(bundle.getInt(s0, v0Var2.y)).h0(bundle.getInt(t0, v0Var2.z)).a0(bundle.getInt(u0, v0Var2.A)).P(bundle.getInt(v0, v0Var2.B)).Q(bundle.getInt(w0, v0Var2.C)).H(bundle.getInt(x0, v0Var2.D)).l0(bundle.getInt(z0, v0Var2.E)).m0(bundle.getInt(A0, v0Var2.F)).N(bundle.getInt(y0, v0Var2.G));
        return bVar.G();
    }

    private static String h(int i) {
        return V + HXBridgeUtil.UNDERLINE_STR + Integer.toString(i, 36);
    }

    public static String j(@Nullable v0 v0Var) {
        if (v0Var == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("id=");
        sb.append(v0Var.f10199a);
        sb.append(", mimeType=");
        sb.append(v0Var.l);
        if (v0Var.h != -1) {
            sb.append(", bitrate=");
            sb.append(v0Var.h);
        }
        if (v0Var.i != null) {
            sb.append(", codecs=");
            sb.append(v0Var.i);
        }
        if (v0Var.o != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i = 0;
            while (true) {
                DrmInitData drmInitData = v0Var.o;
                if (i >= drmInitData.d) {
                    break;
                }
                UUID uuid = drmInitData.e(i).f9385b;
                if (uuid.equals(or.f24913b)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(or.f24914c)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(or.e)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(or.d)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(or.f24912a)) {
                    linkedHashSet.add("universal");
                } else {
                    linkedHashSet.add("unknown (" + uuid + ")");
                }
                i++;
            }
            sb.append(", drm=[");
            lq1.g(',').b(sb, linkedHashSet);
            sb.append(']');
        }
        if (v0Var.q != -1 && v0Var.r != -1) {
            sb.append(", res=");
            sb.append(v0Var.q);
            sb.append("x");
            sb.append(v0Var.r);
        }
        if (v0Var.s != -1.0f) {
            sb.append(", fps=");
            sb.append(v0Var.s);
        }
        if (v0Var.y != -1) {
            sb.append(", channels=");
            sb.append(v0Var.y);
        }
        if (v0Var.z != -1) {
            sb.append(", sample_rate=");
            sb.append(v0Var.z);
        }
        if (v0Var.f10201c != null) {
            sb.append(", language=");
            sb.append(v0Var.f10201c);
        }
        if (v0Var.f10200b != null) {
            sb.append(", label=");
            sb.append(v0Var.f10200b);
        }
        if (v0Var.d != 0) {
            ArrayList arrayList = new ArrayList();
            if ((v0Var.d & 4) != 0) {
                arrayList.add("auto");
            }
            if ((v0Var.d & 1) != 0) {
                arrayList.add("default");
            }
            if ((v0Var.d & 2) != 0) {
                arrayList.add("forced");
            }
            sb.append(", selectionFlags=[");
            lq1.g(',').b(sb, arrayList);
            sb.append("]");
        }
        if (v0Var.e != 0) {
            ArrayList arrayList2 = new ArrayList();
            if ((v0Var.e & 1) != 0) {
                arrayList2.add("main");
            }
            if ((v0Var.e & 2) != 0) {
                arrayList2.add("alt");
            }
            if ((v0Var.e & 4) != 0) {
                arrayList2.add("supplementary");
            }
            if ((v0Var.e & 8) != 0) {
                arrayList2.add("commentary");
            }
            if ((v0Var.e & 16) != 0) {
                arrayList2.add("dub");
            }
            if ((v0Var.e & 32) != 0) {
                arrayList2.add("emergency");
            }
            if ((v0Var.e & 64) != 0) {
                arrayList2.add("caption");
            }
            if ((v0Var.e & 128) != 0) {
                arrayList2.add(MediaFormat.KEY_SUBTITLE);
            }
            if ((v0Var.e & 256) != 0) {
                arrayList2.add("sign");
            }
            if ((v0Var.e & 512) != 0) {
                arrayList2.add("describes-video");
            }
            if ((v0Var.e & 1024) != 0) {
                arrayList2.add("describes-music");
            }
            if ((v0Var.e & 2048) != 0) {
                arrayList2.add("enhanced-intelligibility");
            }
            if ((v0Var.e & 4096) != 0) {
                arrayList2.add("transcribes-dialog");
            }
            if ((v0Var.e & 8192) != 0) {
                arrayList2.add("easy-read");
            }
            if ((v0Var.e & 16384) != 0) {
                arrayList2.add("trick-play");
            }
            sb.append(", roleFlags=[");
            lq1.g(',').b(sb, arrayList2);
            sb.append("]");
        }
        return sb.toString();
    }

    public b b() {
        return new b();
    }

    public v0 c(int i) {
        return b().N(i).G();
    }

    public boolean equals(@Nullable Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj == null || v0.class != obj.getClass()) {
            return false;
        }
        v0 v0Var = (v0) obj;
        int i2 = this.H;
        return (i2 == 0 || (i = v0Var.H) == 0 || i2 == i) && this.d == v0Var.d && this.e == v0Var.e && this.f == v0Var.f && this.g == v0Var.g && this.m == v0Var.m && this.p == v0Var.p && this.q == v0Var.q && this.r == v0Var.r && this.t == v0Var.t && this.w == v0Var.w && this.y == v0Var.y && this.z == v0Var.z && this.A == v0Var.A && this.B == v0Var.B && this.C == v0Var.C && this.D == v0Var.D && this.E == v0Var.E && this.F == v0Var.F && this.G == v0Var.G && Float.compare(this.s, v0Var.s) == 0 && Float.compare(this.u, v0Var.u) == 0 && p54.c(this.f10199a, v0Var.f10199a) && p54.c(this.f10200b, v0Var.f10200b) && p54.c(this.i, v0Var.i) && p54.c(this.k, v0Var.k) && p54.c(this.l, v0Var.l) && p54.c(this.f10201c, v0Var.f10201c) && Arrays.equals(this.v, v0Var.v) && p54.c(this.j, v0Var.j) && p54.c(this.x, v0Var.x) && p54.c(this.o, v0Var.o) && g(v0Var);
    }

    public int f() {
        int i;
        int i2 = this.q;
        if (i2 == -1 || (i = this.r) == -1) {
            return -1;
        }
        return i2 * i;
    }

    public boolean g(v0 v0Var) {
        if (this.n.size() != v0Var.n.size()) {
            return false;
        }
        for (int i = 0; i < this.n.size(); i++) {
            if (!Arrays.equals(this.n.get(i), v0Var.n.get(i))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (this.H == 0) {
            String str = this.f10199a;
            int iHashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f10200b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f10201c;
            int iHashCode3 = (((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31;
            String str4 = this.i;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Metadata metadata = this.j;
            int iHashCode5 = (iHashCode4 + (metadata == null ? 0 : metadata.hashCode())) * 31;
            String str5 = this.k;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.l;
            this.H = ((((((((((((((((((((((((((((((((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.m) * 31) + ((int) this.p)) * 31) + this.q) * 31) + this.r) * 31) + Float.floatToIntBits(this.s)) * 31) + this.t) * 31) + Float.floatToIntBits(this.u)) * 31) + this.w) * 31) + this.y) * 31) + this.z) * 31) + this.A) * 31) + this.B) * 31) + this.C) * 31) + this.D) * 31) + this.E) * 31) + this.F) * 31) + this.G;
        }
        return this.H;
    }

    public Bundle i(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putString(J, this.f10199a);
        bundle.putString(K, this.f10200b);
        bundle.putString(L, this.f10201c);
        bundle.putInt(M, this.d);
        bundle.putInt(N, this.e);
        bundle.putInt(O, this.f);
        bundle.putInt(P, this.g);
        bundle.putString(Q, this.i);
        if (!z) {
            bundle.putParcelable(R, this.j);
        }
        bundle.putString(S, this.k);
        bundle.putString(T, this.l);
        bundle.putInt(U, this.m);
        for (int i = 0; i < this.n.size(); i++) {
            bundle.putByteArray(h(i), this.n.get(i));
        }
        bundle.putParcelable(W, this.o);
        bundle.putLong(X, this.p);
        bundle.putInt(Y, this.q);
        bundle.putInt(Z, this.r);
        bundle.putFloat(k0, this.s);
        bundle.putInt(n0, this.t);
        bundle.putFloat(o0, this.u);
        bundle.putByteArray(p0, this.v);
        bundle.putInt(q0, this.w);
        ry ryVar = this.x;
        if (ryVar != null) {
            bundle.putBundle(r0, ryVar.toBundle());
        }
        bundle.putInt(s0, this.y);
        bundle.putInt(t0, this.z);
        bundle.putInt(u0, this.A);
        bundle.putInt(v0, this.B);
        bundle.putInt(w0, this.C);
        bundle.putInt(x0, this.D);
        bundle.putInt(z0, this.E);
        bundle.putInt(A0, this.F);
        bundle.putInt(y0, this.G);
        return bundle;
    }

    public v0 k(v0 v0Var) {
        String str;
        if (this == v0Var) {
            return this;
        }
        int iK = eb2.k(this.l);
        String str2 = v0Var.f10199a;
        String str3 = v0Var.f10200b;
        if (str3 == null) {
            str3 = this.f10200b;
        }
        String str4 = this.f10201c;
        if ((iK == 3 || iK == 1) && (str = v0Var.f10201c) != null) {
            str4 = str;
        }
        int i = this.f;
        if (i == -1) {
            i = v0Var.f;
        }
        int i2 = this.g;
        if (i2 == -1) {
            i2 = v0Var.g;
        }
        String str5 = this.i;
        if (str5 == null) {
            String strL = p54.L(v0Var.i, iK);
            if (p54.Y0(strL).length == 1) {
                str5 = strL;
            }
        }
        Metadata metadata = this.j;
        Metadata metadataB = metadata == null ? v0Var.j : metadata.b(v0Var.j);
        float f = this.s;
        if (f == -1.0f && iK == 2) {
            f = v0Var.s;
        }
        return b().U(str2).W(str3).X(str4).i0(this.d | v0Var.d).e0(this.e | v0Var.e).I(i).b0(i2).K(str5).Z(metadataB).O(DrmInitData.d(v0Var.o, this.o)).R(f).G();
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        return i(false);
    }

    public String toString() {
        return "Format(" + this.f10199a + ", " + this.f10200b + ", " + this.k + ", " + this.l + ", " + this.i + ", " + this.h + ", " + this.f10201c + ", [" + this.q + ", " + this.r + ", " + this.s + "], [" + this.y + ", " + this.z + "])";
    }

    private v0(b bVar) {
        this.f10199a = bVar.f10202a;
        this.f10200b = bVar.f10203b;
        this.f10201c = p54.G0(bVar.f10204c);
        this.d = bVar.d;
        this.e = bVar.e;
        int i = bVar.f;
        this.f = i;
        int i2 = bVar.g;
        this.g = i2;
        this.h = i2 != -1 ? i2 : i;
        this.i = bVar.h;
        this.j = bVar.i;
        this.k = bVar.j;
        this.l = bVar.k;
        this.m = bVar.l;
        this.n = bVar.m == null ? Collections.emptyList() : bVar.m;
        DrmInitData drmInitData = bVar.n;
        this.o = drmInitData;
        this.p = bVar.o;
        this.q = bVar.p;
        this.r = bVar.q;
        this.s = bVar.r;
        this.t = bVar.s == -1 ? 0 : bVar.s;
        this.u = bVar.t == -1.0f ? 1.0f : bVar.t;
        this.v = bVar.u;
        this.w = bVar.v;
        this.x = bVar.w;
        this.y = bVar.x;
        this.z = bVar.y;
        this.A = bVar.z;
        this.B = bVar.A == -1 ? 0 : bVar.A;
        this.C = bVar.B != -1 ? bVar.B : 0;
        this.D = bVar.C;
        this.E = bVar.D;
        this.F = bVar.E;
        if (bVar.F != 0 || drmInitData == null) {
            this.G = bVar.F;
        } else {
            this.G = 1;
        }
    }
}
