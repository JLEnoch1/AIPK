package com.google.android.gms.common.moduleinstall;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.qm5;

/* JADX INFO: loaded from: classes3.dex */
public class ModuleInstallIntentResponse extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ModuleInstallIntentResponse> CREATOR = new qm5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final PendingIntent f10539a;

    public ModuleInstallIntentResponse(@Nullable PendingIntent pendingIntent) {
        this.f10539a = pendingIntent;
    }

    @Nullable
    public PendingIntent q() {
        return this.f10539a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.o(parcel, 1, q(), i, false);
        jb3.b(parcel, iA);
    }
}
