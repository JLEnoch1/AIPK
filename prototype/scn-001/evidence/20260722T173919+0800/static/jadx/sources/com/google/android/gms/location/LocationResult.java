package com.google.android.gms.location;

import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class LocationResult extends AbstractSafeParcelable implements ReflectedParcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<Location> f10973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final List<Location> f10972b = Collections.emptyList();
    public static final Parcelable.Creator<LocationResult> CREATOR = new c();

    LocationResult(List<Location> list) {
        this.f10973a = list;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LocationResult)) {
            return false;
        }
        LocationResult locationResult = (LocationResult) obj;
        if (locationResult.f10973a.size() != this.f10973a.size()) {
            return false;
        }
        Iterator<Location> it = locationResult.f10973a.iterator();
        Iterator<Location> it2 = this.f10973a.iterator();
        while (it.hasNext()) {
            if (it2.next().getTime() != it.next().getTime()) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        Iterator<Location> it = this.f10973a.iterator();
        int i = 17;
        while (it.hasNext()) {
            long time = it.next().getTime();
            i = (i * 31) + ((int) (time ^ (time >>> 32)));
        }
        return i;
    }

    public final Location q() {
        int size = this.f10973a.size();
        if (size == 0) {
            return null;
        }
        return this.f10973a.get(size - 1);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f10973a);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 27);
        sb.append("LocationResult[locations: ");
        sb.append(strValueOf);
        sb.append("]");
        return sb.toString();
    }

    @NonNull
    public final List<Location> w() {
        return this.f10973a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.u(parcel, 1, w(), false);
        jb3.b(parcel, iA);
    }
}
