package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.a1;
import defpackage.p54;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class ApicFrame extends Id3Frame {
    public static final Parcelable.Creator<ApicFrame> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f9582c;
    public final int d;
    public final byte[] e;

    class a implements Parcelable.Creator<ApicFrame> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ApicFrame createFromParcel(Parcel parcel) {
            return new ApicFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ApicFrame[] newArray(int i) {
            return new ApicFrame[i];
        }
    }

    public ApicFrame(String str, @Nullable String str2, int i, byte[] bArr) {
        super("APIC");
        this.f9581b = str;
        this.f9582c = str2;
        this.d = i;
        this.e = bArr;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, com.google.android.exoplayer2.metadata.Metadata.Entry
    public void P(a1.b bVar) {
        bVar.I(this.e, this.d);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ApicFrame.class != obj.getClass()) {
            return false;
        }
        ApicFrame apicFrame = (ApicFrame) obj;
        return this.d == apicFrame.d && p54.c(this.f9581b, apicFrame.f9581b) && p54.c(this.f9582c, apicFrame.f9582c) && Arrays.equals(this.e, apicFrame.e);
    }

    public int hashCode() {
        int i = (527 + this.d) * 31;
        String str = this.f9581b;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9582c;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.e);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f9592a + ": mimeType=" + this.f9581b + ", description=" + this.f9582c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9581b);
        parcel.writeString(this.f9582c);
        parcel.writeInt(this.d);
        parcel.writeByteArray(this.e);
    }

    ApicFrame(Parcel parcel) {
        super("APIC");
        this.f9581b = (String) p54.j(parcel.readString());
        this.f9582c = parcel.readString();
        this.d = parcel.readInt();
        this.e = (byte[]) p54.j(parcel.createByteArray());
    }
}
