package com.bun.miitmdid.supplier.sumsung;

import android.content.Context;
import com.bun.miitmdid.supplier.InnerIdSupplier;
import com.bun.miitmdid.supplier.sumsung.SumsungCore;
import com.bun.miitmdid.utils.SupplierListener;

/* JADX INFO: loaded from: classes2.dex */
public class a implements InnerIdSupplier, SumsungCore.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SupplierListener f7987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SumsungCore f7988b;

    public a(Context context, SupplierListener supplierListener) {
        this.f7987a = supplierListener;
        this.f7988b = new SumsungCore(context, this);
    }

    @Override // com.bun.miitmdid.supplier.sumsung.SumsungCore.a
    public native void a(SumsungCore sumsungCore);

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
