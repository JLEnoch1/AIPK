package com.bytedance.msdk.tl;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.baidu.platform.comapi.map.MapController;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    private static long j = 1800000;
    private static Handler xt = new Handler(Looper.getMainLooper());

    private static class j implements Callable<Location> {
        private LocationManager j;
        private String xt;

        public j(LocationManager locationManager, String str) {
            this.j = locationManager;
            this.xt = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Location call() throws Exception {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Location lastKnownLocation = this.j.getLastKnownLocation(this.xt);
            com.bytedance.msdk.j.up.cw.j("AdLocationUtils", "location:" + lastKnownLocation + ",getLastKnownLocation use time :" + (System.currentTimeMillis() - jCurrentTimeMillis));
            return lastKnownLocation;
        }
    }

    @Nullable
    private static up cw(Context context) {
        l lVarJ = l.j((String) null, context);
        float fXt = lVarJ.xt("latitude", -1.0f);
        float fXt2 = lVarJ.xt("longitude", -1.0f);
        if (fXt == -1.0f || fXt2 == -1.0f) {
            return null;
        }
        return new up(fXt, fXt2);
    }

    private static up r(final Context context) {
        final LocationManager locationManager = (LocationManager) context.getSystemService(MapController.LOCATION_LAYER_TAG);
        up upVar = null;
        if (locationManager != null) {
            try {
                Location locationJ = j(locationManager);
                if (locationJ != null && xt(locationJ)) {
                    xt(context, locationJ);
                    upVar = new up((float) locationJ.getLatitude(), (float) locationJ.getLongitude());
                }
                if (Looper.myLooper() != Looper.getMainLooper()) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.msdk.tl.m.1
                        @Override // java.lang.Runnable
                        public void run() {
                            m.xt(context, locationManager);
                        }
                    });
                } else {
                    xt(context, locationManager);
                }
            } catch (Throwable th) {
                if (com.bytedance.msdk.j.up.cw.xt()) {
                    com.bytedance.sdk.component.utils.vl.j(th);
                }
            }
        }
        return upVar;
    }

    private static boolean xt(Context context) {
        long jXt = l.j((String) null, context).xt("lbstime", -1L);
        return jXt == -1 || System.currentTimeMillis() - jXt > j;
    }

    private static String xt(LocationManager locationManager) {
        if (locationManager.isProviderEnabled("gps")) {
            return "gps";
        }
        if (locationManager.isProviderEnabled("network")) {
            return "network";
        }
        if (locationManager.isProviderEnabled("passive")) {
            return "passive";
        }
        return null;
    }

    @Nullable
    public static up j(Context context) {
        if (!com.bytedance.msdk.core.j.qv().p().j()) {
            return null;
        }
        Context context2 = context == null ? com.bytedance.msdk.core.xt.getContext() : context.getApplicationContext();
        if (context2 == null) {
            return null;
        }
        up upVarCw = cw(context2);
        if (!xt(context2)) {
            return upVarCw;
        }
        int iJ = com.bytedance.msdk.core.vl.cw.j(context2, "android.permission.ACCESS_FINE_LOCATION");
        int iJ2 = com.bytedance.msdk.core.vl.cw.j(context2, "android.permission.ACCESS_COARSE_LOCATION");
        if (iJ == 0 || iJ2 == 0) {
            return r(context2);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void xt(final Context context, final LocationManager locationManager) {
        if (context == null || locationManager == null) {
            return;
        }
        final LocationListener locationListener = new LocationListener() { // from class: com.bytedance.msdk.tl.m.2
            @Override // android.location.LocationListener
            public void onLocationChanged(Location location) {
                if (location != null && m.xt(location)) {
                    m.xt(context, location);
                }
                m.xt(locationManager, this);
            }

            @Override // android.location.LocationListener
            public void onProviderDisabled(String str) {
            }

            @Override // android.location.LocationListener
            public void onProviderEnabled(String str) {
            }

            @Override // android.location.LocationListener
            public void onStatusChanged(String str, int i, Bundle bundle) {
            }
        };
        try {
            String strXt = xt(locationManager);
            if (TextUtils.isEmpty(strXt)) {
                return;
            }
            locationManager.requestSingleUpdate(strXt, locationListener, Looper.getMainLooper());
            xt.postDelayed(new Runnable() { // from class: com.bytedance.msdk.tl.m.3
                @Override // java.lang.Runnable
                public void run() {
                    m.xt(locationManager, locationListener);
                }
            }, 30000L);
        } catch (Throwable th) {
            if (com.bytedance.msdk.j.up.cw.xt()) {
                com.bytedance.sdk.component.utils.vl.j(th);
            }
            xt(locationManager, locationListener);
        }
    }

    private static Location j(LocationManager locationManager) {
        Location locationJ = j(locationManager, "gps");
        if (locationJ == null) {
            locationJ = j(locationManager, "network");
        }
        return locationJ == null ? j(locationManager, "passive") : locationJ;
    }

    private static Location j(LocationManager locationManager, String str) {
        try {
            FutureTask futureTask = new FutureTask(new j(locationManager, str));
            com.bytedance.msdk.j.up.m.r(futureTask);
            Location location = (Location) futureTask.get(1L, TimeUnit.SECONDS);
            com.bytedance.msdk.j.up.cw.j("AdLocationUtils", "location:".concat(String.valueOf(location)));
            return location;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void xt(LocationManager locationManager, LocationListener locationListener) {
        if (locationManager == null || locationListener == null) {
            return;
        }
        try {
            locationManager.removeUpdates(locationListener);
        } catch (Throwable th) {
            if (com.bytedance.msdk.j.up.cw.xt()) {
                com.bytedance.sdk.component.utils.vl.j(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void xt(Context context, Location location) {
        if (xt(location)) {
            l lVarJ = l.j((String) null, context);
            lVarJ.j("latitude", (float) location.getLatitude());
            lVarJ.j("longitude", (float) location.getLongitude());
            lVarJ.j("lbstime", System.currentTimeMillis());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean xt(Location location) {
        return (location.getLatitude() == 0.0d || location.getLongitude() == 0.0d) ? false : true;
    }
}
