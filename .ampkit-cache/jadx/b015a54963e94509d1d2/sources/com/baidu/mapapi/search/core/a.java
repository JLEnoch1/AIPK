package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0084a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5015b;

    /* JADX INFO: renamed from: com.baidu.mapapi.search.core.a$a, reason: collision with other inner class name */
    static class C0084a implements Parcelable.Creator<a> {
        C0084a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i) {
            return new a[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }
    }

    public a() {
        this.f5014a = -1;
        this.f5015b = -1;
    }

    public int a() {
        return this.f5014a;
    }

    public int b() {
        return this.f5015b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f5014a);
        parcel.writeInt(this.f5015b);
    }

    public void a(int i) {
        this.f5014a = i;
    }

    public void b(int i) {
        this.f5015b = i;
    }

    protected a(Parcel parcel) {
        this.f5014a = -1;
        this.f5015b = -1;
        this.f5014a = parcel.readInt();
        this.f5015b = parcel.readInt();
    }
}
