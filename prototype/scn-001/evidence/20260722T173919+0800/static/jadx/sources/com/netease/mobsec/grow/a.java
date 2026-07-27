package com.netease.mobsec.grow;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: com.netease.mobsec.grow.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0521a extends Binder implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f14110a = 0;

        /* JADX INFO: renamed from: com.netease.mobsec.grow.a$a$a, reason: collision with other inner class name */
        public static class C0522a implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public IBinder f14111a;

            public C0522a(IBinder iBinder) {
                this.f14111a = iBinder;
            }

            @Override // com.netease.mobsec.grow.a
            public String a() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.android.creator.IdsSupplier");
                    if (!this.f14111a.transact(2, parcelObtain, parcelObtain2, 0)) {
                        int i = AbstractBinderC0521a.f14110a;
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f14111a;
            }
        }
    }

    String a();
}
