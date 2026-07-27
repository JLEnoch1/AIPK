package com.netease.nimlib.ipc.a;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class a implements Parcelable, Serializable {
    public static final Parcelable.Creator<a> CREATOR = new Parcelable.Creator<a>() { // from class: com.netease.nimlib.ipc.a.a.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i) {
            return new a[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte f15205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15206b;

    public boolean a() {
        return this.f15205a == 1;
    }

    public String b() {
        return this.f15206b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.f15205a);
        parcel.writeString(this.f15206b);
    }

    public a(boolean z) {
        this.f15205a = z ? (byte) 1 : (byte) 0;
    }

    public a(String str) {
        this.f15206b = str;
    }

    private a(Parcel parcel) {
        this.f15205a = parcel.readByte();
        this.f15206b = parcel.readString();
    }
}
