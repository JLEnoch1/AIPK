package com.baidu.location.b;

import android.content.Intent;
import android.location.Location;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Message;
import android.os.Messenger;
import android.text.TextUtils;
import android.util.LruCache;
import com.baidu.location.Address;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.LocationClientOption;
import com.baidu.location.LocationConst;
import com.baidu.location.Poi;
import com.baidu.location.PoiRegion;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.umeng.analytics.pro.cj;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static long f4039c = 0;
    public static int d = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f4041b;
    int e;
    private ArrayList<a> f;
    private boolean g;
    private BDLocation h;
    private BDLocation i;
    private Object j;
    private long k;
    private LruCache<String, JSONObject> l;
    private String m;
    private String n;
    private String o;
    private final String[] p;
    private BDLocation q;
    private boolean r;
    private boolean s;
    private c t;

    private class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f4042a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Messenger f4043b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public LocationClientOption f4044c = new LocationClientOption();
        public int d = 0;

        public a(Message message) {
            this.f4042a = null;
            this.f4043b = null;
            this.f4043b = message.replyTo;
            this.f4042a = message.getData().getString("packName");
            this.f4044c.prodName = message.getData().getString("prodName");
            com.baidu.location.h.b.a().a(this.f4044c.prodName, this.f4042a);
            this.f4044c.coorType = message.getData().getString("coorType");
            this.f4044c.addrType = message.getData().getString("addrType");
            this.f4044c.enableSimulateGps = message.getData().getBoolean("enableSimulateGps", false);
            com.baidu.location.h.i.l = com.baidu.location.h.i.l || this.f4044c.enableSimulateGps;
            if (!com.baidu.location.h.i.e.equals("all")) {
                com.baidu.location.h.i.e = this.f4044c.addrType;
            }
            this.f4044c.openGps = message.getData().getBoolean("openGPS");
            this.f4044c.scanSpan = message.getData().getInt("scanSpan");
            this.f4044c.timeOut = message.getData().getInt("timeOut");
            this.f4044c.priority = message.getData().getInt(RemoteMessageConst.Notification.PRIORITY);
            this.f4044c.location_change_notify = message.getData().getBoolean("location_change_notify");
            this.f4044c.mIsNeedDeviceDirect = message.getData().getBoolean("needDirect", false);
            this.f4044c.isNeedAltitude = message.getData().getBoolean("isneedaltitude", false);
            this.f4044c.isNeedNewVersionRgc = message.getData().getBoolean("isneednewrgc", false);
            com.baidu.location.h.i.h = com.baidu.location.h.i.h || this.f4044c.isNeedNewVersionRgc;
            com.baidu.location.h.i.g = com.baidu.location.h.i.g || message.getData().getBoolean("isneedaptag", false);
            com.baidu.location.h.i.i = com.baidu.location.h.i.i || message.getData().getBoolean("isneedaptagd", false);
            com.baidu.location.h.i.R = message.getData().getFloat("autoNotifyLocSensitivity", 0.5f);
            int i = message.getData().getInt("wfnum", com.baidu.location.h.i.ay);
            float f = message.getData().getFloat("wfsm", com.baidu.location.h.i.aA);
            int i2 = message.getData().getInt("gnmcon", com.baidu.location.h.i.aC);
            double d = message.getData().getDouble("gnmcrm", com.baidu.location.h.i.aB);
            int i3 = message.getData().getInt("iupl", 1);
            com.baidu.location.h.i.aQ = message.getData().getInt("ct", 10);
            com.baidu.location.h.i.aR = message.getData().getInt("suci", 3);
            com.baidu.location.h.i.aT = message.getData().getDoubleArray("cgs");
            com.baidu.location.h.i.aU = message.getData().getInt("ums", 1);
            com.baidu.location.h.i.aS = message.getData().getInt("smn", 40);
            if (i3 <= 0) {
                com.baidu.location.h.i.aP = 0;
            } else if (com.baidu.location.h.i.aP == -1) {
                com.baidu.location.h.i.aP = 1;
            }
            if (message.getData().getInt("opetco", 1) == 0) {
                com.baidu.location.h.i.aV = 0;
            }
            if (message.getData().getInt("lpcs", com.baidu.location.h.i.aW) == 0) {
                com.baidu.location.h.i.aW = 0;
            }
            if (i2 == 1) {
                com.baidu.location.h.i.aC = 1;
            }
            if (d > com.baidu.location.h.i.aB) {
                com.baidu.location.h.i.aB = d;
            }
            com.baidu.location.h.i.ax = com.baidu.location.h.i.ax || message.getData().getBoolean("ischeckper", false);
            boolean z = message.getData().getBoolean("isEnableBeidouMode", false);
            if (Build.VERSION.SDK_INT >= 28) {
                com.baidu.location.h.i.aX = com.baidu.location.h.i.aX || z;
            }
            if (i > com.baidu.location.h.i.ay) {
                com.baidu.location.h.i.ay = i;
            }
            if (f > com.baidu.location.h.i.aA) {
                com.baidu.location.h.i.aA = f;
            }
            int i4 = message.getData().getInt("wifitimeout", Integer.MAX_VALUE);
            if (i4 < com.baidu.location.h.i.af) {
                com.baidu.location.h.i.af = i4;
            }
            int i5 = message.getData().getInt("autoNotifyMaxInterval", 0);
            if (i5 >= com.baidu.location.h.i.W) {
                com.baidu.location.h.i.W = i5;
            }
            int i6 = message.getData().getInt("autoNotifyMinDistance", 0);
            if (i6 >= com.baidu.location.h.i.Y) {
                com.baidu.location.h.i.Y = i6;
            }
            int i7 = message.getData().getInt("autoNotifyMinTimeInterval", 0);
            if (i7 >= com.baidu.location.h.i.X) {
                com.baidu.location.h.i.X = i7;
            }
            LocationClientOption locationClientOption = this.f4044c;
            if (locationClientOption.mIsNeedDeviceDirect || locationClientOption.isNeedAltitude) {
                t.a().a(this.f4044c.mIsNeedDeviceDirect);
                t.a().b();
            }
            b.this.f4041b = b.this.f4041b || this.f4044c.isNeedAltitude;
            if (message.getData().getInt("hpdts", com.baidu.location.h.i.aD) == 1) {
                com.baidu.location.h.i.aD = 1;
            } else {
                com.baidu.location.h.i.aD = 0;
            }
            if (message.getData().getInt("oldts", com.baidu.location.h.i.aE) == 1) {
                com.baidu.location.h.i.aE = 1;
            } else {
                com.baidu.location.h.i.aE = 0;
            }
            int i8 = message.getData().getInt("onic", com.baidu.location.h.i.aF);
            if (i8 == 0) {
                com.baidu.location.h.i.aF = i8;
            }
            int i9 = message.getData().getInt("nlcs", com.baidu.location.h.i.aG);
            if (i9 == 1) {
                com.baidu.location.h.i.aG = i9;
            }
            com.baidu.location.h.i.aH = message.getData().getFloat("ncsr", com.baidu.location.h.i.aH);
            com.baidu.location.h.i.aI = message.getData().getFloat("cscr", com.baidu.location.h.i.aI);
            com.baidu.location.h.i.aJ = message.getData().getInt("cls", com.baidu.location.h.i.aJ);
            int[] intArray = message.getData().getIntArray("ocs");
            com.baidu.location.h.i.aK = intArray;
            com.baidu.location.h.i.aL = com.baidu.location.h.i.a(intArray);
            com.baidu.location.h.i.aM = message.getData().getInt("topCellNumber");
            com.baidu.location.h.i.aN = message.getData().getInt("locStrLength");
            com.baidu.location.f.f.a().a((WifiInfo) null, message.getData().getString("connectBssid", null));
        }

        private double a(boolean z, BDLocation bDLocation, BDLocation bDLocation2) {
            double d;
            double latitude;
            double longitude;
            double latitude2;
            double longitude2;
            double dA;
            double[] dArrCoorEncrypt;
            if (z) {
                if (TextUtils.equals(bDLocation2.getCoorType(), bDLocation.getCoorType())) {
                    if (TextUtils.equals("bd09", bDLocation2.getCoorType())) {
                        double[] dArrCoorEncrypt2 = Jni.coorEncrypt(bDLocation2.getLongitude(), bDLocation2.getLatitude(), BDLocation.BDLOCATION_BD09_TO_GCJ02);
                        double[] dArrCoorEncrypt3 = Jni.coorEncrypt(bDLocation.getLongitude(), bDLocation.getLatitude(), BDLocation.BDLOCATION_BD09_TO_GCJ02);
                        latitude = dArrCoorEncrypt2[1];
                        longitude = dArrCoorEncrypt2[0];
                        latitude2 = dArrCoorEncrypt3[1];
                        longitude2 = dArrCoorEncrypt3[0];
                        dA = com.baidu.location.h.i.a(latitude, longitude, latitude2, longitude2);
                    }
                    dA = com.baidu.location.h.i.a(bDLocation2.getLatitude(), bDLocation2.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude());
                } else {
                    if (TextUtils.equals("wgs84", bDLocation.getCoorType())) {
                        dArrCoorEncrypt = new double[]{bDLocation.getLongitude(), bDLocation.getLatitude()};
                    } else {
                        double[] dArrCoorEncrypt4 = TextUtils.equals("bd09", bDLocation.getCoorType()) ? Jni.coorEncrypt(bDLocation.getLongitude(), bDLocation.getLatitude(), BDLocation.BDLOCATION_BD09_TO_GCJ02) : TextUtils.equals("bd09ll", bDLocation.getCoorType()) ? Jni.coorEncrypt(bDLocation.getLongitude(), bDLocation.getLatitude(), BDLocation.BDLOCATION_BD09LL_TO_GCJ02) : new double[]{bDLocation.getLongitude(), bDLocation.getLatitude()};
                        dArrCoorEncrypt = Jni.coorEncrypt(dArrCoorEncrypt4[0], dArrCoorEncrypt4[1], "gcj2wgs");
                    }
                    bDLocation.setLatitude(dArrCoorEncrypt[1]);
                    d = dArrCoorEncrypt[0];
                    bDLocation.setLongitude(d);
                    bDLocation.setTime(com.baidu.location.h.i.a());
                    bDLocation.setCoorType("wgs84");
                    dA = com.baidu.location.h.i.a(bDLocation2.getLatitude(), bDLocation2.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude());
                }
            } else if (TextUtils.equals(bDLocation2.getCoorType(), bDLocation.getCoorType())) {
                latitude = bDLocation2.getLatitude();
                longitude = bDLocation2.getLongitude();
                latitude2 = bDLocation.getLatitude();
                longitude2 = bDLocation.getLongitude();
                dA = com.baidu.location.h.i.a(latitude, longitude, latitude2, longitude2);
            } else {
                double[] dArrCoorEncrypt5 = Jni.coorEncrypt(bDLocation.getLongitude(), bDLocation.getLatitude(), "gcj2wgs");
                bDLocation.setLatitude(dArrCoorEncrypt5[1]);
                d = dArrCoorEncrypt5[0];
                bDLocation.setLongitude(d);
                bDLocation.setTime(com.baidu.location.h.i.a());
                bDLocation.setCoorType("wgs84");
                dA = com.baidu.location.h.i.a(bDLocation2.getLatitude(), bDLocation2.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude());
            }
            bDLocation2.setDisToRealLocation(dA);
            if (bDLocation != null) {
                bDLocation2.setReallLocation(bDLocation);
            }
            return dA;
        }

        private int a(double d) {
            if (d >= 0.0d && d <= 10.0d) {
                return 0;
            }
            if (d <= 10.0d || d > 100.0d) {
                return (d <= 100.0d || d > 200.0d) ? 3 : 2;
            }
            return 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i) {
            Message messageObtain = Message.obtain((Handler) null, i);
            try {
                Messenger messenger = this.f4043b;
                if (messenger != null) {
                    messenger.send(messageObtain);
                }
                this.d = 0;
            } catch (Exception e) {
                if (e instanceof DeadObjectException) {
                    this.d++;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i, Bundle bundle) {
            Message messageObtain = Message.obtain((Handler) null, i);
            messageObtain.setData(bundle);
            try {
                Messenger messenger = this.f4043b;
                if (messenger != null) {
                    messenger.send(messageObtain);
                }
                this.d = 0;
            } catch (Exception e) {
                if (e instanceof DeadObjectException) {
                    this.d++;
                }
                e.printStackTrace();
            }
        }

        private void a(int i, String str, BDLocation bDLocation) {
            Bundle bundle = new Bundle();
            bundle.putParcelable(str, bDLocation);
            bundle.setClassLoader(BDLocation.class.getClassLoader());
            Message messageObtain = Message.obtain((Handler) null, i);
            messageObtain.setData(bundle);
            try {
                Messenger messenger = this.f4043b;
                if (messenger != null) {
                    messenger.send(messageObtain);
                }
                this.d = 0;
            } catch (Exception e) {
                if (e instanceof DeadObjectException) {
                    this.d++;
                }
            }
        }

        private BDLocation c() {
            BDLocation bDLocationI = com.baidu.location.f.d.a().i();
            if (bDLocationI == null) {
                return null;
            }
            double[] dArrCoorEncrypt = Jni.coorEncrypt(bDLocationI.getLongitude(), bDLocationI.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
            double[] dArrCoorEncrypt2 = Jni.coorEncrypt(dArrCoorEncrypt[0], dArrCoorEncrypt[1], this.f4044c.coorType);
            BDLocation bDLocation = new BDLocation();
            bDLocation.setLongitude(dArrCoorEncrypt2[0]);
            bDLocation.setLatitude(dArrCoorEncrypt2[1]);
            bDLocation.setTime(com.baidu.location.h.i.a());
            bDLocation.setLocType(61);
            bDLocation.setCoorType(this.f4044c.coorType);
            return bDLocation;
        }

        private BDLocation d() {
            BDLocation bDLocationI = com.baidu.location.f.d.a().i();
            if (bDLocationI == null) {
                return null;
            }
            double[] dArrCoorEncrypt = Jni.coorEncrypt(bDLocationI.getLongitude(), bDLocationI.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
            BDLocation bDLocation = new BDLocation();
            bDLocation.setLongitude(dArrCoorEncrypt[0]);
            bDLocation.setLatitude(dArrCoorEncrypt[1]);
            bDLocation.setTime(com.baidu.location.h.i.a());
            bDLocation.setLocType(61);
            bDLocation.setCoorType("gcj02");
            return bDLocation;
        }

        public int a(int i, boolean z, BDLocation bDLocation) {
            double dA;
            if (i == 100) {
                if (z) {
                    BDLocation bDLocationC = c();
                    if (bDLocationC == null) {
                        return 3;
                    }
                    a(true, bDLocationC, bDLocation);
                    return 3;
                }
                BDLocation bDLocationD = d();
                if (bDLocationD == null) {
                    return 3;
                }
                a(false, bDLocationD, bDLocation);
                return 3;
            }
            if (i == 200 || i == 300) {
                return 1;
            }
            if (i != 400) {
                return i == 500 ? 1 : 0;
            }
            if (z) {
                BDLocation bDLocationC2 = c();
                if (bDLocationC2 == null) {
                    return -1;
                }
                dA = a(true, bDLocationC2, bDLocation);
            } else {
                BDLocation bDLocationD2 = d();
                if (bDLocationD2 == null) {
                    return -1;
                }
                dA = a(false, bDLocationD2, bDLocation);
            }
            return a(dA);
        }

        public void a() {
            a(111);
        }

        public void a(BDLocation bDLocation) {
            a(bDLocation, 21);
        }

        public void a(BDLocation bDLocation, int i) {
            int iA;
            String str;
            BDLocation bDLocation2 = new BDLocation(bDLocation);
            if (com.baidu.location.indoor.h.a().e()) {
                bDLocation2.setIndoorLocMode(true);
            }
            if (i == 21) {
                a(27, "locStr", bDLocation2);
            }
            String str2 = this.f4044c.coorType;
            if (str2 != null && !str2.equals("gcj02")) {
                double longitude = bDLocation2.getLongitude();
                double latitude = bDLocation2.getLatitude();
                if (longitude != Double.MIN_VALUE && latitude != Double.MIN_VALUE) {
                    if ((bDLocation2.getCoorType() != null && bDLocation2.getCoorType().equals("gcj02")) || bDLocation2.getCoorType() == null) {
                        double[] dArrCoorEncrypt = Jni.coorEncrypt(longitude, latitude, this.f4044c.coorType);
                        bDLocation2.setLongitude(dArrCoorEncrypt[0]);
                        bDLocation2.setLatitude(dArrCoorEncrypt[1]);
                        str = this.f4044c.coorType;
                    } else if (bDLocation2.getCoorType() != null && bDLocation2.getCoorType().equals("wgs84") && !this.f4044c.coorType.equals("bd09ll")) {
                        double[] dArrCoorEncrypt2 = Jni.coorEncrypt(longitude, latitude, "wgs842mc");
                        bDLocation2.setLongitude(dArrCoorEncrypt2[0]);
                        bDLocation2.setLatitude(dArrCoorEncrypt2[1]);
                        str = "wgs84mc";
                    }
                    bDLocation2.setCoorType(str);
                }
                if (!com.baidu.location.h.i.l && bDLocation2.getMockGpsStrategy() > 0) {
                    iA = a(bDLocation2.getMockGpsStrategy(), true, bDLocation2);
                    bDLocation2.setMockGpsProbability(iA);
                }
            } else if (!com.baidu.location.h.i.l && bDLocation2.getMockGpsStrategy() > 0) {
                iA = a(bDLocation2.getMockGpsStrategy(), false, bDLocation2);
                bDLocation2.setMockGpsProbability(iA);
            }
            a(i, "locStr", bDLocation2);
        }

        public void b() {
            if (this.f4044c.location_change_notify) {
                a(com.baidu.location.h.i.f4409b ? 54 : 55);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.b.b$b, reason: collision with other inner class name */
    private static class C0066b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static b f4045a = new b();
    }

    private class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f4046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4047b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f4048c;

        @Override // java.lang.Runnable
        public void run() {
            if (this.f4048c) {
                return;
            }
            this.f4047b++;
            this.f4046a.s = false;
        }
    }

    private b() {
        this.f = null;
        this.g = false;
        this.f4040a = false;
        this.f4041b = false;
        this.h = null;
        this.i = null;
        this.j = new Object();
        this.k = -1L;
        this.m = null;
        this.n = null;
        this.o = null;
        this.p = new String[]{"name", "mac", "onLng", "onLat", "onLocType", "onTime", "offLng", "offLat", "offLocType", "offTime"};
        this.e = 0;
        this.q = null;
        this.r = false;
        this.s = false;
        this.t = null;
        this.f = new ArrayList<>();
        this.l = new LruCache<>(3);
        this.n = r.a().a("sp_loc_map_end_str", "");
        this.m = r.a().a("sp_loc_navi_end_str", "");
        this.o = r.a().a("sp_loc_last_navi_end_str", "");
        String strA = r.a().a("sp_bluetooth_info", "");
        if (strA == null || "".equals(strA)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(strA);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                this.l.put(jSONObject.getString("mac"), jSONObject);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private a a(Messenger messenger) {
        if (this.f == null) {
            return null;
        }
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        synchronized (this.j) {
            for (a aVar : this.f) {
                if (aVar.f4043b.equals(messenger)) {
                    return aVar;
                }
            }
            return null;
        }
    }

    public static b a() {
        return C0066b.f4045a;
    }

    private void a(a aVar) {
        if (aVar == null) {
            return;
        }
        synchronized (this.j) {
            if (a(aVar.f4043b) != null) {
                aVar.a(14);
            } else {
                this.f.add(aVar);
                aVar.a(13);
            }
        }
    }

    private void a(String str) {
        Intent intent = new Intent("com.baidu.location.flp.log");
        intent.setPackage("com.baidu.baidulocationdemo");
        intent.putExtra("data", str);
        intent.putExtra("pack", com.baidu.location.h.b.e);
        intent.putExtra(RemoteMessageConst.Notification.TAG, LocationConst.HDYawConst.KEY_HD_YAW_STATE);
        com.baidu.location.f.getServiceContext().sendBroadcast(intent);
    }

    private void f() throws Throwable {
        g();
        e();
        h();
    }

    private void g() throws Throwable {
        boolean z;
        boolean z2 = false;
        try {
            try {
                synchronized (this.j) {
                    try {
                        Iterator<a> it = this.f.iterator();
                        z = false;
                        while (it.hasNext()) {
                            LocationClientOption locationClientOption = it.next().f4044c;
                            if (locationClientOption.openGps) {
                                z2 = true;
                            }
                            if (locationClientOption.location_change_notify) {
                                z = true;
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        z = false;
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e) {
            e = e;
            z = false;
        }
        try {
            throw th;
        } catch (Exception e2) {
            e = e2;
            e.printStackTrace();
            com.baidu.location.h.i.f4408a = z;
            if (this.g != z2 || (!com.baidu.location.f.d.a().l() && this.g)) {
                this.g = z2;
                com.baidu.location.f.d.a().a(this.g);
            }
        }
    }

    private void h() {
        try {
            Iterator<a> it = this.f.iterator();
            while (it.hasNext()) {
                com.baidu.location.h.i.f = Math.min(com.baidu.location.h.i.f, it.next().f4044c.priority);
            }
            if (com.baidu.location.f.isServing) {
                return;
            }
            com.baidu.location.h.i.f = 4;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(Bundle bundle, int i) {
        synchronized (this.j) {
            Iterator<a> it = this.f.iterator();
            while (it.hasNext()) {
                try {
                    a next = it.next();
                    next.a(i, bundle);
                    if (next.d > 4) {
                        it.remove();
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public void a(Message message) {
        if (message == null || message.replyTo == null) {
            return;
        }
        f4039c = System.currentTimeMillis();
        this.f4040a = true;
        com.baidu.location.f.f.a().i();
        a(new a(message));
        f();
        if (this.r) {
            a(cj.r);
            this.e = 0;
        }
    }

    public void a(BDLocation bDLocation) {
        b(bDLocation);
    }

    public void a(boolean z) {
        this.f4040a = z;
        d = z ? 1 : 0;
    }

    public void b() {
        synchronized (this.j) {
            try {
                ArrayList<a> arrayList = this.f;
                if (arrayList != null) {
                    arrayList.clear();
                }
            } catch (Throwable unused) {
            }
        }
        this.h = null;
        f();
    }

    public void b(Message message) {
        synchronized (this.j) {
            a aVarA = a(message.replyTo);
            if (aVarA != null) {
                this.f.remove(aVarA);
            }
        }
        t.a().c();
        f();
        if (this.r) {
            a("stop");
            this.e = 0;
        }
    }

    public void b(BDLocation bDLocation) {
        BDLocation bDLocation2;
        if (bDLocation == null || bDLocation.getLocType() != 161 || com.baidu.location.a.a.a().b()) {
            if (!bDLocation.hasAltitude() && this.f4041b && (bDLocation.getLocType() == 161 || bDLocation.getLocType() == 66)) {
                double d2 = com.baidu.location.c.a.a().a(bDLocation.getLongitude(), bDLocation.getLatitude())[0];
                com.baidu.location.c.a.a();
                if (d2 < 9999.0d) {
                    bDLocation.setAltitude(d2);
                }
            }
            if (bDLocation.getLocType() == 61) {
                bDLocation.setGpsAccuracyStatus(com.baidu.location.c.a.a().a(bDLocation));
            }
            synchronized (this.j) {
                Iterator<a> it = this.f.iterator();
                while (it.hasNext()) {
                    try {
                        a next = it.next();
                        next.a(bDLocation);
                        if (next.d > 4) {
                            it.remove();
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        } else {
            if (this.i == null) {
                BDLocation bDLocation3 = new BDLocation();
                this.i = bDLocation3;
                bDLocation3.setLocType(505);
            }
            synchronized (this.j) {
                Iterator<a> it2 = this.f.iterator();
                while (it2.hasNext()) {
                    try {
                        a next2 = it2.next();
                        next2.a(this.i);
                        if (next2.d > 4) {
                            it2.remove();
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
        }
        if (bDLocation != null && (bDLocation.getLocType() == 61 || bDLocation.getLocType() == 161 || bDLocation.getLocType() == 66)) {
            com.baidu.location.b.c.a().a(bDLocation.getLatitude(), bDLocation.getLongitude());
            com.baidu.location.b.c.a().a(bDLocation.getCityCode());
        }
        boolean z = o.j;
        if (z) {
            o.j = false;
        }
        if (com.baidu.location.h.i.W >= 10000) {
            if (bDLocation.getLocType() == 61 || bDLocation.getLocType() == 161 || bDLocation.getLocType() == 66) {
                BDLocation bDLocation4 = this.h;
                if (bDLocation4 != null) {
                    float[] fArr = new float[1];
                    Location.distanceBetween(bDLocation4.getLatitude(), this.h.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude(), fArr);
                    if (fArr[0] <= com.baidu.location.h.i.Y && !z) {
                        return;
                    }
                    this.h = null;
                    bDLocation2 = new BDLocation(bDLocation);
                } else {
                    bDLocation2 = new BDLocation(bDLocation);
                }
                this.h = bDLocation2;
            }
        }
    }

    public void c() {
        synchronized (this.j) {
            Iterator<a> it = this.f.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    public void c(BDLocation bDLocation) {
        Address addressA = o.c().a(bDLocation);
        String strF = o.c().f();
        List<Poi> listG = o.c().g();
        PoiRegion poiRegionH = o.c().h();
        if (addressA != null) {
            bDLocation.setAddr(addressA);
        }
        if (strF != null) {
            bDLocation.setLocationDescribe(strF);
        }
        if (listG != null) {
            bDLocation.setPoiList(listG);
        }
        if (poiRegionH != null) {
            bDLocation.setPoiRegion(poiRegionH);
        }
        if (com.baidu.location.indoor.h.a().f() && com.baidu.location.indoor.h.a().g() != null) {
            bDLocation.setFloor(com.baidu.location.indoor.h.a().g());
            bDLocation.setIndoorLocMode(true);
            if (com.baidu.location.indoor.h.a().h() != null) {
                bDLocation.setBuildingID(com.baidu.location.indoor.h.a().h());
            }
        }
        a(bDLocation);
        o.c().c(bDLocation);
    }

    public boolean c(Message message) {
        a aVarA = a(message.replyTo);
        if (aVarA == null) {
            return false;
        }
        LocationClientOption locationClientOption = aVarA.f4044c;
        int i = locationClientOption.scanSpan;
        locationClientOption.scanSpan = message.getData().getInt("scanSpan", aVarA.f4044c.scanSpan);
        if (aVarA.f4044c.scanSpan < 1000) {
            t.a().c();
            this.f4040a = false;
        } else {
            this.f4040a = true;
        }
        LocationClientOption locationClientOption2 = aVarA.f4044c;
        if (locationClientOption2.scanSpan > 999 && i < 1000) {
            if (locationClientOption2.mIsNeedDeviceDirect || locationClientOption2.isNeedAltitude) {
                t.a().a(aVarA.f4044c.mIsNeedDeviceDirect);
                t.a().b();
            }
            this.f4041b = this.f4041b || aVarA.f4044c.isNeedAltitude;
            z = true;
        }
        aVarA.f4044c.openGps = message.getData().getBoolean("openGPS", aVarA.f4044c.openGps);
        String string = message.getData().getString("coorType");
        LocationClientOption locationClientOption3 = aVarA.f4044c;
        if (string == null || string.equals("")) {
            string = aVarA.f4044c.coorType;
        }
        locationClientOption3.coorType = string;
        String string2 = message.getData().getString("addrType");
        LocationClientOption locationClientOption4 = aVarA.f4044c;
        if (string2 == null || string2.equals("")) {
            string2 = aVarA.f4044c.addrType;
        }
        locationClientOption4.addrType = string2;
        if (!com.baidu.location.h.i.e.equals(aVarA.f4044c.addrType)) {
            o.c().l();
        }
        aVarA.f4044c.timeOut = message.getData().getInt("timeOut", aVarA.f4044c.timeOut);
        aVarA.f4044c.location_change_notify = message.getData().getBoolean("location_change_notify", aVarA.f4044c.location_change_notify);
        aVarA.f4044c.priority = message.getData().getInt(RemoteMessageConst.Notification.PRIORITY, aVarA.f4044c.priority);
        com.baidu.location.h.i.f = aVarA.f4044c.priority;
        int i2 = message.getData().getInt("wifitimeout", Integer.MAX_VALUE);
        if (i2 < com.baidu.location.h.i.af) {
            com.baidu.location.h.i.af = i2;
        }
        f();
        return z;
    }

    public int d(Message message) {
        Messenger messenger;
        a aVarA;
        if (message == null || (messenger = message.replyTo) == null || (aVarA = a(messenger)) == null || aVarA.f4044c == null) {
            return 1;
        }
        return com.baidu.location.h.i.f;
    }

    public String d() {
        StringBuilder sb;
        StringBuffer stringBuffer = new StringBuffer(256);
        if (this.f.isEmpty()) {
            return "&prod=" + com.baidu.location.h.b.f + Constants.COLON_SEPARATOR + com.baidu.location.h.b.e;
        }
        String string = stringBuffer.toString();
        try {
            a aVar = this.f.get(0);
            String str = aVar.f4044c.prodName;
            if (str != null) {
                stringBuffer.append(str);
            }
            if (aVar.f4042a != null) {
                stringBuffer.append(Constants.COLON_SEPARATOR);
                stringBuffer.append(aVar.f4042a);
                stringBuffer.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            }
            if (string == null || string.equals("")) {
                sb = new StringBuilder();
                sb.append("&prod=");
                sb.append(com.baidu.location.h.b.f);
                sb.append(Constants.COLON_SEPARATOR);
                string = com.baidu.location.h.b.e;
            } else {
                sb = new StringBuilder();
                sb.append("&prod=");
            }
            sb.append(string);
            return sb.toString();
        } catch (Exception unused) {
            return "&prod=" + com.baidu.location.h.b.f + Constants.COLON_SEPARATOR + com.baidu.location.h.b.e;
        }
    }

    public void d(BDLocation bDLocation) {
        c(bDLocation);
    }

    public int e(Message message) {
        Messenger messenger;
        a aVarA;
        LocationClientOption locationClientOption;
        if (message == null || (messenger = message.replyTo) == null || (aVarA = a(messenger)) == null || (locationClientOption = aVarA.f4044c) == null) {
            return 1000;
        }
        return locationClientOption.scanSpan;
    }

    public void e() {
        try {
            synchronized (this.j) {
                Iterator<a> it = this.f.iterator();
                while (it.hasNext()) {
                    it.next().b();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
