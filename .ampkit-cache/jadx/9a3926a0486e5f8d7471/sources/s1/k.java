package s1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.s0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class k extends i {
    public static final Parcelable.Creator<k> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f13426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f13427f;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public k createFromParcel(Parcel parcel) {
            return new k(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public k[] newArray(int i6) {
            return new k[i6];
        }
    }

    public k(int i6, int i7, int i8, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f13423b = i6;
        this.f13424c = i7;
        this.f13425d = i8;
        this.f13426e = iArr;
        this.f13427f = iArr2;
    }

    @Override // s1.i, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        return this.f13423b == kVar.f13423b && this.f13424c == kVar.f13424c && this.f13425d == kVar.f13425d && Arrays.equals(this.f13426e, kVar.f13426e) && Arrays.equals(this.f13427f, kVar.f13427f);
    }

    public int hashCode() {
        return ((((((((527 + this.f13423b) * 31) + this.f13424c) * 31) + this.f13425d) * 31) + Arrays.hashCode(this.f13426e)) * 31) + Arrays.hashCode(this.f13427f);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f13423b);
        parcel.writeInt(this.f13424c);
        parcel.writeInt(this.f13425d);
        parcel.writeIntArray(this.f13426e);
        parcel.writeIntArray(this.f13427f);
    }

    k(Parcel parcel) {
        super("MLLT");
        this.f13423b = parcel.readInt();
        this.f13424c = parcel.readInt();
        this.f13425d = parcel.readInt();
        this.f13426e = (int[]) s0.j(parcel.createIntArray());
        this.f13427f = (int[]) s0.j(parcel.createIntArray());
    }
}
