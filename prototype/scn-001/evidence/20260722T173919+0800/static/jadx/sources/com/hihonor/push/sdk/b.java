package com.hihonor.push.sdk;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f11966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bundle f11967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f11968c;

    public static class a implements Parcelable.Creator<b> {
        @Override // android.os.Parcelable.Creator
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public b[] newArray(int i) {
            return new b[i];
        }
    }

    public b(Parcel parcel) {
        this.f11966a = parcel.readString();
        this.f11967b = parcel.readBundle(Bundle.class.getClassLoader());
        this.f11968c = parcel.readBundle(Bundle.class.getClassLoader());
    }

    public b(String str, Bundle bundle, Bundle bundle2) {
        this.f11966a = str;
        this.f11967b = bundle;
        this.f11968c = bundle2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11966a);
        parcel.writeBundle(this.f11967b);
        parcel.writeBundle(this.f11968c);
    }
}
