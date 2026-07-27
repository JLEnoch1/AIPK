package com.baidu.location.indoor;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.PoiRegion;
import com.baidu.location.b.t;
import com.baidu.location.b.w;
import com.baidu.location.indoor.a;
import com.baidu.location.indoor.f;
import com.baidu.location.indoor.k;
import com.baidu.location.indoor.m;
import com.baidu.location.indoor.mapversion.b.a;
import com.baidu.location.indoor.mapversion.b.b;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.sdk.SDKOptions;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class h implements SensorEventListener {
    private int A;
    private int B;
    private com.baidu.location.indoor.e<String> C;
    private int D;
    private com.baidu.location.indoor.e<String> E;
    private double F;
    private double G;
    private double H;
    private boolean I;
    private boolean J;
    private List<i> K;
    private int L;
    private int M;
    private int N;
    private com.baidu.location.indoor.a O;
    private String P;
    private com.baidu.location.indoor.f Q;
    private boolean R;
    private boolean S;
    private m T;
    private m.a U;
    private int V;
    private BDLocation W;
    private boolean X;
    private boolean Y;
    private boolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f4473a;
    private boolean aa;
    private boolean ab;
    private Sensor ac;
    private boolean ad;
    private c ae;
    private e af;
    private g ag;
    private b ah;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SimpleDateFormat f4474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4475c;
    private boolean d;
    private int e;
    private boolean f;
    private long g;
    private volatile boolean h;
    private C0079h i;
    private j j;
    private long k;
    private boolean l;
    private boolean m;
    private long n;
    private long o;
    private int p;
    private String q;
    private k.b r;
    private int s;
    private int t;
    private String u;
    private String v;
    private com.baidu.location.indoor.i w;
    private String x;
    private String y;
    private String z;

    class a {
    }

    class b {
        private ArrayList<Double> e;
        private ArrayList<String> f;
        private Map<String, Integer> i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f4483a = null;
        private Map<String, Double> g = null;
        private int h = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4484b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f4485c = null;

        public b() {
            this.e = null;
            this.f = null;
            this.i = null;
            this.e = new ArrayList<>();
            this.f = new ArrayList<>();
            this.i = new HashMap();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int a(BDLocation bDLocation) {
            if (!bDLocation.getBuildingID().equals(this.f4485c)) {
                this.f4485c = bDLocation.getBuildingID();
                a();
            }
            if (b(bDLocation.getRetFields("p_floor")) != 0) {
                this.f4484b = 0;
                return 1;
            }
            try {
                double dDoubleValue = 0.0d;
                if (this.f.size() == 0) {
                    for (Map.Entry<String, Double> entry : this.g.entrySet()) {
                        this.f.add(entry.getKey());
                        this.e.add(entry.getValue());
                    }
                } else {
                    ArrayList<String> arrayList = new ArrayList<>();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<String> it = this.f.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next());
                        arrayList2.add(Double.valueOf(0.0d));
                    }
                    HashMap map = new HashMap();
                    for (Map.Entry<String, Double> entry2 : this.g.entrySet()) {
                        String key = entry2.getKey();
                        Double value = entry2.getValue();
                        map.put(key, value);
                        if (!this.f.contains(key)) {
                            arrayList.add(key);
                            arrayList2.add(value);
                        }
                    }
                    Iterator<Double> it2 = this.g.values().iterator();
                    double dDoubleValue2 = 0.0d;
                    while (it2.hasNext()) {
                        dDoubleValue2 += it2.next().doubleValue();
                    }
                    for (int i = 0; i < arrayList.size(); i++) {
                        arrayList2.set(i, map.containsKey(arrayList.get(i)) ? map.get(arrayList.get(i)) : Double.valueOf((1.0d - dDoubleValue2) / ((double) (this.h - map.size()))));
                    }
                    ArrayList<Double> arrayList3 = new ArrayList<>();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        arrayList3.add(Double.valueOf(0.0d));
                    }
                    for (int i3 = 0; i3 < this.f.size(); i3++) {
                        Double d = this.e.get(i3);
                        ArrayList<Double> arrayListA = a(arrayList, this.f.get(i3));
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            arrayList3.set(i4, Double.valueOf(arrayList3.get(i4).doubleValue() + (d.doubleValue() * arrayListA.get(i4).doubleValue() * ((Double) arrayList2.get(i4)).doubleValue())));
                        }
                    }
                    this.f = arrayList;
                    this.e = a(arrayList3);
                }
                String str = null;
                for (int i5 = 0; i5 < this.f.size(); i5++) {
                    if (this.e.get(i5).doubleValue() > dDoubleValue) {
                        dDoubleValue = this.e.get(i5).doubleValue();
                        str = this.f.get(i5);
                    }
                }
                this.f4483a = str;
            } catch (Exception unused) {
                this.f4484b = 0;
            }
            this.f4484b = 1;
            return 0;
        }

        private int a(String str) {
            if (this.i.containsKey(str)) {
                return this.i.get(str).intValue();
            }
            int i = 1000;
            try {
                if (str.startsWith("F") || str.startsWith("f")) {
                    i = Integer.parseInt(str.substring(1)) - 1;
                } else if (str.startsWith("B") || str.startsWith("b")) {
                    i = -Integer.parseInt(str.substring(1));
                }
            } catch (Exception unused) {
            }
            this.i.put(str, Integer.valueOf(i));
            return i;
        }

        private ArrayList<Double> a(ArrayList<Double> arrayList) {
            ArrayList<Double> arrayList2 = new ArrayList<>();
            Double dValueOf = Double.valueOf(0.0d);
            Iterator<Double> it = arrayList.iterator();
            while (it.hasNext()) {
                dValueOf = Double.valueOf(dValueOf.doubleValue() + it.next().doubleValue());
            }
            Iterator<Double> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Double.valueOf(it2.next().doubleValue() / dValueOf.doubleValue()));
            }
            return arrayList2;
        }

        private ArrayList<Double> a(ArrayList<String> arrayList, String str) {
            ArrayList<Double> arrayList2 = new ArrayList<>();
            double[] dArr = {180.0d, 10.0d, 1.0d};
            int iA = a(str);
            Iterator<String> it = arrayList.iterator();
            if (iA == 1000) {
                while (it.hasNext()) {
                    arrayList2.add(Double.valueOf(it.next().equals(str) ? dArr[0] : dArr[2]));
                }
                return arrayList2;
            }
            while (it.hasNext()) {
                int iA2 = a(it.next());
                int i = iA2 == 1000 ? 2 : iA > iA2 ? iA - iA2 : iA2 - iA;
                if (i > 2) {
                    i = 2;
                }
                arrayList2.add(Double.valueOf(dArr[i]));
            }
            return arrayList2;
        }

        private void a() {
            this.e.clear();
            this.f.clear();
            this.i.clear();
        }

        private int b(String str) {
            try {
                String[] strArrSplit = str.split(";");
                if (strArrSplit.length <= 1) {
                    return 1;
                }
                this.h = Integer.parseInt(strArrSplit[0]);
                this.g = new HashMap();
                for (int i = 1; i < strArrSplit.length; i++) {
                    String[] strArrSplit2 = strArrSplit[i].split(Constants.COLON_SEPARATOR);
                    this.g.put(strArrSplit2[0], Double.valueOf(Double.parseDouble(strArrSplit2[1])));
                }
                return 0;
            } catch (Exception unused) {
                return 1;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String b() {
            return this.f4483a;
        }
    }

    class c {
        private float d = -0.18181887f;
        private float e = -0.90904963f;
        private float f = -0.55321634f;
        private float g = -0.05259979f;
        private float h = 24.0f;
        private float i = 8.61f;
        private float j = 4.25f;
        private float k = 60.39f;
        private float l = 15.6f;
        private float m = 68.07f;
        private float n = 11.61f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArrayList<ArrayList<Float>> f4486a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public double[] f4487b = null;

        public c() {
        }

        public double a(double d, double d2, double d3, double d4) {
            double[] dArrA = a(d2, d3);
            double dAbs = Math.abs(d4 - dArrA[0]);
            return dAbs > dArrA[1] * 2.0d ? d + dAbs : d;
        }

        public double[] a(double d, double d2) {
            return com.baidu.location.c.a.a().a(d, d2);
        }
    }

    public class d extends Handler {
        public d() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (com.baidu.location.f.isServing) {
                int i = message.what;
                if (i == 21) {
                    h.this.a(message);
                    return;
                }
                if (i == 41) {
                    h.this.k();
                } else if (i != 801) {
                    super.dispatchMessage(message);
                } else {
                    h.this.a((BDLocation) message.obj);
                }
            }
        }
    }

    class e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private double f4491b = -1.0d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f4492c = 0;
        private long d = 0;
        private long e = 0;
        private long f = 0;
        private long g = 0;
        private long h = 0;
        private long i = 0;
        private long j = 0;
        private long k = 0;
        private double l = 0.0d;
        private double m = 0.0d;
        private double n = 0.0d;
        private double o = 0.0d;
        private int p = 0;
        private int q = 0;
        private com.baidu.location.f.k r = null;
        private long s = 0;
        private int t = 0;
        private int u = 0;

        public e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            this.f4491b = -1.0d;
            this.f4492c = 0L;
            this.d = 0L;
            this.f = 0L;
            this.g = 0L;
            this.h = 0L;
            this.i = 0L;
            this.j = 0L;
            this.k = 0L;
            this.l = 0.0d;
            this.m = 0.0d;
            this.p = 0;
            this.q = 0;
            this.r = null;
            this.s = 0L;
            this.t = 0;
            this.u = 0;
            this.e = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(double d, double d2, double d3, long j) {
            this.j = j;
            this.u = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(Location location, boolean z) {
            this.k = System.currentTimeMillis();
            double longitude = location.getLongitude();
            double latitude = location.getLatitude();
            double d = this.l;
            if (d != 0.0d) {
                float[] fArr = new float[2];
                Location.distanceBetween(this.m, d, latitude, longitude, fArr);
                float f = fArr[0];
                if (f < 20.0f) {
                    this.p++;
                } else {
                    this.p = 0;
                }
                if (f < 5.0f) {
                    this.q++;
                } else {
                    this.q = 0;
                }
            }
            this.l = longitude;
            this.m = latitude;
            if (location.hasSpeed() && location.getSpeed() > 3.0f) {
                this.h = System.currentTimeMillis();
            }
            if (location.getAccuracy() >= 50.0f || z) {
                this.t = 0;
            } else {
                this.t++;
            }
            if (this.t <= 10 || System.currentTimeMillis() - this.f4492c <= 30000) {
                return;
            }
            h.this.d();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a(double d, double d2, double d3) {
            if (!h.this.af.c()) {
                return true;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.f;
            if (j != 0 && jCurrentTimeMillis - j > ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT) {
                return true;
            }
            if (this.q >= 5 && d3 < 15.0d && jCurrentTimeMillis - this.f4492c > 20000) {
                float[] fArr = new float[2];
                Location.distanceBetween(this.o, this.n, d2, d, fArr);
                if (fArr[0] > 30.0f) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a(BDLocation bDLocation, double d, String str) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.i = jCurrentTimeMillis;
            this.f4491b = d;
            this.n = bDLocation.getLongitude();
            this.o = bDLocation.getLatitude();
            if (str.equals("wifi")) {
                this.f4492c = jCurrentTimeMillis;
            }
            if (str.equals("gps")) {
                this.e = jCurrentTimeMillis;
            }
            if (e()) {
                this.f = jCurrentTimeMillis;
            }
            h hVar = h.this;
            hVar.d = hVar.a(bDLocation.getLongitude(), bDLocation.getLatitude());
            if (h.this.d || h.this.f4475c == 1) {
                this.g = jCurrentTimeMillis;
            }
            long j = this.s;
            if (j != 0 && jCurrentTimeMillis - j > 30000 && jCurrentTimeMillis - this.j < ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT && jCurrentTimeMillis - this.k < ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT) {
                return false;
            }
            if (this.t > 10 && jCurrentTimeMillis - this.f4492c > 30000) {
                return false;
            }
            if (jCurrentTimeMillis - this.g > ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT && jCurrentTimeMillis - this.f4492c > 30000) {
                return false;
            }
            long j2 = this.f;
            return j2 == 0 || jCurrentTimeMillis - j2 <= 60000;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean b() {
            System.currentTimeMillis();
            if (h.this.l || this.p < 3) {
                return false;
            }
            if (!com.baidu.location.f.f.a().p().contains("&wifio") && h.this.f4475c != 1) {
                return false;
            }
            this.u = 1;
            return true;
        }

        private boolean c() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.h < ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT && jCurrentTimeMillis - this.f4492c > 30000) {
                return false;
            }
            if (jCurrentTimeMillis - this.k >= ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT) {
                return true;
            }
            long j = this.j;
            return j == 0 || jCurrentTimeMillis - j <= 16000 || jCurrentTimeMillis - this.f4492c <= 30000;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.baidu.location.f.k kVarU = com.baidu.location.f.f.a().u();
            if (kVarU.f4335a == null) {
                return;
            }
            com.baidu.location.f.k kVar = this.r;
            if (kVar == null || !kVarU.a(kVar)) {
                if (jCurrentTimeMillis - this.s < ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT) {
                    this.d = jCurrentTimeMillis;
                }
                this.s = jCurrentTimeMillis;
                this.r = kVarU;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean e() {
            if (this.u == 1 || !c() || this.f4491b > 25.0d || System.currentTimeMillis() - this.i > 30000) {
                return false;
            }
            this.f = System.currentTimeMillis();
            return true;
        }
    }

    private static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static h f4493a = new h();
    }

    private class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4494a = 10;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<a> f4496c = Collections.synchronizedList(new ArrayList());

        private class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public double f4497a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public double f4498b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public double f4499c;

            public a(double d, double d2, double d3) {
                this.f4497a = d;
                this.f4498b = d2;
                this.f4499c = d3;
            }
        }

        public g() {
        }

        public void a(BDLocation bDLocation) {
            this.f4496c.add(new a(bDLocation.getLongitude(), bDLocation.getLatitude(), h.this.af.f4491b));
        }

        public String toString() {
            if (this.f4496c.size() == 0) {
                return "";
            }
            try {
                StringBuffer stringBuffer = new StringBuffer();
                double d = this.f4496c.get(0).f4497a;
                double d2 = this.f4496c.get(0).f4498b;
                stringBuffer.append(String.format("%.6f:%.6f:%.1f", Double.valueOf(d), Double.valueOf(d2), Double.valueOf(this.f4496c.get(0).f4499c)));
                int size = (this.f4496c.size() > this.f4494a ? this.f4496c.size() - this.f4494a : 0) + 1;
                while (size < this.f4496c.size()) {
                    stringBuffer.append(String.format(";%.0f:%.0f:%.1f", Double.valueOf((this.f4496c.get(size).f4497a - d) * 1000000.0d), Double.valueOf((this.f4496c.get(size).f4498b - d2) * 1000000.0d), Double.valueOf(this.f4496c.get(size).f4499c)));
                    size++;
                    d = d;
                }
                return stringBuffer.toString();
            } catch (Exception e) {
                e.printStackTrace();
                return "";
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.indoor.h$h, reason: collision with other inner class name */
    class C0079h extends Thread {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile boolean f4501b = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f4502c = 0;
        private long d = 0;
        private long e = 0;

        C0079h() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            h hVar;
            long j;
            while (this.f4501b) {
                if (h.this.f4475c != 1 || h.this.d) {
                    hVar = h.this;
                    j = SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL;
                } else {
                    hVar = h.this;
                    j = PushUIConfig.dismissTime;
                }
                hVar.g = j;
                if (System.currentTimeMillis() - this.f4502c > h.this.g) {
                    com.baidu.location.f.f.a().a(com.baidu.location.f.f.a().l());
                    this.f4502c = System.currentTimeMillis();
                    h.this.h = false;
                }
                if (com.baidu.location.f.f.a().s()) {
                    this.e = 0L;
                } else {
                    long j2 = this.e + 1;
                    this.e = j2;
                    if (j2 >= 10) {
                        this.f4501b = false;
                        h.this.d();
                        return;
                    }
                }
                if (h.this.l && h.this.af != null && System.currentTimeMillis() - h.this.o > 30000 && System.currentTimeMillis() - h.this.af.f > 30000) {
                    h.a().d();
                }
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused) {
                    this.f4501b = false;
                    return;
                }
            }
        }
    }

    private class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public double f4504b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public double f4505c;
        public int d = 1;
        public double e;

        public i(int i, double d, double d2, double d3) {
            this.f4503a = i;
            this.f4504b = d;
            this.f4505c = d2;
            this.e = d3;
        }

        public String toString() {
            return this.f4505c == this.e ? String.format("%d:%.1f:%.2f", Integer.valueOf(this.d), Double.valueOf(this.f4505c), Double.valueOf(this.f4504b)) : String.format("%d:%.1f:%.2f:%.1f", Integer.valueOf(this.d), Double.valueOf(this.f4505c), Double.valueOf(this.f4504b), Double.valueOf(this.e));
        }
    }

    class j extends com.baidu.location.h.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f4507b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f4508c = false;
        private String d = null;
        private String e = null;
        private long f = 0;
        private a g = null;
        private long h = 0;
        private long i = 0;

        public j() {
            this.dB = new HashMap();
        }

        public void a() {
            boolean z;
            String str;
            if (this.f4507b) {
                this.f4508c = true;
                return;
            }
            if (h.this.f4475c != 1 || h.this.d || System.currentTimeMillis() - this.f >= 30000 || System.currentTimeMillis() - h.this.af.f4492c <= 30000) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.h;
                if (jCurrentTimeMillis >= 1000 || jCurrentTimeMillis <= 0) {
                    StringBuffer stringBuffer = new StringBuffer(1024);
                    String strB = com.baidu.location.f.f.a().b(com.baidu.location.f.f.a().f());
                    String strF = com.baidu.location.f.d.a().f();
                    stringBuffer.append(com.baidu.location.f.d.a().n());
                    h.this.H = 0.5d;
                    if (h.this.Q == null || h.this.Q.d() == null || !h.this.Q.f()) {
                        z = false;
                    } else {
                        stringBuffer.append("&bleand=");
                        stringBuffer.append(h.this.Q.d());
                        stringBuffer.append("&bleand_et=");
                        stringBuffer.append(h.this.Q.e());
                        z = true;
                    }
                    com.baidu.location.f.k kVarU = com.baidu.location.f.f.a().u();
                    String strA = h.this.a(kVarU);
                    if (strA == null) {
                        strA = com.baidu.location.f.f.a().a(h.this.e, true, kVarU, com.baidu.location.h.i.ay);
                    }
                    if (!z) {
                        if (strA == null || strA.length() < 10) {
                            return;
                        }
                        String str2 = this.e;
                        if (str2 != null && str2.equals(strA)) {
                            return;
                        }
                    }
                    this.e = strA;
                    this.f4507b = true;
                    stringBuffer.append(strB);
                    if (strF != null) {
                        stringBuffer.append(strF);
                    }
                    stringBuffer.append("&coor=gcj02");
                    stringBuffer.append("&lt=1");
                    if (strA != null && !"null".equals(strA) && !"".equals(strA)) {
                        stringBuffer.append(strA);
                    }
                    String strD = k.a().d();
                    if (h.this.M <= 2 && strD != null) {
                        stringBuffer.append("&idsl=" + strD);
                    }
                    int size = h.this.K.size();
                    stringBuffer.append(h.this.a(size));
                    h.this.L = size;
                    h.y(h.this);
                    stringBuffer.append("&drsi=" + h.this.M);
                    stringBuffer.append("&drc=" + h.this.s);
                    if (h.this.F != 0.0d && h.this.G != 0.0d) {
                        stringBuffer.append("&lst_idl=" + String.format(Locale.CHINA, "%.5f:%.5f", Double.valueOf(h.this.F), Double.valueOf(h.this.G)));
                    }
                    h.this.s = 0;
                    stringBuffer.append("&idpfv=1");
                    stringBuffer.append("&iflxy=" + h.this.ag.toString());
                    h.this.ag.f4496c.clear();
                    h.C(h.this);
                    if (h.this.P != null) {
                        stringBuffer.append(h.this.P);
                        h.this.P = null;
                    }
                    String strD2 = com.baidu.location.b.b.a().d();
                    if (strD2 != null) {
                        stringBuffer.append(strD2);
                    }
                    stringBuffer.append(com.baidu.location.h.b.a().a(true));
                    stringBuffer.append(com.baidu.location.b.e.a().c());
                    stringBuffer.append(com.baidu.location.h.i.e(com.baidu.location.f.getServiceContext()));
                    int iC = com.baidu.location.h.i.c(com.baidu.location.f.getServiceContext());
                    if (iC >= 0) {
                        stringBuffer.append("&lmd=");
                        stringBuffer.append(iC);
                    }
                    String string = stringBuffer.toString();
                    this.d = string;
                    if (string.length() > com.baidu.location.h.i.aN) {
                        String[] strArrSplit = this.d.split("&cl_list=");
                        if (strArrSplit.length == 2) {
                            String[] strArrSplit2 = strArrSplit[1].split("&", 2);
                            if (strArrSplit2.length == 2) {
                                str = strArrSplit[0] + "&cl_list=null&" + strArrSplit2[1];
                            } else {
                                str = strArrSplit[0] + "&cl_list=null";
                            }
                            this.d = str;
                        }
                    }
                    ExecutorService executorServiceB = w.a().b();
                    if (executorServiceB != null) {
                        a(executorServiceB, com.baidu.location.h.d.f4373c);
                    } else {
                        e(com.baidu.location.h.d.f4373c);
                    }
                    this.f = System.currentTimeMillis();
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x0005, code lost:
        
            r8 = r7.dA;
         */
        @Override // com.baidu.location.h.g
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void a(boolean z) {
            String strB;
            if (!z || strB == null) {
                h.u(h.this);
                h.this.V = 0;
                this.f4507b = false;
                if (h.this.p <= 40) {
                    return;
                } else {
                    h.this.d();
                }
            } else {
                try {
                    if (strB.contains("enc") && com.baidu.location.b.m.a().b()) {
                        try {
                            JSONObject jSONObject = new JSONObject(strB);
                            if (jSONObject.has("enc")) {
                                strB = com.baidu.location.b.m.a().b(jSONObject.getString("enc"));
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    if (!h.this.l) {
                        this.f4507b = false;
                        return;
                    }
                    BDLocation bDLocation = new BDLocation(strB);
                    if (bDLocation.getLocType() == 161 && bDLocation.getBuildingID() != null) {
                        h.this.W = new BDLocation(bDLocation);
                    }
                    String indoorLocationSurpportBuidlingName = bDLocation.getIndoorLocationSurpportBuidlingName();
                    if (indoorLocationSurpportBuidlingName != null && !h.this.O.a(indoorLocationSurpportBuidlingName)) {
                        h.this.O.a(indoorLocationSurpportBuidlingName, (a.InterfaceC0077a) null);
                    }
                    if (h.this.Q != null) {
                        h.this.Q.a(new f.c() { // from class: com.baidu.location.indoor.h.j.1
                            @Override // com.baidu.location.indoor.f.c
                            public void a(boolean z2, String str, String str2, String str3) {
                                if (z2) {
                                    h.this.P = "&ibuuid=" + str + "&ibname=" + str2 + "&ibfls=" + str3;
                                }
                            }
                        });
                    }
                    t.a().b(true);
                    if (bDLocation.getBuildingName() != null) {
                        h.this.y = bDLocation.getBuildingName();
                    }
                    if (bDLocation.getFloor() != null) {
                        h.this.n = System.currentTimeMillis();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        this.i = jCurrentTimeMillis;
                        int i = (int) (jCurrentTimeMillis - this.h);
                        if (i > 10000) {
                            h.this.V = 0;
                        } else if (i < 3000) {
                            h.this.V = 2;
                        } else {
                            h.this.V = 1;
                        }
                        if (bDLocation.getFloor().contains("-a")) {
                            h.this.I = true;
                            bDLocation.setFloor(bDLocation.getFloor().split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)[0]);
                        } else {
                            h.this.I = false;
                        }
                        h.this.C.add(bDLocation.getFloor());
                    }
                    Message messageObtainMessage = h.this.f4473a.obtainMessage(21);
                    messageObtainMessage.obj = bDLocation;
                    messageObtainMessage.sendToTarget();
                } catch (Exception unused) {
                }
            }
            Map<String, Object> map = this.dB;
            if (map != null) {
                map.clear();
            }
            this.f4507b = false;
        }

        @Override // com.baidu.location.h.g
        public void b() {
            if (h.this.v == null || h.this.w == null || !h.this.v.equals(h.this.w.a())) {
                this.d = "&nd_idf=1&indoor_polygon=1" + this.d;
            }
            this.dz = 1;
            if (com.baidu.location.b.m.a().b()) {
                this.d += "&enc=2";
            }
            String strT = com.baidu.location.f.f.a().t();
            if (strT != null) {
                this.dH = Jni.encodeTp4(strT);
            }
            String strEncodeTp4 = Jni.encodeTp4(this.d);
            this.d = null;
            this.dB.put("bloc", strEncodeTp4);
            this.h = System.currentTimeMillis();
        }

        public synchronized void c() {
            if (this.f4507b) {
                return;
            }
            if (this.f4508c) {
                this.f4508c = false;
                a();
            }
        }
    }

    private h() {
        this.f4475c = 0;
        this.d = false;
        this.e = 32;
        this.g = SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL;
        this.h = true;
        this.f4473a = null;
        this.i = null;
        this.j = null;
        this.k = 0L;
        this.l = false;
        this.m = false;
        this.n = 0L;
        this.o = 0L;
        this.p = 0;
        this.q = null;
        this.s = 0;
        this.t = 0;
        this.u = null;
        this.v = null;
        this.w = null;
        this.x = null;
        this.y = null;
        this.z = null;
        this.A = 0;
        this.B = 5;
        this.C = null;
        this.D = 20;
        this.E = null;
        this.F = 0.0d;
        this.G = 0.0d;
        this.H = 0.4d;
        this.I = false;
        this.J = true;
        this.K = Collections.synchronizedList(new ArrayList());
        this.L = -1;
        this.M = 0;
        this.N = 0;
        this.P = null;
        this.Q = null;
        this.R = false;
        this.S = false;
        this.f4474b = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        this.V = 2;
        this.W = null;
        this.X = false;
        this.Y = false;
        this.Z = false;
        this.aa = false;
        this.ab = false;
        this.ac = null;
        this.ad = false;
        this.ae = null;
        this.af = null;
        this.ag = null;
        this.ah = null;
        this.f = false;
        this.f4473a = new d();
        try {
            com.baidu.location.indoor.mapversion.b.a.a(com.baidu.location.f.getServiceContext());
        } catch (Exception unused) {
        }
        try {
            com.baidu.location.indoor.mapversion.b.b.a(com.baidu.location.f.getServiceContext());
        } catch (Exception unused2) {
        }
        m mVar = new m();
        this.T = mVar;
        mVar.a(1000L);
        this.U = new m.a() { // from class: com.baidu.location.indoor.h.1
            @Override // com.baidu.location.indoor.m.a
            public void a(BDLocation bDLocation) {
                String strG;
                if (h.this.f()) {
                    if (h.this.af != null && System.currentTimeMillis() - h.this.af.f4492c > 20000 && System.currentTimeMillis() - h.this.af.e < ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT) {
                        bDLocation.setLocType(61);
                        bDLocation.setFloor(null);
                        bDLocation.setBuildingID(null);
                        bDLocation.setBuildingName(null);
                    }
                    BDLocation bDLocation2 = new BDLocation(bDLocation);
                    if (com.baidu.location.f.d.a().k() && (strG = com.baidu.location.f.d.a().g()) != null) {
                        BDLocation bDLocation3 = new BDLocation(strG);
                        if (bDLocation3.getSatelliteNumber() > 0 && bDLocation3.getSpeed() > 0.0f) {
                            bDLocation2.setLocType(61);
                            bDLocation2.setSatelliteNumber(bDLocation3.getSatelliteNumber());
                            bDLocation2.setSpeed(bDLocation3.getSpeed());
                            bDLocation2.setAltitude(bDLocation3.getAltitude());
                            bDLocation2.setDirection(bDLocation3.getDirection());
                        }
                    }
                    h.this.a(bDLocation2, 29);
                    h.this.ag.a(bDLocation);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (h.this.af == null || jCurrentTimeMillis - h.this.af.f4492c <= 30000 || jCurrentTimeMillis - h.this.af.e <= 30000) {
                    return;
                }
                h.this.d();
            }
        };
        this.r = new k.b() { // from class: com.baidu.location.indoor.h.2
            @Override // com.baidu.location.indoor.k.b
            public synchronized void a(double d2, double d3, double d4, long j2, String str) {
                if (h.this.l) {
                    h.this.H = 0.4d;
                    h.this.af.a(d2, d3, d4, j2);
                    double[] dArrA = com.baidu.location.indoor.mapversion.a.a.a(h.this.u, d2, d3, d4, str);
                    if (dArrA != null) {
                        double d5 = dArrA[0];
                        if (d5 != -1.0d && d5 == 0.0d) {
                            h.this.G = dArrA[2];
                            h.this.F = dArrA[1];
                            if (h.this.K.size() > 50) {
                                h.this.K.clear();
                            }
                            h.this.K.add(h.this.new i(k.a().b(), d2, d4, d3));
                            h.f(h.this);
                            try {
                                BDLocation bDLocation = new BDLocation();
                                bDLocation.setLocType(161);
                                bDLocation.setLatitude(dArrA[2]);
                                bDLocation.setLongitude(dArrA[1]);
                                bDLocation.setDirection((float) d4);
                                bDLocation.setTime(h.this.f4474b.format(new Date()));
                                bDLocation.setFloor(h.this.u);
                                bDLocation.setBuildingID(h.this.v);
                                bDLocation.setBuildingName(h.this.x);
                                bDLocation.setParkAvailable(h.this.A);
                                bDLocation.setIndoorLocMode(true);
                                if (h.this.R) {
                                    bDLocation.setRadius(8.0f);
                                } else {
                                    bDLocation.setRadius(15.0f);
                                }
                                bDLocation.setFusionLocInfo(com.taobao.accs.common.Constants.SEND_TYPE_RES, dArrA);
                                bDLocation.setRadius((float) dArrA[5]);
                                bDLocation.setDirection((float) dArrA[6]);
                                bDLocation.setSpeed((float) dArrA[8]);
                                bDLocation.setNetworkLocationType("dr");
                                BDLocation bDLocation2 = new BDLocation(bDLocation);
                                bDLocation2.setNetworkLocationType("dr2");
                                if (h.this.T == null || !h.this.T.c()) {
                                    h.this.a(bDLocation2, 21);
                                } else {
                                    h.this.T.a(bDLocation2);
                                }
                                if (!h.this.af.a(bDLocation, dArrA[5], "dr")) {
                                    h.this.d();
                                }
                            } catch (Exception unused3) {
                            }
                        }
                    }
                }
            }
        };
        this.j = new j();
        this.C = new com.baidu.location.indoor.e<>(this.B);
        this.E = new com.baidu.location.indoor.e<>(this.D);
        this.O = new com.baidu.location.indoor.a(com.baidu.location.f.getServiceContext());
        this.ae = new c();
        this.af = new e();
        this.ag = new g();
        this.ah = new b();
    }

    static /* synthetic */ int C(h hVar) {
        int i2 = hVar.N;
        hVar.N = i2 + 1;
        return i2;
    }

    public static h a() {
        return f.f4493a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(int i2) {
        if (this.K.size() == 0) {
            return "&dr=0:0";
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("&dr=");
            this.K.get(0).d = 1;
            sb.append(this.K.get(0).toString());
            int i3 = this.K.get(0).f4503a;
            for (int i4 = 1; i4 < this.K.size() && i4 <= i2; i4++) {
                this.K.get(i4).d = this.K.get(i4).f4503a - i3;
                sb.append(";");
                sb.append(this.K.get(i4).toString());
                i3 = this.K.get(i4).f4503a;
            }
            return sb.toString();
        } catch (Exception e2) {
            e2.printStackTrace();
            return "&dr=0:0";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(com.baidu.location.f.k kVar) {
        String str;
        String strA;
        StringBuilder sb;
        int iA = kVar.a();
        if (iA <= this.e) {
            strA = com.baidu.location.f.f.a().a(this.e, true, kVar, com.baidu.location.h.i.ay);
            str = "&aprk=0";
            if (strA == null || "null".equals(strA)) {
                return "&aprk=0";
            }
            sb = new StringBuilder();
        } else {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < iA; i2++) {
                String lowerCase = kVar.f4335a.get(i2).BSSID.replaceAll(Constants.COLON_SEPARATOR, "").toLowerCase();
                com.baidu.location.indoor.a aVar = this.O;
                if (aVar == null || !aVar.b(lowerCase)) {
                    arrayList2.add(kVar.f4335a.get(i2));
                } else {
                    arrayList.add(kVar.f4335a.get(i2));
                }
            }
            str = arrayList.size() > 0 ? "&aprk=3" : "";
            if ("".equals(str)) {
                com.baidu.location.indoor.a aVar2 = this.O;
                str = (aVar2 == null || !aVar2.a()) ? "&aprk=1" : "&aprk=2";
            }
            arrayList.addAll(arrayList2);
            kVar.f4335a = arrayList;
            strA = com.baidu.location.f.f.a().a(this.e, true, kVar, com.baidu.location.h.i.ay);
            sb = new StringBuilder();
        }
        sb.append(strA);
        sb.append(str);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Message message) {
        boolean z;
        com.baidu.location.indoor.i iVar;
        if (this.l) {
            this.m = false;
            BDLocation bDLocation = (BDLocation) message.obj;
            if (bDLocation.getLocType() == 161) {
                m();
                if (bDLocation.getIndoorSurpportPolygon() != null && bDLocation.getIndoorLocationSurpportBuidlingID() != null && ((iVar = this.w) == null || !iVar.a().equals(bDLocation.getBuildingID()))) {
                    String[] strArrSplit = bDLocation.getIndoorSurpportPolygon().split("\\|");
                    Location[] locationArr = new Location[strArrSplit.length];
                    for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                        String[] strArrSplit2 = strArrSplit[i2].split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        Location location = new Location("gps");
                        location.setLatitude(Double.valueOf(strArrSplit2[1]).doubleValue());
                        location.setLongitude(Double.valueOf(strArrSplit2[0]).doubleValue());
                        locationArr[i2] = location;
                    }
                    this.w = new com.baidu.location.indoor.i(bDLocation.getIndoorLocationSurpportBuidlingID(), locationArr);
                }
                if (i() && bDLocation.getLocType() == 161) {
                    if ("ble".equals(bDLocation.getNetworkLocationType())) {
                        com.baidu.location.indoor.g.a(bDLocation.getLongitude(), bDLocation.getLatitude(), bDLocation.getFloor(), bDLocation.getInOutStatus(), System.currentTimeMillis(), com.baidu.location.indoor.d.a().d());
                        this.S = true;
                    } else {
                        com.baidu.location.indoor.g.a(0.0d, 0.0d, bDLocation.getFloor(), bDLocation.getInOutStatus(), System.currentTimeMillis(), com.baidu.location.indoor.d.a().d());
                        this.S = false;
                    }
                }
                this.p = 0;
                if (bDLocation.getBuildingID() != null && bDLocation.getFloor() != null) {
                    this.m = true;
                    bDLocation.setIndoorLocMode(true);
                    if (bDLocation.getRetFields("tp") == null || !bDLocation.getRetFields("tp").equalsIgnoreCase("ble")) {
                        this.R = false;
                    } else {
                        bDLocation.setRadius(8.0f);
                        bDLocation.setNetworkLocationType("ble");
                        this.R = true;
                    }
                    this.v = bDLocation.getBuildingID();
                    this.x = bDLocation.getBuildingName();
                    this.z = bDLocation.getNetworkLocationType();
                    this.A = bDLocation.isParkAvailable();
                    this.ah.a(bDLocation);
                    String floor = bDLocation.getFloor();
                    String strL = l();
                    if (floor != null && strL != null && !floor.equals(strL)) {
                        return;
                    }
                    if (this.u == null) {
                        this.u = bDLocation.getFloor();
                    }
                    com.baidu.location.indoor.mapversion.b.a.a().a(bDLocation.getLongitude(), bDLocation.getLatitude());
                    a(bDLocation.getBuildingName(), bDLocation.getFloor());
                    if (floor != null && strL != null && !floor.equals(strL)) {
                        return;
                    }
                    if (!floor.equalsIgnoreCase(this.u) && this.Z) {
                        this.af.a();
                        com.baidu.location.indoor.mapversion.a.a.c();
                        this.aa = com.baidu.location.indoor.mapversion.a.a.a(bDLocation.getFloor());
                    }
                    this.u = bDLocation.getFloor();
                    double dC = k.a().c();
                    if (dC >= 0.0d && bDLocation.getDirection() <= 0.0f) {
                        bDLocation.setDirection((float) dC);
                    }
                    double[] dArrA = com.baidu.location.indoor.mapversion.a.a.a(this.S, bDLocation);
                    if (dArrA != null) {
                        double d2 = dArrA[0];
                        if (d2 != -1.0d && d2 == 0.0d) {
                            bDLocation.setLongitude(dArrA[1]);
                            bDLocation.setLatitude(dArrA[2]);
                            bDLocation.setFusionLocInfo(com.taobao.accs.common.Constants.SEND_TYPE_RES, dArrA);
                            bDLocation.setRadius((float) dArrA[5]);
                            bDLocation.setDirection((float) dArrA[6]);
                            bDLocation.setSpeed((float) dArrA[8]);
                            if (!this.af.a(bDLocation, dArrA[5], "wifi")) {
                                d();
                                return;
                            }
                        }
                    }
                } else if (i() && (z = this.S)) {
                    double[] dArrA2 = com.baidu.location.indoor.mapversion.a.a.a(z, bDLocation);
                    if (dArrA2 != null) {
                        double d3 = dArrA2[0];
                        if (d3 != -1.0d && d3 == 0.0d) {
                            bDLocation.setLongitude(dArrA2[1]);
                            bDLocation.setLatitude(dArrA2[2]);
                            bDLocation.setFusionLocInfo(com.taobao.accs.common.Constants.SEND_TYPE_RES, dArrA2);
                            bDLocation.setRadius((float) dArrA2[5]);
                            bDLocation.setDirection((float) dArrA2[6]);
                            bDLocation.setSpeed((float) dArrA2[8]);
                            if (!this.af.a(bDLocation, dArrA2[5], "wifi")) {
                                d();
                                return;
                            }
                        }
                    }
                }
                this.G = bDLocation.getLatitude();
                this.F = bDLocation.getLongitude();
            } else if (bDLocation.getLocType() == 63) {
                int i3 = this.p + 1;
                this.p = i3;
                if (i3 <= 10) {
                    return;
                } else {
                    d();
                }
            } else {
                this.p = 0;
            }
            if (this.m) {
                if (bDLocation.getTime() == null) {
                    bDLocation.setTime(this.f4474b.format(new Date()));
                }
                BDLocation bDLocation2 = new BDLocation(bDLocation);
                bDLocation2.setNetworkLocationType(bDLocation2.getNetworkLocationType() + "2");
                m mVar = this.T;
                if (mVar == null || !mVar.c()) {
                    a(bDLocation2, 21);
                } else {
                    this.T.a(bDLocation2);
                }
            }
            this.j.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BDLocation bDLocation) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BDLocation bDLocation, int i2) {
        String strB;
        Location locationH;
        if (bDLocation == null) {
            return;
        }
        if (i()) {
            int iA = com.baidu.location.indoor.g.a(2);
            if (iA == 1 || iA == 2) {
                String str = com.baidu.location.indoor.g.b(2).split(HXBridgeUtil.UNDERLINE_STR)[0];
                if (str != null && !"".equals(str)) {
                    bDLocation.setFloor(str.toUpperCase());
                }
                com.baidu.location.indoor.b bVarB = com.baidu.location.indoor.c.a().b();
                if (bVarB != null && bVarB.d() == 1) {
                    strB = com.baidu.location.indoor.g.b();
                    if (!"".equals(strB) && !"unknow".equals(strB)) {
                        bDLocation.setBuildingID(strB);
                    }
                }
                if ((iA != 2 || iA == 0) && com.baidu.location.f.d.a().k() && (locationH = com.baidu.location.f.d.a().h()) != null) {
                    double[] dArrCoorEncrypt = Jni.coorEncrypt(locationH.getLongitude(), locationH.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
                    bDLocation.setLongitude(dArrCoorEncrypt[0]);
                    bDLocation.setLatitude(dArrCoorEncrypt[1]);
                }
            } else {
                if (iA == 0) {
                    strB = null;
                    bDLocation.setFloor(null);
                    bDLocation.setBuildingID(strB);
                }
                if (iA != 2) {
                    double[] dArrCoorEncrypt2 = Jni.coorEncrypt(locationH.getLongitude(), locationH.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
                    bDLocation.setLongitude(dArrCoorEncrypt2[0]);
                    bDLocation.setLatitude(dArrCoorEncrypt2[1]);
                } else {
                    double[] dArrCoorEncrypt22 = Jni.coorEncrypt(locationH.getLongitude(), locationH.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
                    bDLocation.setLongitude(dArrCoorEncrypt22[0]);
                    bDLocation.setLatitude(dArrCoorEncrypt22[1]);
                }
            }
        }
        if (bDLocation.getNetworkLocationType().startsWith("vps")) {
            if (bDLocation.getLongitude() == -1.0d && bDLocation.getLatitude() == -1.0d) {
                bDLocation.setUserIndoorState(-1);
            } else {
                bDLocation.setUserIndoorState(1);
            }
            bDLocation.setIndoorNetworkState(this.V);
            com.baidu.location.indoor.b bVarB2 = com.baidu.location.indoor.c.a().b();
            if (bVarB2 == null || bVarB2.e() != 1 || com.baidu.location.indoor.a.b.a().b() == null) {
                com.baidu.location.b.b.a().a(bDLocation);
                return;
            }
            return;
        }
        if (this.W != null) {
            if (bDLocation.getAddrStr() == null && this.W.getAddrStr() != null) {
                bDLocation.setAddr(this.W.getAddress());
                bDLocation.setAddrStr(this.W.getAddrStr());
            }
            if (bDLocation.getPoiList() == null && this.W.getPoiList() != null) {
                bDLocation.setPoiList(this.W.getPoiList());
            }
            if (bDLocation.getPoiRegion() == null && this.W.getPoiRegion() != null) {
                bDLocation.setPoiRegion(new PoiRegion(this.W.getPoiRegion()));
            }
            if (bDLocation.getLocationDescribe() == null && this.W.getLocationDescribe() != null) {
                bDLocation.setLocationDescribe(this.W.getLocationDescribe());
            }
            bDLocation.setNrlData(this.W.getNrlResult());
            bDLocation.setIsInIndoorPark(this.W.isInIndoorPark());
        }
        bDLocation.setTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date(System.currentTimeMillis())));
        if (bDLocation.getNetworkLocationType().contains("2")) {
            String networkLocationType = bDLocation.getNetworkLocationType();
            bDLocation.setNetworkLocationType(networkLocationType.substring(0, networkLocationType.length() - 1));
            bDLocation.setUserIndoorState(1);
            bDLocation.setIndoorNetworkState(this.V);
            com.baidu.location.indoor.b bVarB3 = com.baidu.location.indoor.c.a().b();
            if (bVarB3 == null || bVarB3.e() != 1 || com.baidu.location.indoor.a.b.a().b() == null) {
                com.baidu.location.b.b.a().a(bDLocation);
            }
            BDLocation bDLocation2 = new BDLocation(bDLocation);
            bDLocation2.setRadius(this.R ? 8.0f : 15.0f);
            Message messageObtainMessage = this.f4473a.obtainMessage(801);
            messageObtainMessage.obj = bDLocation2;
            messageObtainMessage.sendToTarget();
        }
    }

    private void a(final String str, final String str2) {
        String str3 = this.x;
        if (str3 != null && str3.equals(str) && this.Z) {
            return;
        }
        com.baidu.location.indoor.mapversion.b.a aVarA = com.baidu.location.indoor.mapversion.b.a.a();
        aVarA.a("gcj02");
        aVarA.a(str, new a.c() { // from class: com.baidu.location.indoor.h.3
            @Override // com.baidu.location.indoor.mapversion.b.a.c
            public void a(boolean z, String str4) {
                h.this.Z = z;
                if (z) {
                    h.this.aa = com.baidu.location.indoor.mapversion.a.a.a(str2);
                }
            }
        });
    }

    static /* synthetic */ int f(h hVar) {
        int i2 = hVar.s;
        hVar.s = i2 + 1;
        return i2;
    }

    private void j() {
        this.C.clear();
        this.E.clear();
        this.n = 0L;
        this.p = 0;
        this.A = 0;
        this.t = 0;
        this.u = null;
        this.v = null;
        this.x = null;
        this.y = null;
        this.z = null;
        this.J = true;
        this.H = 0.4d;
        this.R = false;
        this.S = false;
        this.F = 0.0d;
        this.G = 0.0d;
        this.I = false;
        this.M = 0;
        this.s = 0;
        this.q = null;
        this.o = 0L;
        this.af.a();
        com.baidu.location.indoor.mapversion.a.a.c();
        if (this.Z) {
            com.baidu.location.indoor.mapversion.b.a.a().b();
        }
        this.aa = false;
        this.Z = false;
        t.a().b(false);
        com.baidu.location.indoor.f fVar = this.Q;
        if (fVar != null) {
            fVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        if (this.l) {
            this.h = true;
            this.af.d();
            this.j.a();
            this.k = System.currentTimeMillis();
        }
    }

    private String l() {
        String str;
        com.baidu.location.indoor.e<String> eVar;
        b bVar = this.ah;
        if (bVar.f4484b == 1 && bVar.f4483a != null) {
            return bVar.b();
        }
        HashMap map = new HashMap();
        int size = this.C.size();
        String str2 = "";
        for (int i2 = 0; i2 < size; i2++) {
            try {
                String str3 = this.C.get(i2);
                str2 = str2 + str3 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR;
                map.put(str3, map.containsKey(str3) ? Integer.valueOf(((Integer) map.get(str3)).intValue() + 1) : 1);
            } catch (Exception unused) {
                return this.u;
            }
        }
        String str4 = null;
        int iIntValue = -1;
        for (String str5 : map.keySet()) {
            if (((Integer) map.get(str5)).intValue() > iIntValue) {
                iIntValue = ((Integer) map.get(str5)).intValue();
                str4 = str5;
            }
        }
        return (str4 == null || (str = this.u) == null || str4.equals(str) || (eVar = this.C) == null || eVar.size() != this.B) ? str4 : (this.C.get(size + (-3)).equals(str4) && this.C.get(size + (-2)).equals(str4) && this.C.get(size - 1).equals(str4)) ? str4 : this.u;
    }

    private void m() {
        for (int i2 = this.L; i2 >= 0 && this.K.size() > 0; i2--) {
            this.K.remove(0);
        }
        this.L = -1;
    }

    static /* synthetic */ int u(h hVar) {
        int i2 = hVar.p;
        hVar.p = i2 + 1;
        return i2;
    }

    static /* synthetic */ int y(h hVar) {
        int i2 = hVar.M;
        hVar.M = i2 + 1;
        return i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
    
        r2 = r4.f4554a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean a(double d2, double d3) {
        Map<String, b.C0081b> mapD;
        if (!com.baidu.location.indoor.mapversion.b.b.a().c() || !com.baidu.location.indoor.mapversion.b.b.a().b() || (mapD = com.baidu.location.indoor.mapversion.b.b.a().d()) == null) {
            return false;
        }
        String str = null;
        try {
            Iterator<String> it = mapD.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                b.C0081b c0081b = mapD.get(it.next());
                if (d2 > c0081b.e && d2 < c0081b.f4556c && d3 > c0081b.f && d3 < c0081b.d) {
                    break;
                }
            }
        } catch (ConcurrentModificationException | Exception e2) {
            e2.printStackTrace();
        }
        return str != null;
    }

    public boolean a(Location location, ArrayList<ArrayList<Float>> arrayList) {
        int size = arrayList.size();
        if (i()) {
            double[] dArrCoorEncrypt = Jni.coorEncrypt(location.getLongitude(), location.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
            com.baidu.location.indoor.g.a(dArrCoorEncrypt[0], dArrCoorEncrypt[1], location.getAccuracy(), location.getSpeed(), location.getBearing(), location.getAltitude(), size, System.currentTimeMillis());
        }
        if (size == 0 || !com.baidu.location.f.d.a().k() || (!this.l && location.getSpeed() > 3.0f)) {
            return false;
        }
        double[] dArrCoorEncrypt2 = Jni.coorEncrypt(location.getLongitude(), location.getLatitude(), BDLocation.BDLOCATION_WGS84_TO_GCJ02);
        double d2 = dArrCoorEncrypt2[0];
        double d3 = dArrCoorEncrypt2[1];
        double accuracy = location.getAccuracy();
        location.getBearing();
        double altitude = location.getAltitude();
        location.getSpeed();
        boolean z = a(d2, d3) || this.f4475c == 1;
        if (!this.l && !z) {
            return false;
        }
        try {
            this.af.a(location, z);
        } catch (Exception unused) {
        }
        if (this.af.b()) {
            c();
            return true;
        }
        if (!e()) {
            return false;
        }
        if (this.af.a(d2, d3, accuracy)) {
            com.baidu.location.indoor.mapversion.a.a.c();
        }
        this.ae.a(accuracy, d2, d3, altitude);
        return false;
    }

    public boolean a(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        this.f4475c = bundle.getInt(com.taobao.accs.common.Constants.KEY_MODE);
        return true;
    }

    public synchronized void b() {
        if (this.l) {
            this.C.clear();
        }
    }

    public synchronized void c() {
        if (this.l) {
            return;
        }
        com.baidu.location.indoor.mapversion.a.a.b();
        this.n = System.currentTimeMillis();
        this.o = System.currentTimeMillis();
        k.a().a(this.r);
        C0079h c0079h = new C0079h();
        this.i = c0079h;
        c0079h.start();
        this.m = false;
        this.l = true;
        if (this.Q == null) {
            this.Q = new com.baidu.location.indoor.f(com.baidu.location.f.getServiceContext());
        }
        this.M = 0;
        this.s = 0;
        t.a().b(true);
    }

    public synchronized void d() {
        if (this.l) {
            this.l = false;
            k.a().b(this.r);
            m mVar = this.T;
            if (mVar != null && mVar.c()) {
                this.T.a();
            }
            com.baidu.location.indoor.a aVar = this.O;
            if (aVar != null) {
                aVar.c();
            }
            com.baidu.location.indoor.f fVar = this.Q;
            if (fVar != null) {
                fVar.c();
            }
            C0079h c0079h = this.i;
            if (c0079h != null) {
                c0079h.f4501b = false;
                this.i.interrupt();
                this.i = null;
            }
            j();
            this.m = false;
            com.baidu.location.b.b.a().c();
        }
    }

    public boolean e() {
        return this.l;
    }

    public boolean f() {
        return this.l && this.af.e();
    }

    public String g() {
        return this.u;
    }

    public String h() {
        return this.v;
    }

    public boolean i() {
        return this.ab;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i2) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() != 6) {
            return;
        }
        final float[] fArr = (float[]) sensorEvent.values.clone();
        if (i()) {
            try {
                this.f4473a.post(new Runnable() { // from class: com.baidu.location.indoor.h.4
                    @Override // java.lang.Runnable
                    public void run() {
                        com.baidu.location.indoor.g.a(fArr[0], System.currentTimeMillis());
                    }
                });
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
