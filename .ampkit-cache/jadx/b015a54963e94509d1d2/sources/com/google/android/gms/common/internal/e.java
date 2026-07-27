package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import defpackage.pt5;

/* JADX INFO: loaded from: classes3.dex */
public interface e extends IInterface {

    public static abstract class a extends pt5 implements e {
        @NonNull
        public static e b(@NonNull IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            return iInterfaceQueryLocalInterface instanceof e ? (e) iInterfaceQueryLocalInterface : new c0(iBinder);
        }
    }

    @NonNull
    Account zzb() throws RemoteException;
}
