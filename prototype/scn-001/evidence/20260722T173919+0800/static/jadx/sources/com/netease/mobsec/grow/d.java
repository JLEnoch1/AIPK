package com.netease.mobsec.grow;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
public interface d extends IInterface {

    public static abstract class a extends Binder implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f14120a = 0;

        /* JADX INFO: renamed from: com.netease.mobsec.grow.d$a$a, reason: collision with other inner class name */
        public static class C0525a implements d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public IBinder f14121a;

            public C0525a(IBinder iBinder) {
                this.f14121a = iBinder;
            }

            @Override // com.netease.mobsec.grow.d
            public String a(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
                    parcelObtain.writeString(str);
                    if (!this.f14121a.transact(4, parcelObtain, parcelObtain2, 0)) {
                        int i = a.f14120a;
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
                return this.f14121a;
            }
        }
    }

    String a(String str);
}
