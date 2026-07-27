package com.samsung.android.deviceidservice;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
public interface IDeviceIdService extends IInterface {

    public static abstract class Stub extends Binder implements IDeviceIdService {

        private static class Proxy implements IDeviceIdService {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f17727a;

            Proxy(IBinder iBinder) {
                this.f17727a = iBinder;
            }

            @Override // com.samsung.android.deviceidservice.IDeviceIdService
            public native String a();

            @Override // com.samsung.android.deviceidservice.IDeviceIdService
            public native String a(String str);

            @Override // android.os.IInterface
            public native IBinder asBinder();

            @Override // com.samsung.android.deviceidservice.IDeviceIdService
            public native String b(String str);
        }

        public Stub() {
            attachInterface(this, "com.samsung.android.deviceidservice.IDeviceIdService");
        }

        public static native IDeviceIdService a(IBinder iBinder);

        @Override // android.os.Binder
        public native boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2);
    }

    String a();

    String a(String str);

    String b(String str);
}
