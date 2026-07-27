package s1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
public final class n extends i {
    public static final Parcelable.Creator<n> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f13433c;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public n createFromParcel(Parcel parcel) {
            return new n(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public n[] newArray(int i6) {
            return new n[i6];
        }
    }

    n(Parcel parcel) {
        super((String) s0.j(parcel.readString()));
        this.f13432b = parcel.readString();
        this.f13433c = (String) s0.j(parcel.readString());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        n nVar = (n) obj;
        return this.f13419a.equals(nVar.f13419a) && s0.c(this.f13432b, nVar.f13432b) && s0.c(this.f13433c, nVar.f13433c);
    }

    public int hashCode() {
        int iHashCode = (527 + this.f13419a.hashCode()) * 31;
        String str = this.f13432b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f13433c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // s1.i
    public String toString() {
        String str = this.f13419a;
        String str2 = this.f13433c;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 6 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(": url=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f13419a);
        parcel.writeString(this.f13432b);
        parcel.writeString(this.f13433c);
    }

    public n(String str, String str2, String str3) {
        super(str);
        this.f13432b = str2;
        this.f13433c = str3;
    }
}
