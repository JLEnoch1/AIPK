package com.baidu.location.b;

import android.location.Location;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.baidu.location.Address;
import com.baidu.location.BDLocation;
import com.baidu.location.Poi;
import com.baidu.location.PoiRegion;
import com.baidu.location.b.l;
import com.baidu.location.e.d;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.sdk.SDKOptions;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class o extends l {
    public static String h = "0";
    public static boolean j = false;
    private static o k;
    private long B;
    private double F;
    private double G;
    public l.c g;
    private boolean l = true;
    private String m = null;
    private BDLocation n = null;
    private BDLocation o = null;
    private Location p = null;
    private com.baidu.location.f.k q = null;
    private com.baidu.location.f.a r = null;
    private HashSet<String> s = null;
    private com.baidu.location.f.k t = null;
    private com.baidu.location.f.a u = null;
    private boolean v = true;
    private volatile boolean w = false;
    private boolean x = false;
    private long y = 0;
    private long z = 0;
    private Address A = null;
    private String C = null;
    private List<Poi> D = null;
    private PoiRegion E = null;
    private boolean H = false;
    private long I = 0;
    private long J = 0;
    private a K = null;
    private boolean L = false;
    private boolean M = false;
    private boolean N = true;
    public final Handler i = new l.b();
    private boolean O = false;
    private boolean P = false;
    private b Q = null;
    private boolean R = false;
    private int S = 0;
    private long T = 0;
    private boolean U = false;
    private String V = null;
    private boolean W = false;
    private boolean X = false;
    private boolean Y = false;
    private long Z = 0;
    private Address aa = null;
    private boolean ab = true;

    private class a implements Runnable {
        private a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (o.this.L) {
                o.this.L = false;
                if (o.this.M || com.baidu.location.f.d.a().k()) {
                    return;
                }
                o.this.a(false, false);
            }
        }
    }

    private class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (o.this.R) {
                o.this.R = false;
            }
            if (o.this.x) {
                o.this.x = false;
                o.this.h(null);
            }
        }
    }

    private o() {
        this.g = null;
        this.g = new l.c();
        this.e = new l.a();
    }

    private boolean a(com.baidu.location.f.a aVar) {
        if (aVar == null) {
            return false;
        }
        if (this.u == null) {
            return true;
        }
        return !aVar.a(r0);
    }

    private boolean a(com.baidu.location.f.a aVar, com.baidu.location.f.a aVar2) {
        if (aVar2 == aVar) {
            return false;
        }
        if (aVar2 == null || aVar == null) {
            return true;
        }
        return !aVar.a(aVar2);
    }

    private boolean a(com.baidu.location.f.a aVar, HashSet<String> hashSet) {
        com.baidu.location.f.a aVarF = com.baidu.location.f.f.a().f();
        this.f4101b = aVarF;
        boolean zA = a(aVar, aVarF);
        if (com.baidu.location.h.i.aG == 0) {
            return zA;
        }
        boolean z = zA || com.baidu.location.f.f.a().a(aVar, this.f4101b);
        HashSet<String> hashSetC = com.baidu.location.f.f.a().c(this.f4101b);
        this.f4102c = hashSetC;
        return z || a(hashSet, hashSetC);
    }

    private boolean a(com.baidu.location.f.k kVar) {
        com.baidu.location.f.k kVarU = com.baidu.location.f.f.a().u();
        this.f4100a = kVarU;
        if (kVar == kVarU) {
            return false;
        }
        if (kVarU == null || kVar == null) {
            return true;
        }
        return !com.baidu.location.f.f.a().a(this.f4100a, kVar, com.baidu.location.h.i.aA);
    }

    private boolean a(HashSet<String> hashSet, HashSet<String> hashSet2) {
        if ((hashSet == null || hashSet.isEmpty()) && (hashSet2 == null || hashSet2.isEmpty())) {
            return false;
        }
        if (hashSet == null || hashSet.isEmpty() || hashSet2 == null || hashSet2.isEmpty()) {
            return true;
        }
        int size = hashSet.size();
        Iterator<String> it = hashSet.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (hashSet2.contains(it.next())) {
                i++;
            }
        }
        return ((float) i) < ((float) size) * com.baidu.location.h.i.aH;
    }

    private void b(String str) {
        this.X = str != null && "subway".equals(str.toLowerCase());
    }

    public static synchronized o c() {
        if (k == null) {
            k = new o();
        }
        return k;
    }

    private void c(Message message) {
        if (com.baidu.location.h.i.ax && !com.baidu.location.h.i.d(com.baidu.location.f.getServiceContext())) {
            BDLocation bDLocation = new BDLocation();
            bDLocation.setLocType(62);
            com.baidu.location.b.b.a().a(bDLocation);
            return;
        }
        if (com.baidu.location.h.i.b()) {
            Log.d("baidu_location_service", "isInforbiddenTime on request location ...");
        }
        if (message.getData().getBoolean("isWaitingLocTag", false)) {
            j = true;
        }
        if (com.baidu.location.indoor.h.a().f()) {
            return;
        }
        com.baidu.location.f.c.a().b();
        int iD = com.baidu.location.b.b.a().d(message);
        if (iD == 1) {
            d(message);
            return;
        }
        if (iD == 2) {
            if (com.baidu.location.f.d.a().k()) {
                e(message);
            }
        } else {
            if (iD != 3 && iD != 4) {
                throw new IllegalArgumentException(String.format("this type %d is illegal", Integer.valueOf(iD)));
            }
            g(message);
        }
    }

    private void d(Message message) {
        if (com.baidu.location.f.d.a().k()) {
            e(message);
            t.a().c();
        } else {
            g(message);
            t.a().b();
        }
    }

    private void d(BDLocation bDLocation) {
        if (com.baidu.location.h.i.l || bDLocation.getMockGpsStrategy() <= 0) {
            com.baidu.location.b.b.a().a(bDLocation);
        } else {
            com.baidu.location.b.b.a().c(bDLocation);
        }
    }

    private void e(Message message) {
        BDLocation bDLocation = new BDLocation(com.baidu.location.f.d.a().g());
        Location locationH = com.baidu.location.f.d.a().h();
        if (locationH != null && BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU.equals(locationH.getProvider())) {
            bDLocation.setGnssProvider(BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU);
        }
        if (locationH != null) {
            bDLocation.setExtrainfo(locationH.getExtras());
        }
        if (com.baidu.location.h.i.e.equals("all") || com.baidu.location.h.i.g || com.baidu.location.h.i.i) {
            float[] fArr = new float[2];
            Location.distanceBetween(this.G, this.F, bDLocation.getLatitude(), bDLocation.getLongitude(), fArr);
            if (fArr[0] < 100.0f) {
                Address address = this.A;
                if (address != null) {
                    bDLocation.setAddr(address);
                }
                String str = this.C;
                if (str != null) {
                    bDLocation.setLocationDescribe(str);
                }
                List<Poi> list = this.D;
                if (list != null) {
                    bDLocation.setPoiList(list);
                }
                PoiRegion poiRegion = this.E;
                if (poiRegion != null) {
                    bDLocation.setPoiRegion(poiRegion);
                }
            } else {
                this.H = true;
                g(null);
            }
        }
        this.n = bDLocation;
        this.o = null;
        d(bDLocation);
    }

    private void e(BDLocation bDLocation) {
        this.Y = bDLocation != null && bDLocation.isInIndoorPark();
    }

    private void f(Message message) {
        b bVar;
        if (!com.baidu.location.f.f.a().k()) {
            h(message);
            return;
        }
        this.x = true;
        if (this.Q == null) {
            this.Q = new b();
        }
        if (this.R && (bVar = this.Q) != null) {
            this.i.removeCallbacks(bVar);
        }
        this.i.postDelayed(this.Q, 3500L);
        this.R = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(Message message) {
        this.S = 0;
        if (!this.v) {
            f(message);
            this.J = SystemClock.uptimeMillis();
            return;
        }
        this.S = 1;
        this.J = SystemClock.uptimeMillis();
        if (com.baidu.location.f.f.a().b(com.baidu.location.h.i.af)) {
            f(message);
        } else {
            h(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void h(Message message) {
        Location locationD;
        boolean zA;
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.y;
        if (!this.w || jCurrentTimeMillis > 12000) {
            if (System.currentTimeMillis() - this.y > 0 && System.currentTimeMillis() - this.y < 1000) {
                if (this.n != null) {
                    com.baidu.location.b.b.a().a(this.n);
                }
                p();
                return;
            }
            this.w = true;
            this.l = a(this.r, this.s);
            boolean zA2 = a(this.q);
            boolean zL = com.baidu.location.h.i.l();
            if (zL) {
                locationD = com.baidu.location.f.c.a().d();
                zA = com.baidu.location.f.c.a().a(this.p, locationD);
            } else {
                locationD = null;
                zA = false;
            }
            if (!zA2 && !this.l && this.n != null && !this.H && !com.baidu.location.f.f.a().n() && !zA) {
                if (this.o != null && System.currentTimeMillis() - this.z > 30000) {
                    this.n = this.o;
                    this.o = null;
                }
                if (t.a().d()) {
                    this.n.setDirection(t.a().e());
                }
                if (this.n.getLocType() == 62) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - this.T;
                    if (jCurrentTimeMillis2 <= 0) {
                        jCurrentTimeMillis2 = 0;
                    }
                    if (this.n.getLocType() == 61 || this.n.getLocType() == 161 || this.n.getLocType() == 160 || (this.n.getLocType() == 62 && jCurrentTimeMillis2 < 15000)) {
                        com.baidu.location.b.b.a().a(this.n);
                        p();
                        return;
                    }
                }
            }
            this.y = System.currentTimeMillis();
            String strA = a((String) null);
            this.P = false;
            if (strA == null) {
                this.P = true;
                this.T = System.currentTimeMillis();
                String[] strArrO = new String[2];
                try {
                    strArrO = o();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                if (jCurrentTimeMillis3 - this.I > 60000) {
                    this.I = jCurrentTimeMillis3;
                }
                String strQ = com.baidu.location.f.f.a().q();
                if (strQ != null) {
                    str = strQ + b() + strArrO[0];
                } else {
                    str = "" + b() + strArrO[0];
                }
                if (this.f4101b != null && com.baidu.location.f.f.a().b(this.f4101b) != null) {
                    str = com.baidu.location.f.f.a().b(this.f4101b) + str;
                }
                String strA2 = com.baidu.location.h.b.a().a(true);
                if (strA2 != null) {
                    str = str + strA2;
                }
            } else {
                str = strA + com.baidu.location.h.i.e(com.baidu.location.f.getServiceContext());
            }
            if (zL) {
                String strB = com.baidu.location.f.c.a().b(locationD);
                if (strB != null) {
                    str = str + strB + "&per_c=1";
                }
                this.p = locationD;
            }
            if (this.m != null) {
                str = str + this.m;
                this.m = null;
            }
            String str2 = str + e.a().c();
            long jB = this.f4100a != null ? com.baidu.location.f.f.a().b(this.f4100a) : 0L;
            if (str2.length() > com.baidu.location.h.i.aN) {
                String[] strArrSplit = str2.split("&cl_list=");
                if (strArrSplit.length == 2) {
                    String[] strArrSplit2 = strArrSplit[1].split("&", 2);
                    if (strArrSplit2.length == 2) {
                        str2 = strArrSplit[0] + "&cl_list=null&" + strArrSplit2[1];
                    } else {
                        str2 = strArrSplit[0] + "&cl_list=null";
                    }
                }
            }
            this.g.a(str2, jB);
            this.r = this.f4101b;
            this.s = this.f4102c;
            this.q = this.f4100a;
            if (!com.baidu.location.f.d.a().k()) {
                n();
            }
            if (com.baidu.location.e.d.a().h()) {
                if (this.K == null) {
                    this.K = new a();
                }
                this.i.postDelayed(this.K, com.baidu.location.e.d.a().a(com.baidu.location.f.b.a(com.baidu.location.f.f.a().g())));
                this.L = true;
            }
            if (this.v) {
                this.v = false;
                if (com.baidu.location.f.f.a().m() && message != null && com.baidu.location.b.b.a().e(message) < 1000 && com.baidu.location.e.d.a().d()) {
                    com.baidu.location.e.d.a().i();
                }
                com.baidu.location.c.b.a().b();
            }
            int i = this.S;
            if (i > 0) {
                if (i == 2) {
                    com.baidu.location.f.f.a().k();
                }
                this.S = 0;
            }
        }
    }

    private void m() {
        try {
            String str = null;
            String strA = r.a().a("FirstLocAddr", (String) null);
            if (strA != null) {
                String[] strArrSplit = new String(Base64.decode(strA.getBytes(), 0)).split(HXBridgeUtil.UNDERLINE_STR);
                if (strArrSplit.length == 2) {
                    this.Z = Long.parseLong(strArrSplit[0]);
                    str = strArrSplit[1];
                }
                if (str != null) {
                    String[] strArrSplit2 = str.split(";");
                    if (strArrSplit2.length == 10) {
                        this.aa = new Address.Builder().country(strArrSplit2[0]).countryCode(strArrSplit2[1]).province(strArrSplit2[2]).city(strArrSplit2[3]).cityCode(strArrSplit2[4]).district(strArrSplit2[5]).street(strArrSplit2[6]).streetNumber(strArrSplit2[7]).adcode(strArrSplit2[8]).town(strArrSplit2[9]).build();
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean n() {
        double dRandom = Math.random();
        SystemClock.uptimeMillis();
        com.baidu.location.f.a aVarF = com.baidu.location.f.f.a().f();
        com.baidu.location.f.k kVarU = com.baidu.location.f.f.a().u();
        long jC = (kVarU == null || kVarU.a() <= 0) ? 0L : com.baidu.location.f.f.a().c(kVarU);
        boolean z = aVarF != null && aVarF.e() && (kVarU == null || kVarU.a() == 0);
        BDLocation bDLocation = null;
        if (com.baidu.location.e.d.a().d() && com.baidu.location.e.d.a().f() && jC < 60 && (z || (0.0d < dRandom && dRandom < com.baidu.location.e.d.a().o()))) {
            BDLocation bDLocationA = com.baidu.location.e.d.a().a(com.baidu.location.f.f.a().f(), com.baidu.location.f.f.a().u(), null, d.b.IS_MIX_MODE, d.a.NEED_TO_LOG);
            if (bDLocationA != null) {
                boolean z2 = (com.baidu.location.h.i.e.equals("all") && bDLocationA.getAddrStr() == null) ? false : true;
                if (com.baidu.location.h.i.g && bDLocationA.getLocationDescribe() == null) {
                    z2 = false;
                }
                if (com.baidu.location.h.i.i && bDLocationA.getPoiList() == null) {
                    z2 = false;
                }
                if (z2) {
                    bDLocation = bDLocationA;
                }
            }
        }
        if (bDLocation != null && bDLocation.getLocType() == 66 && this.w) {
            BDLocation bDLocation2 = new BDLocation(bDLocation);
            bDLocation2.setLocType(161);
            if (this.w) {
                this.M = true;
                com.baidu.location.b.b.a().a(bDLocation2);
                this.n = bDLocation2;
                return true;
            }
        }
        return false;
    }

    private String[] o() {
        boolean z;
        f fVarA;
        int i;
        String[] strArr = {"", "Location failed beacuse we can not get any loc information!"};
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("&apl=");
        int iB = com.baidu.location.h.i.b(com.baidu.location.f.getServiceContext());
        String str = "Location failed beacuse we can not get any loc information in airplane mode, you can turn it off and try again!!";
        if (iB == 1) {
            strArr[1] = "Location failed beacuse we can not get any loc information in airplane mode, you can turn it off and try again!!";
        }
        stringBuffer.append(iB);
        String strE = com.baidu.location.h.i.e(com.baidu.location.f.getServiceContext());
        if (strE.contains("per=0|0|")) {
            strArr[1] = "Location failed beacuse we can not get any loc information without any location permission!";
        }
        stringBuffer.append(strE);
        if (Build.VERSION.SDK_INT >= 23) {
            stringBuffer.append("&loc=");
            int iC = com.baidu.location.h.i.c(com.baidu.location.f.getServiceContext());
            if (iC == 0) {
                strArr[1] = "Location failed beacuse we can not get any loc information with the phone loc mode is off, you can turn it on and try again!";
                z = true;
            } else {
                z = false;
            }
            stringBuffer.append(iC);
        } else {
            z = false;
        }
        stringBuffer.append("&lmd=");
        int iC2 = com.baidu.location.h.i.c(com.baidu.location.f.getServiceContext());
        if (iC2 >= 0) {
            stringBuffer.append(iC2);
        }
        String strH = com.baidu.location.f.f.a().h();
        String strP = com.baidu.location.f.f.a().p();
        stringBuffer.append(strP);
        stringBuffer.append(strH);
        stringBuffer.append(com.baidu.location.h.i.f(com.baidu.location.f.getServiceContext()));
        if (iB != 1) {
            if (strE.contains("per=0|0|")) {
                f.a().a(62, 4, "Location failed beacuse we can not get any loc information without any location permission!");
            } else if (z) {
                f.a().a(62, 5, "Location failed beacuse we can not get any loc information with the phone loc mode is off, you can turn it on and try again!");
            } else if (strH != null && strP != null && strH.equals("&sim=1") && !strP.equals("&wifio=1")) {
                fVarA = f.a();
                i = 6;
                str = "Location failed beacuse we can not get any loc information , you can insert a sim card or open wifi and try again!";
            } else if (!com.baidu.location.h.i.l()) {
                f.a().a(62, 9, "Location failed beacuse we can not get any loc information!");
            }
            strArr[0] = stringBuffer.toString();
            return strArr;
        }
        fVarA = f.a();
        i = 7;
        fVarA.a(62, i, str);
        strArr[0] = stringBuffer.toString();
        return strArr;
    }

    private void p() {
        this.w = false;
        this.M = false;
        this.N = false;
        this.H = false;
        q();
        if (this.ab) {
            this.ab = false;
        }
    }

    private void q() {
        if (this.n == null || !com.baidu.location.f.f.a().m()) {
            return;
        }
        z.a().d();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Address a(BDLocation bDLocation) {
        Address addressBuild;
        if (com.baidu.location.h.i.e.equals("all") || com.baidu.location.h.i.g || com.baidu.location.h.i.i) {
            float[] fArr = new float[2];
            Location.distanceBetween(this.G, this.F, bDLocation.getLatitude(), bDLocation.getLongitude(), fArr);
            float f = fArr[0];
            if (f >= 100.0d) {
                if (this.A == null) {
                    addressBuild = System.currentTimeMillis() - this.Z < SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL ? this.aa : null;
                } else if (f < 1000.0d) {
                    addressBuild = new Address.Builder().country(this.A.country).countryCode(this.A.countryCode).province(this.A.province).city(this.A.city).cityCode(this.A.cityCode).district(this.A.district).adcode(this.A.adcode).town(this.A.town).build();
                }
                this.C = null;
                this.D = null;
                this.E = null;
                this.H = true;
                this.i.post(new Runnable() { // from class: com.baidu.location.b.o.1
                    @Override // java.lang.Runnable
                    public void run() {
                        o.this.g(null);
                    }
                });
                return addressBuild;
            }
            Address address = this.A;
            if (address != null) {
                return address;
            }
        }
        return null;
    }

    @Override // com.baidu.location.b.l
    public void a() {
        BDLocation bDLocation;
        a aVar = this.K;
        if (aVar != null && this.L) {
            this.L = false;
            this.i.removeCallbacks(aVar);
        }
        if (com.baidu.location.f.d.a().k()) {
            BDLocation bDLocation2 = new BDLocation(com.baidu.location.f.d.a().g());
            Location locationH = com.baidu.location.f.d.a().h();
            if (locationH != null && BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU.equals(locationH.getProvider())) {
                bDLocation2.setGnssProvider(BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU);
            }
            if (locationH != null) {
                bDLocation2.setExtrainfo(locationH.getExtras());
            }
            if (com.baidu.location.h.i.e.equals("all") || com.baidu.location.h.i.g || com.baidu.location.h.i.i) {
                float[] fArr = new float[2];
                Location.distanceBetween(this.G, this.F, bDLocation2.getLatitude(), bDLocation2.getLongitude(), fArr);
                if (fArr[0] < 100.0f) {
                    Address address = this.A;
                    if (address != null) {
                        bDLocation2.setAddr(address);
                    }
                    String str = this.C;
                    if (str != null) {
                        bDLocation2.setLocationDescribe(str);
                    }
                    List<Poi> list = this.D;
                    if (list != null) {
                        bDLocation2.setPoiList(list);
                    }
                    PoiRegion poiRegion = this.E;
                    if (poiRegion != null) {
                        bDLocation2.setPoiRegion(poiRegion);
                    }
                }
            }
            com.baidu.location.b.b.a().a(bDLocation2);
        } else {
            if (this.M) {
                p();
                return;
            }
            if (com.baidu.location.e.d.a().d() && com.baidu.location.e.d.a().e()) {
                bDLocation = com.baidu.location.e.d.a().a(com.baidu.location.f.f.a().f(), com.baidu.location.f.f.a().u(), null, d.b.IS_NOT_MIX_MODE, d.a.NEED_TO_LOG);
                if (bDLocation != null && bDLocation.getLocType() == 66) {
                    com.baidu.location.b.b.a().a(bDLocation);
                }
            } else {
                bDLocation = null;
            }
            if (bDLocation == null || bDLocation.getLocType() == 67) {
                if (this.l || this.n == null) {
                    if (com.baidu.location.e.a.a().f4215a) {
                        bDLocation = com.baidu.location.e.a.a().a(false);
                    } else if (bDLocation == null) {
                        bDLocation = new BDLocation();
                        bDLocation.setLocType(67);
                    }
                    if (bDLocation != null) {
                        com.baidu.location.b.b.a().a(bDLocation);
                        if (bDLocation.getLocType() == 67 && !this.P) {
                            f.a().a(67, 3, "Offline location failed, please check the net (wifi/cell)!");
                        }
                        boolean z = (com.baidu.location.h.i.e.equals("all") && bDLocation.getAddrStr() == null) ? false : true;
                        if (com.baidu.location.h.i.g && bDLocation.getLocationDescribe() == null) {
                            z = false;
                        }
                        if (!((com.baidu.location.h.i.i && bDLocation.getPoiList() == null) ? false : z)) {
                            bDLocation.setLocType(67);
                        }
                    }
                } else {
                    com.baidu.location.b.b.a().a(this.n);
                }
            }
            this.o = null;
        }
        p();
    }

    @Override // com.baidu.location.b.l
    public void a(Message message) {
        a aVar = this.K;
        if (aVar != null && this.L) {
            this.L = false;
            this.i.removeCallbacks(aVar);
        }
        BDLocation bDLocation = (BDLocation) message.obj;
        int i = message.arg1;
        if (bDLocation != null && bDLocation.getLocType() == 161) {
            b(bDLocation.getTraffic());
            e(bDLocation);
            if (i == 1) {
                e.a().a(bDLocation, "gcj02", null);
            }
        }
        if (bDLocation != null && bDLocation.getLocType() == 167 && this.P) {
            bDLocation.setLocType(62);
        }
        if (!this.U && bDLocation != null && bDLocation.getLocType() == 161) {
            String cityCode = bDLocation.getCityCode();
            if (!TextUtils.isEmpty(cityCode)) {
                r.a().b("mapcity", cityCode);
                c.a().a(cityCode);
                this.U = true;
            }
        }
        b(bDLocation);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(boolean z, boolean z2) {
        BDLocation bDLocationA;
        if (com.baidu.location.e.d.a().d() && com.baidu.location.e.d.a().g()) {
            bDLocationA = com.baidu.location.e.d.a().a(com.baidu.location.f.f.a().f(), com.baidu.location.f.f.a().u(), null, d.b.IS_NOT_MIX_MODE, d.a.NEED_TO_LOG);
            if ((bDLocationA == null || bDLocationA.getLocType() == 67) && z && com.baidu.location.e.a.a().f4215a) {
            }
        } else {
            bDLocationA = (z && com.baidu.location.e.a.a().f4215a) ? com.baidu.location.e.a.a().a(false) : null;
        }
        if (bDLocationA == null || bDLocationA.getLocType() != 66) {
            return;
        }
        boolean z3 = (com.baidu.location.h.i.e.equals("all") && bDLocationA.getAddrStr() == null) ? false : true;
        if (com.baidu.location.h.i.g && bDLocationA.getLocationDescribe() == null) {
            z3 = false;
        }
        if (((com.baidu.location.h.i.i && bDLocationA.getPoiList() == null) ? false : z3) || z2) {
            com.baidu.location.b.b.a().a(bDLocationA);
        }
    }

    public void b(Message message) {
        if (this.O) {
            c(message);
        }
    }

    public void b(BDLocation bDLocation) {
        f fVarA;
        int i;
        String str;
        String strP;
        BDLocation bDLocation2;
        String str2;
        BDLocation bDLocation3 = new BDLocation(bDLocation);
        if (bDLocation.hasAddr()) {
            Address address = bDLocation.getAddress();
            this.A = address;
            if (address != null && (str2 = address.cityCode) != null) {
                h = str2;
                this.B = System.currentTimeMillis();
            }
            this.F = bDLocation.getLongitude();
            this.G = bDLocation.getLatitude();
        }
        if (bDLocation.getLocationDescribe() != null) {
            this.C = bDLocation.getLocationDescribe();
            this.F = bDLocation.getLongitude();
            this.G = bDLocation.getLatitude();
        }
        if (bDLocation.getPoiList() != null) {
            this.D = bDLocation.getPoiList();
            this.F = bDLocation.getLongitude();
            this.G = bDLocation.getLatitude();
        }
        if (bDLocation.getPoiRegion() != null) {
            this.E = bDLocation.getPoiRegion();
            this.F = bDLocation.getLongitude();
            this.G = bDLocation.getLatitude();
        }
        boolean z = false;
        if (com.baidu.location.f.d.a().k()) {
            BDLocation bDLocation4 = new BDLocation(com.baidu.location.f.d.a().g());
            Location locationH = com.baidu.location.f.d.a().h();
            if (locationH != null && BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU.equals(locationH.getProvider())) {
                bDLocation4.setGnssProvider(BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU);
            }
            if (locationH != null) {
                bDLocation4.setExtrainfo(locationH.getExtras());
            }
            if (com.baidu.location.h.i.e.equals("all") || com.baidu.location.h.i.g || com.baidu.location.h.i.i) {
                float[] fArr = new float[2];
                Location.distanceBetween(this.G, this.F, bDLocation4.getLatitude(), bDLocation4.getLongitude(), fArr);
                if (fArr[0] < 100.0f) {
                    Address address2 = this.A;
                    if (address2 != null) {
                        bDLocation4.setAddr(address2);
                    }
                    String str3 = this.C;
                    if (str3 != null) {
                        bDLocation4.setLocationDescribe(str3);
                    }
                    List<Poi> list = this.D;
                    if (list != null) {
                        bDLocation4.setPoiList(list);
                    }
                    PoiRegion poiRegion = this.E;
                    if (poiRegion != null) {
                        bDLocation4.setPoiRegion(poiRegion);
                    }
                }
            }
            d(bDLocation4);
            p();
            return;
        }
        if (this.M) {
            float[] fArr2 = new float[2];
            BDLocation bDLocation5 = this.n;
            if (bDLocation5 != null) {
                Location.distanceBetween(bDLocation5.getLatitude(), this.n.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude(), fArr2);
            }
            if (fArr2[0] > 10.0f) {
                this.n = bDLocation;
                if (!this.N) {
                    this.N = false;
                    com.baidu.location.b.b.a().a(bDLocation);
                }
            } else if (bDLocation.getUserIndoorState() > -1) {
                this.n = bDLocation;
                com.baidu.location.b.b.a().a(bDLocation);
            }
            p();
            return;
        }
        if (bDLocation.getLocType() == 167) {
            f.a().a(167, 8, "NetWork location failed because baidu location service can not caculate the location!");
        } else if (bDLocation.getLocType() == 161) {
            int iC = com.baidu.location.h.i.c(com.baidu.location.f.getServiceContext());
            if (iC == 0 || iC == 2) {
                f.a().a(161, 1, "NetWork location successful, open gps will be better!");
            } else if (bDLocation.getRadius() >= 100.0f && bDLocation.getNetworkLocationType() != null && bDLocation.getNetworkLocationType().equals("cl") && (strP = com.baidu.location.f.f.a().p()) != null && !strP.equals("&wifio=1")) {
                f.a().a(161, 2, "NetWork location successful, open wifi will be better!");
            }
        } else {
            int i2 = 160;
            if (bDLocation.getLocType() == 160) {
                fVarA = f.a();
                i = 10;
                str = "Coarse location successful, open Accurately locate permission will be better!";
            } else if (com.baidu.location.h.i.l()) {
                i2 = 62;
                if (bDLocation.getLocType() == 62) {
                    fVarA = f.a();
                    i = 11;
                    str = "Coarse location failed because we can not get any loc result";
                }
            }
            fVarA.a(i2, i, str);
        }
        String strB = null;
        this.o = null;
        if (bDLocation.getLocType() == 161 && "cl".equals(bDLocation.getNetworkLocationType()) && (bDLocation2 = this.n) != null && bDLocation2.getLocType() == 161 && "wf".equals(this.n.getNetworkLocationType()) && System.currentTimeMillis() - this.z < 30000) {
            this.o = bDLocation;
            z = true;
        }
        com.baidu.location.b.b bVarA = com.baidu.location.b.b.a();
        if (z) {
            bVarA.a(this.n);
        } else {
            bVarA.a(bDLocation);
            this.z = System.currentTimeMillis();
        }
        if (!com.baidu.location.h.i.a(bDLocation)) {
            this.n = null;
        } else if (!z) {
            this.n = bDLocation;
        }
        int iA = com.baidu.location.h.i.a(l.d, "ssid\":\"", "\"");
        if (iA != Integer.MIN_VALUE && this.q != null) {
            strB = com.baidu.location.f.f.a().b(iA, this.q);
        }
        this.m = strB;
        if (com.baidu.location.e.d.a().d() && bDLocation.getLocType() == 161 && "cl".equals(bDLocation.getNetworkLocationType()) && a(this.r)) {
            com.baidu.location.e.d.a().a(this.r, null, bDLocation3, d.b.IS_NOT_MIX_MODE, d.a.NO_NEED_TO_LOG);
            this.u = this.r;
        }
        if (com.baidu.location.e.d.a().d() && bDLocation.getLocType() == 161 && "wf".equals(bDLocation.getNetworkLocationType())) {
            com.baidu.location.e.d.a().a(null, this.q, bDLocation3, d.b.IS_NOT_MIX_MODE, d.a.NO_NEED_TO_LOG);
            this.t = this.q;
        }
        if (this.r != null && this.q != null) {
            com.baidu.location.e.a.a().a(l.d, this.r, this.q, bDLocation3);
        }
        if (com.baidu.location.f.f.a().m()) {
            com.baidu.location.e.d.a().i();
            com.baidu.location.e.d.a().m();
        }
        p();
    }

    public void c(BDLocation bDLocation) {
        this.n = new BDLocation(bDLocation);
    }

    public void d() {
        this.v = true;
        this.w = false;
        this.O = true;
        m();
    }

    public void e() {
        this.w = false;
        this.x = false;
        this.M = false;
        this.N = true;
        l();
        this.O = false;
    }

    public String f() {
        return this.C;
    }

    public List<Poi> g() {
        return this.D;
    }

    public PoiRegion h() {
        return this.E;
    }

    public boolean i() {
        return this.l;
    }

    public void j() {
        if (!this.x) {
            com.baidu.location.c.b.a().d();
        } else {
            h(null);
            this.x = false;
        }
    }

    public boolean k() {
        return this.Y;
    }

    public void l() {
        this.n = null;
    }
}
