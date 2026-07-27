package q1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.s0;
import java.util.Arrays;
import n1.a;

/* JADX INFO: loaded from: classes.dex */
public final class a implements a.b {
    public static final Parcelable.Creator<a> CREATOR = new C0206a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f12928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12929d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f12930e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f12931f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f12932g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f12933h;

    /* JADX INFO: renamed from: q1.a$a, reason: collision with other inner class name */
    class C0206a implements Parcelable.Creator {
        C0206a() {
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

    public a(int i6, String str, String str2, int i7, int i8, int i9, int i10, byte[] bArr) {
        this.f12926a = i6;
        this.f12927b = str;
        this.f12928c = str2;
        this.f12929d = i7;
        this.f12930e = i8;
        this.f12931f = i9;
        this.f12932g = i10;
        this.f12933h = bArr;
    }

    @Override // n1.a.b
    public /* synthetic */ s0 b() {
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
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f12926a == aVar.f12926a && this.f12927b.equals(aVar.f12927b) && this.f12928c.equals(aVar.f12928c) && this.f12929d == aVar.f12929d && this.f12930e == aVar.f12930e && this.f12931f == aVar.f12931f && this.f12932g == aVar.f12932g && Arrays.equals(this.f12933h, aVar.f12933h);
    }

    public int hashCode() {
        return ((((((((((((((527 + this.f12926a) * 31) + this.f12927b.hashCode()) * 31) + this.f12928c.hashCode()) * 31) + this.f12929d) * 31) + this.f12930e) * 31) + this.f12931f) * 31) + this.f12932g) * 31) + Arrays.hashCode(this.f12933h);
    }

    public String toString() {
        String str = this.f12927b;
        String str2 = this.f12928c;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 32 + String.valueOf(str2).length());
        sb.append("Picture: mimeType=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f12926a);
        parcel.writeString(this.f12927b);
        parcel.writeString(this.f12928c);
        parcel.writeInt(this.f12929d);
        parcel.writeInt(this.f12930e);
        parcel.writeInt(this.f12931f);
        parcel.writeInt(this.f12932g);
        parcel.writeByteArray(this.f12933h);
    }

    a(Parcel parcel) {
        this.f12926a = parcel.readInt();
        this.f12927b = (String) com.google.android.exoplayer2.util.s0.j(parcel.readString());
        this.f12928c = (String) com.google.android.exoplayer2.util.s0.j(parcel.readString());
        this.f12929d = parcel.readInt();
        this.f12930e = parcel.readInt();
        this.f12931f = parcel.readInt();
        this.f12932g = parcel.readInt();
        this.f12933h = (byte[]) com.google.android.exoplayer2.util.s0.j(parcel.createByteArray());
    }
}
