package com.google.android.exoplayer2.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.a1;
import com.google.android.exoplayer2.v0;
import com.google.common.primitives.Longs;
import defpackage.p54;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class Metadata implements Parcelable {
    public static final Parcelable.Creator<Metadata> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Entry[] f9563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9564b;

    public interface Entry extends Parcelable {
        @Nullable
        v0 M();

        void P(a1.b bVar);

        @Nullable
        byte[] l0();
    }

    class a implements Parcelable.Creator<Metadata> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Metadata createFromParcel(Parcel parcel) {
            return new Metadata(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Metadata[] newArray(int i) {
            return new Metadata[i];
        }
    }

    public Metadata(Entry... entryArr) {
        this(-9223372036854775807L, entryArr);
    }

    public Metadata a(Entry... entryArr) {
        return entryArr.length == 0 ? this : new Metadata(this.f9564b, (Entry[]) p54.I0(this.f9563a, entryArr));
    }

    public Metadata b(@Nullable Metadata metadata) {
        return metadata == null ? this : a(metadata.f9563a);
    }

    public Metadata c(long j) {
        return this.f9564b == j ? this : new Metadata(j, this.f9563a);
    }

    public Entry d(int i) {
        return this.f9563a[i];
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int e() {
        return this.f9563a.length;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Metadata.class != obj.getClass()) {
            return false;
        }
        Metadata metadata = (Metadata) obj;
        return Arrays.equals(this.f9563a, metadata.f9563a) && this.f9564b == metadata.f9564b;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f9563a) * 31) + Longs.e(this.f9564b);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("entries=");
        sb.append(Arrays.toString(this.f9563a));
        if (this.f9564b == -9223372036854775807L) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + this.f9564b;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f9563a.length);
        for (Entry entry : this.f9563a) {
            parcel.writeParcelable(entry, 0);
        }
        parcel.writeLong(this.f9564b);
    }

    public Metadata(long j, Entry... entryArr) {
        this.f9564b = j;
        this.f9563a = entryArr;
    }

    public Metadata(List<? extends Entry> list) {
        this((Entry[]) list.toArray(new Entry[0]));
    }

    public Metadata(long j, List<? extends Entry> list) {
        this(j, (Entry[]) list.toArray(new Entry[0]));
    }

    Metadata(Parcel parcel) {
        this.f9563a = new Entry[parcel.readInt()];
        int i = 0;
        while (true) {
            Entry[] entryArr = this.f9563a;
            if (i < entryArr.length) {
                entryArr[i] = (Entry) parcel.readParcelable(Entry.class.getClassLoader());
                i++;
            } else {
                this.f9564b = parcel.readLong();
                return;
            }
        }
    }
}
