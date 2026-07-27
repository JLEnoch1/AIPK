package s1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
public final class j extends i {
    public static final Parcelable.Creator<j> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f13421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f13422d;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public j createFromParcel(Parcel parcel) {
            return new j(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j[] newArray(int i6) {
            return new j[i6];
        }
    }

    j(Parcel parcel) {
        super("----");
        this.f13420b = (String) s0.j(parcel.readString());
        this.f13421c = (String) s0.j(parcel.readString());
        this.f13422d = (String) s0.j(parcel.readString());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        return s0.c(this.f13421c, jVar.f13421c) && s0.c(this.f13420b, jVar.f13420b) && s0.c(this.f13422d, jVar.f13422d);
    }

    public int hashCode() {
        String str = this.f13420b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f13421c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f13422d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // s1.i
    public String toString() {
        String str = this.f13419a;
        String str2 = this.f13420b;
        String str3 = this.f13421c;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 23 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb.append(str);
        sb.append(": domain=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f13419a);
        parcel.writeString(this.f13420b);
        parcel.writeString(this.f13422d);
    }

    public j(String str, String str2, String str3) {
        super("----");
        this.f13420b = str;
        this.f13421c = str2;
        this.f13422d = str3;
    }
}
