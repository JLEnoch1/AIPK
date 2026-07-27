package com.bytedance.sdk.openadsdk.core.rn;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapController;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class r {
    private static volatile cw cw = null;
    private static long j = 1800000;
    private static volatile long r = 0;
    private static volatile long up = 0;
    private static long xt = 60000;

    private static class j implements Callable<com.bytedance.sdk.openadsdk.i.cw.cw.cw> {
        private j() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public com.bytedance.sdk.openadsdk.i.cw.cw.cw call() throws Exception {
            return com.bytedance.sdk.openadsdk.core.oq.i().w().g();
        }
    }

    private static class xt implements Callable<Location> {
        private LocationManager j;
        private String xt;

        public xt(LocationManager locationManager, String str) {
            this.j = locationManager;
            this.xt = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Location call() throws Exception {
            System.currentTimeMillis();
            Location lastKnownLocation = this.j.getLastKnownLocation(this.xt);
            System.currentTimeMillis();
            return lastKnownLocation;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void cw() {
        com.bytedance.sdk.component.oq.ae.xt(new com.bytedance.sdk.component.oq.g("getLocation c") { // from class: com.bytedance.sdk.openadsdk.core.rn.r.3
            @Override // java.lang.Runnable
            public void run() {
                cw cwVarXt = r.xt(com.bytedance.sdk.openadsdk.core.v.getContext());
                long unused = r.r = 0L;
                if (cwVarXt != null) {
                    cw unused2 = r.cw = cwVarXt;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("latitude", Float.toString(cwVarXt.j));
                        jSONObject.put("longitude", Float.toString(cwVarXt.xt));
                        jSONObject.put("lbstime", cwVarXt.cw);
                        String string = jSONObject.toString();
                        String strXt = com.bytedance.sdk.component.utils.j.xt(string);
                        com.bytedance.sdk.openadsdk.core.cw.r.j().r("sdk_ad_location", string);
                        com.bytedance.sdk.openadsdk.core.cw.r.j().r("new_sdk_ad_location", strXt);
                    } catch (JSONException e) {
                        com.bytedance.sdk.component.utils.vl.j(e);
                    }
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static com.bytedance.sdk.openadsdk.i.cw.cw.cw m() {
        try {
            final com.bytedance.sdk.component.oq.tl tlVar = new com.bytedance.sdk.component.oq.tl(new j(), 1, 2);
            com.bytedance.sdk.component.oq.ae.xt(new com.bytedance.sdk.component.oq.g("getLastKnownLocation") { // from class: com.bytedance.sdk.openadsdk.core.rn.r.6
                @Override // java.lang.Runnable
                public void run() {
                    tlVar.run();
                }
            });
            return (com.bytedance.sdk.openadsdk.i.cw.cw.cw) tlVar.get(1L, TimeUnit.SECONDS);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean r() {
        return System.currentTimeMillis() - up > j;
    }

    private static boolean up() {
        return System.currentTimeMillis() - r > xt;
    }

    private static LocationManager cw(Context context) {
        try {
            return (LocationManager) context.getSystemService(MapController.LOCATION_LAYER_TAG);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static cw xt(final Context context) {
        cw cwVar = null;
        if (!com.bytedance.sdk.openadsdk.core.oq.i().w().j()) {
            try {
                com.bytedance.sdk.openadsdk.i.cw.cw.cw cwVarM = m();
                if (cwVarM != null) {
                    return new cw(Double.valueOf(cwVarM.j()).floatValue(), Double.valueOf(cwVarM.xt()).floatValue(), System.currentTimeMillis());
                }
            } catch (Throwable unused) {
            }
            return null;
        }
        final LocationManager locationManagerCw = cw(context);
        if (locationManagerCw != null) {
            try {
                Location locationJ = j(locationManagerCw);
                if (locationJ != null && xt(locationJ)) {
                    cwVar = new cw((float) locationJ.getLatitude(), (float) locationJ.getLongitude(), System.currentTimeMillis());
                }
                com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rn.r.4
                    @Override // java.lang.Runnable
                    public void run() {
                        r.xt(context, locationManagerCw);
                    }
                });
            } catch (Throwable th) {
                if (com.bytedance.sdk.component.utils.vl.cw()) {
                    com.bytedance.sdk.component.utils.vl.j(th);
                }
            }
        }
        return cwVar;
    }

    public static cw j() {
        return j(!com.bytedance.sdk.openadsdk.core.cw.j.xt());
    }

    public static cw j(boolean z) {
        if ((cw != null && !r()) || !up()) {
            return cw;
        }
        String strCw = com.bytedance.sdk.component.utils.j.cw(com.bytedance.sdk.openadsdk.core.cw.r.j().r("new_sdk_ad_location", 2147483647L));
        if (strCw != null) {
            try {
                JSONObject jSONObject = new JSONObject(strCw);
                String strOptString = jSONObject.optString("latitude");
                String strOptString2 = jSONObject.optString("longitude");
                long jOptLong = jSONObject.optLong("lbstime");
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                    cw = new cw(Float.valueOf(strOptString).floatValue(), Float.valueOf(strOptString2).floatValue(), jOptLong);
                    up = jOptLong;
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.vl.j(th);
            }
            if (z) {
                return cw;
            }
        }
        if (cw != null && !r()) {
            return cw;
        }
        com.bytedance.sdk.openadsdk.i.cw.cw.r rVarW = com.bytedance.sdk.openadsdk.core.oq.i().w();
        if (!rVarW.j()) {
            com.bytedance.sdk.openadsdk.i.cw.cw.cw cwVarG = rVarW.g();
            if (cwVarG != null) {
                up = System.currentTimeMillis();
                cw = new cw((float) cwVarG.j(), (float) cwVarG.xt(), System.currentTimeMillis());
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                if (cw != null) {
                    jSONObject2.put("latitude", Float.toString(cw.j));
                    jSONObject2.put("longitude", Float.toString(cw.xt));
                    jSONObject2.put("lbstime", cw.cw);
                }
                String string = jSONObject2.toString();
                String strXt = com.bytedance.sdk.component.utils.j.xt(string);
                com.bytedance.sdk.openadsdk.core.cw.r.j().r("sdk_ad_location", string);
                com.bytedance.sdk.openadsdk.core.cw.r.j().r("new_sdk_ad_location", strXt);
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.vl.j(e);
            }
            return cw;
        }
        up = System.currentTimeMillis();
        r = System.currentTimeMillis();
        if (com.bytedance.sdk.openadsdk.core.r.j.tl()) {
            new com.bytedance.sdk.openadsdk.core.r.xt("device_locate").j(5).j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rn.r.2
                @Override // java.lang.Runnable
                public void run() {
                    long unused = r.r = 0L;
                }
            }).xt(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rn.r.1
                @Override // java.lang.Runnable
                public void run() {
                    r.cw();
                }
            });
        } else {
            cw();
        }
        return cw;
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

    /* JADX INFO: Access modifiers changed from: private */
    public static void xt(Context context, final LocationManager locationManager) {
        if (context == null || locationManager == null) {
            return;
        }
        final LocationListener locationListener = new LocationListener() { // from class: com.bytedance.sdk.openadsdk.core.rn.r.7
            @Override // android.location.LocationListener
            public void onLocationChanged(Location location) {
                if (location != null) {
                    r.xt(location);
                }
                r.xt(locationManager, this);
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
            if (TextUtils.isEmpty(xt(locationManager))) {
                return;
            }
            locationManager.requestSingleUpdate("network", locationListener, Looper.myLooper());
            com.bytedance.sdk.component.utils.tl.j().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rn.r.8
                @Override // java.lang.Runnable
                public void run() {
                    r.xt(locationManager, locationListener);
                }
            }, 30000L);
        } catch (Throwable th) {
            if (com.bytedance.sdk.component.utils.vl.cw()) {
                com.bytedance.sdk.component.utils.vl.j(th);
            }
            xt(locationManager, locationListener);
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
            if (com.bytedance.sdk.component.utils.vl.cw()) {
                com.bytedance.sdk.component.utils.vl.j(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean xt(Location location) {
        return (location.getLatitude() == 0.0d || location.getLongitude() == 0.0d) ? false : true;
    }

    private static Location j(LocationManager locationManager) {
        Location locationJ = j(locationManager, "gps");
        if (locationJ == null) {
            locationJ = j(locationManager, "network");
        }
        return locationJ == null ? j(locationManager, "passive") : locationJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Location j(LocationManager locationManager, String str) {
        try {
            final com.bytedance.sdk.component.oq.tl tlVar = new com.bytedance.sdk.component.oq.tl(new xt(locationManager, str), 1, 2);
            com.bytedance.sdk.component.oq.ae.xt(new com.bytedance.sdk.component.oq.g("getLastKnownLocation") { // from class: com.bytedance.sdk.openadsdk.core.rn.r.5
                @Override // java.lang.Runnable
                public void run() {
                    tlVar.run();
                }
            });
            return (Location) tlVar.get(1L, TimeUnit.SECONDS);
        } catch (Throwable unused) {
            return null;
        }
    }
}
