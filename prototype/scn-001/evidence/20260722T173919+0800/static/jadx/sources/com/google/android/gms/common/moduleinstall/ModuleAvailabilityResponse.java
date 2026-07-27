package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.gm5;
import defpackage.jb3;

/* JADX INFO: loaded from: classes3.dex */
public class ModuleAvailabilityResponse extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ModuleAvailabilityResponse> CREATOR = new gm5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f10537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10538b;

    public ModuleAvailabilityResponse(boolean z, int i) {
        this.f10537a = z;
        this.f10538b = i;
    }

    public boolean q() {
        return this.f10537a;
    }

    public int w() {
        return this.f10538b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.c(parcel, 1, q());
        jb3.j(parcel, 2, w());
        jb3.b(parcel, iA);
    }
}
