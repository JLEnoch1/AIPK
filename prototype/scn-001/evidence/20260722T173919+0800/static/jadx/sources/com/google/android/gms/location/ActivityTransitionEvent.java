package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.rl2;
import defpackage.wx5;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityTransitionEvent extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ActivityTransitionEvent> CREATOR = new wx5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f10955c;

    public ActivityTransitionEvent(int i, int i2, long j) {
        DetectedActivity.r(i);
        ActivityTransition.A(i2);
        this.f10953a = i;
        this.f10954b = i2;
        this.f10955c = j;
    }

    public int A() {
        return this.f10954b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityTransitionEvent)) {
            return false;
        }
        ActivityTransitionEvent activityTransitionEvent = (ActivityTransitionEvent) obj;
        return this.f10953a == activityTransitionEvent.f10953a && this.f10954b == activityTransitionEvent.f10954b && this.f10955c == activityTransitionEvent.f10955c;
    }

    public int hashCode() {
        return rl2.b(Integer.valueOf(this.f10953a), Integer.valueOf(this.f10954b), Long.valueOf(this.f10955c));
    }

    public int q() {
        return this.f10953a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int i = this.f10953a;
        StringBuilder sb2 = new StringBuilder(24);
        sb2.append("ActivityType ");
        sb2.append(i);
        sb.append(sb2.toString());
        sb.append(" ");
        int i2 = this.f10954b;
        StringBuilder sb3 = new StringBuilder(26);
        sb3.append("TransitionType ");
        sb3.append(i2);
        sb.append(sb3.toString());
        sb.append(" ");
        long j = this.f10955c;
        StringBuilder sb4 = new StringBuilder(41);
        sb4.append("ElapsedRealTimeNanos ");
        sb4.append(j);
        sb.append(sb4.toString());
        return sb.toString();
    }

    public long w() {
        return this.f10955c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, q());
        jb3.j(parcel, 2, A());
        jb3.l(parcel, 3, w());
        jb3.b(parcel, iA);
    }
}
