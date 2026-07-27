package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.c;

/* JADX INFO: loaded from: classes3.dex */
public final class ap5 extends c {
    private final et3 I;

    public ap5(Context context, Looper looper, mx mxVar, et3 et3Var, j20 j20Var, jm2 jm2Var) {
        super(context, looper, 270, mxVar, j20Var, jm2Var);
        this.I = et3Var;
    }

    @Override // com.google.android.gms.common.internal.b
    @NonNull
    protected final String A() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // com.google.android.gms.common.internal.b
    protected final boolean D() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.b, com.google.android.gms.common.api.a.f
    public final int k() {
        return 203400000;
    }

    @Override // com.google.android.gms.common.internal.b
    @Nullable
    protected final /* synthetic */ IInterface o(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof po5 ? (po5) iInterfaceQueryLocalInterface : new po5(iBinder);
    }

    @Override // com.google.android.gms.common.internal.b
    public final Feature[] r() {
        return io5.f22826b;
    }

    @Override // com.google.android.gms.common.internal.b
    protected final Bundle v() {
        return this.I.b();
    }

    @Override // com.google.android.gms.common.internal.b
    @NonNull
    protected final String z() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }
}
