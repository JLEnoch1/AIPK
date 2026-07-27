package com.google.android.gms.common.moduleinstall.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import defpackage.j20;
import defpackage.jm2;
import defpackage.jp5;
import defpackage.mx;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends com.google.android.gms.common.internal.c {
    protected j(Context context, Looper looper, mx mxVar, j20 j20Var, jm2 jm2Var) {
        super(context, looper, 308, mxVar, j20Var, jm2Var);
    }

    @Override // com.google.android.gms.common.internal.b
    @NonNull
    protected final String A() {
        return "com.google.android.gms.chimera.container.moduleinstall.ModuleInstallService.START";
    }

    @Override // com.google.android.gms.common.internal.b
    protected final boolean D() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.b
    public final boolean M() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.b, com.google.android.gms.common.api.a.f
    public final int k() {
        return 17895000;
    }

    @Override // com.google.android.gms.common.internal.b
    @Nullable
    protected final /* synthetic */ IInterface o(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
        return iInterfaceQueryLocalInterface instanceof c ? (c) iInterfaceQueryLocalInterface : new c(iBinder);
    }

    @Override // com.google.android.gms.common.internal.b
    public final Feature[] r() {
        return jp5.f23143b;
    }

    @Override // com.google.android.gms.common.internal.b
    @NonNull
    protected final String z() {
        return "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService";
    }
}
