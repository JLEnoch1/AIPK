package com.google.android.gms.internal.location;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.or5;
import defpackage.po6;
import defpackage.xp6;

/* JADX INFO: loaded from: classes3.dex */
public final class zzo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzo> CREATOR = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zzm f10645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private po6 f10646c;
    private or5 d;

    zzo(int i, zzm zzmVar, IBinder iBinder, IBinder iBinder2) {
        this.f10644a = i;
        this.f10645b = zzmVar;
        or5 aVar = null;
        this.f10646c = iBinder == null ? null : xp6.b(iBinder);
        if (iBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder2.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            aVar = iInterfaceQueryLocalInterface instanceof or5 ? (or5) iInterfaceQueryLocalInterface : new a(iBinder2);
        }
        this.d = aVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, this.f10644a);
        jb3.o(parcel, 2, this.f10645b, i, false);
        po6 po6Var = this.f10646c;
        jb3.i(parcel, 3, po6Var == null ? null : po6Var.asBinder(), false);
        or5 or5Var = this.d;
        jb3.i(parcel, 4, or5Var != null ? or5Var.asBinder() : null, false);
        jb3.b(parcel, iA);
    }
}
