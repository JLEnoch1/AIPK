package com.netease.nimlib.ipc.a;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class c implements Parcelable, Serializable {
    public static final Parcelable.Creator<c> CREATOR = new Parcelable.Creator<c>() { // from class: com.netease.nimlib.ipc.a.c.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c[] newArray(int i) {
            return new c[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f15211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte f15212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f15213c;

    public c(int i, boolean z, String str) {
        this.f15211a = i;
        this.f15212b = z ? (byte) 1 : (byte) 0;
        this.f15213c = str;
    }

    public int a() {
        return this.f15211a;
    }

    public boolean b() {
        return this.f15212b == 1;
    }

    public String c() {
        return this.f15213c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "MixPushState{pushType=" + this.f15211a + ", hasPushed=" + ((int) this.f15212b) + ", lastDeviceId='" + this.f15213c + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f15211a);
        parcel.writeByte(this.f15212b);
        parcel.writeString(this.f15213c);
    }

    public c(Parcel parcel) {
        this.f15211a = parcel.readInt();
        this.f15212b = parcel.readByte();
        this.f15213c = parcel.readString();
    }
}
