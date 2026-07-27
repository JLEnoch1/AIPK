package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.a1;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.v0;
import defpackage.p54;
import defpackage.z92;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class MdtaMetadataEntry implements Metadata.Entry {
    public static final Parcelable.Creator<MdtaMetadataEntry> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f9604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9605c;
    public final int d;

    class a implements Parcelable.Creator<MdtaMetadataEntry> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MdtaMetadataEntry createFromParcel(Parcel parcel) {
            return new MdtaMetadataEntry(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MdtaMetadataEntry[] newArray(int i) {
            return new MdtaMetadataEntry[i];
        }
    }

    /* synthetic */ MdtaMetadataEntry(Parcel parcel, a aVar) {
        this(parcel);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* synthetic */ v0 M() {
        return z92.b(this);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* synthetic */ void P(a1.b bVar) {
        z92.c(this, bVar);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MdtaMetadataEntry.class != obj.getClass()) {
            return false;
        }
        MdtaMetadataEntry mdtaMetadataEntry = (MdtaMetadataEntry) obj;
        return this.f9603a.equals(mdtaMetadataEntry.f9603a) && Arrays.equals(this.f9604b, mdtaMetadataEntry.f9604b) && this.f9605c == mdtaMetadataEntry.f9605c && this.d == mdtaMetadataEntry.d;
    }

    public int hashCode() {
        return ((((((527 + this.f9603a.hashCode()) * 31) + Arrays.hashCode(this.f9604b)) * 31) + this.f9605c) * 31) + this.d;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* synthetic */ byte[] l0() {
        return z92.a(this);
    }

    public String toString() {
        return "mdta: key=" + this.f9603a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9603a);
        parcel.writeByteArray(this.f9604b);
        parcel.writeInt(this.f9605c);
        parcel.writeInt(this.d);
    }

    public MdtaMetadataEntry(String str, byte[] bArr, int i, int i2) {
        this.f9603a = str;
        this.f9604b = bArr;
        this.f9605c = i;
        this.d = i2;
    }

    private MdtaMetadataEntry(Parcel parcel) {
        this.f9603a = (String) p54.j(parcel.readString());
        this.f9604b = (byte[]) p54.j(parcel.createByteArray());
        this.f9605c = parcel.readInt();
        this.d = parcel.readInt();
    }
}
