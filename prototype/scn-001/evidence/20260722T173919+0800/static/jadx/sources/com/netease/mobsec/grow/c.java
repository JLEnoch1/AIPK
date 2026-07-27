package com.netease.mobsec.grow;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
public interface c extends IInterface {

    public static abstract class a extends Binder implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f14115a = 0;

        /* JADX INFO: renamed from: com.netease.mobsec.grow.c$a$a, reason: collision with other inner class name */
        public static class C0524a implements c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public IBinder f14116a;

            public C0524a(IBinder iBinder) {
                this.f14116a = iBinder;
            }

            @Override // com.netease.mobsec.grow.c
            public String a() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                    if (!this.f14116a.transact(2, parcelObtain, parcelObtain2, 0)) {
                        int i = a.f14115a;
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
                return this.f14116a;
            }
        }
    }

    String a();
}
