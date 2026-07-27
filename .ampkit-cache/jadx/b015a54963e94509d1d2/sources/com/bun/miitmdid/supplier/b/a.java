package com.bun.miitmdid.supplier.b;

import android.content.Context;
import com.bun.miitmdid.supplier.InnerIdSupplier;
import com.bun.miitmdid.utils.SupplierListener;

/* JADX INFO: loaded from: classes2.dex */
public class a implements InnerIdSupplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f7956a;
    private boolean f = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f7957b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f7958c = "";
    private String d = "";
    private String e = "";

    /* JADX INFO: renamed from: com.bun.miitmdid.supplier.b.a$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SupplierListener f7959a;

        AnonymousClass1(SupplierListener supplierListener) {
            this.f7959a = supplierListener;
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    public a(Context context) {
        this.f7956a = context;
    }

    static native /* synthetic */ Context a(a aVar);

    static native /* synthetic */ String a(a aVar, String str);

    static native /* synthetic */ boolean a(a aVar, boolean z);

    static native /* synthetic */ String b(a aVar);

    static native /* synthetic */ boolean c(a aVar);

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
