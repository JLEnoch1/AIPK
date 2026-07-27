package defpackage;

import com.google.android.gms.common.api.c;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResult;

/* JADX INFO: loaded from: classes3.dex */
public final class uu5 implements ki3 {
    @Override // defpackage.ki3
    public final qr2<LocationSettingsResult> a(c cVar, LocationSettingsRequest locationSettingsRequest) {
        return cVar.a(new xu5(this, cVar, locationSettingsRequest, null));
    }
}
