package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.jw5;
import defpackage.rl2;

/* JADX INFO: loaded from: classes3.dex */
public class Feature extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<Feature> CREATOR = new jw5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    private final int f10332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f10333c;

    public Feature(@NonNull String str, int i, long j) {
        this.f10331a = str;
        this.f10332b = i;
        this.f10333c = j;
    }

    public Feature(@NonNull String str, long j) {
        this.f10331a = str;
        this.f10333c = j;
        this.f10332b = -1;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof Feature) {
            Feature feature = (Feature) obj;
            if (((q() != null && q().equals(feature.q())) || (q() == null && feature.q() == null)) && w() == feature.w()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return rl2.b(q(), Long.valueOf(w()));
    }

    @NonNull
    public String q() {
        return this.f10331a;
    }

    @NonNull
    public final String toString() {
        rl2.a aVarC = rl2.c(this);
        aVarC.a("name", q());
        aVarC.a("version", Long.valueOf(w()));
        return aVarC.toString();
    }

    public long w() {
        long j = this.f10333c;
        return j == -1 ? this.f10332b : j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.q(parcel, 1, q(), false);
        jb3.j(parcel, 2, this.f10332b);
        jb3.l(parcel, 3, w());
        jb3.b(parcel, iA);
    }
}
