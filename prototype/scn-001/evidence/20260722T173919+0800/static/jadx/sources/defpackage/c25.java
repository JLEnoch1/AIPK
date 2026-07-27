package defpackage;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.platform.comapi.map.MapController;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.accs.AccsState;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.bt;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import defpackage.i65;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class c25 implements i65.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f2381a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f2382b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f2383c = true;
    public static volatile boolean d = true;
    public static volatile boolean e = true;
    public static volatile boolean f = true;
    public static Context g = null;
    public static JSONObject h = null;
    public static JSONObject i = null;
    public static JSONObject j = null;
    public static JSONObject k = null;
    public static volatile boolean l = false;
    public static Map<String, Integer> m;
    public static LocationListener n;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f2384a;

        public a(c25 c25Var, String str) {
            this.f2384a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            eb5.a(c25.g, "https://yumao.puata.info/cc_info", this.f2384a);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f2385a;

        public b(c25 c25Var, String str) {
            this.f2385a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            eb5.a(c25.g, "https://yumao.puata.info/cc_info", this.f2385a);
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f2386a;

        public c(c25 c25Var, String str) {
            this.f2386a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            eb5.a(c25.g, "https://yumao.puata.info/cc_info", this.f2386a);
        }
    }

    public static class d implements LocationListener {
        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            boolean unused = c25.l = true;
            try {
                double latitude = location.getLatitude();
                double longitude = location.getLongitude();
                long time = location.getTime();
                double altitude = location.hasAltitude() ? location.getAltitude() : 0.0d;
                double speed = location.hasSpeed() ? location.getSpeed() : 0.0d;
                JSONObject jSONObject = new JSONObject();
                c25.j = jSONObject;
                jSONObject.put("lat", latitude);
                c25.j.put("lng", longitude);
                c25.j.put("alt", altitude);
                c25.j.put("acc", speed);
                c25.j.put("lts", time);
                i65.b(c25.g, 203, e.f2387a, c25.k);
            } catch (Throwable unused2) {
            }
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
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c25 f2387a = new c25();
    }

    static {
        HashMap map = new HashMap();
        m = map;
        map.put(com.umeng.ccg.a.f18610b, 101);
        m.put(com.umeng.ccg.a.f18611c, 102);
        m.put(com.umeng.ccg.a.d, 103);
        m.put(com.umeng.ccg.a.e, 104);
        n = new d();
    }

    public static JSONObject a(Context context) {
        JSONObject jSONObject = h;
        if (jSONObject != null && jSONObject.length() > 0) {
            return h;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("os", AnalyticsConstants.SDK_TYPE);
            jSONObject2.put("dm", Build.MODEL);
            jSONObject2.put("av", DeviceConfig.getAppVersionName(context));
            jSONObject2.put(bt.g, UMUtils.getUMId(context));
            jSONObject2.put("ov", Build.VERSION.RELEASE);
            jSONObject2.put("chn", UMUtils.getChannel(context));
            if (UMUtils.getActiveUser(context) == null || UMUtils.getActiveUser(context).length != 2) {
                jSONObject2.put("puid", "");
            } else {
                jSONObject2.put("puid", UMUtils.getActiveUser(context)[1]);
            }
            jSONObject2.put(bt.af, UMUtils.getZid(context));
            jSONObject2.put(AccsState.SDK_VERSION, d34.a());
            jSONObject2.put("ak", UMUtils.getAppkey(context));
            jSONObject2.put("idfa", DeviceConfig.getIdfa(context));
            jSONObject2.put("db", Build.BRAND);
            jSONObject2.put("aid", DeviceConfig.getAndroidId(context));
            jSONObject2.put("oaid", DeviceConfig.getOaid(context));
            jSONObject2.put(Constants.KEY_IMEI, DeviceConfig.getImeiNew(context));
            jSONObject2.put("boa", Build.BOARD);
            jSONObject2.put("mant", Build.TIME);
            String[] localeInfo = DeviceConfig.getLocaleInfo(context);
            jSONObject2.put("ct", localeInfo[0]);
            jSONObject2.put("lang", localeInfo[1]);
            jSONObject2.put("tz", DeviceConfig.getTimeZone(context));
            jSONObject2.put("pkg", DeviceConfig.getPackageName(context));
            jSONObject2.put("disn", DeviceConfig.getAppName(context));
            String[] networkAccessMode = DeviceConfig.getNetworkAccessMode(context);
            if ("Wi-Fi".equals(networkAccessMode[0])) {
                jSONObject2.put("ac", "wifi");
            } else if ("2G/3G".equals(networkAccessMode[0])) {
                jSONObject2.put("ac", "2G/3G");
            } else {
                jSONObject2.put("ac", "unknown");
            }
            if (!"".equals(networkAccessMode[1])) {
                jSONObject2.put("ast", networkAccessMode[1]);
            }
            jSONObject2.put("nt", DeviceConfig.getNetworkType(context));
            String deviceToken = UMUtils.getDeviceToken(context);
            if (!TextUtils.isEmpty(deviceToken)) {
                jSONObject2.put(RemoteMessageConst.DEVICE_TOKEN, deviceToken);
            }
            h = jSONObject2;
        } catch (Throwable unused) {
        }
        return h;
    }

    public static void b(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject2 == null) {
            return;
        }
        try {
            Object objOptString = jSONObject2.optString(com.umeng.ccg.a.u);
            String strOptString = jSONObject2.optString("sdk");
            jSONObject.put(com.umeng.ccg.a.u, objOptString);
            String[] strArrSplit = strOptString.split(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP);
            JSONArray jSONArray = new JSONArray();
            for (String str : strArrSplit) {
                jSONArray.put(str);
            }
            jSONObject.put("sdk", jSONArray);
        } catch (Throwable unused) {
        }
    }

    @Override // i65.a
    public void a(Object obj, int i2) {
        LocationManager locationManager;
        JSONArray jSONArrayB;
        LocationManager locationManager2;
        Future<?> future;
        String str = "network";
        JSONObject jSONObject = null;
        if (i2 == 202) {
            if (l) {
                return;
            }
            Context context = g;
            LocationListener locationListener = n;
            if (context != null && locationListener != null) {
                try {
                    if (x35.g(context, "android.permission.ACCESS_FINE_LOCATION") && x35.g(context, "android.permission.ACCESS_COARSE_LOCATION") && (locationManager = (LocationManager) context.getSystemService(MapController.LOCATION_LAYER_TAG)) != null) {
                        locationManager.removeUpdates(locationListener);
                    }
                } catch (Throwable unused) {
                }
            }
            j = null;
            i65.b(g, 203, e.f2387a, k);
            return;
        }
        try {
            if (i2 != 203) {
                switch (i2) {
                    case 101:
                        if (x35.j().booleanValue() && obj != null && (obj instanceof JSONObject)) {
                            JSONArray jSONArrayM = f2383c ? x35.m(g) : null;
                            JSONArray jSONArrayN = d ? x35.n(g) : null;
                            if (jSONArrayM != null || jSONArrayN != null) {
                                JSONObject jSONObjectA = a(g);
                                b(jSONObjectA, (JSONObject) obj);
                                try {
                                    JSONObject jSONObject2 = new JSONObject(jSONObjectA.toString());
                                    if (jSONArrayM != null) {
                                        try {
                                            jSONObject2.put("wifi", jSONArrayM);
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    if (jSONArrayN != null) {
                                        jSONObject2.put("wifi_list", jSONArrayN);
                                    }
                                    jSONObject = jSONObject2;
                                    break;
                                } catch (Throwable unused3) {
                                }
                                rg5.c(new a(this, jSONObject.toString()), 0L, TimeUnit.SECONDS);
                            }
                        }
                        break;
                    case 102:
                        if (x35.j().booleanValue() && e && obj != null && (obj instanceof JSONObject) && (jSONArrayB = x35.b(g)) != null && jSONArrayB.length() > 0) {
                            JSONObject jSONObjectA2 = a(g);
                            b(jSONObjectA2, (JSONObject) obj);
                            try {
                                JSONObject jSONObject3 = new JSONObject(jSONObjectA2.toString());
                                try {
                                    jSONObject3.put("bs", jSONArrayB);
                                    break;
                                } catch (Throwable unused4) {
                                }
                                jSONObject = jSONObject3;
                            } catch (Throwable unused5) {
                            }
                            rg5.c(new b(this, jSONObject.toString()), 0L, TimeUnit.SECONDS);
                        }
                        break;
                    case 103:
                        if (x35.j().booleanValue() && obj != null && (obj instanceof JSONObject)) {
                            k = (JSONObject) obj;
                            if (f2382b) {
                                i = x35.k(g);
                            }
                            if (f2381a) {
                                Context context2 = g;
                                LocationListener locationListener2 = n;
                                if (context2 != null && locationListener2 != null) {
                                    try {
                                        if (x35.g(context2, "android.permission.ACCESS_FINE_LOCATION") && x35.g(context2, "android.permission.ACCESS_COARSE_LOCATION") && (locationManager2 = (LocationManager) context2.getSystemService(MapController.LOCATION_LAYER_TAG)) != null) {
                                            List<String> providers = locationManager2.getProviders(true);
                                            if (providers.contains("gps")) {
                                                str = "gps";
                                            } else if (providers.contains("network")) {
                                            }
                                            locationManager2.requestSingleUpdate(str, locationListener2, (Looper) null);
                                        }
                                        break;
                                    } catch (Throwable unused6) {
                                    }
                                }
                                i65.a(g, 256, 202, e.f2387a, k, 30000L);
                            } else {
                                i65.b(g, 203, e.f2387a, k);
                            }
                        }
                        break;
                    case 104:
                        Log.i("CCG", "recv Dispatch.CL_APL msg.");
                        if (!f) {
                            Log.i("CCG", "apl switch is off, ignore collect trigger.");
                            break;
                        } else if (obj != null && (obj instanceof JSONObject)) {
                            JSONObject jSONObject4 = (JSONObject) obj;
                            WeakReference<Future<?>> weakReference = x35.f27644b;
                            if (weakReference == null || (future = weakReference.get()) == null || future.isDone() || future.isCancelled()) {
                                x35.f27644b = new WeakReference<>(rg5.a(new kf5(jSONObject4)));
                            }
                            break;
                        }
                        break;
                }
                return;
            }
            if ((i == null && j == null) || obj == null || !(obj instanceof JSONObject)) {
                return;
            }
            JSONObject jSONObjectA3 = a(g);
            b(jSONObjectA3, k);
            JSONArray jSONArrayC = x35.c(i, j);
            try {
                JSONObject jSONObject5 = new JSONObject(jSONObjectA3.toString());
                try {
                    jSONObject5.put("lbs", jSONArrayC);
                } catch (Throwable unused7) {
                }
                jSONObject = jSONObject5;
            } catch (Throwable unused8) {
            }
            rg5.c(new c(this, jSONObject.toString()), 0L, TimeUnit.SECONDS);
        } catch (Throwable unused9) {
        }
    }
}
