package com.google.android.exoplayer2.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.a1;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.v0;
import defpackage.mf;
import defpackage.z92;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class IcyInfo implements Metadata.Entry {
    public static final Parcelable.Creator<IcyInfo> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f9578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f9579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f9580c;

    class a implements Parcelable.Creator<IcyInfo> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IcyInfo createFromParcel(Parcel parcel) {
            return new IcyInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public IcyInfo[] newArray(int i) {
            return new IcyInfo[i];
        }
    }

    public IcyInfo(byte[] bArr, @Nullable String str, @Nullable String str2) {
        this.f9578a = bArr;
        this.f9579b = str;
        this.f9580c = str2;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* synthetic */ v0 M() {
        return z92.b(this);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public void P(a1.b bVar) {
        String str = this.f9579b;
        if (str != null) {
            bVar.m0(str);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || IcyInfo.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f9578a, ((IcyInfo) obj).f9578a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f9578a);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* synthetic */ byte[] l0() {
        return z92.a(this);
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.f9579b, this.f9580c, Integer.valueOf(this.f9578a.length));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByteArray(this.f9578a);
        parcel.writeString(this.f9579b);
        parcel.writeString(this.f9580c);
    }

    IcyInfo(Parcel parcel) {
        this.f9578a = (byte[]) mf.e(parcel.createByteArray());
        this.f9579b = parcel.readString();
        this.f9580c = parcel.readString();
    }
}
