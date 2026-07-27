package com.baidu.location.b;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.location.Address;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.LocationClientOption;
import com.baidu.platform.comapi.map.MapController;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class g {
    private static char[] s = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_.".toCharArray();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f4065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f4066b;
    private Context d;
    private TelephonyManager e;
    private WifiManager g;
    private String i;
    private String j;
    private LocationClientOption k;
    private a l;
    private String n;
    private String o;
    private boolean p;
    private com.baidu.location.f.a f = new com.baidu.location.f.a();
    private com.baidu.location.f.k h = null;
    private String m = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    b f4067c = new b();
    private String q = null;
    private long r = 0;
    private boolean t = false;
    private long u = 0;
    private boolean v = false;

    public interface a {
        void onReceiveLocation(BDLocation bDLocation);
    }

    class b extends com.baidu.location.h.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        LocationManager f4070b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        a f4071c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f4069a = null;
        boolean d = false;

        private class a implements LocationListener {
            private a() {
            }

            @Override // android.location.LocationListener
            public void onLocationChanged(Location location) {
                b.this.c();
                b.this.d = true;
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

        b() {
            this.dB = new HashMap();
        }

        private void a() {
            try {
                this.f4070b = (LocationManager) g.this.d.getSystemService(MapController.LOCATION_LAYER_TAG);
                a aVar = new a();
                this.f4071c = aVar;
                LocationManager locationManager = this.f4070b;
                if (locationManager != null) {
                    try {
                        locationManager.requestLocationUpdates("network", 1000L, 0.0f, aVar, Looper.getMainLooper());
                    } catch (SecurityException e) {
                        e.printStackTrace();
                    }
                }
            } catch (Throwable unused) {
            }
        }

        private void a(BDLocation bDLocation) {
            try {
                if (bDLocation.hasAddr()) {
                    Address address = bDLocation.getAddress();
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(address.country);
                    stringBuffer.append(";");
                    stringBuffer.append(address.countryCode);
                    stringBuffer.append(";");
                    stringBuffer.append(address.province);
                    stringBuffer.append(";");
                    stringBuffer.append(address.city);
                    stringBuffer.append(";");
                    stringBuffer.append(address.cityCode);
                    stringBuffer.append(";");
                    stringBuffer.append(address.district);
                    stringBuffer.append(";");
                    stringBuffer.append(address.street);
                    stringBuffer.append(";");
                    stringBuffer.append(address.streetNumber);
                    stringBuffer.append(";");
                    stringBuffer.append(address.adcode);
                    stringBuffer.append(";");
                    stringBuffer.append(address.town);
                    String strEncodeToString = Base64.encodeToString((System.currentTimeMillis() + HXBridgeUtil.UNDERLINE_STR + stringBuffer.toString()).getBytes("UTF-8"), 0);
                    SharedPreferences sharedPreferencesA = r.a(g.this.d);
                    if (sharedPreferencesA != null) {
                        SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
                        editorEdit.putString("FirstLocAddr", strEncodeToString);
                        editorEdit.apply();
                    }
                }
            } catch (Exception unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c() {
            LocationManager locationManager;
            a aVar = this.f4071c;
            if (aVar == null || (locationManager = this.f4070b) == null) {
                return;
            }
            try {
                locationManager.removeUpdates(aVar);
            } catch (Exception unused) {
            }
        }

        public void a(String str) {
            this.f4069a = str;
            e(com.baidu.location.h.d.f4373c);
            if (g.this.t) {
                a();
                final Timer timer = new Timer();
                timer.schedule(new TimerTask() { // from class: com.baidu.location.b.g.b.1
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        b bVar = b.this;
                        if (!bVar.d) {
                            bVar.c();
                        }
                        timer.cancel();
                        timer.purge();
                    }
                }, ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT);
                SharedPreferences.Editor editorEdit = g.this.d.getSharedPreferences("cuidRelate", 0).edit();
                editorEdit.putLong("reqtime", System.currentTimeMillis());
                editorEdit.apply();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x0008, code lost:
        
            r6 = r5.dA;
         */
        @Override // com.baidu.location.h.g
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void a(boolean z) {
            String strB;
            BDLocation bDLocation;
            String str;
            if (!z || strB == null) {
                g.this.b(63);
            } else {
                try {
                    if (strB.contains("\"enc\"")) {
                        try {
                            JSONObject jSONObject = new JSONObject(strB);
                            if (jSONObject.has("enc")) {
                                strB = m.a().b(jSONObject.getString("enc"));
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    try {
                        bDLocation = new BDLocation(strB);
                        g.this.a(strB);
                        if (!g.this.k.isOnceLocation()) {
                            a(bDLocation);
                        }
                    } catch (Exception unused) {
                        bDLocation = new BDLocation();
                        bDLocation.setLocType(63);
                    }
                    if (bDLocation.getLocType() == 161) {
                        if ("wgs84".equals(bDLocation.getCoorType())) {
                            if (g.this.k.coorType.equals("bd09")) {
                                str = "wgs84mc";
                            }
                            bDLocation.setLocationID(Jni.en1(g.this.f4065a + ";" + g.this.f4066b + ";" + bDLocation.getTime()));
                            bDLocation.setRoadLocString(0.0f, 0.0f, null, null);
                            g.this.v = true;
                            g.this.l.onReceiveLocation(bDLocation);
                        } else {
                            str = g.this.k.coorType;
                        }
                        bDLocation.setCoorType(str);
                        bDLocation.setLocationID(Jni.en1(g.this.f4065a + ";" + g.this.f4066b + ";" + bDLocation.getTime()));
                        bDLocation.setRoadLocString(0.0f, 0.0f, null, null);
                        g.this.v = true;
                        g.this.l.onReceiveLocation(bDLocation);
                    } else {
                        g.this.b(bDLocation.getLocType());
                    }
                } catch (Exception e2) {
                    g.this.b(63);
                    e2.printStackTrace();
                }
            }
            Map<String, Object> map = this.dB;
            if (map != null) {
                map.clear();
            }
        }

        @Override // com.baidu.location.h.g
        public void b() {
            if (g.this.n != null && g.this.o != null) {
                this.f4069a += String.format(Locale.CHINA, "&ki=%s&sn=%s", g.this.n, g.this.o);
            }
            String str = this.f4069a + "&enc=2";
            this.f4069a = str;
            String strEncodeTp4 = Jni.encodeTp4(str);
            this.f4069a = null;
            this.dB.put("bloc", strEncodeTp4);
            this.dB.put("trtm", String.format(Locale.CHINA, "%d", Long.valueOf(System.currentTimeMillis())));
        }
    }

    private class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f4075a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4076b;

        c(String str, int i) {
            this.f4075a = str;
            this.f4076b = i;
        }
    }

    public g(Context context, LocationClientOption locationClientOption, a aVar, String str, boolean z) {
        StringBuilder sb;
        String str2 = null;
        this.d = null;
        this.e = null;
        this.g = null;
        this.i = null;
        this.j = null;
        this.n = null;
        this.o = null;
        this.f4065a = null;
        this.f4066b = null;
        this.p = false;
        Context applicationContext = context.getApplicationContext();
        this.d = applicationContext;
        try {
            com.baidu.location.h.i.aw = applicationContext.getPackageName();
        } catch (Exception unused) {
        }
        this.p = true;
        this.k = new LocationClientOption(locationClientOption);
        this.l = aVar;
        this.f4065a = this.d.getPackageName();
        this.f4066b = null;
        try {
            this.e = (TelephonyManager) this.d.getSystemService("phone");
            this.g = (WifiManager) this.d.getApplicationContext().getSystemService("wifi");
        } catch (Exception unused2) {
        }
        if (this.k.firstLocType == LocationClientOption.FirstLocType.ACCURACY_IN_FIRST_LOC) {
            com.baidu.location.f.f.a().a(this.d);
        }
        this.j = "&" + this.f4065a + "&" + ((String) null);
        try {
            this.f4066b = LBSAuthManager.getInstance(this.d).getCUID();
        } catch (Throwable unused3) {
            this.f4066b = null;
            this.e = null;
            this.g = null;
        }
        if (this.f4066b != null) {
            com.baidu.location.h.i.n = "" + this.f4066b;
            sb = new StringBuilder();
            sb.append("&prod=");
            sb.append(this.k.prodName);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(this.f4065a);
            sb.append("|&cu=");
            str2 = this.f4066b;
        } else {
            sb = new StringBuilder();
            sb.append("&prod=");
            sb.append(this.k.prodName);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(this.f4065a);
            sb.append("|&im=");
        }
        sb.append(str2);
        sb.append("&coor=");
        sb.append(locationClientOption.getCoorType());
        this.i = sb.toString();
        StringBuffer stringBuffer = new StringBuffer(256);
        stringBuffer.append("&fw=");
        stringBuffer.append("9.521");
        stringBuffer.append("&sdk=");
        stringBuffer.append("9.521");
        stringBuffer.append("&lt=1");
        stringBuffer.append("&mb=");
        stringBuffer.append(Build.MODEL);
        stringBuffer.append("&resid=");
        stringBuffer.append(AgooConstants.ACK_PACK_NULL);
        locationClientOption.getAddrType();
        if (locationClientOption.getAddrType() != null && locationClientOption.getAddrType().equals("all")) {
            this.i += "&addr=allj2";
            if (locationClientOption.isNeedNewVersionRgc) {
                stringBuffer.append("&adtp=n2");
            }
        }
        if (locationClientOption.isNeedAptag || locationClientOption.isNeedAptagd) {
            this.i += "&sema=";
            if (locationClientOption.isNeedAptag) {
                this.i += "aptag|";
            }
            if (locationClientOption.isNeedAptagd) {
                this.i += "aptagd2|";
            }
            this.n = com.baidu.location.a.a.b(this.d);
            this.o = com.baidu.location.a.a.c(this.d);
        }
        stringBuffer.append("&first=1");
        if (z) {
            stringBuffer.append("&state=fore");
        }
        stringBuffer.append("&os=A");
        stringBuffer.append(Build.VERSION.SDK);
        this.i += stringBuffer.toString();
    }

    private Object a(Object obj, String str) throws Exception {
        return obj.getClass().getField(str).get(obj);
    }

    private String a(int i) {
        String strB;
        String strA;
        com.baidu.location.f.a aVar;
        try {
            com.baidu.location.f.a aVarA = com.baidu.location.f.f.a().a(this.f, this.e);
            this.f = aVarA;
            strB = (aVarA == null || !aVarA.b()) ? null : com.baidu.location.f.f.a().b(this.f);
            try {
                if (!TextUtils.isEmpty(strB) && (aVar = this.f) != null && aVar.m != null) {
                    strB = strB + this.f.m;
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            strB = null;
        }
        try {
            this.h = null;
        } catch (Exception unused3) {
        }
        if (!a(this.g) || this.k.priority == 4) {
            strA = null;
        } else {
            this.h = new com.baidu.location.f.k(this.g.getScanResults(), 0L);
            strA = com.baidu.location.f.f.a().a(this.h, i, h(), this.t, com.baidu.location.b.a.a().f4032b);
            try {
                LocationClientOption locationClientOption = this.k;
                if (locationClientOption != null && locationClientOption.isOnceLocation()) {
                    this.g.startScan();
                }
            } catch (Exception unused4) {
            }
        }
        if (strB == null && strA == null) {
            this.m = null;
            return null;
        }
        if (strA != null) {
            if (strB == null) {
                strB = strA;
            } else {
                strB = strB + strA;
            }
        }
        if (strB == null) {
            return null;
        }
        this.m = strB;
        if (this.i != null) {
            this.m += this.i;
        }
        j();
        return strB + this.i;
    }

    private String a(List<WifiConfiguration> list) {
        ArrayList<c> arrayList;
        int iIntValue;
        int i = 0;
        if (list == null || list.size() <= 0) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (WifiConfiguration wifiConfiguration : list) {
                String str = wifiConfiguration.SSID;
                try {
                    iIntValue = ((Integer) a(wifiConfiguration, "numAssociation")).intValue();
                } catch (Throwable unused) {
                    iIntValue = 0;
                }
                if (iIntValue > 0 && !TextUtils.isEmpty(str)) {
                    arrayList.add(new c(str, iIntValue));
                }
            }
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList, new Comparator<c>() { // from class: com.baidu.location.b.g.1
                @Override // java.util.Comparator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public int compare(c cVar, c cVar2) {
                    int i2 = cVar.f4076b;
                    int i3 = cVar2.f4076b;
                    if (i2 > i3) {
                        return -1;
                    }
                    return i2 == i3 ? 0 : 1;
                }
            });
        }
        StringBuffer stringBuffer = new StringBuffer(200);
        for (c cVar : arrayList) {
            stringBuffer.append(cVar.f4075a);
            stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            stringBuffer.append(cVar.f4076b);
            stringBuffer.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            i++;
            if (i == 4) {
                break;
            }
        }
        if (arrayList.size() >= 5) {
            stringBuffer.append(((c) arrayList.get(4)).f4075a);
            stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            stringBuffer.append(((c) arrayList.get(4)).f4076b);
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        String[] strArrSplit;
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("content");
            String string = jSONObject.has("ideocfre") ? jSONObject.getString("ideocfre") : null;
            if (TextUtils.isEmpty(string) || !string.contains(HiAnalyticsConstant.REPORT_VAL_SEPARATOR) || (strArrSplit = string.split("\\|")) == null || strArrSplit.length < 2) {
                return;
            }
            int i = Integer.parseInt(strArrSplit[0]);
            long j = Long.parseLong(strArrSplit[1]);
            SharedPreferences.Editor editorEdit = this.d.getSharedPreferences("cuidRelate", 0).edit();
            editorEdit.putInt("cuidoc", i);
            editorEdit.putLong("cuidfreq", j);
            editorEdit.apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean a(WifiManager wifiManager) {
        try {
            if (!wifiManager.isWifiEnabled()) {
                if (!wifiManager.isScanAlwaysAvailable()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        LocationClientOption locationClientOption = this.k;
        if (locationClientOption == null || !locationClientOption.isOnceLocation()) {
            return;
        }
        BDLocation bDLocation = new BDLocation();
        bDLocation.setLocType(i);
        bDLocation.setLocationID(Jni.en1(this.f4065a + ";" + this.f4066b + ";" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date(System.currentTimeMillis()))));
        a aVar = this.l;
        if (aVar != null) {
            aVar.onReceiveLocation(bDLocation);
        }
    }

    private boolean i() {
        if (com.baidu.location.b.a.a().d == 0) {
            return false;
        }
        SharedPreferences sharedPreferences = this.d.getApplicationContext().getSharedPreferences("cuidRelate", 0);
        if (!sharedPreferences.contains("isInstalled")) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            if (!com.baidu.location.h.i.b(this.d, "com.baidu.map.location")) {
                editorEdit.putInt("isInstalled", 0);
                return false;
            }
            editorEdit.putInt("isInstalled", 1);
            editorEdit.apply();
        } else if (sharedPreferences.getInt("isInstalled", -1) == 0) {
            return false;
        }
        return sharedPreferences.getInt("cuidoc", 1) != 0 && (System.currentTimeMillis() - sharedPreferences.getLong("reqtime", 0L)) / 1000 >= sharedPreferences.getLong("cuidfreq", 60L) && com.baidu.location.h.i.c(this.d) >= 2 && a(this.g) && this.h.a() > 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void j() {
        String strA;
        if (!i()) {
            this.t = false;
            return;
        }
        this.t = true;
        com.baidu.location.f.k kVar = this.h;
        if (kVar == null) {
            strA = null;
        } else if (kVar.a() >= 10) {
            String strA2 = com.baidu.location.f.f.a().a(this.h, 9, h(), this.t, com.baidu.location.b.a.a().f4032b);
            if (!TextUtils.isEmpty(strA2)) {
                strA = com.baidu.location.h.i.a(strA2.getBytes(), false);
            }
        } else {
            com.baidu.location.f.f fVarA = com.baidu.location.f.f.a();
            com.baidu.location.f.k kVar2 = this.h;
            String strA3 = fVarA.a(kVar2, kVar2.a(), h(), this.t, com.baidu.location.b.a.a().f4032b);
            if (!TextUtils.isEmpty(strA3)) {
                strA = com.baidu.location.h.i.a(strA3.getBytes(), false);
            }
        }
        String strA4 = a(k());
        String strA5 = TextUtils.isEmpty(strA4) ? null : com.baidu.location.h.i.a(strA4.getBytes(), false);
        if (TextUtils.isEmpty(strA)) {
            this.t = false;
        } else {
            this.m += "&swf5=" + strA;
            this.t = true;
        }
        if (TextUtils.isEmpty(strA5)) {
            return;
        }
        this.m += "&hwf5=" + strA5;
        this.t = true;
    }

    private List<WifiConfiguration> k() {
        try {
            WifiManager wifiManager = this.g;
            if (wifiManager != null) {
                return wifiManager.getConfiguredNetworks();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public void a() {
        b();
    }

    public String b() {
        try {
            return a(15);
        } catch (Exception unused) {
            return null;
        }
    }

    public void c() {
        LocationClientOption locationClientOption;
        BDLocation bDLocationA;
        if (this.m == null) {
            int iH = com.baidu.location.h.i.h(this.d);
            b(iH == -1 ? 69 : iH == -2 ? 70 : iH == 0 ? 71 : 62);
            return;
        }
        if (this.p) {
            if (this.d != null) {
                e.a().a(this.d);
                this.m += e.a().b();
            }
            BDLocation bDLocation = null;
            if (this.g != null && (locationClientOption = this.k) != null && locationClientOption.scanSpan >= 1000 && !locationClientOption.getAddrType().equals("all")) {
                LocationClientOption locationClientOption2 = this.k;
                if (!locationClientOption2.isNeedAptag && !locationClientOption2.isNeedAptagd && !locationClientOption2.isOnceLocation()) {
                    try {
                        String strD = this.f != null ? com.baidu.location.f.f.a().d(this.f) : null;
                        WifiManager wifiManager = this.g;
                        if (wifiManager != null) {
                            bDLocationA = com.baidu.location.e.a.a().a(strD, this.k.priority != 4 ? wifiManager.getScanResults() : null, false);
                            if (bDLocationA != null && bDLocationA.getLocType() == 66 && Math.abs(bDLocationA.getLatitude()) < 0.10000000149011612d && Math.abs(bDLocationA.getLongitude()) < 0.10000000149011612d) {
                                bDLocationA.setLocType(67);
                            }
                        } else {
                            bDLocationA = null;
                        }
                        if (bDLocationA != null) {
                            bDLocationA.getLocType();
                        }
                        if (bDLocationA != null) {
                            bDLocationA.getLocType();
                        }
                        if (!this.k.coorType.equals("gcj02") && bDLocationA != null && bDLocationA.getLocType() == 66) {
                            double longitude = bDLocationA.getLongitude();
                            double latitude = bDLocationA.getLatitude();
                            if (Math.abs(longitude) > 0.10000000149011612d && Math.abs(latitude) > 0.10000000149011612d) {
                                double[] dArrCoorEncrypt = Jni.coorEncrypt(longitude, latitude, this.k.coorType);
                                bDLocationA.setLongitude(dArrCoorEncrypt[0]);
                                bDLocationA.setLatitude(dArrCoorEncrypt[1]);
                                bDLocationA.setCoorType(this.k.coorType);
                            }
                        }
                        if (bDLocationA != null && bDLocationA.getLocType() == 66 && Math.abs(bDLocationA.getLatitude()) > 0.10000000149011612d && Math.abs(bDLocationA.getLongitude()) > 0.10000000149011612d) {
                            if (!this.v) {
                                this.l.onReceiveLocation(bDLocationA);
                            }
                            bDLocation = bDLocationA;
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            if (bDLocation == null) {
                this.f4067c.a(this.m);
            }
        }
    }

    public void d() {
        if ((this.g.isWifiEnabled() || this.g.isScanAlwaysAvailable()) && this.k.priority != 4) {
            com.baidu.location.f.f.a().a(0);
        }
        if (com.baidu.location.h.i.a(this.d, "android.permission.ACCESS_FINE_LOCATION") == 1) {
            com.baidu.location.f.f.a().f();
        }
    }

    public void e() {
        com.baidu.location.f.f.a().c();
    }

    public void f() {
        com.baidu.location.f.f.a().d();
    }

    public String g() {
        WifiInfo connectionInfo;
        if (this.g == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.r > 1000 && (connectionInfo = this.g.getConnectionInfo()) != null) {
            this.q = connectionInfo.getBSSID();
            this.r = jCurrentTimeMillis;
        }
        return this.q;
    }

    public String h() {
        try {
            String strG = g();
            String strReplace = strG != null ? strG.replace(Constants.COLON_SEPARATOR, "") : null;
            if (strReplace == null || strReplace.length() == 12) {
                return new String(strReplace);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
