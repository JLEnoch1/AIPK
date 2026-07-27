package com.baidu.location;

import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import anet.channel.util.ErrorConstant;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.location.LocationClientOption;
import com.baidu.location.LocationConst;
import com.baidu.location.b.g;
import com.baidu.location.b.n;
import com.baidu.location.h.i;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimlib.sdk.SDKOptions;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class LocationClient implements g.a {
    private static String A = null;
    public static final int CONNECT_HOT_SPOT_FALSE = 0;
    public static final int CONNECT_HOT_SPOT_TRUE = 1;
    public static final int CONNECT_HOT_SPOT_UNKNOWN = -1;
    private static boolean L = false;
    public static final int LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION = 10;
    public static final int LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_GPS = 1;
    public static final int LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_WIFI = 2;
    public static final int LOC_DIAGNOSTIC_TYPE_COARSE_FAIL = 11;
    public static final int LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN = 9;
    public static final int LOC_DIAGNOSTIC_TYPE_NEED_CHECK_LOC_PERMISSION = 4;
    public static final int LOC_DIAGNOSTIC_TYPE_NEED_CHECK_NET = 3;
    public static final int LOC_DIAGNOSTIC_TYPE_NEED_CLOSE_FLYMODE = 7;
    public static final int LOC_DIAGNOSTIC_TYPE_NEED_INSERT_SIMCARD_OR_OPEN_WIFI = 6;
    public static final int LOC_DIAGNOSTIC_TYPE_NEED_OPEN_PHONE_LOC_SWITCH = 5;
    public static final int LOC_DIAGNOSTIC_TYPE_SERVER_FAIL = 8;
    private boolean B;
    private boolean C;
    private Boolean D;
    private Boolean E;
    private Boolean F;
    private boolean G;
    private g H;
    private boolean I;
    private boolean J;
    private boolean K;
    private String M;
    private ServiceConnection N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f4018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LocationClientOption f4020c;
    private LocationClientOption d;
    private boolean e;
    private Context f;
    private Messenger g;
    private a h;
    private final Messenger i;
    private ArrayList<BDLocationListener> j;
    private ArrayList<BDAbstractLocationListener> k;
    private BDLocation l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;
    private b q;
    private boolean r;
    private final Object s;
    private long t;
    private long u;
    private long v;
    private com.baidu.location.d.a w;
    private BDLocationListener x;
    private String y;
    private String z;

    private static class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<LocationClient> f4023a;

        a(Looper looper, LocationClient locationClient) {
            super(looper);
            this.f4023a = new WeakReference<>(locationClient);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            LocationClient locationClient = this.f4023a.get();
            if (locationClient == null) {
            }
            int i = message.what;
            if (i == 21) {
                Bundle data = message.getData();
                data.setClassLoader(BDLocation.class.getClassLoader());
                BDLocation bDLocation = (BDLocation) data.getParcelable("locStr");
                if (!locationClient.J && locationClient.I && bDLocation.getLocType() == 66) {
                    return;
                }
                if (!locationClient.J && locationClient.I) {
                    locationClient.J = true;
                    return;
                }
                if (!locationClient.J) {
                    locationClient.J = true;
                }
                locationClient.a(message, 21);
                return;
            }
            try {
                if (i == 303) {
                    Bundle data2 = message.getData();
                    int i2 = data2.getInt("loctype");
                    int i3 = data2.getInt("diagtype");
                    byte[] byteArray = data2.getByteArray("diagmessage");
                    if (i2 <= 0 || i3 <= 0 || byteArray == null || locationClient.k == null) {
                        return;
                    }
                    Iterator it = locationClient.k.iterator();
                    while (it.hasNext()) {
                        ((BDAbstractLocationListener) it.next()).onLocDiagnosticMessage(i2, i3, new String(byteArray, "UTF-8"));
                    }
                    return;
                }
                if (i == 406) {
                    Bundle data3 = message.getData();
                    byte[] byteArray2 = data3.getByteArray("mac");
                    String str = byteArray2 != null ? new String(byteArray2, "UTF-8") : null;
                    int i4 = data3.getInt("hotspot", -1);
                    if (locationClient.k != null) {
                        Iterator it2 = locationClient.k.iterator();
                        while (it2.hasNext()) {
                            ((BDAbstractLocationListener) it2.next()).onConnectHotSpotMessage(str, i4);
                        }
                        return;
                    }
                    return;
                }
                if (i == 701) {
                    locationClient.b((BDLocation) message.obj);
                    return;
                }
                if (i == 708) {
                    locationClient.a((String) message.obj);
                    return;
                }
                if (i == 804) {
                    Bundle data4 = message.getData();
                    data4.setClassLoader(BDLocation.class.getClassLoader());
                    BDLocation bDLocation2 = (BDLocation) data4.getParcelable(LocationConst.NaviVdrConst.KEY_VDR_LOCATION);
                    if (locationClient.k != null) {
                        Iterator it3 = locationClient.k.iterator();
                        while (it3.hasNext()) {
                            ((BDAbstractLocationListener) it3.next()).onReceiveVdrLocation(bDLocation2);
                        }
                        return;
                    }
                    return;
                }
                if (i == 1300) {
                    locationClient.f(message);
                    return;
                }
                if (i == 1400) {
                    locationClient.g(message);
                    return;
                }
                if (i == 26) {
                    locationClient.a(message, 26);
                    return;
                }
                if (i == 27) {
                    locationClient.i(message);
                    return;
                }
                if (i == 54) {
                    if (locationClient.f4020c.location_change_notify) {
                        locationClient.r = true;
                        return;
                    }
                    return;
                }
                if (i == 55) {
                    if (locationClient.f4020c.location_change_notify) {
                        locationClient.r = false;
                        return;
                    }
                    return;
                }
                if (i == 703) {
                    Bundle data5 = message.getData();
                    int i5 = data5.getInt("id", 0);
                    if (i5 > 0) {
                        locationClient.a(i5, (Notification) data5.getParcelable(RemoteMessageConst.NOTIFICATION));
                        return;
                    }
                    return;
                }
                if (i == 704) {
                    locationClient.a(message.getData().getBoolean("removenotify"));
                    return;
                }
                switch (i) {
                    case 1:
                        locationClient.b();
                        break;
                    case 2:
                        locationClient.c();
                        break;
                    case 3:
                        locationClient.c(message);
                        break;
                    case 4:
                        locationClient.g();
                        break;
                    case 5:
                        locationClient.e(message);
                        break;
                    case 6:
                        locationClient.h(message);
                        break;
                    case 7:
                        break;
                    case 8:
                        locationClient.d(message);
                        break;
                    case 9:
                        locationClient.a(message);
                        break;
                    case 10:
                        locationClient.b(message);
                        break;
                    case 11:
                        locationClient.f();
                        break;
                    case 12:
                        locationClient.a();
                        break;
                    default:
                        super.handleMessage(message);
                        break;
                }
            } catch (Exception unused) {
            }
        }
    }

    private class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (LocationClient.this.s) {
                LocationClient.this.p = false;
                if (LocationClient.this.g != null && LocationClient.this.i != null) {
                    if ((LocationClient.this.j != null && LocationClient.this.j.size() >= 1) || (LocationClient.this.k != null && LocationClient.this.k.size() >= 1)) {
                        if (!LocationClient.this.n) {
                            LocationClient.this.h.obtainMessage(4).sendToTarget();
                            return;
                        }
                        if (LocationClient.this.q == null) {
                            LocationClient locationClient = LocationClient.this;
                            locationClient.q = locationClient.new b();
                        }
                        LocationClient.this.h.postDelayed(LocationClient.this.q, LocationClient.this.f4020c.scanSpan);
                    }
                }
            }
        }
    }

    private class c extends Thread {
        private c() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                if (LocationClient.this.F.booleanValue()) {
                    if (LocationClient.this.H == null) {
                        com.baidu.location.f.f.a().b();
                        LocationClient.this.H = new g(LocationClient.this.f, LocationClient.this.d, LocationClient.this, null, false);
                    }
                    LocationClient locationClient = LocationClient.this;
                    locationClient.M = locationClient.H.g();
                    if (LocationClient.this.d.firstLocType == LocationClientOption.FirstLocType.ACCURACY_IN_FIRST_LOC) {
                        LocationClient.this.H.d();
                        LocationClient.this.H.e();
                    }
                }
                LocationClient.this.h.obtainMessage(1).sendToTarget();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public LocationClient(Context context) throws Exception {
        this.f4018a = 0L;
        this.f4019b = null;
        this.f4020c = new LocationClientOption();
        this.d = new LocationClientOption();
        this.e = false;
        this.f = null;
        this.g = null;
        this.j = null;
        this.k = null;
        this.l = null;
        this.m = false;
        this.n = false;
        this.o = false;
        this.p = false;
        this.q = null;
        this.r = false;
        this.s = new Object();
        this.t = 0L;
        this.u = 0L;
        this.v = -1L;
        this.w = null;
        this.x = null;
        this.y = null;
        this.B = false;
        this.C = true;
        Boolean bool = Boolean.FALSE;
        this.D = bool;
        this.E = bool;
        this.F = Boolean.TRUE;
        this.H = null;
        this.I = false;
        this.J = false;
        this.K = false;
        this.M = null;
        this.N = new ServiceConnection() { // from class: com.baidu.location.LocationClient.1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                LocationClient.this.g = new Messenger(iBinder);
                if (LocationClient.this.g == null) {
                    return;
                }
                LocationClient.this.e = true;
                if (LocationClient.this.C) {
                    LocationClient.this.h.obtainMessage(2).sendToTarget();
                    return;
                }
                try {
                    Message messageObtain = Message.obtain((Handler) null, 11);
                    messageObtain.replyTo = LocationClient.this.i;
                    messageObtain.setData(LocationClient.this.e());
                    LocationClient.this.g.send(messageObtain);
                    LocationClient.this.e = true;
                    if (LocationClient.this.f4020c != null) {
                        LocationClient.this.F.booleanValue();
                        LocationClient.this.h.obtainMessage(4).sendToTarget();
                    }
                } catch (Exception unused) {
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                LocationClient.this.g = null;
                LocationClient.this.e = false;
            }
        };
        d();
        this.f = context;
        this.f4020c = new LocationClientOption();
        this.h = new a(Looper.getMainLooper(), this);
        this.i = new Messenger(this.h);
    }

    public LocationClient(Context context, LocationClientOption locationClientOption) throws Exception {
        this.f4018a = 0L;
        this.f4019b = null;
        this.f4020c = new LocationClientOption();
        this.d = new LocationClientOption();
        this.e = false;
        this.f = null;
        this.g = null;
        this.j = null;
        this.k = null;
        this.l = null;
        this.m = false;
        this.n = false;
        this.o = false;
        this.p = false;
        this.q = null;
        this.r = false;
        this.s = new Object();
        this.t = 0L;
        this.u = 0L;
        this.v = -1L;
        this.w = null;
        this.x = null;
        this.y = null;
        this.B = false;
        this.C = true;
        Boolean bool = Boolean.FALSE;
        this.D = bool;
        this.E = bool;
        this.F = Boolean.TRUE;
        this.H = null;
        this.I = false;
        this.J = false;
        this.K = false;
        this.M = null;
        this.N = new ServiceConnection() { // from class: com.baidu.location.LocationClient.1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                LocationClient.this.g = new Messenger(iBinder);
                if (LocationClient.this.g == null) {
                    return;
                }
                LocationClient.this.e = true;
                if (LocationClient.this.C) {
                    LocationClient.this.h.obtainMessage(2).sendToTarget();
                    return;
                }
                try {
                    Message messageObtain = Message.obtain((Handler) null, 11);
                    messageObtain.replyTo = LocationClient.this.i;
                    messageObtain.setData(LocationClient.this.e());
                    LocationClient.this.g.send(messageObtain);
                    LocationClient.this.e = true;
                    if (LocationClient.this.f4020c != null) {
                        LocationClient.this.F.booleanValue();
                        LocationClient.this.h.obtainMessage(4).sendToTarget();
                    }
                } catch (Exception unused) {
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                LocationClient.this.g = null;
                LocationClient.this.e = false;
            }
        };
        d();
        this.f = context;
        this.f4020c = locationClientOption;
        this.d = new LocationClientOption(locationClientOption);
        this.h = new a(Looper.getMainLooper(), this);
        this.i = new Messenger(this.h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        Message messageObtain = Message.obtain((Handler) null, 28);
        try {
            messageObtain.replyTo = this.i;
            this.g.send(messageObtain);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, Notification notification) {
        try {
            Intent intent = new Intent(this.f, (Class<?>) f.class);
            intent.putExtra(RemoteMessageConst.NOTIFICATION, notification);
            intent.putExtra("id", i);
            intent.putExtra("command", 1);
            if (Build.VERSION.SDK_INT >= 26) {
                this.f.startForegroundService(intent);
            } else {
                this.f.startService(intent);
            }
            this.K = true;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        BDNotifyListener bDNotifyListener = (BDNotifyListener) obj;
        if (this.w == null) {
            this.w = new com.baidu.location.d.a(this.f, this);
        }
        this.w.a(bDNotifyListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Message message, int i) {
        if (this.e) {
            try {
                Bundle data = message.getData();
                data.setClassLoader(BDLocation.class.getClassLoader());
                BDLocation bDLocation = (BDLocation) data.getParcelable("locStr");
                this.l = bDLocation;
                if (bDLocation.getLocType() == 61) {
                    this.t = System.currentTimeMillis();
                }
                if (this.l.getLocType() == 61 || this.l.getLocType() == 161) {
                    com.baidu.location.b.a.a().a(this.l.getLatitude(), this.l.getLongitude(), this.l.getCoorType());
                }
                b(i);
            } catch (Exception unused) {
            }
        }
    }

    private void a(BDLocation bDLocation) {
        ArrayList<BDLocationListener> arrayList = this.j;
        if (arrayList != null) {
            Iterator<BDLocationListener> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onReceiveLocation(bDLocation);
            }
        }
        ArrayList<BDAbstractLocationListener> arrayList2 = this.k;
        if (arrayList2 != null) {
            Iterator<BDAbstractLocationListener> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                it2.next().onReceiveLocation(bDLocation);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        ArrayList<BDAbstractLocationListener> arrayList = this.k;
        if (arrayList != null) {
            Iterator<BDAbstractLocationListener> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onReceiveLocString(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        try {
            Intent intent = new Intent(this.f, (Class<?>) f.class);
            intent.putExtra("removenotify", z);
            intent.putExtra("command", 2);
            this.f.startService(intent);
            this.K = true;
        } catch (Exception unused) {
        }
    }

    private boolean a(int i) {
        if (this.g != null && this.e) {
            try {
                this.g.send(Message.obtain((Handler) null, i));
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (this.e) {
            return;
        }
        if (this.F.booleanValue()) {
            boolean zD = i.d(this.f);
            if (this.d.isOnceLocation()) {
                zD = true;
            }
            if (zD) {
                try {
                    new Thread() { // from class: com.baidu.location.LocationClient.2
                        @Override // java.lang.Thread, java.lang.Runnable
                        public void run() {
                            try {
                                if (LocationClient.this.H != null) {
                                    if (i.h(LocationClient.this.f) > 0) {
                                        LocationClient.this.H.a();
                                    }
                                    LocationClient.this.H.c();
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }.start();
                } catch (Throwable unused) {
                }
            }
        }
        if (this.d.isOnceLocation()) {
            return;
        }
        this.F = Boolean.FALSE;
        this.f4019b = this.f.getPackageName();
        this.y = this.f4019b + "_bdls_v2.9";
        Intent intent = new Intent(this.f, (Class<?>) f.class);
        try {
            intent.putExtra("debug_dev", this.G);
        } catch (Exception unused2) {
        }
        if (this.f4020c == null) {
            this.f4020c = new LocationClientOption();
        }
        intent.putExtra("cache_exception", this.f4020c.isIgnoreCacheException);
        intent.putExtra("kill_process", this.f4020c.isIgnoreKillProcess);
        intent.putExtra("auth_key", A);
        try {
            this.f.bindService(intent, this.N, 1);
        } catch (Exception e) {
            e.printStackTrace();
            this.e = false;
        }
    }

    private void b(int i) {
        if (this.l.getCoorType() == null) {
            this.l.setCoorType(this.f4020c.coorType);
        }
        if (this.m || ((this.f4020c.location_change_notify && this.l.getLocType() == 61) || this.l.getLocType() == 66 || this.l.getLocType() == 67 || this.B || this.l.getLocType() == 161)) {
            if (this.o || this.v == -1 || System.currentTimeMillis() - this.v >= getLocOption().getScanSpan() + ErrorConstant.ERROR_TNET_EXCEPTION) {
                ArrayList<BDLocationListener> arrayList = this.j;
                if (arrayList != null) {
                    Iterator<BDLocationListener> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().onReceiveLocation(this.l);
                    }
                }
                ArrayList<BDAbstractLocationListener> arrayList2 = this.k;
                if (arrayList2 != null) {
                    Iterator<BDAbstractLocationListener> it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        it2.next().onReceiveLocation(this.l);
                    }
                }
                this.v = System.currentTimeMillis();
                if (this.o) {
                    this.o = false;
                }
            }
            if (this.l.getLocType() == 66 || this.l.getLocType() == 67) {
                return;
            }
            this.m = false;
            this.u = System.currentTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        BDNotifyListener bDNotifyListener = (BDNotifyListener) obj;
        com.baidu.location.d.a aVar = this.w;
        if (aVar != null) {
            aVar.c(bDNotifyListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(BDLocation bDLocation) {
        if (this.C) {
            return;
        }
        this.l = bDLocation;
        if (!this.J && bDLocation.getLocType() == 161) {
            this.I = true;
            com.baidu.location.b.a.a().a(bDLocation.getLatitude(), bDLocation.getLongitude(), bDLocation.getCoorType());
        }
        ArrayList<BDLocationListener> arrayList = this.j;
        if (arrayList != null) {
            Iterator<BDLocationListener> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onReceiveLocation(bDLocation);
            }
        }
        ArrayList<BDAbstractLocationListener> arrayList2 = this.k;
        if (arrayList2 != null) {
            Iterator<BDAbstractLocationListener> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                it2.next().onReceiveLocation(bDLocation);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (!this.e || this.g == null) {
            return;
        }
        Message messageObtain = Message.obtain((Handler) null, 12);
        messageObtain.replyTo = this.i;
        try {
            this.g.send(messageObtain);
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            this.f.unbindService(this.N);
            if (this.K) {
                try {
                    this.f.stopService(new Intent(this.f, (Class<?>) f.class));
                } catch (Exception unused) {
                }
                this.K = false;
            }
        } catch (Exception unused2) {
        }
        synchronized (this.s) {
            try {
                if (this.p) {
                    this.h.removeCallbacks(this.q);
                    this.p = false;
                }
            } catch (Exception unused3) {
            }
        }
        com.baidu.location.d.a aVar = this.w;
        if (aVar != null) {
            aVar.a();
        }
        this.g = null;
        this.n = false;
        this.B = false;
        this.e = false;
        this.I = false;
        this.J = false;
        this.v = -1L;
        this.o = false;
        this.F = Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Message message) {
        Object obj;
        this.n = false;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        LocationClientOption locationClientOption = (LocationClientOption) obj;
        if (this.f4020c.optionEquals(locationClientOption)) {
            return;
        }
        if (this.f4020c.scanSpan != locationClientOption.scanSpan) {
            try {
                synchronized (this.s) {
                    if (this.p) {
                        this.h.removeCallbacks(this.q);
                        this.p = false;
                    }
                    if (locationClientOption.scanSpan >= 1000 && !this.p) {
                        if (this.q == null) {
                            this.q = new b();
                        }
                        this.h.postDelayed(this.q, locationClientOption.scanSpan);
                        this.p = true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        this.f4020c = new LocationClientOption(locationClientOption);
        if (this.g != null && i.h(this.f) >= 1) {
            try {
                Message messageObtain = Message.obtain((Handler) null, 15);
                messageObtain.replyTo = this.i;
                messageObtain.setData(e());
                this.g.send(messageObtain);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void d() throws Exception {
        if (L) {
            return;
        }
        Log.e("baidu_location_Client", "The location function has been stopped because you do not agree with the privacy compliance policy. Please recheck the setAgreePrivacy interface");
        throw new Exception("The location function has been stopped because you do not agree with the privacy compliance policy. Please recheck the setAgreePrivacy interface");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        this.x = (BDLocationListener) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bundle e() {
        if (this.f4020c == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("packName", this.f4019b);
        bundle.putString("prodName", this.f4020c.prodName);
        bundle.putString("coorType", this.f4020c.coorType);
        bundle.putString("addrType", this.f4020c.addrType);
        bundle.putBoolean("openGPS", this.f4020c.openGps);
        bundle.putBoolean("location_change_notify", this.f4020c.location_change_notify);
        bundle.putInt("scanSpan", this.f4020c.scanSpan);
        bundle.putBoolean("enableSimulateGps", this.f4020c.enableSimulateGps);
        bundle.putInt("timeOut", this.f4020c.timeOut);
        bundle.putInt(RemoteMessageConst.Notification.PRIORITY, this.f4020c.priority);
        bundle.putBoolean("map", this.D.booleanValue());
        bundle.putBoolean("import", this.E.booleanValue());
        bundle.putBoolean("needDirect", this.f4020c.mIsNeedDeviceDirect);
        bundle.putBoolean("isneedaptag", this.f4020c.isNeedAptag);
        bundle.putBoolean("isneedpoiregion", this.f4020c.isNeedPoiRegion);
        bundle.putBoolean("isneedregular", this.f4020c.isNeedRegular);
        bundle.putBoolean("isneedaptagd", this.f4020c.isNeedAptagd);
        bundle.putBoolean("isneedaltitude", this.f4020c.isNeedAltitude);
        bundle.putBoolean("isneednewrgc", this.f4020c.isNeedNewVersionRgc);
        bundle.putInt("autoNotifyMaxInterval", this.f4020c.a());
        bundle.putInt("autoNotifyMinTimeInterval", this.f4020c.getAutoNotifyMinTimeInterval());
        bundle.putInt("autoNotifyMinDistance", this.f4020c.getAutoNotifyMinDistance());
        bundle.putFloat("autoNotifyLocSensitivity", this.f4020c.b());
        bundle.putInt("wifitimeout", this.f4020c.wifiCacheTimeOut);
        bundle.putInt("wfnum", com.baidu.location.b.a.a().f4032b);
        bundle.putBoolean("ischeckper", com.baidu.location.b.a.a().f4031a);
        bundle.putFloat("wfsm", (float) com.baidu.location.b.a.a().f4033c);
        bundle.putDouble("gnmcrm", com.baidu.location.b.a.a().f);
        bundle.putInt("gnmcon", com.baidu.location.b.a.a().g);
        bundle.putInt("iupl", com.baidu.location.b.a.a().h);
        bundle.putInt("lpcs", com.baidu.location.b.a.a().e);
        bundle.putInt("hpdts", com.baidu.location.b.a.a().o);
        bundle.putInt("oldts", com.baidu.location.b.a.a().p);
        bundle.putBoolean("isEnableBeidouMode", this.f4020c.isEnableBeidouMode);
        bundle.putInt("onic", com.baidu.location.b.a.a().q);
        bundle.putInt("nlcs", com.baidu.location.b.a.a().r);
        bundle.putFloat("ncsr", com.baidu.location.b.a.a().s);
        bundle.putFloat("cscr", com.baidu.location.b.a.a().t);
        bundle.putString("connectBssid", this.M);
        bundle.putInt("cls", com.baidu.location.b.a.a().u);
        bundle.putIntArray("ocs", com.baidu.location.b.a.a().v);
        bundle.putInt("topCellNumber", com.baidu.location.b.a.a().w);
        bundle.putInt("locStrLength", com.baidu.location.b.a.a().x);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        BDLocationListener bDLocationListener = (BDLocationListener) obj;
        if (this.j == null) {
            this.j = new ArrayList<>();
        }
        if (this.j.contains(bDLocationListener)) {
            return;
        }
        this.j.add(bDLocationListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (this.g == null) {
            return;
        }
        Message messageObtain = Message.obtain((Handler) null, 22);
        try {
            messageObtain.replyTo = this.i;
            this.g.send(messageObtain);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        BDAbstractLocationListener bDAbstractLocationListener = (BDAbstractLocationListener) obj;
        if (this.k == null) {
            this.k = new ArrayList<>();
        }
        if (this.k.contains(bDAbstractLocationListener)) {
            return;
        }
        this.k.add(bDAbstractLocationListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        int i;
        LocationClientOption locationClientOption;
        if (this.g == null) {
            return;
        }
        int iH = i.h(this.f);
        if ((System.currentTimeMillis() - this.t > SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL || (!((locationClientOption = this.f4020c) == null || locationClientOption.location_change_notify) || this.n)) && iH == 1) {
            if (!this.B || System.currentTimeMillis() - this.u > 20000 || this.n) {
                Message messageObtain = Message.obtain((Handler) null, 22);
                if (this.n) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("isWaitingLocTag", this.n);
                    this.n = false;
                    messageObtain.setData(bundle);
                }
                try {
                    messageObtain.replyTo = this.i;
                    this.g.send(messageObtain);
                    this.f4018a = System.currentTimeMillis();
                    this.m = true;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } else if (iH < 1) {
            BDLocation bDLocation = new BDLocation();
            if (iH == -1) {
                i = 69;
            } else if (iH == -2) {
                i = 70;
            } else {
                if (iH == 0) {
                    i = 71;
                }
                a(bDLocation);
            }
            bDLocation.setLocType(i);
            a(bDLocation);
        }
        synchronized (this.s) {
            LocationClientOption locationClientOption2 = this.f4020c;
            if (locationClientOption2 != null && locationClientOption2.scanSpan >= 1000 && !this.p) {
                if (this.q == null) {
                    this.q = new b();
                }
                this.h.postDelayed(this.q, this.f4020c.scanSpan);
                this.p = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        BDAbstractLocationListener bDAbstractLocationListener = (BDAbstractLocationListener) obj;
        ArrayList<BDAbstractLocationListener> arrayList = this.k;
        if (arrayList == null || !arrayList.contains(bDAbstractLocationListener)) {
            return;
        }
        this.k.remove(bDAbstractLocationListener);
    }

    public static BDLocation getBDLocationInCoorType(BDLocation bDLocation, String str) {
        BDLocation bDLocation2 = new BDLocation(bDLocation);
        double[] dArrCoorEncrypt = Jni.coorEncrypt(bDLocation.getLongitude(), bDLocation.getLatitude(), str);
        bDLocation2.setLatitude(dArrCoorEncrypt[1]);
        bDLocation2.setLongitude(dArrCoorEncrypt[0]);
        return bDLocation2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return;
        }
        BDLocationListener bDLocationListener = (BDLocationListener) obj;
        ArrayList<BDLocationListener> arrayList = this.j;
        if (arrayList == null || !arrayList.contains(bDLocationListener)) {
            return;
        }
        this.j.remove(bDLocationListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(Message message) {
        try {
            Bundle data = message.getData();
            data.setClassLoader(BDLocation.class.getClassLoader());
            BDLocation bDLocation = (BDLocation) data.getParcelable("locStr");
            if (this.x != null) {
                LocationClientOption locationClientOption = this.f4020c;
                if (locationClientOption != null && locationClientOption.isDisableCache() && bDLocation.getLocType() == 65) {
                    return;
                }
                this.x.onReceiveLocation(bDLocation);
            }
        } catch (Exception unused) {
        }
    }

    public static void setAgreePrivacy(boolean z) {
        L = z;
    }

    public static void setKey(String str) {
        A = str;
    }

    public void disableAssistantLocation() {
        n.a().b();
    }

    public void disableLocInForeground(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("removenotify", z);
        Message messageObtainMessage = this.h.obtainMessage(MediaPlayer.MEDIA_PLAYER_OPTION_DOLBY_REF_LEVEL);
        messageObtainMessage.setData(bundle);
        messageObtainMessage.sendToTarget();
    }

    public void enableAssistantLocation(WebView webView) {
        n.a().a(this.f, webView, this);
    }

    public void enableLocInForeground(int i, Notification notification) {
        if (i <= 0 || notification == null) {
            Log.e("baidu_location_Client", "can not startLocInForeground if the param is unlegal");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("id", i);
        bundle.putParcelable(RemoteMessageConst.NOTIFICATION, notification);
        Message messageObtainMessage = this.h.obtainMessage(703);
        messageObtainMessage.setData(bundle);
        messageObtainMessage.sendToTarget();
    }

    public String getAccessKey() {
        try {
            String strB = com.baidu.location.a.a.b(this.f);
            this.z = strB;
            if (TextUtils.isEmpty(strB)) {
                throw new IllegalStateException("please setting key from Manifest.xml");
            }
            return String.format("KEY=%s", this.z);
        } catch (Exception unused) {
            return null;
        }
    }

    public BDLocation getLastKnownLocation() {
        return this.l;
    }

    public LocationClientOption getLocOption() {
        return this.f4020c;
    }

    public String getVersion() {
        return "9.5.2.1";
    }

    public boolean isStarted() {
        return this.e;
    }

    public void onReceiveLightLocString(String str) {
        Message messageObtainMessage = this.h.obtainMessage(708);
        messageObtainMessage.obj = str;
        messageObtainMessage.sendToTarget();
    }

    @Override // com.baidu.location.b.g.a
    public void onReceiveLocation(BDLocation bDLocation) {
        if ((!this.J || this.I) && bDLocation != null) {
            Message messageObtainMessage = this.h.obtainMessage(701);
            messageObtainMessage.obj = bDLocation;
            messageObtainMessage.sendToTarget();
        }
    }

    public void registerLocationListener(BDAbstractLocationListener bDAbstractLocationListener) {
        if (bDAbstractLocationListener == null) {
            throw new IllegalStateException("please set a non-null listener");
        }
        Message messageObtainMessage = this.h.obtainMessage(1300);
        messageObtainMessage.obj = bDAbstractLocationListener;
        messageObtainMessage.sendToTarget();
    }

    public void registerLocationListener(BDLocationListener bDLocationListener) {
        if (bDLocationListener == null) {
            throw new IllegalStateException("please set a non-null listener");
        }
        Message messageObtainMessage = this.h.obtainMessage(5);
        messageObtainMessage.obj = bDLocationListener;
        messageObtainMessage.sendToTarget();
    }

    public void registerNotify(BDNotifyListener bDNotifyListener) {
        Message messageObtainMessage = this.h.obtainMessage(9);
        messageObtainMessage.obj = bDNotifyListener;
        messageObtainMessage.sendToTarget();
    }

    public void registerNotifyLocationListener(BDLocationListener bDLocationListener) {
        Message messageObtainMessage = this.h.obtainMessage(8);
        messageObtainMessage.obj = bDLocationListener;
        messageObtainMessage.sendToTarget();
    }

    public void removeNotifyEvent(BDNotifyListener bDNotifyListener) {
        Message messageObtainMessage = this.h.obtainMessage(10);
        messageObtainMessage.obj = bDNotifyListener;
        messageObtainMessage.sendToTarget();
    }

    public boolean requestHotSpotState() {
        if (this.g != null && this.e) {
            try {
                this.g.send(Message.obtain((Handler) null, 406));
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public int requestLocation() {
        ArrayList<BDAbstractLocationListener> arrayList;
        if (this.g == null || this.i == null) {
            return 1;
        }
        ArrayList<BDLocationListener> arrayList2 = this.j;
        if ((arrayList2 == null || arrayList2.size() < 1) && ((arrayList = this.k) == null || arrayList.size() < 1)) {
            return 2;
        }
        if (System.currentTimeMillis() - this.f4018a < 1000) {
            return 6;
        }
        this.n = true;
        this.o = true;
        Message messageObtainMessage = this.h.obtainMessage(4);
        messageObtainMessage.arg1 = 0;
        messageObtainMessage.sendToTarget();
        return 0;
    }

    public void requestNotifyLocation() {
        this.h.obtainMessage(11).sendToTarget();
    }

    public int requestOfflineLocation() {
        ArrayList<BDAbstractLocationListener> arrayList;
        if (this.g == null || this.i == null) {
            return 1;
        }
        ArrayList<BDLocationListener> arrayList2 = this.j;
        if ((arrayList2 == null || arrayList2.size() < 1) && ((arrayList = this.k) == null || arrayList.size() < 1)) {
            return 2;
        }
        this.h.obtainMessage(12).sendToTarget();
        return 0;
    }

    public void restart() {
        stop();
        this.C = false;
        this.h.sendEmptyMessageDelayed(1, 1000L);
    }

    public void setLocOption(LocationClientOption locationClientOption) {
        if (locationClientOption == null) {
            locationClientOption = new LocationClientOption();
        }
        if (locationClientOption.a() > 0) {
            locationClientOption.setScanSpan(0);
            locationClientOption.setLocationNotify(true);
        }
        this.d = new LocationClientOption(locationClientOption);
        Message messageObtainMessage = this.h.obtainMessage(3);
        messageObtainMessage.obj = locationClientOption;
        messageObtainMessage.sendToTarget();
    }

    public void start() {
        this.C = false;
        if (i.b()) {
            return;
        }
        LBSAuthManager.getInstance(this.f.getApplicationContext()).setPrivacyMode(L);
        com.baidu.location.b.a.a().a(this.f, this.d, (String) null);
        new c().start();
    }

    public boolean startIndoorMode() {
        boolean zA = a(110);
        if (zA) {
            this.B = true;
        }
        return zA;
    }

    public boolean startVdr(ArrayList<String> arrayList) {
        if (this.g != null && this.e && arrayList != null) {
            try {
                if (arrayList.size() == 1) {
                    String str = arrayList.get(0);
                    Message messageObtain = Message.obtain((Handler) null, 802);
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("naviLinkList_gz", i.a(str.getBytes("UTF-8")));
                    messageObtain.setData(bundle);
                    this.g.send(messageObtain);
                }
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public void stop() {
        this.C = true;
        this.h.obtainMessage(2).sendToTarget();
        g gVar = this.H;
        if (gVar != null) {
            gVar.f();
            this.H = null;
        }
    }

    public boolean stopIndoorMode() {
        boolean zA = a(111);
        if (zA) {
            this.B = false;
        }
        return zA;
    }

    public void unRegisterLocationListener(BDAbstractLocationListener bDAbstractLocationListener) {
        if (bDAbstractLocationListener == null) {
            throw new IllegalStateException("please set a non-null listener");
        }
        Message messageObtainMessage = this.h.obtainMessage(1400);
        messageObtainMessage.obj = bDAbstractLocationListener;
        messageObtainMessage.sendToTarget();
    }

    public void unRegisterLocationListener(BDLocationListener bDLocationListener) {
        if (bDLocationListener == null) {
            throw new IllegalStateException("please set a non-null listener");
        }
        Message messageObtainMessage = this.h.obtainMessage(6);
        messageObtainMessage.obj = bDLocationListener;
        messageObtainMessage.sendToTarget();
    }

    public boolean updateLocation(Location location) {
        if (this.g == null || this.i == null || location == null) {
            return false;
        }
        try {
            Message messageObtain = Message.obtain((Handler) null, 57);
            messageObtain.obj = location;
            this.g.send(messageObtain);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }
}
