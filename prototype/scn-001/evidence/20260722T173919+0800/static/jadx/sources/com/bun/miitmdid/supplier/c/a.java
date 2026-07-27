package com.bun.miitmdid.supplier.c;

import android.content.Context;
import com.bun.miitmdid.supplier.InnerIdSupplier;
import com.bun.miitmdid.utils.SupplierListener;

/* JADX INFO: loaded from: classes2.dex */
public class a implements InnerIdSupplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f7961a;

    public a(Context context) {
        this.f7961a = context;
    }

    @Override // com.bun.miitmdid.supplier.InnerIdSupplier
    public native void a(SupplierListener supplierListener);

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
