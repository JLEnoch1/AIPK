package com.google.android.exoplayer2.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.a1;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.v0;
import defpackage.cq2;
import defpackage.iw;
import defpackage.p54;
import defpackage.z92;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class PictureFrame implements Metadata.Entry {
    public static final Parcelable.Creator<PictureFrame> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9572c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    class a implements Parcelable.Creator<PictureFrame> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PictureFrame createFromParcel(Parcel parcel) {
            return new PictureFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PictureFrame[] newArray(int i) {
            return new PictureFrame[i];
        }
    }

    public PictureFrame(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.f9570a = i;
        this.f9571b = str;
        this.f9572c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static PictureFrame a(cq2 cq2Var) {
        int iO = cq2Var.o();
        String strD = cq2Var.D(cq2Var.o(), iw.f22874a);
        String strC = cq2Var.C(cq2Var.o());
        int iO2 = cq2Var.o();
        int iO3 = cq2Var.o();
        int iO4 = cq2Var.o();
        int iO5 = cq2Var.o();
        int iO6 = cq2Var.o();
        byte[] bArr = new byte[iO6];
        cq2Var.j(bArr, 0, iO6);
        return new PictureFrame(iO, strD, strC, iO2, iO3, iO4, iO5, bArr);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* synthetic */ v0 M() {
        return z92.b(this);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public void P(a1.b bVar) {
        bVar.I(this.h, this.f9570a);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PictureFrame.class != obj.getClass()) {
            return false;
        }
        PictureFrame pictureFrame = (PictureFrame) obj;
        return this.f9570a == pictureFrame.f9570a && this.f9571b.equals(pictureFrame.f9571b) && this.f9572c.equals(pictureFrame.f9572c) && this.d == pictureFrame.d && this.e == pictureFrame.e && this.f == pictureFrame.f && this.g == pictureFrame.g && Arrays.equals(this.h, pictureFrame.h);
    }

    public int hashCode() {
        return ((((((((((((((527 + this.f9570a) * 31) + this.f9571b.hashCode()) * 31) + this.f9572c.hashCode()) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + Arrays.hashCode(this.h);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* synthetic */ byte[] l0() {
        return z92.a(this);
    }

    public String toString() {
        return "Picture: mimeType=" + this.f9571b + ", description=" + this.f9572c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f9570a);
        parcel.writeString(this.f9571b);
        parcel.writeString(this.f9572c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
        parcel.writeByteArray(this.h);
    }

    PictureFrame(Parcel parcel) {
        this.f9570a = parcel.readInt();
        this.f9571b = (String) p54.j(parcel.readString());
        this.f9572c = (String) p54.j(parcel.readString());
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readInt();
        this.g = parcel.readInt();
        this.h = (byte[]) p54.j(parcel.createByteArray());
    }
}
