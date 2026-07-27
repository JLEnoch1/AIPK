package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import androidx.core.location.LocationRequestCompat;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.util.VisibleForTesting;
import defpackage.jb3;
import defpackage.rl2;

/* JADX INFO: loaded from: classes3.dex */
public final class LocationRequest extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationRequest> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f10970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f10971c;
    private boolean d;
    private long e;
    private int f;
    private float g;
    private long h;

    public LocationRequest() {
        this.f10969a = 102;
        this.f10970b = 3600000L;
        this.f10971c = TTAdConstant.AD_MAX_EVENT_TIME;
        this.d = false;
        this.e = LocationRequestCompat.PASSIVE_INTERVAL;
        this.f = Integer.MAX_VALUE;
        this.g = 0.0f;
        this.h = 0L;
    }

    LocationRequest(int i, long j, long j2, boolean z, long j3, int i2, float f, long j4) {
        this.f10969a = i;
        this.f10970b = j;
        this.f10971c = j2;
        this.d = z;
        this.e = j3;
        this.f = i2;
        this.g = f;
        this.h = j4;
    }

    private static void E(long j) {
        if (j >= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(38);
        sb.append("invalid interval: ");
        sb.append(j);
        throw new IllegalArgumentException(sb.toString());
    }

    @VisibleForTesting
    public final LocationRequest A(int i) {
        if (i == 100 || i == 102 || i == 104 || i == 105) {
            this.f10969a = i;
            return this;
        }
        StringBuilder sb = new StringBuilder(28);
        sb.append("invalid quality: ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    @VisibleForTesting
    public final LocationRequest D(float f) {
        if (f >= 0.0f) {
            this.g = f;
            return this;
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("invalid displacement: ");
        sb.append(f);
        throw new IllegalArgumentException(sb.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationRequest)) {
            return false;
        }
        LocationRequest locationRequest = (LocationRequest) obj;
        return this.f10969a == locationRequest.f10969a && this.f10970b == locationRequest.f10970b && this.f10971c == locationRequest.f10971c && this.d == locationRequest.d && this.e == locationRequest.e && this.f == locationRequest.f && this.g == locationRequest.g && q() == locationRequest.q();
    }

    public final int hashCode() {
        return rl2.b(Integer.valueOf(this.f10969a), Long.valueOf(this.f10970b), Float.valueOf(this.g), Long.valueOf(this.h));
    }

    public final long q() {
        long j = this.h;
        long j2 = this.f10970b;
        return j < j2 ? j2 : j;
    }

    public final LocationRequest r(long j) {
        E(j);
        this.d = true;
        this.f10971c = j;
        return this;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request[");
        int i = this.f10969a;
        sb.append(i != 100 ? i != 102 ? i != 104 ? i != 105 ? "???" : "PRIORITY_NO_POWER" : "PRIORITY_LOW_POWER" : "PRIORITY_BALANCED_POWER_ACCURACY" : "PRIORITY_HIGH_ACCURACY");
        if (this.f10969a != 105) {
            sb.append(" requested=");
            sb.append(this.f10970b);
            sb.append("ms");
        }
        sb.append(" fastest=");
        sb.append(this.f10971c);
        sb.append("ms");
        if (this.h > this.f10970b) {
            sb.append(" maxWait=");
            sb.append(this.h);
            sb.append("ms");
        }
        if (this.g > 0.0f) {
            sb.append(" smallestDisplacement=");
            sb.append(this.g);
            sb.append("m");
        }
        long j = this.e;
        if (j != LocationRequestCompat.PASSIVE_INTERVAL) {
            long jElapsedRealtime = j - SystemClock.elapsedRealtime();
            sb.append(" expireIn=");
            sb.append(jElapsedRealtime);
            sb.append("ms");
        }
        if (this.f != Integer.MAX_VALUE) {
            sb.append(" num=");
            sb.append(this.f);
        }
        sb.append(']');
        return sb.toString();
    }

    public final LocationRequest w(long j) {
        E(j);
        this.f10970b = j;
        if (!this.d) {
            this.f10971c = (long) (j / 6.0d);
        }
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, this.f10969a);
        jb3.l(parcel, 2, this.f10970b);
        jb3.l(parcel, 3, this.f10971c);
        jb3.c(parcel, 4, this.d);
        jb3.l(parcel, 5, this.e);
        jb3.j(parcel, 6, this.f);
        jb3.g(parcel, 7, this.g);
        jb3.l(parcel, 8, this.h);
        jb3.b(parcel, iA);
    }
}
