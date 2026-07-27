package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.mm5;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class TelemetryData extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<TelemetryData> CREATOR = new mm5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private List f10496b;

    public TelemetryData(int i, @Nullable List list) {
        this.f10495a = i;
        this.f10496b = list;
    }

    public final void A(@NonNull MethodInvocation methodInvocation) {
        if (this.f10496b == null) {
            this.f10496b = new ArrayList();
        }
        this.f10496b.add(methodInvocation);
    }

    public final int q() {
        return this.f10495a;
    }

    @androidx.annotation.Nullable
    public final List w() {
        return this.f10496b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, this.f10495a);
        jb3.u(parcel, 2, this.f10496b, false);
        jb3.b(parcel, iA);
    }
}
