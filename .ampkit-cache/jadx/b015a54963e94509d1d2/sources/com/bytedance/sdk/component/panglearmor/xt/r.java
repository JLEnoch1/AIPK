package com.bytedance.sdk.component.panglearmor.xt;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.bytedance.sdk.component.oq.ae;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.panglearmor.m;
import com.bytedance.sdk.component.utils.ws;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class r implements SensorEventListener {
    private static volatile r j;
    private Sensor az;
    private volatile j mi;
    private Sensor ws;
    private volatile boolean xt = false;
    private final List<Float> cw = new ArrayList(1);
    private final List<Float> r = new ArrayList(1);
    private final List<Float> up = new ArrayList(1);
    private final List<Float> m = new ArrayList(1);
    private final List<Float> ae = new ArrayList(1);
    private final List<Float> tl = new ArrayList(1);
    private final int g = 0;
    private final int oq = 1;
    private final int qv = 2;
    private final int vl = 16;
    private final int jy = 32;
    private long av = 0;
    private volatile boolean i = false;
    private volatile AtomicInteger w = new AtomicInteger(0);
    private volatile int kt = 0;

    public interface j {
        void j(JSONObject jSONObject);
    }

    private r() {
        this.ws = null;
        this.az = null;
        SensorManager sensorManager = (SensorManager) m.r().getApplicationContext().getSystemService("sensor");
        if (sensorManager != null) {
            try {
                this.ws = sensorManager.getDefaultSensor(1);
                this.az = sensorManager.getDefaultSensor(2);
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        this.w.incrementAndGet();
        int type = sensorEvent.sensor.getType();
        if (type == 1) {
            if (this.cw.size() > 0) {
                m();
                return;
            }
            this.cw.add(Float.valueOf(sensorEvent.values[0]));
            this.r.add(Float.valueOf(sensorEvent.values[1]));
            this.up.add(Float.valueOf(sensorEvent.values[2]));
            return;
        }
        if (type != 2) {
            return;
        }
        if (this.m.size() > 0) {
            m();
            return;
        }
        this.m.add(Float.valueOf(sensorEvent.values[0]));
        this.ae.add(Float.valueOf(sensorEvent.values[1]));
        this.tl.add(Float.valueOf(sensorEvent.values[2]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ae() {
        this.cw.clear();
        this.r.clear();
        this.up.clear();
        this.m.clear();
        this.ae.clear();
        this.tl.clear();
    }

    private synchronized void m() {
        if (!this.xt && this.cw.size() > 0 && this.m.size() > 0) {
            this.xt = true;
            up();
            ae.xt(new g("har") { // from class: com.bytedance.sdk.component.panglearmor.xt.r.1
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        float[] fArrJ = cw.j(r.this.cw, r.this.r, r.this.up, r.this.m, r.this.ae, r.this.tl);
                        r.this.j(fArrJ);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long jM = up.j().m();
                        long jAe = up.j().ae();
                        int iCw = (int) (((up.j().cw() / 1000) / 60) / 60);
                        if (iCw <= 0) {
                            iCw = 1;
                        }
                        jSONObject.put("azimuth_unit", jM);
                        jSONObject.put("angle_unit", jAe);
                        LinkedList<JSONObject> linkedListJ = xt.j().j(0L);
                        jSONObject.put("active", Arrays.toString(cw.j(linkedListJ, iCw)));
                        com.bytedance.sdk.component.panglearmor.xt.j.j().j(iCw);
                        jSONObject.put("screen", Arrays.toString(com.bytedance.sdk.component.panglearmor.xt.j.j().cw()));
                        jSONObject.put("network", Arrays.toString(com.bytedance.sdk.component.panglearmor.xt.j.j().xt()));
                        jSONObject.put("support_net", com.bytedance.sdk.component.panglearmor.xt.j.j().r());
                        jSONObject.put("sim_status", com.bytedance.sdk.component.panglearmor.xt.j.j().up());
                        int[][] iArrJ = cw.j(linkedListJ, jM, jAe);
                        jSONObject.put("ax", Arrays.toString(iArrJ[0]));
                        jSONObject.put("ay", Arrays.toString(iArrJ[1]));
                        jSONObject.put("az", Arrays.toString(iArrJ[2]));
                        int[][] iArrJ2 = cw.j(xt.j().j(10800000L), jM, jAe);
                        jSONObject.put("ax3", Arrays.toString(iArrJ2[0]));
                        jSONObject.put("ay3", Arrays.toString(iArrJ2[1]));
                        jSONObject.put("az3", Arrays.toString(iArrJ2[2]));
                        int[][] iArrJ3 = cw.j(xt.j().j(21600000L), jM, jAe);
                        jSONObject.put("ax6", Arrays.toString(iArrJ3[0]));
                        jSONObject.put("ay6", Arrays.toString(iArrJ3[1]));
                        jSONObject.put("az6", Arrays.toString(iArrJ3[2]));
                        jSONObject.put("angleAvg", Arrays.toString(fArrJ));
                        jSONObject.put("timestamp", jCurrentTimeMillis);
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    if (r.this.mi != null) {
                        r.this.mi.j(jSONObject);
                    }
                    r.this.ae();
                    r.this.i = false;
                }
            });
        } else {
            if (this.w.get() > 3) {
                up();
                ae();
                this.i = false;
            }
        }
    }

    private void up() {
        this.w = new AtomicInteger(0);
        SensorManager sensorManager = (SensorManager) m.r().getApplicationContext().getSystemService("sensor");
        if (sensorManager != null) {
            Sensor sensor = this.ws;
            if (sensor != null) {
                sensorManager.unregisterListener(this, sensor);
            }
            Sensor sensor2 = this.az;
            if (sensor2 != null) {
                sensorManager.unregisterListener(this, sensor2);
            }
        }
    }

    public boolean cw() {
        return this.i;
    }

    public long r() {
        return this.av;
    }

    public synchronized boolean xt() {
        int i;
        int i2;
        this.kt = 0;
        if (this.i) {
            return false;
        }
        if (this.ws == null || this.az == null) {
            this.kt |= this.ws == null ? 2 : 0;
            int i3 = this.kt;
            if (this.az == null) {
                i = i3;
                i2 = 16;
            } else {
                i = i3;
                i2 = 0;
            }
        } else {
            this.i = false;
            SensorManager sensorManager = (SensorManager) m.r().getApplicationContext().getSystemService("sensor");
            i2 = 1;
            if (sensorManager != null) {
                try {
                    boolean zRegisterListener = sensorManager.registerListener(this, this.ws, 1);
                    boolean zRegisterListener2 = sensorManager.registerListener(this, this.az, 1);
                    if (zRegisterListener && zRegisterListener2) {
                        this.i = true;
                        this.xt = false;
                    } else {
                        this.kt |= 32;
                        up();
                        ae();
                    }
                } catch (Exception unused) {
                    i = this.kt;
                    i2 = 32;
                    this.kt = i | i2;
                }
                return this.i;
            }
            i = this.kt;
        }
        this.kt = i | i2;
        return this.i;
    }

    public static r j() {
        if (j == null) {
            synchronized (r.class) {
                if (j == null) {
                    j = new r();
                }
            }
        }
        return j;
    }

    public void j(j jVar) {
        this.mi = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(float[] fArr) {
        this.av = System.currentTimeMillis();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("t", r());
            jSONObject.put("val", new JSONArray(fArr));
            xt.j().j(jSONObject, "sp_angle");
            xt.j().j(ws.cw(m.r()));
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }
}
