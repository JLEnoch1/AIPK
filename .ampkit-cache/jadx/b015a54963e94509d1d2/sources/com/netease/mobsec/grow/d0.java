package com.netease.mobsec.grow;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
public interface d0 extends IInterface {

    public static abstract class a extends Binder implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f14122a = 0;

        /* JADX INFO: renamed from: com.netease.mobsec.grow.d0$a$a, reason: collision with other inner class name */
        public static class C0526a implements d0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public IBinder f14123a;

            public C0526a(IBinder iBinder) {
                this.f14123a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f14123a;
            }

            @Override // com.netease.mobsec.grow.d0
            public String b() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.samsung.android.deviceidservice.IDeviceIdService");
                    if (!this.f14123a.transact(1, parcelObtain, parcelObtain2, 0)) {
                        int i = a.f14122a;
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

    String b();
}
