package com.netease.mobsec.grow;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
public interface b extends IInterface {

    public static abstract class a extends Binder implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f14112a = 0;

        /* JADX INFO: renamed from: com.netease.mobsec.grow.b$a$a, reason: collision with other inner class name */
        public static class C0523a implements b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public IBinder f14113a;

            public C0523a(IBinder iBinder) {
                this.f14113a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f14113a;
            }

            @Override // com.netease.mobsec.grow.b
            public String b() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                    if (!this.f14113a.transact(3, parcelObtain, parcelObtain2, 0)) {
                        int i = a.f14112a;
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
