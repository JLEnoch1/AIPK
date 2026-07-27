package defpackage;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.baseflow.geolocator.errors.ErrorCodes;
import com.baseflow.geolocator.location.LocationAccuracyStatus;

/* JADX INFO: loaded from: classes2.dex */
public class bx1 {
    public LocationAccuracyStatus a(Context context, gp0 gp0Var) {
        if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            return LocationAccuracyStatus.precise;
        }
        if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            return LocationAccuracyStatus.reduced;
        }
        gp0Var.a(ErrorCodes.permissionDenied);
        return null;
    }
}
