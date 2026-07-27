package com.luck.picture.lib.entity;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class LocalMediaFolder implements Parcelable {
    public static final Parcelable.Creator<LocalMediaFolder> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f13119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f13120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f13121c;
    private int d;
    private int e;
    private boolean f;
    private int g;
    private boolean h;
    private List<LocalMedia> i;
    private int j;
    private boolean k;

    class a implements Parcelable.Creator<LocalMediaFolder> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LocalMediaFolder createFromParcel(Parcel parcel) {
            return new LocalMediaFolder(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public LocalMediaFolder[] newArray(int i) {
            return new LocalMediaFolder[i];
        }
    }

    public LocalMediaFolder() {
        this.f13119a = -1L;
        this.g = -1;
        this.i = new ArrayList();
    }

    public long a() {
        return this.f13119a;
    }

    public int b() {
        return this.e;
    }

    public int c() {
        return this.j;
    }

    public List<LocalMedia> d() {
        return this.i;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f13121c;
    }

    public int f() {
        return this.d;
    }

    public String h() {
        return this.f13120b;
    }

    public int i() {
        return this.g;
    }

    public boolean k() {
        return this.h;
    }

    public boolean l() {
        return this.f;
    }

    public boolean n() {
        return this.k;
    }

    public void o(long j) {
        this.f13119a = j;
    }

    public void p(boolean z) {
        this.h = z;
    }

    public void q(boolean z) {
        this.f = z;
    }

    public void r(int i) {
        this.e = i;
    }

    public void s(int i) {
        this.j = i;
    }

    public void t(List<LocalMedia> list) {
        this.i = list;
    }

    public void u(String str) {
        this.f13121c = str;
    }

    public void v(boolean z) {
        this.k = z;
    }

    public void w(int i) {
        this.d = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f13119a);
        parcel.writeString(this.f13120b);
        parcel.writeString(this.f13121c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeByte(this.f ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.g);
        parcel.writeByte(this.h ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.i);
        parcel.writeInt(this.j);
        parcel.writeByte(this.k ? (byte) 1 : (byte) 0);
    }

    public void x(String str) {
        this.f13120b = str;
    }

    public void y(int i) {
        this.g = i;
    }

    protected LocalMediaFolder(Parcel parcel) {
        this.f13119a = -1L;
        this.g = -1;
        this.i = new ArrayList();
        this.f13119a = parcel.readLong();
        this.f13120b = parcel.readString();
        this.f13121c = parcel.readString();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readByte() != 0;
        this.g = parcel.readInt();
        this.h = parcel.readByte() != 0;
        this.i = parcel.createTypedArrayList(LocalMedia.CREATOR);
        this.j = parcel.readInt();
        this.k = parcel.readByte() != 0;
    }
}
