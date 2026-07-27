package com.google.android.exoplayer2.drm;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import defpackage.mf;
import defpackage.or;
import defpackage.p54;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class DrmInitData implements Comparator<SchemeData>, Parcelable {
    public static final Parcelable.Creator<DrmInitData> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SchemeData[] f9381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f9383c;
    public final int d;

    public static final class SchemeData implements Parcelable {
        public static final Parcelable.Creator<SchemeData> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f9384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final UUID f9385b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final String f9386c;
        public final String d;

        @Nullable
        public final byte[] e;

        class a implements Parcelable.Creator<SchemeData> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SchemeData createFromParcel(Parcel parcel) {
                return new SchemeData(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SchemeData[] newArray(int i) {
                return new SchemeData[i];
            }
        }

        public SchemeData(UUID uuid, String str, @Nullable byte[] bArr) {
            this(uuid, null, str, bArr);
        }

        public boolean a(SchemeData schemeData) {
            return c() && !schemeData.c() && d(schemeData.f9385b);
        }

        @CheckResult
        public SchemeData b(@Nullable byte[] bArr) {
            return new SchemeData(this.f9385b, this.f9386c, this.d, bArr);
        }

        public boolean c() {
            return this.e != null;
        }

        public boolean d(UUID uuid) {
            return or.f24912a.equals(this.f9385b) || uuid.equals(this.f9385b);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object obj) {
            if (!(obj instanceof SchemeData)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            SchemeData schemeData = (SchemeData) obj;
            return p54.c(this.f9386c, schemeData.f9386c) && p54.c(this.d, schemeData.d) && p54.c(this.f9385b, schemeData.f9385b) && Arrays.equals(this.e, schemeData.e);
        }

        public int hashCode() {
            if (this.f9384a == 0) {
                int iHashCode = this.f9385b.hashCode() * 31;
                String str = this.f9386c;
                this.f9384a = ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.d.hashCode()) * 31) + Arrays.hashCode(this.e);
            }
            return this.f9384a;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.f9385b.getMostSignificantBits());
            parcel.writeLong(this.f9385b.getLeastSignificantBits());
            parcel.writeString(this.f9386c);
            parcel.writeString(this.d);
            parcel.writeByteArray(this.e);
        }

        public SchemeData(UUID uuid, @Nullable String str, String str2, @Nullable byte[] bArr) {
            this.f9385b = (UUID) mf.e(uuid);
            this.f9386c = str;
            this.d = (String) mf.e(str2);
            this.e = bArr;
        }

        SchemeData(Parcel parcel) {
            this.f9385b = new UUID(parcel.readLong(), parcel.readLong());
            this.f9386c = parcel.readString();
            this.d = (String) p54.j(parcel.readString());
            this.e = parcel.createByteArray();
        }
    }

    class a implements Parcelable.Creator<DrmInitData> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DrmInitData createFromParcel(Parcel parcel) {
            return new DrmInitData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DrmInitData[] newArray(int i) {
            return new DrmInitData[i];
        }
    }

    public DrmInitData(List<SchemeData> list) {
        this(null, false, (SchemeData[]) list.toArray(new SchemeData[0]));
    }

    private static boolean b(ArrayList<SchemeData> arrayList, int i, UUID uuid) {
        for (int i2 = 0; i2 < i; i2++) {
            if (arrayList.get(i2).f9385b.equals(uuid)) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public static DrmInitData d(@Nullable DrmInitData drmInitData, @Nullable DrmInitData drmInitData2) {
        String str;
        ArrayList arrayList = new ArrayList();
        if (drmInitData != null) {
            str = drmInitData.f9383c;
            for (SchemeData schemeData : drmInitData.f9381a) {
                if (schemeData.c()) {
                    arrayList.add(schemeData);
                }
            }
        } else {
            str = null;
        }
        if (drmInitData2 != null) {
            if (str == null) {
                str = drmInitData2.f9383c;
            }
            int size = arrayList.size();
            for (SchemeData schemeData2 : drmInitData2.f9381a) {
                if (schemeData2.c() && !b(arrayList, size, schemeData2.f9385b)) {
                    arrayList.add(schemeData2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new DrmInitData(str, arrayList);
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(SchemeData schemeData, SchemeData schemeData2) {
        UUID uuid = or.f24912a;
        return uuid.equals(schemeData.f9385b) ? uuid.equals(schemeData2.f9385b) ? 0 : 1 : schemeData.f9385b.compareTo(schemeData2.f9385b);
    }

    @CheckResult
    public DrmInitData c(@Nullable String str) {
        return p54.c(this.f9383c, str) ? this : new DrmInitData(str, false, this.f9381a);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SchemeData e(int i) {
        return this.f9381a[i];
    }

    @Override // java.util.Comparator
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DrmInitData.class != obj.getClass()) {
            return false;
        }
        DrmInitData drmInitData = (DrmInitData) obj;
        return p54.c(this.f9383c, drmInitData.f9383c) && Arrays.equals(this.f9381a, drmInitData.f9381a);
    }

    public DrmInitData f(DrmInitData drmInitData) {
        String str;
        String str2 = this.f9383c;
        mf.g(str2 == null || (str = drmInitData.f9383c) == null || TextUtils.equals(str2, str));
        String str3 = this.f9383c;
        if (str3 == null) {
            str3 = drmInitData.f9383c;
        }
        return new DrmInitData(str3, (SchemeData[]) p54.I0(this.f9381a, drmInitData.f9381a));
    }

    public int hashCode() {
        if (this.f9382b == 0) {
            String str = this.f9383c;
            this.f9382b = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f9381a);
        }
        return this.f9382b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9383c);
        parcel.writeTypedArray(this.f9381a, 0);
    }

    public DrmInitData(@Nullable String str, List<SchemeData> list) {
        this(str, false, (SchemeData[]) list.toArray(new SchemeData[0]));
    }

    public DrmInitData(SchemeData... schemeDataArr) {
        this((String) null, schemeDataArr);
    }

    public DrmInitData(@Nullable String str, SchemeData... schemeDataArr) {
        this(str, true, schemeDataArr);
    }

    private DrmInitData(@Nullable String str, boolean z, SchemeData... schemeDataArr) {
        this.f9383c = str;
        schemeDataArr = z ? (SchemeData[]) schemeDataArr.clone() : schemeDataArr;
        this.f9381a = schemeDataArr;
        this.d = schemeDataArr.length;
        Arrays.sort(schemeDataArr, this);
    }

    DrmInitData(Parcel parcel) {
        this.f9383c = parcel.readString();
        SchemeData[] schemeDataArr = (SchemeData[]) p54.j((SchemeData[]) parcel.createTypedArray(SchemeData.CREATOR));
        this.f9381a = schemeDataArr;
        this.d = schemeDataArr.length;
    }
}
