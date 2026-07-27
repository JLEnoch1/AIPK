package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import defpackage.if1;
import defpackage.jf1;

/* JADX INFO: loaded from: classes3.dex */
final class n implements jf1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f10510a;

    n(IBinder iBinder) {
        this.f10510a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f10510a;
    }

    @Override // defpackage.jf1
    public final void k0(if1 if1Var, @Nullable GetServiceRequest getServiceRequest) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            parcelObtain.writeStrongBinder(if1Var != null ? if1Var.asBinder() : null);
            if (getServiceRequest != null) {
                parcelObtain.writeInt(1);
                x.a(getServiceRequest, parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            this.f10510a.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
