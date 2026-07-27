package com.google.android.exoplayer2.source.hls;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.exoplayer2.s0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import n1.a;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public final class r implements a.b {
    public static final Parcelable.Creator<r> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f4499c;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public r createFromParcel(Parcel parcel) {
            return new r(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public r[] newArray(int i6) {
            return new r[i6];
        }
    }

    public static final class b implements Parcelable {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4501b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f4502c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f4503d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f4504e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f4505f;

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

        public b(int i6, int i7, String str, String str2, String str3, String str4) {
            this.f4500a = i6;
            this.f4501b = i7;
            this.f4502c = str;
            this.f4503d = str2;
            this.f4504e = str3;
            this.f4505f = str4;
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
            return this.f4500a == bVar.f4500a && this.f4501b == bVar.f4501b && TextUtils.equals(this.f4502c, bVar.f4502c) && TextUtils.equals(this.f4503d, bVar.f4503d) && TextUtils.equals(this.f4504e, bVar.f4504e) && TextUtils.equals(this.f4505f, bVar.f4505f);
        }

        public int hashCode() {
            int i6 = ((this.f4500a * 31) + this.f4501b) * 31;
            String str = this.f4502c;
            int iHashCode = (i6 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f4503d;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f4504e;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.f4505f;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            parcel.writeInt(this.f4500a);
            parcel.writeInt(this.f4501b);
            parcel.writeString(this.f4502c);
            parcel.writeString(this.f4503d);
            parcel.writeString(this.f4504e);
            parcel.writeString(this.f4505f);
        }

        b(Parcel parcel) {
            this.f4500a = parcel.readInt();
            this.f4501b = parcel.readInt();
            this.f4502c = parcel.readString();
            this.f4503d = parcel.readString();
            this.f4504e = parcel.readString();
            this.f4505f = parcel.readString();
        }
    }

    r(Parcel parcel) {
        this.f4497a = parcel.readString();
        this.f4498b = parcel.readString();
        int i6 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i6);
        for (int i7 = 0; i7 < i6; i7++) {
            arrayList.add((b) parcel.readParcelable(b.class.getClassLoader()));
        }
        this.f4499c = Collections.unmodifiableList(arrayList);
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
        if (obj == null || r.class != obj.getClass()) {
            return false;
        }
        r rVar = (r) obj;
        return TextUtils.equals(this.f4497a, rVar.f4497a) && TextUtils.equals(this.f4498b, rVar.f4498b) && this.f4499c.equals(rVar.f4499c);
    }

    public int hashCode() {
        String str = this.f4497a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f4498b;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f4499c.hashCode();
    }

    public String toString() {
        String string;
        String str = this.f4497a;
        if (str != null) {
            String str2 = this.f4498b;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 5 + String.valueOf(str2).length());
            sb.append(" [");
            sb.append(str);
            sb.append(", ");
            sb.append(str2);
            sb.append("]");
            string = sb.toString();
        } else {
            string = HttpUrl.FRAGMENT_ENCODE_SET;
        }
        String strValueOf = String.valueOf(string);
        return strValueOf.length() != 0 ? "HlsTrackMetadataEntry".concat(strValueOf) : new String("HlsTrackMetadataEntry");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f4497a);
        parcel.writeString(this.f4498b);
        int size = this.f4499c.size();
        parcel.writeInt(size);
        for (int i7 = 0; i7 < size; i7++) {
            parcel.writeParcelable((Parcelable) this.f4499c.get(i7), 0);
        }
    }

    public r(String str, String str2, List list) {
        this.f4497a = str;
        this.f4498b = str2;
        this.f4499c = Collections.unmodifiableList(new ArrayList(list));
    }
}
