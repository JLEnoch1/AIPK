package r1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.s0;
import java.util.Arrays;
import n1.a;

/* JADX INFO: loaded from: classes.dex */
public final class c implements a.b {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f13155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f13157c;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c[] newArray(int i6) {
            return new c[i6];
        }
    }

    c(Parcel parcel) {
        this.f13155a = (byte[]) com.google.android.exoplayer2.util.a.e(parcel.createByteArray());
        this.f13156b = parcel.readString();
        this.f13157c = parcel.readString();
    }

    @Override // n1.a.b
    public /* synthetic */ s0 b() {
        return n1.b.b(this);
    }

    @Override // n1.a.b
    public /* synthetic */ byte[] d() {
        return n1.b.a(this);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f13155a, ((c) obj).f13155a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f13155a);
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.f13156b, this.f13157c, Integer.valueOf(this.f13155a.length));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeByteArray(this.f13155a);
        parcel.writeString(this.f13156b);
        parcel.writeString(this.f13157c);
    }

    public c(byte[] bArr, String str, String str2) {
        this.f13155a = bArr;
        this.f13156b = str;
        this.f13157c = str2;
    }
}
