package com.netease.mobsec.grow;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
public interface f0 extends IInterface {

    public static abstract class a extends Binder implements f0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f14129a = 0;

        /* JADX INFO: renamed from: com.netease.mobsec.grow.f0$a$a, reason: collision with other inner class name */
        public static class C0529a implements f0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public IBinder f14130a;

            public C0529a(IBinder iBinder) {
                this.f14130a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f14130a;
            }

            @Override // com.netease.mobsec.grow.f0
            public String c() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.zui.deviceidservice.IDeviceidInterface");
                    if (!this.f14130a.transact(1, parcelObtain, parcelObtain2, 0)) {
                        int i = a.f14129a;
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

    String c();
}
