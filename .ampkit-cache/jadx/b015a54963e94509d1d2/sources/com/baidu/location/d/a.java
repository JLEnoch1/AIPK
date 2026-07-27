package com.baidu.location.d;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.Location;
import androidx.core.app.NotificationCompat;
import com.baidu.location.BDLocation;
import com.baidu.location.BDLocationListener;
import com.baidu.location.BDNotifyListener;
import com.baidu.location.Jni;
import com.baidu.location.LocationClient;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private LocationClient e;
    private Context f;
    private AlarmManager k;
    private C0068a l;
    private b m;
    private boolean n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<BDNotifyListener> f4209a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f4210b = Float.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BDLocation f4211c = null;
    private long d = 0;
    private int g = 0;
    private long h = 0;
    private boolean i = false;
    private PendingIntent j = null;

    /* JADX INFO: renamed from: com.baidu.location.d.a$a, reason: collision with other inner class name */
    public class C0068a extends BroadcastReceiver {
        public C0068a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (a.this.f4209a == null || a.this.f4209a.isEmpty()) {
                return;
            }
            a.this.e.requestNotifyLocation();
        }
    }

    public class b implements BDLocationListener {
        public b() {
        }

        @Override // com.baidu.location.BDLocationListener
        public void onReceiveLocation(BDLocation bDLocation) {
            if (a.this.f4209a == null || a.this.f4209a.size() <= 0) {
                return;
            }
            a.this.a(bDLocation);
        }
    }

    public a(Context context, LocationClient locationClient) {
        this.e = null;
        this.f = null;
        this.k = null;
        this.l = null;
        b bVar = new b();
        this.m = bVar;
        this.n = false;
        this.f = context;
        this.e = locationClient;
        locationClient.registerNotifyLocationListener(bVar);
        this.k = (AlarmManager) this.f.getSystemService(NotificationCompat.CATEGORY_ALARM);
        this.l = new C0068a();
        this.n = false;
    }

    private void a(long j) {
        try {
            PendingIntent pendingIntent = this.j;
            if (pendingIntent != null) {
                this.k.cancel(pendingIntent);
            }
            PendingIntent broadcast = PendingIntent.getBroadcast(this.f, 0, new Intent("android.com.baidu.location.TIMER.NOTIFY"), 201326592);
            this.j = broadcast;
            if (broadcast == null) {
                return;
            }
            this.k.set(0, System.currentTimeMillis() + j, this.j);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BDLocation bDLocation) {
        if (bDLocation.getLocType() != 61 && bDLocation.getLocType() != 161 && bDLocation.getLocType() != 65) {
            a(120000L);
            return;
        }
        if (System.currentTimeMillis() - this.d < PushUIConfig.dismissTime || this.f4209a == null) {
            return;
        }
        this.f4211c = bDLocation;
        this.d = System.currentTimeMillis();
        float[] fArr = new float[1];
        float f = Float.MAX_VALUE;
        for (BDNotifyListener bDNotifyListener : this.f4209a) {
            Location.distanceBetween(bDLocation.getLatitude(), bDLocation.getLongitude(), bDNotifyListener.mLatitudeC, bDNotifyListener.mLongitudeC, fArr);
            float radius = (fArr[0] - bDNotifyListener.mRadius) - bDLocation.getRadius();
            if (radius <= 0.0f) {
                int i = bDNotifyListener.Notified;
                if (i < 3) {
                    bDNotifyListener.Notified = i + 1;
                    bDNotifyListener.onNotify(bDLocation, fArr[0]);
                    if (bDNotifyListener.Notified < 3) {
                        this.i = true;
                    }
                }
            } else if (radius < f) {
                f = radius;
            }
        }
        if (f < this.f4210b) {
            this.f4210b = f;
        }
        this.g = 0;
        c();
    }

    private boolean b() {
        ArrayList<BDNotifyListener> arrayList = this.f4209a;
        boolean z = false;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<BDNotifyListener> it = this.f4209a.iterator();
            while (it.hasNext()) {
                if (it.next().Notified < 3) {
                    z = true;
                }
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void c() {
        boolean z;
        if (b()) {
            float f = this.f4210b;
            int i = 10000;
            int i2 = f > 5000.0f ? 600000 : f > 1000.0f ? 120000 : f > 500.0f ? 60000 : 10000;
            if (this.i) {
                this.i = false;
            } else {
                i = i2;
            }
            int i3 = this.g;
            if (i3 != 0) {
                z = ((long) i) <= (this.h + ((long) i3)) - System.currentTimeMillis();
            }
            if (z) {
                this.g = i;
                this.h = System.currentTimeMillis();
                a(this.g);
            }
        }
    }

    public int a(BDNotifyListener bDNotifyListener) {
        if (this.f4209a == null) {
            this.f4209a = new ArrayList<>();
        }
        this.f4209a.add(bDNotifyListener);
        bDNotifyListener.isAdded = true;
        bDNotifyListener.mNotifyCache = this;
        if (!this.n) {
            this.f.registerReceiver(this.l, new IntentFilter("android.com.baidu.location.TIMER.NOTIFY"), "android.permission.ACCESS_FINE_LOCATION", null);
            this.n = true;
        }
        String str = bDNotifyListener.mCoorType;
        if (str == null) {
            return 1;
        }
        if (!str.equals("gcj02")) {
            double[] dArrCoorEncrypt = Jni.coorEncrypt(bDNotifyListener.mLongitude, bDNotifyListener.mLatitude, bDNotifyListener.mCoorType + "2gcj");
            bDNotifyListener.mLongitudeC = dArrCoorEncrypt[0];
            bDNotifyListener.mLatitudeC = dArrCoorEncrypt[1];
        }
        if (this.f4211c == null || System.currentTimeMillis() - this.d > 30000) {
            this.e.requestNotifyLocation();
        } else {
            float[] fArr = new float[1];
            Location.distanceBetween(this.f4211c.getLatitude(), this.f4211c.getLongitude(), bDNotifyListener.mLatitudeC, bDNotifyListener.mLongitudeC, fArr);
            float radius = (fArr[0] - bDNotifyListener.mRadius) - this.f4211c.getRadius();
            if (radius <= 0.0f) {
                int i = bDNotifyListener.Notified;
                if (i < 3) {
                    bDNotifyListener.Notified = i + 1;
                    bDNotifyListener.onNotify(this.f4211c, fArr[0]);
                    if (bDNotifyListener.Notified < 3) {
                        this.i = true;
                    }
                }
            } else if (radius < this.f4210b) {
                this.f4210b = radius;
            }
        }
        c();
        return 1;
    }

    public void a() {
        PendingIntent pendingIntent = this.j;
        if (pendingIntent != null) {
            this.k.cancel(pendingIntent);
        }
        this.f4211c = null;
        this.d = 0L;
        if (this.n) {
            this.f.unregisterReceiver(this.l);
        }
        this.n = false;
    }

    public void b(BDNotifyListener bDNotifyListener) {
        String str = bDNotifyListener.mCoorType;
        if (str == null) {
            return;
        }
        if (!str.equals("gcj02")) {
            double[] dArrCoorEncrypt = Jni.coorEncrypt(bDNotifyListener.mLongitude, bDNotifyListener.mLatitude, bDNotifyListener.mCoorType + "2gcj");
            bDNotifyListener.mLongitudeC = dArrCoorEncrypt[0];
            bDNotifyListener.mLatitudeC = dArrCoorEncrypt[1];
        }
        if (this.f4211c == null || System.currentTimeMillis() - this.d > Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            this.e.requestNotifyLocation();
        } else {
            float[] fArr = new float[1];
            Location.distanceBetween(this.f4211c.getLatitude(), this.f4211c.getLongitude(), bDNotifyListener.mLatitudeC, bDNotifyListener.mLongitudeC, fArr);
            float radius = (fArr[0] - bDNotifyListener.mRadius) - this.f4211c.getRadius();
            if (radius <= 0.0f) {
                int i = bDNotifyListener.Notified;
                if (i < 3) {
                    bDNotifyListener.Notified = i + 1;
                    bDNotifyListener.onNotify(this.f4211c, fArr[0]);
                    if (bDNotifyListener.Notified < 3) {
                        this.i = true;
                    }
                }
            } else if (radius < this.f4210b) {
                this.f4210b = radius;
            }
        }
        c();
    }

    public int c(BDNotifyListener bDNotifyListener) {
        PendingIntent pendingIntent;
        ArrayList<BDNotifyListener> arrayList = this.f4209a;
        if (arrayList == null) {
            return 0;
        }
        if (arrayList.contains(bDNotifyListener)) {
            this.f4209a.remove(bDNotifyListener);
        }
        if (this.f4209a.size() != 0 || (pendingIntent = this.j) == null) {
            return 1;
        }
        this.k.cancel(pendingIntent);
        return 1;
    }
}
