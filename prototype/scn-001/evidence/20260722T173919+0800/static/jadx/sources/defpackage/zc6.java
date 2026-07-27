package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.c;
import com.google.android.gms.common.internal.c;

/* JADX INFO: loaded from: classes3.dex */
public class zc6 extends c<ks5> {
    private final String I;
    protected final ru5<ks5> J;

    public zc6(Context context, Looper looper, c.a aVar, c.b bVar, String str, mx mxVar) {
        super(context, looper, 23, mxVar, aVar, bVar);
        this.J = new gf6(this);
        this.I = str;
    }

    @Override // com.google.android.gms.common.internal.b
    protected String A() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // com.google.android.gms.common.internal.b, com.google.android.gms.common.api.a.f
    public int k() {
        return 11925000;
    }

    @Override // com.google.android.gms.common.internal.b
    protected /* synthetic */ IInterface o(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return iInterfaceQueryLocalInterface instanceof ks5 ? (ks5) iInterfaceQueryLocalInterface : new ms5(iBinder);
    }

    @Override // com.google.android.gms.common.internal.b
    protected Bundle v() {
        Bundle bundle = new Bundle();
        bundle.putString("client_name", this.I);
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.b
    protected String z() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }
}
