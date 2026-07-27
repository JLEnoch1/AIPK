package com.bun.miitmdid.supplier.d;

import android.content.Context;
import com.bun.miitmdid.supplier.InnerIdSupplier;
import com.bun.miitmdid.utils.SupplierListener;
import com.zui.opendeviceidlibrary.OpenDeviceId;

/* JADX INFO: loaded from: classes2.dex */
public class a implements InnerIdSupplier, OpenDeviceId.CallBack {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OpenDeviceId f7962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SupplierListener f7963b;

    public a(Context context, SupplierListener supplierListener) {
        this.f7963b = supplierListener;
        this.f7962a = new OpenDeviceId(context, this);
    }

    @Override // com.bun.miitmdid.supplier.InnerIdSupplier
    public native void a(SupplierListener supplierListener);

    @Override // com.zui.opendeviceidlibrary.OpenDeviceId.CallBack
    public native void a(OpenDeviceId openDeviceId);

    @Override // com.bun.miitmdid.supplier.InnerIdSupplier
    public native boolean b();

    @Override // com.bun.miitmdid.supplier.IdSupplier
    public native String getAAID();

    @Override // com.bun.miitmdid.supplier.IdSupplier
    public native String getOAID();

    @Override // com.bun.miitmdid.supplier.InnerIdSupplier
    public native String getUDID();

    @Override // com.bun.miitmdid.supplier.IdSupplier
    public native String getVAID();

    @Override // com.bun.miitmdid.supplier.IdSupplier
    public native boolean isSupported();

    @Override // com.bun.miitmdid.supplier.IdSupplier
    public native void shutDown();
}
