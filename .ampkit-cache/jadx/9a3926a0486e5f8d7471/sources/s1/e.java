package s1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
public final class e extends i {
    public static final Parcelable.Creator<e> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f13408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f13409d;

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

    e(Parcel parcel) {
        super("COMM");
        this.f13407b = (String) s0.j(parcel.readString());
        this.f13408c = (String) s0.j(parcel.readString());
        this.f13409d = (String) s0.j(parcel.readString());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return s0.c(this.f13408c, eVar.f13408c) && s0.c(this.f13407b, eVar.f13407b) && s0.c(this.f13409d, eVar.f13409d);
    }

    public int hashCode() {
        String str = this.f13407b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f13408c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f13409d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // s1.i
    public String toString() {
        String str = this.f13419a;
        String str2 = this.f13407b;
        String str3 = this.f13408c;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 25 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb.append(str);
        sb.append(": language=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f13419a);
        parcel.writeString(this.f13407b);
        parcel.writeString(this.f13409d);
    }

    public e(String str, String str2, String str3) {
        super("COMM");
        this.f13407b = str;
        this.f13408c = str2;
        this.f13409d = str3;
    }
}
