package s1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.s0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a extends i {
    public static final Parcelable.Creator<a> CREATOR = new C0213a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f13392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f13394e;

    /* JADX INFO: renamed from: s1.a$a, reason: collision with other inner class name */
    class C0213a implements Parcelable.Creator {
        C0213a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i6) {
            return new a[i6];
        }
    }

    a(Parcel parcel) {
        super("APIC");
        this.f13391b = (String) s0.j(parcel.readString());
        this.f13392c = parcel.readString();
        this.f13393d = parcel.readInt();
        this.f13394e = (byte[]) s0.j(parcel.createByteArray());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f13393d == aVar.f13393d && s0.c(this.f13391b, aVar.f13391b) && s0.c(this.f13392c, aVar.f13392c) && Arrays.equals(this.f13394e, aVar.f13394e);
    }

    public int hashCode() {
        int i6 = (527 + this.f13393d) * 31;
        String str = this.f13391b;
        int iHashCode = (i6 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f13392c;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f13394e);
    }

    @Override // s1.i
    public String toString() {
        String str = this.f13419a;
        String str2 = this.f13391b;
        String str3 = this.f13392c;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 25 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb.append(str);
        sb.append(": mimeType=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f13391b);
        parcel.writeString(this.f13392c);
        parcel.writeInt(this.f13393d);
        parcel.writeByteArray(this.f13394e);
    }

    public a(String str, String str2, int i6, byte[] bArr) {
        super("APIC");
        this.f13391b = str;
        this.f13392c = str2;
        this.f13393d = i6;
        this.f13394e = bArr;
    }
}
