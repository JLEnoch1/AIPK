package p1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.s0;
import java.util.Arrays;
import n1.a;

/* JADX INFO: loaded from: classes.dex */
public final class a implements a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f12825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f12826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f12827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f12828f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final s0 f12821g = new s0.b().e0("application/id3").E();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final s0 f12822h = new s0.b().e0("application/x-scte35").E();
    public static final Parcelable.Creator<a> CREATOR = new C0204a();

    /* JADX INFO: renamed from: p1.a$a, reason: collision with other inner class name */
    class C0204a implements Parcelable.Creator {
        C0204a() {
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
        this.f12823a = (String) com.google.android.exoplayer2.util.s0.j(parcel.readString());
        this.f12824b = (String) com.google.android.exoplayer2.util.s0.j(parcel.readString());
        this.f12825c = parcel.readLong();
        this.f12826d = parcel.readLong();
        this.f12827e = (byte[]) com.google.android.exoplayer2.util.s0.j(parcel.createByteArray());
    }

    @Override // n1.a.b
    public s0 b() {
        String str = this.f12823a;
        str.hashCode();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f12822h;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f12821g;
            default:
                return null;
        }
    }

    @Override // n1.a.b
    public byte[] d() {
        if (b() != null) {
            return this.f12827e;
        }
        return null;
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
        return this.f12825c == aVar.f12825c && this.f12826d == aVar.f12826d && com.google.android.exoplayer2.util.s0.c(this.f12823a, aVar.f12823a) && com.google.android.exoplayer2.util.s0.c(this.f12824b, aVar.f12824b) && Arrays.equals(this.f12827e, aVar.f12827e);
    }

    public int hashCode() {
        if (this.f12828f == 0) {
            String str = this.f12823a;
            int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f12824b;
            int iHashCode2 = str2 != null ? str2.hashCode() : 0;
            long j6 = this.f12825c;
            int i6 = (((iHashCode + iHashCode2) * 31) + ((int) (j6 ^ (j6 >>> 32)))) * 31;
            long j7 = this.f12826d;
            this.f12828f = ((i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31) + Arrays.hashCode(this.f12827e);
        }
        return this.f12828f;
    }

    public String toString() {
        String str = this.f12823a;
        long j6 = this.f12826d;
        long j7 = this.f12825c;
        String str2 = this.f12824b;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 79 + String.valueOf(str2).length());
        sb.append("EMSG: scheme=");
        sb.append(str);
        sb.append(", id=");
        sb.append(j6);
        sb.append(", durationMs=");
        sb.append(j7);
        sb.append(", value=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f12823a);
        parcel.writeString(this.f12824b);
        parcel.writeLong(this.f12825c);
        parcel.writeLong(this.f12826d);
        parcel.writeByteArray(this.f12827e);
    }

    public a(String str, String str2, long j6, long j7, byte[] bArr) {
        this.f12823a = str;
        this.f12824b = str2;
        this.f12825c = j6;
        this.f12826d = j7;
        this.f12827e = bArr;
    }
}
