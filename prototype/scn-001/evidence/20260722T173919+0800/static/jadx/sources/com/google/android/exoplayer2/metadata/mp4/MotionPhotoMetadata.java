package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.a1;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.v0;
import com.google.common.primitives.Longs;
import defpackage.z92;

/* JADX INFO: loaded from: classes3.dex */
public final class MotionPhotoMetadata implements Metadata.Entry {
    public static final Parcelable.Creator<MotionPhotoMetadata> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9608c;
    public final long d;
    public final long e;

    class a implements Parcelable.Creator<MotionPhotoMetadata> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MotionPhotoMetadata createFromParcel(Parcel parcel) {
            return new MotionPhotoMetadata(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MotionPhotoMetadata[] newArray(int i) {
            return new MotionPhotoMetadata[i];
        }
    }

    /* synthetic */ MotionPhotoMetadata(Parcel parcel, a aVar) {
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
        if (obj == null || MotionPhotoMetadata.class != obj.getClass()) {
            return false;
        }
        MotionPhotoMetadata motionPhotoMetadata = (MotionPhotoMetadata) obj;
        return this.f9606a == motionPhotoMetadata.f9606a && this.f9607b == motionPhotoMetadata.f9607b && this.f9608c == motionPhotoMetadata.f9608c && this.d == motionPhotoMetadata.d && this.e == motionPhotoMetadata.e;
    }

    public int hashCode() {
        return ((((((((527 + Longs.e(this.f9606a)) * 31) + Longs.e(this.f9607b)) * 31) + Longs.e(this.f9608c)) * 31) + Longs.e(this.d)) * 31) + Longs.e(this.e);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* synthetic */ byte[] l0() {
        return z92.a(this);
    }

    public String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f9606a + ", photoSize=" + this.f9607b + ", photoPresentationTimestampUs=" + this.f9608c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f9606a);
        parcel.writeLong(this.f9607b);
        parcel.writeLong(this.f9608c);
        parcel.writeLong(this.d);
        parcel.writeLong(this.e);
    }

    public MotionPhotoMetadata(long j, long j2, long j3, long j4, long j5) {
        this.f9606a = j;
        this.f9607b = j2;
        this.f9608c = j3;
        this.d = j4;
        this.e = j5;
    }

    private MotionPhotoMetadata(Parcel parcel) {
        this.f9606a = parcel.readLong();
        this.f9607b = parcel.readLong();
        this.f9608c = parcel.readLong();
        this.d = parcel.readLong();
        this.e = parcel.readLong();
    }
}
