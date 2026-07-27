package com.bytedance.sdk.openadsdk.az;

import android.content.Context;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Vibrator;

/* JADX INFO: loaded from: classes3.dex */
public class oq {
    public static j j;
    private static SensorManager m;
    protected static final float[] xt = new float[3];
    protected static final float[] cw = new float[3];
    protected static final float[] r = new float[9];
    protected static final float[] up = new float[3];

    public static void cw(Context context, SensorEventListener sensorEventListener, int i) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            if (j()) {
                return;
            }
            j jVar = j;
            if (jVar == null || !jVar.cw()) {
                SensorManager sensorManagerJ = j(context);
                sensorManagerJ.registerListener(sensorEventListener, sensorManagerJ.getDefaultSensor(10), j(i));
            }
        } catch (Throwable th) {
            ae.j("SensorHub", "startListenLinearAcceleration error", th);
        }
    }

    private static int j(int i) {
        if (i == 0 || i == 1 || i == 2 || i == 3) {
            return i;
        }
        return 2;
    }

    public static void j(j jVar) {
        j = jVar;
    }

    public static void r(Context context, SensorEventListener sensorEventListener, int i) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            if (j()) {
                return;
            }
            j jVar = j;
            if (jVar == null || !jVar.cw()) {
                SensorManager sensorManagerJ = j(context);
                sensorManagerJ.registerListener(sensorEventListener, sensorManagerJ.getDefaultSensor(1), j(i));
                sensorManagerJ.registerListener(sensorEventListener, sensorManagerJ.getDefaultSensor(2), j(i));
            }
        } catch (Throwable th) {
            ae.j("SensorHub", "startListenRotationVector err", th);
        }
    }

    public static void xt(Context context, SensorEventListener sensorEventListener, int i) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            if (j()) {
                return;
            }
            j jVar = j;
            if (jVar == null || !jVar.cw()) {
                SensorManager sensorManagerJ = j(context);
                sensorManagerJ.registerListener(sensorEventListener, sensorManagerJ.getDefaultSensor(4), j(i));
            }
        } catch (Throwable th) {
            ae.j("SensorHub", "startListenGyroscope error", th);
        }
    }

    private static SensorManager j(Context context) {
        if (m == null) {
            synchronized (oq.class) {
                if (m == null) {
                    m = (SensorManager) context.getSystemService("sensor");
                }
            }
        }
        return m;
    }

    private static boolean j() {
        j jVar = j;
        return jVar == null || !jVar.xt();
    }

    public static void j(Context context, SensorEventListener sensorEventListener, int i) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            if (j()) {
                return;
            }
            j jVar = j;
            if (jVar == null || !jVar.cw()) {
                SensorManager sensorManagerJ = j(context);
                sensorManagerJ.registerListener(sensorEventListener, sensorManagerJ.getDefaultSensor(1), j(i));
            }
        } catch (Throwable th) {
            ae.j("SensorHub", "startListenAccelerometer error", th);
        }
    }

    public static void j(Context context, SensorEventListener sensorEventListener) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            j(context).unregisterListener(sensorEventListener);
        } catch (Throwable th) {
            ae.j("SensorHub", "stopListen error", th);
        }
    }

    public static void j(Context context, long j2) {
        if (context == null) {
            return;
        }
        ((Vibrator) context.getSystemService("vibrator")).vibrate(j2);
    }
}
