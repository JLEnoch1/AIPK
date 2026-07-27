package com.google.android.exoplayer2.drm;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.exoplayer2.util.s0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Comparator, Parcelable {
    public static final Parcelable.Creator<k> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b[] f3829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3832d;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public k createFromParcel(Parcel parcel) {
            return new k(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public k[] newArray(int i6) {
            return new k[i6];
        }
    }

    public static final class b implements Parcelable {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f3833a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final UUID f3834b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f3835c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f3836d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f3837e;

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

        b(Parcel parcel) {
            this.f3834b = new UUID(parcel.readLong(), parcel.readLong());
            this.f3835c = parcel.readString();
            this.f3836d = (String) s0.j(parcel.readString());
            this.f3837e = parcel.createByteArray();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean e(b bVar) {
            return g() && !bVar.g() && h(bVar.f3834b);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            b bVar = (b) obj;
            return s0.c(this.f3835c, bVar.f3835c) && s0.c(this.f3836d, bVar.f3836d) && s0.c(this.f3834b, bVar.f3834b) && Arrays.equals(this.f3837e, bVar.f3837e);
        }

        public b f(byte[] bArr) {
            return new b(this.f3834b, this.f3835c, this.f3836d, bArr);
        }

        public boolean g() {
            return this.f3837e != null;
        }

        public boolean h(UUID uuid) {
            return com.google.android.exoplayer2.p.f4076a.equals(this.f3834b) || uuid.equals(this.f3834b);
        }

        public int hashCode() {
            if (this.f3833a == 0) {
                int iHashCode = this.f3834b.hashCode() * 31;
                String str = this.f3835c;
                this.f3833a = ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f3836d.hashCode()) * 31) + Arrays.hashCode(this.f3837e);
            }
            return this.f3833a;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            parcel.writeLong(this.f3834b.getMostSignificantBits());
            parcel.writeLong(this.f3834b.getLeastSignificantBits());
            parcel.writeString(this.f3835c);
            parcel.writeString(this.f3836d);
            parcel.writeByteArray(this.f3837e);
        }

        public b(UUID uuid, String str, String str2, byte[] bArr) {
            this.f3834b = (UUID) com.google.android.exoplayer2.util.a.e(uuid);
            this.f3835c = str;
            this.f3836d = (String) com.google.android.exoplayer2.util.a.e(str2);
            this.f3837e = bArr;
        }

        public b(UUID uuid, String str, byte[] bArr) {
            this(uuid, null, str, bArr);
        }
    }

    k(Parcel parcel) {
        this.f3831c = parcel.readString();
        b[] bVarArr = (b[]) s0.j((b[]) parcel.createTypedArray(b.CREATOR));
        this.f3829a = bVarArr;
        this.f3832d = bVarArr.length;
    }

    private static boolean f(ArrayList arrayList, int i6, UUID uuid) {
        for (int i7 = 0; i7 < i6; i7++) {
            if (((b) arrayList.get(i7)).f3834b.equals(uuid)) {
                return true;
            }
        }
        return false;
    }

    public static k h(k kVar, k kVar2) {
        String str;
        ArrayList arrayList = new ArrayList();
        if (kVar != null) {
            str = kVar.f3831c;
            for (b bVar : kVar.f3829a) {
                if (bVar.g()) {
                    arrayList.add(bVar);
                }
            }
        } else {
            str = null;
        }
        if (kVar2 != null) {
            if (str == null) {
                str = kVar2.f3831c;
            }
            int size = arrayList.size();
            for (b bVar2 : kVar2.f3829a) {
                if (bVar2.g() && !f(arrayList, size, bVar2.f3834b)) {
                    arrayList.add(bVar2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new k(str, arrayList);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compare(b bVar, b bVar2) {
        UUID uuid = com.google.android.exoplayer2.p.f4076a;
        return uuid.equals(bVar.f3834b) ? uuid.equals(bVar2.f3834b) ? 0 : 1 : bVar.f3834b.compareTo(bVar2.f3834b);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        return s0.c(this.f3831c, kVar.f3831c) && Arrays.equals(this.f3829a, kVar.f3829a);
    }

    public k g(String str) {
        return s0.c(this.f3831c, str) ? this : new k(str, false, this.f3829a);
    }

    public int hashCode() {
        if (this.f3830b == 0) {
            String str = this.f3831c;
            this.f3830b = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f3829a);
        }
        return this.f3830b;
    }

    public b i(int i6) {
        return this.f3829a[i6];
    }

    public k j(k kVar) {
        String str;
        String str2 = this.f3831c;
        com.google.android.exoplayer2.util.a.g(str2 == null || (str = kVar.f3831c) == null || TextUtils.equals(str2, str));
        String str3 = this.f3831c;
        if (str3 == null) {
            str3 = kVar.f3831c;
        }
        return new k(str3, (b[]) s0.x0(this.f3829a, kVar.f3829a));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f3831c);
        parcel.writeTypedArray(this.f3829a, 0);
    }

    public k(String str, List list) {
        this(str, false, (b[]) list.toArray(new b[0]));
    }

    private k(String str, boolean z5, b... bVarArr) {
        this.f3831c = str;
        bVarArr = z5 ? (b[]) bVarArr.clone() : bVarArr;
        this.f3829a = bVarArr;
        this.f3832d = bVarArr.length;
        Arrays.sort(bVarArr, this);
    }

    public k(String str, b... bVarArr) {
        this(str, true, bVarArr);
    }

    public k(List list) {
        this(null, false, (b[]) list.toArray(new b[0]));
    }

    public k(b... bVarArr) {
        this((String) null, bVarArr);
    }
}
