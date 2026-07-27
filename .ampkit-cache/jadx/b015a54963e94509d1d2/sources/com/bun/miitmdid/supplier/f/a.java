package com.bun.miitmdid.supplier.f;

import android.content.Context;
import com.bun.miitmdid.supplier.InnerIdSupplier;
import com.bun.miitmdid.utils.SupplierListener;
import com.heytap.openid.sdk.OpenIDSDK;

/* JADX INFO: loaded from: classes2.dex */
public class a implements InnerIdSupplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f7968a;

    /* JADX INFO: renamed from: com.bun.miitmdid.supplier.f.a$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SupplierListener f7969a;

        AnonymousClass1(SupplierListener supplierListener) {
            this.f7969a = supplierListener;
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    public a(Context context) {
        OpenIDSDK.a(context);
        this.f7968a = context;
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
