package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.mz2;
import defpackage.v36;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityTransitionResult extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ActivityTransitionResult> CREATOR = new v36();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<ActivityTransitionEvent> f10959a;

    public ActivityTransitionResult(List<ActivityTransitionEvent> list) {
        mz2.l(list, "transitionEvents list can't be null.");
        if (!list.isEmpty()) {
            for (int i = 1; i < list.size(); i++) {
                mz2.a(list.get(i).w() >= list.get(i + (-1)).w());
            }
        }
        this.f10959a = Collections.unmodifiableList(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f10959a.equals(((ActivityTransitionResult) obj).f10959a);
    }

    public int hashCode() {
        return this.f10959a.hashCode();
    }

    public List<ActivityTransitionEvent> q() {
        return this.f10959a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.u(parcel, 1, q(), false);
        jb3.b(parcel, iA);
    }
}
