package defpackage;

import android.content.Context;
import android.location.LocationManager;
import com.baidu.platform.comapi.map.MapController;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dx1 {
    public static boolean a(ex1 ex1Var, Context context) {
        LocationManager locationManager = (LocationManager) context.getSystemService(MapController.LOCATION_LAYER_TAG);
        return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
    }
}
