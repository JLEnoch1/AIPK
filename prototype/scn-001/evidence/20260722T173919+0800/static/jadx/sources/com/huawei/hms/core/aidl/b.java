package com.huawei.hms.core.aidl;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bundle f12217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12218c;
    private Bundle d;

    static class a implements Parcelable.Creator<b> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public b createFromParcel(Parcel parcel) {
            return new b(parcel, (a) null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public b[] newArray(int i) {
            return new b[i];
        }
    }

    /* synthetic */ b(Parcel parcel, a aVar) {
        this(parcel);
    }

    private static ClassLoader a(Class cls) {
        return cls.getClassLoader();
    }

    public int b() {
        return this.d == null ? 0 : 1;
    }

    public int c() {
        return this.f12218c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f12218c);
        parcel.writeString(this.f12216a);
        parcel.writeBundle(this.f12217b);
        parcel.writeBundle(this.d);
    }

    private b(Parcel parcel) {
        this.f12217b = null;
        this.f12218c = 1;
        this.d = null;
        a(parcel);
    }

    public b a(Bundle bundle) {
        this.d = bundle;
        return this;
    }

    public Bundle a() {
        return this.d;
    }

    private void a(Parcel parcel) {
        this.f12218c = parcel.readInt();
        this.f12216a = parcel.readString();
        this.f12217b = parcel.readBundle(a(Bundle.class));
        this.d = parcel.readBundle(a(Bundle.class));
    }

    public b() {
        this.f12217b = null;
        this.f12218c = 1;
        this.d = null;
    }

    public b(String str, int i) {
        this.f12217b = null;
        this.d = null;
        this.f12216a = str;
        this.f12218c = i;
    }
}
