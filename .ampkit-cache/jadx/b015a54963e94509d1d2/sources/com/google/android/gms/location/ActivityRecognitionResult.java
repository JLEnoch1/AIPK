package com.google.android.gms.location;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.mz2;
import defpackage.rl2;
import defpackage.ut5;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityRecognitionResult extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<ActivityRecognitionResult> CREATOR = new ut5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<DetectedActivity> f10948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f10949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f10950c;
    private int d;
    private Bundle e;

    public ActivityRecognitionResult(List<DetectedActivity> list, long j, long j2, int i, Bundle bundle) {
        mz2.b(list != null && list.size() > 0, "Must have at least 1 detected activity");
        mz2.b(j > 0 && j2 > 0, "Must set times");
        this.f10948a = list;
        this.f10949b = j;
        this.f10950c = j2;
        this.d = i;
        this.e = bundle;
    }

    private static boolean d(Bundle bundle, Bundle bundle2) {
        if (bundle == null && bundle2 == null) {
            return true;
        }
        if ((bundle == null && bundle2 != null) || ((bundle != null && bundle2 == null) || bundle.size() != bundle2.size())) {
            return false;
        }
        for (String str : bundle.keySet()) {
            if (!bundle2.containsKey(str)) {
                return false;
            }
            if (bundle.get(str) == null) {
                if (bundle2.get(str) != null) {
                    return false;
                }
            } else if (bundle.get(str) instanceof Bundle) {
                if (!d(bundle.getBundle(str), bundle2.getBundle(str))) {
                    return false;
                }
            } else if (!bundle.get(str).equals(bundle2.get(str))) {
                return false;
            }
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ActivityRecognitionResult activityRecognitionResult = (ActivityRecognitionResult) obj;
            if (this.f10949b == activityRecognitionResult.f10949b && this.f10950c == activityRecognitionResult.f10950c && this.d == activityRecognitionResult.d && rl2.a(this.f10948a, activityRecognitionResult.f10948a) && d(this.e, activityRecognitionResult.e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return rl2.b(Long.valueOf(this.f10949b), Long.valueOf(this.f10950c), Integer.valueOf(this.d), this.f10948a, this.e);
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f10948a);
        long j = this.f10949b;
        long j2 = this.f10950c;
        StringBuilder sb = new StringBuilder(strValueOf.length() + 124);
        sb.append("ActivityRecognitionResult [probableActivities=");
        sb.append(strValueOf);
        sb.append(", timeMillis=");
        sb.append(j);
        sb.append(", elapsedRealtimeMillis=");
        sb.append(j2);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.u(parcel, 1, this.f10948a, false);
        jb3.l(parcel, 2, this.f10949b);
        jb3.l(parcel, 3, this.f10950c);
        jb3.j(parcel, 4, this.d);
        jb3.d(parcel, 5, this.e, false);
        jb3.b(parcel, iA);
    }
}
