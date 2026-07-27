package com.netease.mobsec.grow;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
public interface e0 extends IInterface {

    public static abstract class a extends Binder implements e0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f14126a = 0;

        /* JADX INFO: renamed from: com.netease.mobsec.grow.e0$a$a, reason: collision with other inner class name */
        public static class C0528a implements e0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public IBinder f14127a;

            public C0528a(IBinder iBinder) {
                this.f14127a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f14127a;
            }

            @Override // com.netease.mobsec.grow.e0
            public boolean d() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                    if (!this.f14127a.transact(2, parcelObtain, parcelObtain2, 0)) {
                        int i = a.f14126a;
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.netease.mobsec.grow.e0
            public String e() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                    if (!this.f14127a.transact(1, parcelObtain, parcelObtain2, 0)) {
                        int i = a.f14126a;
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }

    boolean d();

    String e();
}
