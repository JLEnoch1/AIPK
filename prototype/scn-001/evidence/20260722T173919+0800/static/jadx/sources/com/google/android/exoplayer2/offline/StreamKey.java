package com.google.android.exoplayer2.offline;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class StreamKey implements Comparable<StreamKey>, Parcelable {
    public static final Parcelable.Creator<StreamKey> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9660c;

    @Deprecated
    public final int d;

    class a implements Parcelable.Creator<StreamKey> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public StreamKey createFromParcel(Parcel parcel) {
            return new StreamKey(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public StreamKey[] newArray(int i) {
            return new StreamKey[i];
        }
    }

    public StreamKey(int i, int i2, int i3) {
        this.f9658a = i;
        this.f9659b = i2;
        this.f9660c = i3;
        this.d = i3;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(StreamKey streamKey) {
        int i = this.f9658a - streamKey.f9658a;
        if (i != 0) {
            return i;
        }
        int i2 = this.f9659b - streamKey.f9659b;
        return i2 == 0 ? this.f9660c - streamKey.f9660c : i2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || StreamKey.class != obj.getClass()) {
            return false;
        }
        StreamKey streamKey = (StreamKey) obj;
        return this.f9658a == streamKey.f9658a && this.f9659b == streamKey.f9659b && this.f9660c == streamKey.f9660c;
    }

    public int hashCode() {
        return (((this.f9658a * 31) + this.f9659b) * 31) + this.f9660c;
    }

    public String toString() {
        return this.f9658a + "." + this.f9659b + "." + this.f9660c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f9658a);
        parcel.writeInt(this.f9659b);
        parcel.writeInt(this.f9660c);
    }

    StreamKey(Parcel parcel) {
        this.f9658a = parcel.readInt();
        this.f9659b = parcel.readInt();
        int i = parcel.readInt();
        this.f9660c = i;
        this.d = i;
    }
}
