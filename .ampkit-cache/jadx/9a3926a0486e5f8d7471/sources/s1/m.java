package s1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
public final class m extends i {
    public static final Parcelable.Creator<m> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f13431c;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m createFromParcel(Parcel parcel) {
            return new m(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public m[] newArray(int i6) {
            return new m[i6];
        }
    }

    m(Parcel parcel) {
        super((String) s0.j(parcel.readString()));
        this.f13430b = parcel.readString();
        this.f13431c = (String) s0.j(parcel.readString());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        return this.f13419a.equals(mVar.f13419a) && s0.c(this.f13430b, mVar.f13430b) && s0.c(this.f13431c, mVar.f13431c);
    }

    public int hashCode() {
        int iHashCode = (527 + this.f13419a.hashCode()) * 31;
        String str = this.f13430b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f13431c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // s1.i
    public String toString() {
        String str = this.f13419a;
        String str2 = this.f13430b;
        String str3 = this.f13431c;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 22 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb.append(str);
        sb.append(": description=");
        sb.append(str2);
        sb.append(": value=");
        sb.append(str3);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f13419a);
        parcel.writeString(this.f13430b);
        parcel.writeString(this.f13431c);
    }

    public m(String str, String str2, String str3) {
        super(str);
        this.f13430b = str2;
        this.f13431c = str3;
    }
}
