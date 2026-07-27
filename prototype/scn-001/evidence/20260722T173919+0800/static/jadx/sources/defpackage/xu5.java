package defpackage;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResult;
import defpackage.ry1;

/* JADX INFO: loaded from: classes3.dex */
final class xu5 extends ry1.a<LocationSettingsResult> {
    private final /* synthetic */ LocationSettingsRequest q;
    private final /* synthetic */ String r = null;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    xu5(uu5 uu5Var, c cVar, LocationSettingsRequest locationSettingsRequest, String str) {
        super(cVar);
        this.q = locationSettingsRequest;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ f83 c(Status status) {
        return new LocationSettingsResult(status);
    }

    @Override // com.google.android.gms.common.api.internal.b
    protected final /* synthetic */ void k(a.b bVar) throws RemoteException {
        ((ht5) bVar).i0(this.q, this, this.r);
    }
}
