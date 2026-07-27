package com.netease.mobsec.grow;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.icinfo.fastjson.parser.JSONLexer;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f14136a;

    public k(IBinder iBinder) {
        this.f14136a = iBinder;
    }

    public boolean a(boolean z) throws Throwable {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(h.l(new char[]{138, 191, 170, 211, 165, 206, 250, 190, 202, 210, 196, 'n', 218, 222, 't', 139, '#', 175, 162, 190, 'Z', 242, 180, 142, 'k', '?', 3, '\n', 4, 239, 154, 156, '+', 'R', 226, 14, 221, 151, 27, 'K', 2, 239, 229, 159, JSONLexer.EOI, 243, '4', 'i', 207, 30, 4, '*', 195, '5', 180, 190, 234, '3', ']', 'y', '[', 194, '[', 170, 194, 148, 139, 254}, "̴ɾ̵˟ͧ˶"));
            parcelObtain.writeInt(z ? 1 : 0);
            try {
                this.f14136a.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                boolean z2 = parcelObtain2.readInt() != 0;
                parcelObtain2.recycle();
                parcelObtain.recycle();
                return z2;
            } catch (Throwable th) {
                th = th;
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f14136a;
    }

    public String f() throws Throwable {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(h.l(new char[]{248, '\"', 131, 127, 'K', 30, 'h', 27, 'c', ',', '\f', 222, 'h', 'y', 163, 'W', 28, 133, '`', 218, 131, 151, 237, 158, '7', 'h', 228, 'd', 11, '%', 'h', '{', 5, 140, 20, 220, 23, 187, 252, 'w', 220, 228, 238, 187, 4, 182, '\f', '[', 't', 137, 227, 229, 'j', 127, 'i', 'X', 5, 135, 186, 27, 182, 'd', '|', 247, '=', 222, 249, 'i'}, "ˉ̡͛͢ʪͻ"));
            try {
                this.f14136a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                String string = parcelObtain2.readString();
                parcelObtain2.recycle();
                parcelObtain.recycle();
                return string;
            } catch (Throwable th) {
                th = th;
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
