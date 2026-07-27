package q1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.s0;
import n1.a;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a.b {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12935b;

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

    b(Parcel parcel) {
        this.f12934a = (String) s0.j(parcel.readString());
        this.f12935b = (String) s0.j(parcel.readString());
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
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f12934a.equals(bVar.f12934a) && this.f12935b.equals(bVar.f12935b);
    }

    public int hashCode() {
        return ((527 + this.f12934a.hashCode()) * 31) + this.f12935b.hashCode();
    }

    public String toString() {
        String str = this.f12934a;
        String str2 = this.f12935b;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 5 + String.valueOf(str2).length());
        sb.append("VC: ");
        sb.append(str);
        sb.append("=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f12934a);
        parcel.writeString(this.f12935b);
    }

    public b(String str, String str2) {
        this.f12934a = str;
        this.f12935b = str2;
    }
}
