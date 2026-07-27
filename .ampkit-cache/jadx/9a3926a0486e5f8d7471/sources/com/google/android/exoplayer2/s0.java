package com.google.android.exoplayer2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class s0 implements Parcelable {
    public static final Parcelable.Creator<s0> CREATOR = new a();
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public final Class G;
    private int H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4178f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4179g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4180h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f4181k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final n1.a f4182l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f4183m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f4184n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f4185o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final List f4186p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final com.google.android.exoplayer2.drm.k f4187q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final long f4188r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f4189s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f4190t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f4191u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f4192v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final float f4193w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final byte[] f4194x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f4195y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final s2.b f4196z;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public s0 createFromParcel(Parcel parcel) {
            return new s0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public s0[] newArray(int i6) {
            return new s0[i6];
        }
    }

    public static final class b {
        private int A;
        private int B;
        private int C;
        private Class D;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f4197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4198b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f4199c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f4200d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f4201e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f4202f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f4203g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f4204h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private n1.a f4205i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f4206j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f4207k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f4208l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private List f4209m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private com.google.android.exoplayer2.drm.k f4210n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private long f4211o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f4212p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f4213q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private float f4214r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f4215s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private float f4216t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private byte[] f4217u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f4218v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private s2.b f4219w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f4220x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f4221y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private int f4222z;

        public b() {
            this.f4202f = -1;
            this.f4203g = -1;
            this.f4208l = -1;
            this.f4211o = Long.MAX_VALUE;
            this.f4212p = -1;
            this.f4213q = -1;
            this.f4214r = -1.0f;
            this.f4216t = 1.0f;
            this.f4218v = -1;
            this.f4220x = -1;
            this.f4221y = -1;
            this.f4222z = -1;
            this.C = -1;
        }

        public s0 E() {
            return new s0(this, null);
        }

        public b F(int i6) {
            this.C = i6;
            return this;
        }

        public b G(int i6) {
            this.f4202f = i6;
            return this;
        }

        public b H(int i6) {
            this.f4220x = i6;
            return this;
        }

        public b I(String str) {
            this.f4204h = str;
            return this;
        }

        public b J(s2.b bVar) {
            this.f4219w = bVar;
            return this;
        }

        public b K(String str) {
            this.f4206j = str;
            return this;
        }

        public b L(com.google.android.exoplayer2.drm.k kVar) {
            this.f4210n = kVar;
            return this;
        }

        public b M(int i6) {
            this.A = i6;
            return this;
        }

        public b N(int i6) {
            this.B = i6;
            return this;
        }

        public b O(Class cls) {
            this.D = cls;
            return this;
        }

        public b P(float f6) {
            this.f4214r = f6;
            return this;
        }

        public b Q(int i6) {
            this.f4213q = i6;
            return this;
        }

        public b R(int i6) {
            this.f4197a = Integer.toString(i6);
            return this;
        }

        public b S(String str) {
            this.f4197a = str;
            return this;
        }

        public b T(List list) {
            this.f4209m = list;
            return this;
        }

        public b U(String str) {
            this.f4198b = str;
            return this;
        }

        public b V(String str) {
            this.f4199c = str;
            return this;
        }

        public b W(int i6) {
            this.f4208l = i6;
            return this;
        }

        public b X(n1.a aVar) {
            this.f4205i = aVar;
            return this;
        }

        public b Y(int i6) {
            this.f4222z = i6;
            return this;
        }

        public b Z(int i6) {
            this.f4203g = i6;
            return this;
        }

        public b a0(float f6) {
            this.f4216t = f6;
            return this;
        }

        public b b0(byte[] bArr) {
            this.f4217u = bArr;
            return this;
        }

        public b c0(int i6) {
            this.f4201e = i6;
            return this;
        }

        public b d0(int i6) {
            this.f4215s = i6;
            return this;
        }

        public b e0(String str) {
            this.f4207k = str;
            return this;
        }

        public b f0(int i6) {
            this.f4221y = i6;
            return this;
        }

        public b g0(int i6) {
            this.f4200d = i6;
            return this;
        }

        public b h0(int i6) {
            this.f4218v = i6;
            return this;
        }

        public b i0(long j6) {
            this.f4211o = j6;
            return this;
        }

        public b j0(int i6) {
            this.f4212p = i6;
            return this;
        }

        private b(s0 s0Var) {
            this.f4197a = s0Var.f4173a;
            this.f4198b = s0Var.f4174b;
            this.f4199c = s0Var.f4175c;
            this.f4200d = s0Var.f4176d;
            this.f4201e = s0Var.f4177e;
            this.f4202f = s0Var.f4178f;
            this.f4203g = s0Var.f4179g;
            this.f4204h = s0Var.f4181k;
            this.f4205i = s0Var.f4182l;
            this.f4206j = s0Var.f4183m;
            this.f4207k = s0Var.f4184n;
            this.f4208l = s0Var.f4185o;
            this.f4209m = s0Var.f4186p;
            this.f4210n = s0Var.f4187q;
            this.f4211o = s0Var.f4188r;
            this.f4212p = s0Var.f4189s;
            this.f4213q = s0Var.f4190t;
            this.f4214r = s0Var.f4191u;
            this.f4215s = s0Var.f4192v;
            this.f4216t = s0Var.f4193w;
            this.f4217u = s0Var.f4194x;
            this.f4218v = s0Var.f4195y;
            this.f4219w = s0Var.f4196z;
            this.f4220x = s0Var.A;
            this.f4221y = s0Var.B;
            this.f4222z = s0Var.C;
            this.A = s0Var.D;
            this.B = s0Var.E;
            this.C = s0Var.F;
            this.D = s0Var.G;
        }

        /* synthetic */ b(s0 s0Var, a aVar) {
            this(s0Var);
        }
    }

    s0(Parcel parcel) {
        this.f4173a = parcel.readString();
        this.f4174b = parcel.readString();
        this.f4175c = parcel.readString();
        this.f4176d = parcel.readInt();
        this.f4177e = parcel.readInt();
        int i6 = parcel.readInt();
        this.f4178f = i6;
        int i7 = parcel.readInt();
        this.f4179g = i7;
        this.f4180h = i7 != -1 ? i7 : i6;
        this.f4181k = parcel.readString();
        this.f4182l = (n1.a) parcel.readParcelable(n1.a.class.getClassLoader());
        this.f4183m = parcel.readString();
        this.f4184n = parcel.readString();
        this.f4185o = parcel.readInt();
        int i8 = parcel.readInt();
        this.f4186p = new ArrayList(i8);
        for (int i9 = 0; i9 < i8; i9++) {
            this.f4186p.add((byte[]) com.google.android.exoplayer2.util.a.e(parcel.createByteArray()));
        }
        com.google.android.exoplayer2.drm.k kVar = (com.google.android.exoplayer2.drm.k) parcel.readParcelable(com.google.android.exoplayer2.drm.k.class.getClassLoader());
        this.f4187q = kVar;
        this.f4188r = parcel.readLong();
        this.f4189s = parcel.readInt();
        this.f4190t = parcel.readInt();
        this.f4191u = parcel.readFloat();
        this.f4192v = parcel.readInt();
        this.f4193w = parcel.readFloat();
        this.f4194x = com.google.android.exoplayer2.util.s0.D0(parcel) ? parcel.createByteArray() : null;
        this.f4195y = parcel.readInt();
        this.f4196z = (s2.b) parcel.readParcelable(s2.b.class.getClassLoader());
        this.A = parcel.readInt();
        this.B = parcel.readInt();
        this.C = parcel.readInt();
        this.D = parcel.readInt();
        this.E = parcel.readInt();
        this.F = parcel.readInt();
        this.G = kVar != null ? com.google.android.exoplayer2.drm.j0.class : null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public b e() {
        return new b(this, null);
    }

    public boolean equals(Object obj) {
        int i6;
        if (this == obj) {
            return true;
        }
        if (obj == null || s0.class != obj.getClass()) {
            return false;
        }
        s0 s0Var = (s0) obj;
        int i7 = this.H;
        return (i7 == 0 || (i6 = s0Var.H) == 0 || i7 == i6) && this.f4176d == s0Var.f4176d && this.f4177e == s0Var.f4177e && this.f4178f == s0Var.f4178f && this.f4179g == s0Var.f4179g && this.f4185o == s0Var.f4185o && this.f4188r == s0Var.f4188r && this.f4189s == s0Var.f4189s && this.f4190t == s0Var.f4190t && this.f4192v == s0Var.f4192v && this.f4195y == s0Var.f4195y && this.A == s0Var.A && this.B == s0Var.B && this.C == s0Var.C && this.D == s0Var.D && this.E == s0Var.E && this.F == s0Var.F && Float.compare(this.f4191u, s0Var.f4191u) == 0 && Float.compare(this.f4193w, s0Var.f4193w) == 0 && com.google.android.exoplayer2.util.s0.c(this.G, s0Var.G) && com.google.android.exoplayer2.util.s0.c(this.f4173a, s0Var.f4173a) && com.google.android.exoplayer2.util.s0.c(this.f4174b, s0Var.f4174b) && com.google.android.exoplayer2.util.s0.c(this.f4181k, s0Var.f4181k) && com.google.android.exoplayer2.util.s0.c(this.f4183m, s0Var.f4183m) && com.google.android.exoplayer2.util.s0.c(this.f4184n, s0Var.f4184n) && com.google.android.exoplayer2.util.s0.c(this.f4175c, s0Var.f4175c) && Arrays.equals(this.f4194x, s0Var.f4194x) && com.google.android.exoplayer2.util.s0.c(this.f4182l, s0Var.f4182l) && com.google.android.exoplayer2.util.s0.c(this.f4196z, s0Var.f4196z) && com.google.android.exoplayer2.util.s0.c(this.f4187q, s0Var.f4187q) && h(s0Var);
    }

    public s0 f(Class cls) {
        return e().O(cls).E();
    }

    public int g() {
        int i6;
        int i7 = this.f4189s;
        if (i7 == -1 || (i6 = this.f4190t) == -1) {
            return -1;
        }
        return i7 * i6;
    }

    public boolean h(s0 s0Var) {
        if (this.f4186p.size() != s0Var.f4186p.size()) {
            return false;
        }
        for (int i6 = 0; i6 < this.f4186p.size(); i6++) {
            if (!Arrays.equals((byte[]) this.f4186p.get(i6), (byte[]) s0Var.f4186p.get(i6))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (this.H == 0) {
            String str = this.f4173a;
            int iHashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f4174b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f4175c;
            int iHashCode3 = (((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f4176d) * 31) + this.f4177e) * 31) + this.f4178f) * 31) + this.f4179g) * 31;
            String str4 = this.f4181k;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            n1.a aVar = this.f4182l;
            int iHashCode5 = (iHashCode4 + (aVar == null ? 0 : aVar.hashCode())) * 31;
            String str5 = this.f4183m;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f4184n;
            int iHashCode7 = (((((((((((((((((((((((((((((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.f4185o) * 31) + ((int) this.f4188r)) * 31) + this.f4189s) * 31) + this.f4190t) * 31) + Float.floatToIntBits(this.f4191u)) * 31) + this.f4192v) * 31) + Float.floatToIntBits(this.f4193w)) * 31) + this.f4195y) * 31) + this.A) * 31) + this.B) * 31) + this.C) * 31) + this.D) * 31) + this.E) * 31) + this.F) * 31;
            Class cls = this.G;
            this.H = iHashCode7 + (cls != null ? cls.hashCode() : 0);
        }
        return this.H;
    }

    public s0 i(s0 s0Var) {
        String str;
        if (this == s0Var) {
            return this;
        }
        int iJ = com.google.android.exoplayer2.util.q.j(this.f4184n);
        String str2 = s0Var.f4173a;
        String str3 = s0Var.f4174b;
        if (str3 == null) {
            str3 = this.f4174b;
        }
        String str4 = this.f4175c;
        if ((iJ == 3 || iJ == 1) && (str = s0Var.f4175c) != null) {
            str4 = str;
        }
        int i6 = this.f4178f;
        if (i6 == -1) {
            i6 = s0Var.f4178f;
        }
        int i7 = this.f4179g;
        if (i7 == -1) {
            i7 = s0Var.f4179g;
        }
        String str5 = this.f4181k;
        if (str5 == null) {
            String strJ = com.google.android.exoplayer2.util.s0.J(s0Var.f4181k, iJ);
            if (com.google.android.exoplayer2.util.s0.M0(strJ).length == 1) {
                str5 = strJ;
            }
        }
        n1.a aVar = this.f4182l;
        n1.a aVarF = aVar == null ? s0Var.f4182l : aVar.f(s0Var.f4182l);
        float f6 = this.f4191u;
        if (f6 == -1.0f && iJ == 2) {
            f6 = s0Var.f4191u;
        }
        return e().S(str2).U(str3).V(str4).g0(this.f4176d | s0Var.f4176d).c0(this.f4177e | s0Var.f4177e).G(i6).Z(i7).I(str5).X(aVarF).L(com.google.android.exoplayer2.drm.k.h(s0Var.f4187q, this.f4187q)).P(f6).E();
    }

    public String toString() {
        String str = this.f4173a;
        String str2 = this.f4174b;
        String str3 = this.f4183m;
        String str4 = this.f4184n;
        String str5 = this.f4181k;
        int i6 = this.f4180h;
        String str6 = this.f4175c;
        int i7 = this.f4189s;
        int i8 = this.f4190t;
        float f6 = this.f4191u;
        int i9 = this.A;
        int i10 = this.B;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 104 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length() + String.valueOf(str5).length() + String.valueOf(str6).length());
        sb.append("Format(");
        sb.append(str);
        sb.append(", ");
        sb.append(str2);
        sb.append(", ");
        sb.append(str3);
        sb.append(", ");
        sb.append(str4);
        sb.append(", ");
        sb.append(str5);
        sb.append(", ");
        sb.append(i6);
        sb.append(", ");
        sb.append(str6);
        sb.append(", [");
        sb.append(i7);
        sb.append(", ");
        sb.append(i8);
        sb.append(", ");
        sb.append(f6);
        sb.append("], [");
        sb.append(i9);
        sb.append(", ");
        sb.append(i10);
        sb.append("])");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f4173a);
        parcel.writeString(this.f4174b);
        parcel.writeString(this.f4175c);
        parcel.writeInt(this.f4176d);
        parcel.writeInt(this.f4177e);
        parcel.writeInt(this.f4178f);
        parcel.writeInt(this.f4179g);
        parcel.writeString(this.f4181k);
        parcel.writeParcelable(this.f4182l, 0);
        parcel.writeString(this.f4183m);
        parcel.writeString(this.f4184n);
        parcel.writeInt(this.f4185o);
        int size = this.f4186p.size();
        parcel.writeInt(size);
        for (int i7 = 0; i7 < size; i7++) {
            parcel.writeByteArray((byte[]) this.f4186p.get(i7));
        }
        parcel.writeParcelable(this.f4187q, 0);
        parcel.writeLong(this.f4188r);
        parcel.writeInt(this.f4189s);
        parcel.writeInt(this.f4190t);
        parcel.writeFloat(this.f4191u);
        parcel.writeInt(this.f4192v);
        parcel.writeFloat(this.f4193w);
        com.google.android.exoplayer2.util.s0.X0(parcel, this.f4194x != null);
        byte[] bArr = this.f4194x;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
        parcel.writeInt(this.f4195y);
        parcel.writeParcelable(this.f4196z, i6);
        parcel.writeInt(this.A);
        parcel.writeInt(this.B);
        parcel.writeInt(this.C);
        parcel.writeInt(this.D);
        parcel.writeInt(this.E);
        parcel.writeInt(this.F);
    }

    private s0(b bVar) {
        this.f4173a = bVar.f4197a;
        this.f4174b = bVar.f4198b;
        this.f4175c = com.google.android.exoplayer2.util.s0.v0(bVar.f4199c);
        this.f4176d = bVar.f4200d;
        this.f4177e = bVar.f4201e;
        int i6 = bVar.f4202f;
        this.f4178f = i6;
        int i7 = bVar.f4203g;
        this.f4179g = i7;
        this.f4180h = i7 != -1 ? i7 : i6;
        this.f4181k = bVar.f4204h;
        this.f4182l = bVar.f4205i;
        this.f4183m = bVar.f4206j;
        this.f4184n = bVar.f4207k;
        this.f4185o = bVar.f4208l;
        this.f4186p = bVar.f4209m == null ? Collections.emptyList() : bVar.f4209m;
        com.google.android.exoplayer2.drm.k kVar = bVar.f4210n;
        this.f4187q = kVar;
        this.f4188r = bVar.f4211o;
        this.f4189s = bVar.f4212p;
        this.f4190t = bVar.f4213q;
        this.f4191u = bVar.f4214r;
        this.f4192v = bVar.f4215s == -1 ? 0 : bVar.f4215s;
        this.f4193w = bVar.f4216t == -1.0f ? 1.0f : bVar.f4216t;
        this.f4194x = bVar.f4217u;
        this.f4195y = bVar.f4218v;
        this.f4196z = bVar.f4219w;
        this.A = bVar.f4220x;
        this.B = bVar.f4221y;
        this.C = bVar.f4222z;
        this.D = bVar.A == -1 ? 0 : bVar.A;
        this.E = bVar.B != -1 ? bVar.B : 0;
        this.F = bVar.C;
        this.G = (bVar.D != null || kVar == null) ? bVar.D : com.google.android.exoplayer2.drm.j0.class;
    }

    /* synthetic */ s0(b bVar, a aVar) {
        this(bVar);
    }
}
