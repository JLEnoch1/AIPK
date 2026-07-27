package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class tj implements SensorEventListener {
    private static volatile tj j;
    private volatile Sensor cw;
    private volatile Sensor m;
    private volatile Sensor r;
    private volatile Sensor up;
    private final SensorManager xt;
    private final AtomicBoolean ae = new AtomicBoolean(false);
    private final AtomicBoolean tl = new AtomicBoolean(false);
    private final AtomicBoolean g = new AtomicBoolean(false);
    private final AtomicBoolean oq = new AtomicBoolean(false);
    private final Map<SensorEventListener, Object> qv = new ConcurrentHashMap();

    private tj(Context context) {
        this.xt = (SensorManager) context.getSystemService("sensor");
    }

    private Sensor cw() {
        if (this.r == null) {
            synchronized (tj.class) {
                if (this.r == null) {
                    this.r = this.xt.getDefaultSensor(15);
                }
            }
        }
        return this.r;
    }

    public static tj j(Context context) {
        if (j == null) {
            synchronized (tj.class) {
                if (j == null) {
                    j = new tj(context);
                }
            }
        }
        return j;
    }

    private Sensor r() {
        if (this.up == null) {
            synchronized (tj.class) {
                if (this.up == null) {
                    this.up = this.xt.getDefaultSensor(4);
                }
            }
        }
        return this.up;
    }

    private Sensor up() {
        if (this.m == null) {
            synchronized (tj.class) {
                if (this.m == null) {
                    this.m = this.xt.getDefaultSensor(10);
                }
            }
        }
        return this.m;
    }

    private Sensor xt() {
        if (this.cw == null) {
            synchronized (tj.class) {
                if (this.cw == null) {
                    this.cw = this.xt.getDefaultSensor(1);
                }
            }
        }
        return this.cw;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorEventListener key;
        for (Map.Entry<SensorEventListener, Object> entry : this.qv.entrySet()) {
            if (entry != null && (key = entry.getKey()) != null) {
                key.onSensorChanged(sensorEvent);
            }
        }
    }

    public Sensor j(int i) {
        if (i == 1) {
            return xt();
        }
        if (i == 4) {
            return r();
        }
        if (i == 10) {
            return up();
        }
        if (i != 15) {
            return null;
        }
        return cw();
    }

    public boolean j(SensorEventListener sensorEventListener, Sensor sensor, int i) {
        this.qv.put(sensorEventListener, 0);
        if (sensor == this.cw) {
            if (!this.ae.getAndSet(true)) {
                return this.xt.registerListener(this, sensor, i);
            }
        } else if (sensor == this.r) {
            if (!this.tl.getAndSet(true)) {
                return this.xt.registerListener(this, sensor, i);
            }
        } else if (sensor == this.up) {
            if (!this.g.getAndSet(true)) {
                return this.xt.registerListener(this, sensor, i);
            }
        } else if (sensor == this.m && !this.oq.getAndSet(true)) {
            return this.xt.registerListener(this, sensor, i);
        }
        return true;
    }

    public void j(SensorEventListener sensorEventListener) {
        this.qv.remove(sensorEventListener);
        vl.j("TMe", "--==---- unreg shake size: " + this.qv.size());
        if (this.qv.isEmpty()) {
            try {
                this.xt.unregisterListener(this);
            } catch (Throwable th) {
                vl.j(th);
            }
            this.ae.set(false);
            this.tl.set(false);
            this.g.set(false);
            this.oq.set(false);
        }
    }

    public int j() {
        return this.qv.size();
    }
}
