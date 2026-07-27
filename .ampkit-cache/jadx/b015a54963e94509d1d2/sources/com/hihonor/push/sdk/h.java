package com.hihonor.push.sdk;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public class h extends Exception implements Parcelable {
    public static final Parcelable.Creator<h> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f11970b;

    public static class a implements Parcelable.Creator<h> {
        @Override // android.os.Parcelable.Creator
        public h createFromParcel(Parcel parcel) {
            return new h(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public h[] newArray(int i) {
            return new h[i];
        }
    }

    public h(int i, String str) {
        a(i, str);
    }

    public h(Parcel parcel) {
        this.f11969a = parcel.readInt();
        this.f11970b = parcel.readString();
    }

    public final void a(int i, String str) {
        this.f11969a = i;
        this.f11970b = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f11970b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f11969a);
        parcel.writeString(this.f11970b);
    }
}
