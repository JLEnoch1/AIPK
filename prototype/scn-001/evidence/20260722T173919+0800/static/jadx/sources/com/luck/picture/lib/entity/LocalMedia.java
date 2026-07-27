package com.luck.picture.lib.entity;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.luck.picture.lib.compress.Checker;

/* JADX INFO: loaded from: classes4.dex */
public class LocalMedia implements Parcelable {
    public static final Parcelable.Creator<LocalMedia> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f13116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f13117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f13118c;
    private String d;
    private String e;
    private String f;
    private String g;
    private long h;
    private boolean i;
    private boolean j;
    public int k;
    private int l;
    private String m;
    private int n;
    private boolean o;
    private int p;
    private int q;
    private long r;
    private boolean s;
    private String t;
    private String u;
    private int v;
    public int w;
    public boolean x;
    private long y;
    private boolean z;

    class a implements Parcelable.Creator<LocalMedia> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LocalMedia createFromParcel(Parcel parcel) {
            return new LocalMedia(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public LocalMedia[] newArray(int i) {
            return new LocalMedia[i];
        }
    }

    public LocalMedia() {
        this.v = -1;
        this.w = -1;
        this.y = -1L;
    }

    public void A(boolean z) {
        this.i = z;
    }

    public void B(int i) {
        this.n = i;
    }

    public void C(String str) {
        this.e = str;
    }

    public void D(boolean z) {
        this.o = z;
    }

    public void E(boolean z) {
        this.j = z;
    }

    public void F(String str) {
        this.f = str;
    }

    public void G(long j) {
        this.h = j;
    }

    public void H(int i) {
        this.q = i;
    }

    public void I(long j) {
        this.f13116a = j;
    }

    public void J(boolean z) {
        this.z = z;
    }

    public void K(String str) {
        this.m = str;
    }

    public void L(int i) {
        this.l = i;
    }

    public void N(int i) {
        this.v = i;
    }

    public void O(boolean z) {
        this.s = z;
    }

    public void Q(String str) {
        this.d = str;
    }

    public void R(String str) {
        this.u = str;
    }

    public void S(String str) {
        this.f13117b = str;
    }

    public void T(int i) {
        this.k = i;
    }

    public void U(String str) {
        this.f13118c = str;
    }

    public void V(long j) {
        this.r = j;
    }

    public void W(int i) {
        this.p = i;
    }

    public String a() {
        return this.g;
    }

    public long b() {
        return this.y;
    }

    public String c() {
        return this.e;
    }

    public String d() {
        return this.f;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long e() {
        return this.h;
    }

    public int f() {
        return this.q;
    }

    public long h() {
        return this.f13116a;
    }

    public String i() {
        return TextUtils.isEmpty(this.m) ? Checker.MIME_TYPE_JPEG : this.m;
    }

    public int k() {
        return this.l;
    }

    public int l() {
        return this.v;
    }

    public String n() {
        return this.u;
    }

    public String o() {
        return this.f13117b;
    }

    public int p() {
        return this.k;
    }

    public String q() {
        return this.f13118c;
    }

    public long s() {
        return this.r;
    }

    public int t() {
        return this.p;
    }

    public boolean u() {
        return this.i;
    }

    public boolean v() {
        return this.o;
    }

    public boolean w() {
        return this.j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f13116a);
        parcel.writeString(this.f13117b);
        parcel.writeString(this.f13118c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeLong(this.h);
        parcel.writeByte(this.i ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.j ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.k);
        parcel.writeInt(this.l);
        parcel.writeString(this.m);
        parcel.writeInt(this.n);
        parcel.writeByte(this.o ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.p);
        parcel.writeInt(this.q);
        parcel.writeLong(this.r);
        parcel.writeByte(this.s ? (byte) 1 : (byte) 0);
        parcel.writeString(this.t);
        parcel.writeString(this.u);
        parcel.writeInt(this.v);
        parcel.writeInt(this.w);
        parcel.writeByte(this.x ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.y);
        parcel.writeByte(this.z ? (byte) 1 : (byte) 0);
    }

    public boolean x() {
        return this.z;
    }

    public void y(String str) {
        this.g = str;
    }

    public void z(long j) {
        this.y = j;
    }

    public LocalMedia(long j, String str, String str2, String str3, String str4, long j2, int i, String str5, int i2, int i3, long j3, long j4) {
        this.v = -1;
        this.w = -1;
        this.f13116a = j;
        this.f13117b = str;
        this.f13118c = str2;
        this.t = str3;
        this.u = str4;
        this.h = j2;
        this.n = i;
        this.m = str5;
        this.p = i2;
        this.q = i3;
        this.r = j3;
        this.y = j4;
    }

    public LocalMedia(String str, long j, boolean z, int i, int i2, int i3) {
        this.v = -1;
        this.w = -1;
        this.y = -1L;
        this.f13117b = str;
        this.h = j;
        this.i = z;
        this.k = i;
        this.l = i2;
        this.n = i3;
    }

    protected LocalMedia(Parcel parcel) {
        this.v = -1;
        this.w = -1;
        this.y = -1L;
        this.f13116a = parcel.readLong();
        this.f13117b = parcel.readString();
        this.f13118c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.readString();
        this.h = parcel.readLong();
        this.i = parcel.readByte() != 0;
        this.j = parcel.readByte() != 0;
        this.k = parcel.readInt();
        this.l = parcel.readInt();
        this.m = parcel.readString();
        this.n = parcel.readInt();
        this.o = parcel.readByte() != 0;
        this.p = parcel.readInt();
        this.q = parcel.readInt();
        this.r = parcel.readLong();
        this.s = parcel.readByte() != 0;
        this.t = parcel.readString();
        this.u = parcel.readString();
        this.v = parcel.readInt();
        this.w = parcel.readInt();
        this.x = parcel.readByte() != 0;
        this.y = parcel.readLong();
        this.z = parcel.readByte() != 0;
    }
}
