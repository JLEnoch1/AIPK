package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.k16;
import defpackage.mz2;
import defpackage.rl2;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityTransitionRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ActivityTransitionRequest> CREATOR = new k16();
    public static final Comparator<ActivityTransition> d = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<ActivityTransition> f10956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f10957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<ClientIdentity> f10958c;

    public ActivityTransitionRequest(List<ActivityTransition> list, @Nullable String str, @Nullable List<ClientIdentity> list2) {
        mz2.l(list, "transitions can't be null");
        mz2.b(list.size() > 0, "transitions can't be empty.");
        TreeSet treeSet = new TreeSet(d);
        for (ActivityTransition activityTransition : list) {
            mz2.b(treeSet.add(activityTransition), String.format("Found duplicated transition: %s.", activityTransition));
        }
        this.f10956a = Collections.unmodifiableList(list);
        this.f10957b = str;
        this.f10958c = list2 == null ? Collections.emptyList() : Collections.unmodifiableList(list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ActivityTransitionRequest activityTransitionRequest = (ActivityTransitionRequest) obj;
            if (rl2.a(this.f10956a, activityTransitionRequest.f10956a) && rl2.a(this.f10957b, activityTransitionRequest.f10957b) && rl2.a(this.f10958c, activityTransitionRequest.f10958c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.f10956a.hashCode() * 31;
        String str = this.f10957b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        List<ClientIdentity> list = this.f10958c;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f10956a);
        String str = this.f10957b;
        String strValueOf2 = String.valueOf(this.f10958c);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 61 + String.valueOf(str).length() + strValueOf2.length());
        sb.append("ActivityTransitionRequest [mTransitions=");
        sb.append(strValueOf);
        sb.append(", mTag='");
        sb.append(str);
        sb.append('\'');
        sb.append(", mClients=");
        sb.append(strValueOf2);
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.u(parcel, 1, this.f10956a, false);
        jb3.q(parcel, 2, this.f10957b, false);
        jb3.u(parcel, 3, this.f10958c, false);
        jb3.b(parcel, iA);
    }
}
