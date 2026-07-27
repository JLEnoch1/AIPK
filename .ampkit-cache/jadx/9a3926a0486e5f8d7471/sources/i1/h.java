package i1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.s0;
import java.util.Arrays;
import n1.a;

/* JADX INFO: loaded from: classes.dex */
public final class h implements a.b {
    public static final Parcelable.Creator<h> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f11158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f11159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11160d;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public h createFromParcel(Parcel parcel) {
            return new h(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public h[] newArray(int i6) {
            return new h[i6];
        }
    }

    private h(Parcel parcel) {
        this.f11157a = (String) s0.j(parcel.readString());
        this.f11158b = (byte[]) s0.j(parcel.createByteArray());
        this.f11159c = parcel.readInt();
        this.f11160d = parcel.readInt();
    }

    @Override // n1.a.b
    public /* synthetic */ com.google.android.exoplayer2.s0 b() {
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
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        return this.f11157a.equals(hVar.f11157a) && Arrays.equals(this.f11158b, hVar.f11158b) && this.f11159c == hVar.f11159c && this.f11160d == hVar.f11160d;
    }

    public int hashCode() {
        return ((((((527 + this.f11157a.hashCode()) * 31) + Arrays.hashCode(this.f11158b)) * 31) + this.f11159c) * 31) + this.f11160d;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f11157a);
        return strValueOf.length() != 0 ? "mdta: key=".concat(strValueOf) : new String("mdta: key=");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f11157a);
        parcel.writeByteArray(this.f11158b);
        parcel.writeInt(this.f11159c);
        parcel.writeInt(this.f11160d);
    }

    /* synthetic */ h(Parcel parcel, a aVar) {
        this(parcel);
    }

    public h(String str, byte[] bArr, int i6, int i7) {
        this.f11157a = str;
        this.f11158b = bArr;
        this.f11159c = i6;
        this.f11160d = i7;
    }
}
