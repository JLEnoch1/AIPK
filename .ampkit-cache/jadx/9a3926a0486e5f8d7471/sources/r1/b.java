package r1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.util.n;
import java.util.List;
import java.util.Map;
import n1.a;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a.b {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f13151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f13152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f13153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f13154f;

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

    public b(int i6, String str, String str2, String str3, boolean z5, int i7) {
        com.google.android.exoplayer2.util.a.a(i7 == -1 || i7 > 0);
        this.f13149a = i6;
        this.f13150b = str;
        this.f13151c = str2;
        this.f13152d = str3;
        this.f13153e = z5;
        this.f13154f = i7;
    }

    public static b e(Map map) {
        boolean z5;
        int i6;
        String str;
        String str2;
        String str3;
        boolean zEquals;
        int i7;
        List list = (List) map.get("icy-br");
        boolean z6 = true;
        int i8 = -1;
        if (list != null) {
            String str4 = (String) list.get(0);
            try {
                i7 = Integer.parseInt(str4) * 1000;
                if (i7 > 0) {
                    z5 = true;
                } else {
                    try {
                        String strValueOf = String.valueOf(str4);
                        n.h("IcyHeaders", strValueOf.length() != 0 ? "Invalid bitrate: ".concat(strValueOf) : new String("Invalid bitrate: "));
                        z5 = false;
                        i7 = -1;
                    } catch (NumberFormatException unused) {
                        String strValueOf2 = String.valueOf(str4);
                        n.h("IcyHeaders", strValueOf2.length() != 0 ? "Invalid bitrate header: ".concat(strValueOf2) : new String("Invalid bitrate header: "));
                        i6 = i7;
                        z5 = false;
                    }
                }
                i6 = i7;
            } catch (NumberFormatException unused2) {
                i7 = -1;
            }
        } else {
            z5 = false;
            i6 = -1;
        }
        List list2 = (List) map.get("icy-genre");
        if (list2 != null) {
            str = (String) list2.get(0);
            z5 = true;
        } else {
            str = null;
        }
        List list3 = (List) map.get("icy-name");
        if (list3 != null) {
            str2 = (String) list3.get(0);
            z5 = true;
        } else {
            str2 = null;
        }
        List list4 = (List) map.get("icy-url");
        if (list4 != null) {
            str3 = (String) list4.get(0);
            z5 = true;
        } else {
            str3 = null;
        }
        List list5 = (List) map.get("icy-pub");
        if (list5 != null) {
            zEquals = ((String) list5.get(0)).equals("1");
            z5 = true;
        } else {
            zEquals = false;
        }
        List list6 = (List) map.get("icy-metaint");
        if (list6 != null) {
            String str5 = (String) list6.get(0);
            try {
                int i9 = Integer.parseInt(str5);
                if (i9 > 0) {
                    i8 = i9;
                } else {
                    try {
                        String strValueOf3 = String.valueOf(str5);
                        n.h("IcyHeaders", strValueOf3.length() != 0 ? "Invalid metadata interval: ".concat(strValueOf3) : new String("Invalid metadata interval: "));
                        z6 = z5;
                    } catch (NumberFormatException unused3) {
                        i8 = i9;
                        String strValueOf4 = String.valueOf(str5);
                        n.h("IcyHeaders", strValueOf4.length() != 0 ? "Invalid metadata interval: ".concat(strValueOf4) : new String("Invalid metadata interval: "));
                    }
                }
                z5 = z6;
            } catch (NumberFormatException unused4) {
            }
        }
        if (z5) {
            return new b(i6, str, str2, str3, zEquals, i8);
        }
        return null;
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
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f13149a == bVar.f13149a && com.google.android.exoplayer2.util.s0.c(this.f13150b, bVar.f13150b) && com.google.android.exoplayer2.util.s0.c(this.f13151c, bVar.f13151c) && com.google.android.exoplayer2.util.s0.c(this.f13152d, bVar.f13152d) && this.f13153e == bVar.f13153e && this.f13154f == bVar.f13154f;
    }

    public int hashCode() {
        int i6 = (527 + this.f13149a) * 31;
        String str = this.f13150b;
        int iHashCode = (i6 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f13151c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f13152d;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f13153e ? 1 : 0)) * 31) + this.f13154f;
    }

    public String toString() {
        String str = this.f13151c;
        String str2 = this.f13150b;
        int i6 = this.f13149a;
        int i7 = this.f13154f;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 80 + String.valueOf(str2).length());
        sb.append("IcyHeaders: name=\"");
        sb.append(str);
        sb.append("\", genre=\"");
        sb.append(str2);
        sb.append("\", bitrate=");
        sb.append(i6);
        sb.append(", metadataInterval=");
        sb.append(i7);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f13149a);
        parcel.writeString(this.f13150b);
        parcel.writeString(this.f13151c);
        parcel.writeString(this.f13152d);
        com.google.android.exoplayer2.util.s0.X0(parcel, this.f13153e);
        parcel.writeInt(this.f13154f);
    }

    b(Parcel parcel) {
        this.f13149a = parcel.readInt();
        this.f13150b = parcel.readString();
        this.f13151c = parcel.readString();
        this.f13152d = parcel.readString();
        this.f13153e = com.google.android.exoplayer2.util.s0.D0(parcel);
        this.f13154f = parcel.readInt();
    }
}
