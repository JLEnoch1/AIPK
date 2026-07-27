package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.at6;
import defpackage.bx6;
import defpackage.cu6;
import defpackage.jb3;
import defpackage.nw6;
import defpackage.or5;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbf> CREATOR = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zzbd f10636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private nw6 f10637c;
    private PendingIntent d;
    private at6 e;
    private or5 f;

    zzbf(int i, zzbd zzbdVar, IBinder iBinder, PendingIntent pendingIntent, IBinder iBinder2, IBinder iBinder3) {
        this.f10635a = i;
        this.f10636b = zzbdVar;
        or5 aVar = null;
        this.f10637c = iBinder == null ? null : bx6.b(iBinder);
        this.d = pendingIntent;
        this.e = iBinder2 == null ? null : cu6.b(iBinder2);
        if (iBinder3 != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            aVar = iInterfaceQueryLocalInterface instanceof or5 ? (or5) iInterfaceQueryLocalInterface : new a(iBinder3);
        }
        this.f = aVar;
    }

    public static zzbf d(at6 at6Var, @Nullable or5 or5Var) {
        return new zzbf(2, null, null, null, at6Var.asBinder(), or5Var != null ? or5Var.asBinder() : null);
    }

    public static zzbf g(nw6 nw6Var, @Nullable or5 or5Var) {
        return new zzbf(2, null, nw6Var.asBinder(), null, null, or5Var != null ? or5Var.asBinder() : null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, this.f10635a);
        jb3.o(parcel, 2, this.f10636b, i, false);
        nw6 nw6Var = this.f10637c;
        jb3.i(parcel, 3, nw6Var == null ? null : nw6Var.asBinder(), false);
        jb3.o(parcel, 4, this.d, i, false);
        at6 at6Var = this.e;
        jb3.i(parcel, 5, at6Var == null ? null : at6Var.asBinder(), false);
        or5 or5Var = this.f;
        jb3.i(parcel, 6, or5Var != null ? or5Var.asBinder() : null, false);
        jb3.b(parcel, iA);
    }
}
