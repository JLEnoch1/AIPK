package com.baidu.location.indoor;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.netease.nimlib.sdk.SDKOptions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SensorManager f4516c;
    private int d;
    private Sensor e;
    private Sensor f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Set<b> f4515b = Collections.synchronizedSet(new HashSet());
    private boolean g = true;
    private float[] h = new float[3];
    private float[] i = new float[9];
    private float j = -1.0f;
    private int k = 0;
    private String l = null;
    private long m = 0;
    private long n = SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL;
    private ArrayList<Long> o = new ArrayList<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SensorEventListener f4514a = new SensorEventListener() { // from class: com.baidu.location.indoor.k.1
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            String strA;
            int type = sensorEvent.sensor.getType();
            if (type != 1) {
                if (type != 11) {
                    return;
                }
                SensorManager.getRotationMatrixFromVector(k.this.i, (float[]) sensorEvent.values.clone());
                SensorManager.getOrientation(k.this.i, k.this.h);
                float[] fArr = new float[3];
                double degrees = Math.toDegrees(k.this.h[0]);
                if (degrees < 0.0d) {
                    fArr[2] = ((float) (degrees + 360.0d)) % 360.0f;
                } else {
                    fArr[2] = (float) degrees;
                }
                k.this.j = fArr[2];
                fArr[0] = (float) Math.toDegrees(k.this.h[1]);
                fArr[1] = (float) Math.toDegrees(k.this.h[2]);
                if (k.this.g && com.baidu.location.indoor.mapversion.a.c()) {
                    com.baidu.location.indoor.mapversion.a.a(5, fArr, System.currentTimeMillis());
                    return;
                }
                return;
            }
            float[] fArr2 = (float[]) sensorEvent.values.clone();
            k.this.m = System.currentTimeMillis();
            if (!k.this.g || !com.baidu.location.indoor.mapversion.a.c() || (strA = com.baidu.location.indoor.mapversion.a.a(1, fArr2, System.currentTimeMillis())) == null || strA.length() <= 1) {
                return;
            }
            float fD = com.baidu.location.indoor.mapversion.a.d();
            if (fD > 0.01f) {
                k.b(k.this);
            }
            try {
                synchronized (k.this.f4515b) {
                    Iterator it = k.this.f4515b.iterator();
                    while (it.hasNext()) {
                        ((b) it.next()).a(fD, k.this.j, k.this.j, System.currentTimeMillis(), strA);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    };

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static k f4518a = new k();
    }

    public interface b {
        void a(double d, double d2, double d3, long j, String str);
    }

    public k() {
        a(com.baidu.location.f.getServiceContext(), 1);
    }

    public static k a() {
        return a.f4518a;
    }

    private void a(Context context, int i) {
        try {
            SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
            this.f4516c = sensorManager;
            this.d = i;
            this.e = sensorManager.getDefaultSensor(1);
            this.f = this.f4516c.getDefaultSensor(11);
            e();
        } catch (Exception unused) {
        }
    }

    static /* synthetic */ int b(k kVar) {
        int i = kVar.k;
        kVar.k = i + 1;
        return i;
    }

    private void e() {
        int iIntValue;
        try {
            List<Sensor> sensorList = this.f4516c.getSensorList(-1);
            HashMap map = new HashMap();
            map.put(1, 0);
            map.put(10, 1);
            map.put(9, 2);
            map.put(4, 3);
            map.put(2, 4);
            map.put(11, 5);
            map.put(6, 6);
            map.put(14, 7);
            map.put(16, 8);
            int size = map.size();
            char[] cArr = new char[size];
            for (int i = 0; i < size; i++) {
                cArr[i] = '0';
            }
            Iterator<Sensor> it = sensorList.iterator();
            while (it.hasNext()) {
                int type = it.next().getType();
                if (map.get(Integer.valueOf(type)) != null && (iIntValue = ((Integer) map.get(Integer.valueOf(type))).intValue()) < size) {
                    cArr[iIntValue] = '1';
                }
            }
            this.l = new String(cArr);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0043 A[Catch: all -> 0x0045, DONT_GENERATE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000b, B:7:0x0010, B:9:0x0019, B:12:0x001e, B:15:0x002a, B:17:0x0030, B:18:0x0033, B:20:0x0037, B:22:0x0041, B:14:0x0028, B:23:0x0043), top: B:28:0x0003, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0037 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.baidu.location.indoor.k.b r6) {
        /*
            r5 = this;
            java.util.Set<com.baidu.location.indoor.k$b> r0 = r5.f4515b
            monitor-enter(r0)
            java.util.Set<com.baidu.location.indoor.k$b> r1 = r5.f4515b     // Catch: java.lang.Throwable -> L45
            boolean r1 = r1.contains(r6)     // Catch: java.lang.Throwable -> L45
            if (r1 != 0) goto L10
            java.util.Set<com.baidu.location.indoor.k$b> r1 = r5.f4515b     // Catch: java.lang.Throwable -> L45
            r1.add(r6)     // Catch: java.lang.Throwable -> L45
        L10:
            java.util.Set<com.baidu.location.indoor.k$b> r6 = r5.f4515b     // Catch: java.lang.Throwable -> L45
            int r6 = r6.size()     // Catch: java.lang.Throwable -> L45
            r1 = 1
            if (r6 != r1) goto L43
            android.hardware.Sensor r6 = r5.e     // Catch: java.lang.Throwable -> L45
            r1 = 0
            if (r6 == 0) goto L33
            android.hardware.SensorManager r2 = r5.f4516c     // Catch: java.lang.Exception -> L28 java.lang.Throwable -> L45
            android.hardware.SensorEventListener r3 = r5.f4514a     // Catch: java.lang.Exception -> L28 java.lang.Throwable -> L45
            int r4 = r5.d     // Catch: java.lang.Exception -> L28 java.lang.Throwable -> L45
            r2.registerListener(r3, r6, r4)     // Catch: java.lang.Exception -> L28 java.lang.Throwable -> L45
            goto L2a
        L28:
            r5.g = r1     // Catch: java.lang.Throwable -> L45
        L2a:
            boolean r6 = com.baidu.location.indoor.mapversion.a.c()     // Catch: java.lang.Throwable -> L45
            if (r6 == 0) goto L33
            com.baidu.location.indoor.mapversion.a.a()     // Catch: java.lang.Throwable -> L45
        L33:
            android.hardware.Sensor r6 = r5.f     // Catch: java.lang.Throwable -> L45
            if (r6 == 0) goto L43
            android.hardware.SensorManager r2 = r5.f4516c     // Catch: java.lang.Exception -> L41 java.lang.Throwable -> L45
            android.hardware.SensorEventListener r3 = r5.f4514a     // Catch: java.lang.Exception -> L41 java.lang.Throwable -> L45
            int r4 = r5.d     // Catch: java.lang.Exception -> L41 java.lang.Throwable -> L45
            r2.registerListener(r3, r6, r4)     // Catch: java.lang.Exception -> L41 java.lang.Throwable -> L45
            goto L43
        L41:
            r5.g = r1     // Catch: java.lang.Throwable -> L45
        L43:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L45
            return
        L45:
            r6 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L45
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.indoor.k.a(com.baidu.location.indoor.k$b):void");
    }

    public synchronized int b() {
        return this.k;
    }

    public void b(b bVar) {
        synchronized (this.f4515b) {
            if (this.f4515b.contains(bVar)) {
                this.f4515b.remove(bVar);
            }
            if (this.f4515b.size() == 0) {
                try {
                    this.f4516c.unregisterListener(this.f4514a);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (com.baidu.location.indoor.mapversion.a.c()) {
                    com.baidu.location.indoor.mapversion.a.b();
                }
            }
        }
    }

    public double c() {
        return this.j;
    }

    protected String d() {
        return this.l;
    }
}
