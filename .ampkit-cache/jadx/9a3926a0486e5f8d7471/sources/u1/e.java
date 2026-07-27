package u1;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Comparable, Parcelable {
    public static final Parcelable.Creator<e> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13697c;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e createFromParcel(Parcel parcel) {
            return new e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public e[] newArray(int i6) {
            return new e[i6];
        }
    }

    public e(int i6, int i7, int i8) {
        this.f13695a = i6;
        this.f13696b = i7;
        this.f13697c = i8;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(e eVar) {
        int i6 = this.f13695a - eVar.f13695a;
        if (i6 != 0) {
            return i6;
        }
        int i7 = this.f13696b - eVar.f13696b;
        return i7 == 0 ? this.f13697c - eVar.f13697c : i7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return this.f13695a == eVar.f13695a && this.f13696b == eVar.f13696b && this.f13697c == eVar.f13697c;
    }

    public int hashCode() {
        return (((this.f13695a * 31) + this.f13696b) * 31) + this.f13697c;
    }

    public String toString() {
        int i6 = this.f13695a;
        int i7 = this.f13696b;
        int i8 = this.f13697c;
        StringBuilder sb = new StringBuilder(35);
        sb.append(i6);
        sb.append(".");
        sb.append(i7);
        sb.append(".");
        sb.append(i8);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f13695a);
        parcel.writeInt(this.f13696b);
        parcel.writeInt(this.f13697c);
    }

    e(Parcel parcel) {
        this.f13695a = parcel.readInt();
        this.f13696b = parcel.readInt();
        this.f13697c = parcel.readInt();
    }
}
