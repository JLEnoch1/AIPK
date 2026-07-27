package s2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.s0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f13442d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f13443e;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i6) {
            return new b[i6];
        }
    }

    public b(int i6, int i7, int i8, byte[] bArr) {
        this.f13439a = i6;
        this.f13440b = i7;
        this.f13441c = i8;
        this.f13442d = bArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f13439a == bVar.f13439a && this.f13440b == bVar.f13440b && this.f13441c == bVar.f13441c && Arrays.equals(this.f13442d, bVar.f13442d);
    }

    public int hashCode() {
        if (this.f13443e == 0) {
            this.f13443e = ((((((527 + this.f13439a) * 31) + this.f13440b) * 31) + this.f13441c) * 31) + Arrays.hashCode(this.f13442d);
        }
        return this.f13443e;
    }

    public String toString() {
        int i6 = this.f13439a;
        int i7 = this.f13440b;
        int i8 = this.f13441c;
        boolean z5 = this.f13442d != null;
        StringBuilder sb = new StringBuilder(55);
        sb.append("ColorInfo(");
        sb.append(i6);
        sb.append(", ");
        sb.append(i7);
        sb.append(", ");
        sb.append(i8);
        sb.append(", ");
        sb.append(z5);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f13439a);
        parcel.writeInt(this.f13440b);
        parcel.writeInt(this.f13441c);
        s0.X0(parcel, this.f13442d != null);
        byte[] bArr = this.f13442d;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
    }

    b(Parcel parcel) {
        this.f13439a = parcel.readInt();
        this.f13440b = parcel.readInt();
        this.f13441c = parcel.readInt();
        this.f13442d = s0.D0(parcel) ? parcel.createByteArray() : null;
    }
}
