package defpackage;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import com.journeyapps.barcodescanner.camera.CameraSettings;
import com.journeyapps.barcodescanner.camera.b;

/* JADX INFO: loaded from: classes4.dex */
public final class w5 implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f27290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CameraSettings f27291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Sensor f27292c;
    private Context d;
    private Handler e = new Handler();

    public w5(Context context, b bVar, CameraSettings cameraSettings) {
        this.d = context;
        this.f27290a = bVar;
        this.f27291b = cameraSettings;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(boolean z) {
        this.f27290a.t(z);
    }

    private void c(final boolean z) {
        this.e.post(new Runnable() { // from class: v5
            @Override // java.lang.Runnable
            public final void run() {
                this.f26989a.b(z);
            }
        });
    }

    public void d() {
        if (this.f27291b.d()) {
            SensorManager sensorManager = (SensorManager) this.d.getSystemService("sensor");
            Sensor defaultSensor = sensorManager.getDefaultSensor(5);
            this.f27292c = defaultSensor;
            if (defaultSensor != null) {
                sensorManager.registerListener(this, defaultSensor, 3);
            }
        }
    }

    public void e() {
        if (this.f27292c != null) {
            ((SensorManager) this.d.getSystemService("sensor")).unregisterListener(this);
            this.f27292c = null;
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        float f = sensorEvent.values[0];
        if (this.f27290a != null) {
            if (f <= 45.0f) {
                c(true);
            } else if (f >= 450.0f) {
                c(false);
            }
        }
    }
}
