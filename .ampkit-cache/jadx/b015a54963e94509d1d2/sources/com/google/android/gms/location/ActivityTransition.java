package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.mz2;
import defpackage.rl2;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityTransition extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ActivityTransition> CREATOR = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10952b;

    ActivityTransition(int i, int i2) {
        this.f10951a = i;
        this.f10952b = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0006  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A(int i) {
        boolean z;
        if (i >= 0) {
            z = i <= 1;
        }
        StringBuilder sb = new StringBuilder(41);
        sb.append("Transition type ");
        sb.append(i);
        sb.append(" is not valid.");
        mz2.b(z, sb.toString());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityTransition)) {
            return false;
        }
        ActivityTransition activityTransition = (ActivityTransition) obj;
        return this.f10951a == activityTransition.f10951a && this.f10952b == activityTransition.f10952b;
    }

    public int hashCode() {
        return rl2.b(Integer.valueOf(this.f10951a), Integer.valueOf(this.f10952b));
    }

    public int q() {
        return this.f10951a;
    }

    public String toString() {
        int i = this.f10951a;
        int i2 = this.f10952b;
        StringBuilder sb = new StringBuilder(75);
        sb.append("ActivityTransition [mActivityType=");
        sb.append(i);
        sb.append(", mTransitionType=");
        sb.append(i2);
        sb.append(']');
        return sb.toString();
    }

    public int w() {
        return this.f10952b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, q());
        jb3.j(parcel, 2, w());
        jb3.b(parcel, iA);
    }
}
