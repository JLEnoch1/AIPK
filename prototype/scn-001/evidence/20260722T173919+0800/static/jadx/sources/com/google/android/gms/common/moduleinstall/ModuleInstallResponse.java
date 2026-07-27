package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.wn5;

/* JADX INFO: loaded from: classes3.dex */
public class ModuleInstallResponse extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ModuleInstallResponse> CREATOR = new wn5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f10541b;

    public ModuleInstallResponse(int i) {
        this(i, false);
    }

    public int q() {
        return this.f10540a;
    }

    public final boolean w() {
        return this.f10541b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, q());
        jb3.c(parcel, 2, this.f10541b);
        jb3.b(parcel, iA);
    }

    public ModuleInstallResponse(int i, boolean z) {
        this.f10540a = i;
        this.f10541b = z;
    }
}
