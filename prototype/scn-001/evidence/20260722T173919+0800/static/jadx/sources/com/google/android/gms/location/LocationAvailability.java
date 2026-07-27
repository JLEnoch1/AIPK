package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.rl2;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class LocationAvailability extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    private int f10966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    private int f10967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f10968c;
    private int d;
    private zzaj[] e;

    LocationAvailability(int i, int i2, int i3, long j, zzaj[] zzajVarArr) {
        this.d = i;
        this.f10966a = i2;
        this.f10967b = i3;
        this.f10968c = j;
        this.e = zzajVarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && LocationAvailability.class == obj.getClass()) {
            LocationAvailability locationAvailability = (LocationAvailability) obj;
            if (this.f10966a == locationAvailability.f10966a && this.f10967b == locationAvailability.f10967b && this.f10968c == locationAvailability.f10968c && this.d == locationAvailability.d && Arrays.equals(this.e, locationAvailability.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return rl2.b(Integer.valueOf(this.d), Integer.valueOf(this.f10966a), Integer.valueOf(this.f10967b), Long.valueOf(this.f10968c), this.e);
    }

    public final boolean q() {
        return this.d < 1000;
    }

    public final String toString() {
        boolean zQ = q();
        StringBuilder sb = new StringBuilder(48);
        sb.append("LocationAvailability[isLocationAvailable: ");
        sb.append(zQ);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, this.f10966a);
        jb3.j(parcel, 2, this.f10967b);
        jb3.l(parcel, 3, this.f10968c);
        jb3.j(parcel, 4, this.d);
        jb3.t(parcel, 5, this.e, i, false);
        jb3.b(parcel, iA);
    }
}
