package com.bun.miitmdid.supplier.e;

import android.content.Context;
import com.bun.miitmdid.supplier.InnerIdSupplier;
import com.bun.miitmdid.utils.SupplierListener;

/* JADX INFO: loaded from: classes2.dex */
public class b implements InnerIdSupplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f7965a;

    /* JADX INFO: renamed from: com.bun.miitmdid.supplier.e.b$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SupplierListener f7966a;

        AnonymousClass1(SupplierListener supplierListener) {
            this.f7966a = supplierListener;
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    public b(Context context) {
        this.f7965a = context;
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
