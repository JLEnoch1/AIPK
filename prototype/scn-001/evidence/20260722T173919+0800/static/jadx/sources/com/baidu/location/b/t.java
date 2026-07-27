package com.baidu.location.b;

import android.annotation.SuppressLint;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

/* JADX INFO: loaded from: classes.dex */
public class t implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float[] f4147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SensorManager f4148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f4149c;
    private boolean d;
    private boolean e;
    private boolean f;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final t f4150a = new t();
    }

    private t() {
        this.d = false;
        this.e = false;
        this.f = false;
    }

    public static t a() {
        return a.f4150a;
    }

    public void a(boolean z) {
        this.d = z;
    }

    public synchronized void b() {
        Sensor defaultSensor;
        if (this.f) {
            return;
        }
        if (this.d) {
            if (this.f4148b == null) {
                this.f4148b = (SensorManager) com.baidu.location.f.getServiceContext().getSystemService("sensor");
            }
            SensorManager sensorManager = this.f4148b;
            if (sensorManager != null && (defaultSensor = sensorManager.getDefaultSensor(11)) != null && this.d) {
                this.f4148b.registerListener(this, defaultSensor, 3);
            }
            this.f = true;
        }
    }

    public void b(boolean z) {
        this.e = z;
    }

    public synchronized void c() {
        if (this.f) {
            SensorManager sensorManager = this.f4148b;
            if (sensorManager != null) {
                sensorManager.unregisterListener(this);
                this.f4148b = null;
            }
            this.f = false;
        }
    }

    public boolean d() {
        return this.d;
    }

    public float e() {
        return this.f4149c;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    @SuppressLint({"NewApi"})
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() != 11) {
            return;
        }
        float[] fArr = (float[]) sensorEvent.values.clone();
        this.f4147a = fArr;
        float[] fArr2 = new float[9];
        try {
            SensorManager.getRotationMatrixFromVector(fArr2, fArr);
            SensorManager.getOrientation(fArr2, new float[3]);
            float degrees = (float) Math.toDegrees(r5[0]);
            this.f4149c = degrees;
            if (degrees < 0.0f) {
                degrees += 360.0f;
            }
            this.f4149c = (float) Math.floor(degrees);
        } catch (Exception unused) {
            this.f4149c = 0.0f;
        }
    }
}
