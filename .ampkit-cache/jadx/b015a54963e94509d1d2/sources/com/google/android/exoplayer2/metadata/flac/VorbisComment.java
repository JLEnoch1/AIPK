package com.google.android.exoplayer2.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.a1;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.v0;
import com.huawei.hms.framework.common.ContainerUtils;
import defpackage.p54;
import defpackage.z92;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class VorbisComment implements Metadata.Entry {
    public static final Parcelable.Creator<VorbisComment> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9574b;

    class a implements Parcelable.Creator<VorbisComment> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public VorbisComment createFromParcel(Parcel parcel) {
            return new VorbisComment(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public VorbisComment[] newArray(int i) {
            return new VorbisComment[i];
        }
    }

    public VorbisComment(String str, String str2) {
        this.f9573a = str;
        this.f9574b = str2;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* synthetic */ v0 M() {
        return z92.b(this);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public void P(a1.b bVar) {
        String str = this.f9573a;
        str.hashCode();
        switch (str) {
            case "ALBUM":
                bVar.N(this.f9574b);
                break;
            case "TITLE":
                bVar.m0(this.f9574b);
                break;
            case "DESCRIPTION":
                bVar.U(this.f9574b);
                break;
            case "ALBUMARTIST":
                bVar.M(this.f9574b);
                break;
            case "ARTIST":
                bVar.O(this.f9574b);
                break;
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
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        VorbisComment vorbisComment = (VorbisComment) obj;
        return this.f9573a.equals(vorbisComment.f9573a) && this.f9574b.equals(vorbisComment.f9574b);
    }

    public int hashCode() {
        return ((527 + this.f9573a.hashCode()) * 31) + this.f9574b.hashCode();
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* synthetic */ byte[] l0() {
        return z92.a(this);
    }

    public String toString() {
        return "VC: " + this.f9573a + ContainerUtils.KEY_VALUE_DELIMITER + this.f9574b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9573a);
        parcel.writeString(this.f9574b);
    }

    protected VorbisComment(Parcel parcel) {
        this.f9573a = (String) p54.j(parcel.readString());
        this.f9574b = (String) p54.j(parcel.readString());
    }
}
