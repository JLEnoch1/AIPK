package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.mz2;

/* JADX INFO: loaded from: classes3.dex */
public final class Scope extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<Scope> CREATOR = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f10339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10340b;

    Scope(int i, String str) {
        mz2.f(str, "scopeUri must not be null or empty");
        this.f10339a = i;
        this.f10340b = str;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Scope) {
            return this.f10340b.equals(((Scope) obj).f10340b);
        }
        return false;
    }

    public int hashCode() {
        return this.f10340b.hashCode();
    }

    @NonNull
    public String q() {
        return this.f10340b;
    }

    @NonNull
    public String toString() {
        return this.f10340b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int i2 = this.f10339a;
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, i2);
        jb3.q(parcel, 2, q(), false);
        jb3.b(parcel, iA);
    }

    public Scope(@NonNull String str) {
        this(1, str);
    }
}
