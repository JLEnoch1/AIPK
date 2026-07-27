package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import defpackage.aw5;
import defpackage.qp5;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 extends qp5 implements e {
    c0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
    }

    @Override // com.google.android.gms.common.internal.e
    public final Account zzb() throws RemoteException {
        Parcel parcelA = a(2, f());
        Account account = (Account) aw5.a(parcelA, Account.CREATOR);
        parcelA.recycle();
        return account;
    }
}
