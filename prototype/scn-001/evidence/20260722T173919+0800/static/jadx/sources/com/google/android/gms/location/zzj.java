package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import androidx.core.location.LocationRequestCompat;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.rl2;

/* JADX INFO: loaded from: classes3.dex */
public final class zzj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzj> CREATOR = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f10997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f10998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f10999c;
    private long d;
    private int e;

    public zzj() {
        this(true, 50L, 0.0f, LocationRequestCompat.PASSIVE_INTERVAL, Integer.MAX_VALUE);
    }

    zzj(boolean z, long j, float f, long j2, int i) {
        this.f10997a = z;
        this.f10998b = j;
        this.f10999c = f;
        this.d = j2;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzj)) {
            return false;
        }
        zzj zzjVar = (zzj) obj;
        return this.f10997a == zzjVar.f10997a && this.f10998b == zzjVar.f10998b && Float.compare(this.f10999c, zzjVar.f10999c) == 0 && this.d == zzjVar.d && this.e == zzjVar.e;
    }

    public final int hashCode() {
        return rl2.b(Boolean.valueOf(this.f10997a), Long.valueOf(this.f10998b), Float.valueOf(this.f10999c), Long.valueOf(this.d), Integer.valueOf(this.e));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DeviceOrientationRequest[mShouldUseMag=");
        sb.append(this.f10997a);
        sb.append(" mMinimumSamplingPeriodMs=");
        sb.append(this.f10998b);
        sb.append(" mSmallestAngleChangeRadians=");
        sb.append(this.f10999c);
        long j = this.d;
        if (j != LocationRequestCompat.PASSIVE_INTERVAL) {
            long jElapsedRealtime = j - SystemClock.elapsedRealtime();
            sb.append(" expireIn=");
            sb.append(jElapsedRealtime);
            sb.append("ms");
        }
        if (this.e != Integer.MAX_VALUE) {
            sb.append(" num=");
            sb.append(this.e);
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.c(parcel, 1, this.f10997a);
        jb3.l(parcel, 2, this.f10998b);
        jb3.g(parcel, 3, this.f10999c);
        jb3.l(parcel, 4, this.d);
        jb3.j(parcel, 5, this.e);
        jb3.b(parcel, iA);
    }
}
