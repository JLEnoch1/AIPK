package com.netease.mobsec.grow;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
public interface e extends IInterface {

    public static abstract class a extends Binder implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f14124a = 0;

        /* JADX INFO: renamed from: com.netease.mobsec.grow.e$a$a, reason: collision with other inner class name */
        public static class C0527a implements e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public IBinder f14125a;

            public C0527a(IBinder iBinder) {
                this.f14125a = iBinder;
            }

            @Override // com.netease.mobsec.grow.e
            public String a(String str, String str2, String str3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    if (!this.f14125a.transact(1, parcelObtain, parcelObtain2, 0)) {
                        int i = a.f14124a;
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
                return this.f14125a;
            }
        }
    }

    String a(String str, String str2, String str3);
}
