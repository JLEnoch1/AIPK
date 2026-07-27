package s1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.s0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class f extends i {
    public static final Parcelable.Creator<f> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f13411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f13412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f13413e;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public f createFromParcel(Parcel parcel) {
            return new f(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public f[] newArray(int i6) {
            return new f[i6];
        }
    }

    f(Parcel parcel) {
        super("GEOB");
        this.f13410b = (String) s0.j(parcel.readString());
        this.f13411c = (String) s0.j(parcel.readString());
        this.f13412d = (String) s0.j(parcel.readString());
        this.f13413e = (byte[]) s0.j(parcel.createByteArray());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        return s0.c(this.f13410b, fVar.f13410b) && s0.c(this.f13411c, fVar.f13411c) && s0.c(this.f13412d, fVar.f13412d) && Arrays.equals(this.f13413e, fVar.f13413e);
    }

    public int hashCode() {
        String str = this.f13410b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f13411c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f13412d;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Arrays.hashCode(this.f13413e);
    }

    @Override // s1.i
    public String toString() {
        String str = this.f13419a;
        String str2 = this.f13410b;
        String str3 = this.f13411c;
        String str4 = this.f13412d;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 36 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length());
        sb.append(str);
        sb.append(": mimeType=");
        sb.append(str2);
        sb.append(", filename=");
        sb.append(str3);
        sb.append(", description=");
        sb.append(str4);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f13410b);
        parcel.writeString(this.f13411c);
        parcel.writeString(this.f13412d);
        parcel.writeByteArray(this.f13413e);
    }

    public f(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f13410b = str;
        this.f13411c = str2;
        this.f13412d = str3;
        this.f13413e = bArr;
    }
}
