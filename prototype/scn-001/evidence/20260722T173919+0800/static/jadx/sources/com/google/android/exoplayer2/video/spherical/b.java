package com.google.android.exoplayer2.video.spherical;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import androidx.annotation.BinderThread;

/* JADX INFO: loaded from: classes3.dex */
final class b implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f10224a = new float[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f10225b = new float[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float[] f10226c = new float[16];
    private final float[] d = new float[3];
    private final Display e;
    private final a[] f;
    private boolean g;

    public interface a {
        void a(float[] fArr, float f);
    }

    public b(Display display, a... aVarArr) {
        this.e = display;
        this.f = aVarArr;
    }

    private float a(float[] fArr) {
        SensorManager.remapCoordinateSystem(fArr, 1, 131, this.f10225b);
        SensorManager.getOrientation(this.f10225b, this.d);
        return this.d[2];
    }

    private void b(float[] fArr, float f) {
        for (a aVar : this.f) {
            aVar.a(fArr, f);
        }
    }

    private void c(float[] fArr) {
        if (!this.g) {
            com.google.android.exoplayer2.video.spherical.a.a(this.f10226c, fArr);
            this.g = true;
        }
        float[] fArr2 = this.f10225b;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        Matrix.multiplyMM(fArr, 0, this.f10225b, 0, this.f10226c, 0);
    }

    private void d(float[] fArr, int i) {
        if (i != 0) {
            int i2 = 129;
            int i3 = 1;
            if (i == 1) {
                i2 = 2;
                i3 = 129;
            } else if (i == 2) {
                i3 = 130;
            } else {
                if (i != 3) {
                    throw new IllegalStateException();
                }
                i2 = 130;
            }
            float[] fArr2 = this.f10225b;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.f10225b, i2, i3, fArr);
        }
    }

    private static void e(float[] fArr) {
        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, 0.0f, 0.0f);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    @BinderThread
    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorManager.getRotationMatrixFromVector(this.f10224a, sensorEvent.values);
        d(this.f10224a, this.e.getRotation());
        float fA = a(this.f10224a);
        e(this.f10224a);
        c(this.f10224a);
        b(this.f10224a, fA);
    }
}
