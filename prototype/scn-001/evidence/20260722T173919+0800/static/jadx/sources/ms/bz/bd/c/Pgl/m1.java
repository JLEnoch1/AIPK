package ms.bz.bd.c.Pgl;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.umeng.analytics.pro.ei;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes5.dex */
public final class m1 implements SensorEventListener {
    private static volatile m1 f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SensorManager f24335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f24336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24337c = 0;
    private float[] d = new float[3];
    private ArrayList e = new ArrayList();

    static {
        new DecimalFormat((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "28ecfe", new byte[]{115, 116, 70}));
        f = null;
    }

    private m1(Context context) {
        this.f24335a = null;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            this.f24335a = (SensorManager) applicationContext.getSystemService((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "79826e", new byte[]{53, 62, 69, 85, 6, 96}));
        }
    }

    public static m1 b(Context context) {
        if (f == null) {
            synchronized (m1.class) {
                if (f == null) {
                    f = new m1(context);
                }
            }
        }
        return f;
    }

    private synchronized void d() {
        try {
            SensorManager sensorManager = this.f24335a;
            if (sensorManager != null) {
                if (this.f24336b == 0) {
                    if (!this.f24335a.registerListener(this, sensorManager.getDefaultSensor(1), 3)) {
                        return;
                    }
                }
                this.f24336b++;
            }
        } catch (Exception unused) {
        }
    }

    private synchronized void e() {
        try {
            SensorManager sensorManager = this.f24335a;
            if (sensorManager != null) {
                int i = this.f24336b - 1;
                this.f24336b = i;
                if (i == 0) {
                    sensorManager.unregisterListener(this);
                }
            }
        } catch (Exception unused) {
            com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "2ba200", new byte[]{48, 115, 17, 121, 26});
        }
    }

    public final synchronized String a() {
        StringBuilder sb = new StringBuilder();
        int size = this.e.size();
        if (size <= 0) {
            return null;
        }
        try {
            ArrayList arrayList = this.e;
            int i = size - 50;
            if (i <= 0) {
                i = 0;
            }
            List<JSONArray> listSubList = arrayList.subList(i, size);
            if (listSubList.size() > 0) {
                for (JSONArray jSONArray : listSubList) {
                    if (jSONArray != null) {
                        sb.append(jSONArray.get(0).toString());
                        sb.append((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "28f2c7", new byte[]{111}));
                        sb.append(jSONArray.get(1).toString());
                        sb.append((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "f414bd", new byte[]{59}));
                        sb.append(jSONArray.get(2).toString());
                        sb.append((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "98efac", new byte[]{52}));
                    }
                }
            }
            if (sb.length() > 0) {
                sb.delete(sb.length() - 1, sb.length());
            }
        } catch (Throwable unused) {
        }
        return sb.toString();
    }

    public final JSONArray c() {
        byte b2;
        JSONArray jSONArray;
        BigDecimal bigDecimal;
        try {
            b2 = pble.b() != null ? (byte) 1 : (byte) 0;
        } catch (Throwable unused) {
            b2 = -1;
        }
        if (b2 != 1) {
            return null;
        }
        d();
        try {
            try {
                synchronized (this) {
                    int i = 0;
                    while (this.f24337c == 0 && i < 10) {
                        i++;
                        wait(1000L);
                    }
                }
                jSONArray = new JSONArray();
                jSONArray.put(new BigDecimal(this.d[0]).setScale(2, 4));
                jSONArray.put(new BigDecimal(this.d[1]).setScale(2, 4));
                bigDecimal = new BigDecimal(this.d[2]);
            } catch (Exception unused2) {
                com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "d1d471", new byte[]{102, 32, 20, 127, ei.m});
                jSONArray = new JSONArray();
                jSONArray.put(new BigDecimal(this.d[0]).setScale(2, 4));
                jSONArray.put(new BigDecimal(this.d[1]).setScale(2, 4));
                bigDecimal = new BigDecimal(this.d[2]);
            }
            jSONArray.put(bigDecimal.setScale(2, 4));
            e();
            this.f24337c = 0;
            return jSONArray;
        } catch (Throwable th) {
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(new BigDecimal(this.d[0]).setScale(2, 4));
            jSONArray2.put(new BigDecimal(this.d[1]).setScale(2, 4));
            jSONArray2.put(new BigDecimal(this.d[2]).setScale(2, 4));
            e();
            this.f24337c = 0;
            throw th;
        }
    }

    public final synchronized void f() {
        JSONArray jSONArrayC = c();
        if (jSONArrayC == null) {
            return;
        }
        this.e.add(jSONArrayC);
        try {
            int size = this.e.size();
            if (size > 100) {
                ArrayList arrayList = new ArrayList(this.e.subList(size - 50, size));
                this.e.clear();
                this.e = arrayList;
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        this.d = sensorEvent.values;
        this.f24337c = 1;
    }
}
