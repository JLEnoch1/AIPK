package com.google.android.exoplayer2.metadata.emsg;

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
public final class EventMessage implements Metadata.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9569c;
    public final long d;
    public final byte[] e;
    private int f;
    private static final v0 g = new v0.b().g0("application/id3").G();
    private static final v0 h = new v0.b().g0("application/x-scte35").G();
    public static final Parcelable.Creator<EventMessage> CREATOR = new a();

    class a implements Parcelable.Creator<EventMessage> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public EventMessage createFromParcel(Parcel parcel) {
            return new EventMessage(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EventMessage[] newArray(int i) {
            return new EventMessage[i];
        }
    }

    public EventMessage(String str, String str2, long j, long j2, byte[] bArr) {
        this.f9567a = str;
        this.f9568b = str2;
        this.f9569c = j;
        this.d = j2;
        this.e = bArr;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    @Nullable
    public v0 M() {
        String str = this.f9567a;
        str.hashCode();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return h;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return g;
            default:
                return null;
        }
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
        if (obj == null || EventMessage.class != obj.getClass()) {
            return false;
        }
        EventMessage eventMessage = (EventMessage) obj;
        return this.f9569c == eventMessage.f9569c && this.d == eventMessage.d && p54.c(this.f9567a, eventMessage.f9567a) && p54.c(this.f9568b, eventMessage.f9568b) && Arrays.equals(this.e, eventMessage.e);
    }

    public int hashCode() {
        if (this.f == 0) {
            String str = this.f9567a;
            int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f9568b;
            int iHashCode2 = str2 != null ? str2.hashCode() : 0;
            long j = this.f9569c;
            int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.d;
            this.f = ((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + Arrays.hashCode(this.e);
        }
        return this.f;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    @Nullable
    public byte[] l0() {
        if (M() != null) {
            return this.e;
        }
        return null;
    }

    public String toString() {
        return "EMSG: scheme=" + this.f9567a + ", id=" + this.d + ", durationMs=" + this.f9569c + ", value=" + this.f9568b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9567a);
        parcel.writeString(this.f9568b);
        parcel.writeLong(this.f9569c);
        parcel.writeLong(this.d);
        parcel.writeByteArray(this.e);
    }

    EventMessage(Parcel parcel) {
        this.f9567a = (String) p54.j(parcel.readString());
        this.f9568b = (String) p54.j(parcel.readString());
        this.f9569c = parcel.readLong();
        this.d = parcel.readLong();
        this.e = (byte[]) p54.j(parcel.createByteArray());
    }
}
