package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class f implements SensorEventListener {
    private static v ry;
    private volatile long ae;
    private Sensor av;
    private Sensor az;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f8099c;
    private float cw;
    private Context ff;
    private Sensor i;
    private boolean k;
    private int mi;
    private float n;
    private tj qv;
    private float r;
    private float rh;
    private float s;
    private float up;
    private float w;
    private JSONObject wq;
    private Sensor ws;
    private int x;
    private cw xq;
    private volatile long xt;
    private final long j = 2000;
    private boolean m = false;
    private float tl = 13.0f;
    private float g = 50.0f;
    private int oq = 0;
    private j vl = null;
    private xt jy = null;
    private final long kt = 500;
    private volatile long tj = 0;
    private volatile boolean f = false;
    private volatile boolean v = false;
    private final float ch = 1.0E-9f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float[] f8097a = new float[3];
    private long l = 0;
    private float p = 0.0f;
    private float h = 4.0f;
    private float la = 0.0f;
    private float[] gq = new float[3];
    private final float rn = 0.0f;
    private boolean uf = false;
    private boolean ed = false;
    private boolean gx = false;
    private boolean nd = false;
    private int ol = 0;
    private int hh = 0;
    private int z = 0;
    private int hl = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8098b = 0;
    private int e = 0;
    private boolean q = false;
    private int qb = 0;
    private int ya = 0;
    private float sm = 0.0f;

    public interface cw {
        void j();
    }

    public interface j {
        void j(int i);
    }

    public interface xt {
        void j(float f, float f2, float f3);
    }

    public f(Context context, int i, boolean z) {
        this.qv = null;
        this.k = z;
        this.x = i;
        if (context == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        this.ff = applicationContext;
        if (applicationContext == null) {
            return;
        }
        vl.j("xgc_cus", "cus:" + z);
        if (z) {
            this.qv = tj.j(this.ff);
        }
    }

    private void ae() {
        this.ol = 0;
        this.hh = 0;
        this.z = 0;
    }

    private boolean cw() {
        int i;
        tj tjVar = this.qv;
        boolean zJ = false;
        if (tjVar == null) {
            return false;
        }
        try {
            if (this.mi == 0) {
                if (this.az == null) {
                    this.az = tjVar.j(15);
                }
                this.m = false;
                zJ = this.qv.j(this, this.az, 1);
            }
            int i2 = this.mi;
            if (i2 == 3 || i2 == 2 || i2 == 4 || i2 == 7) {
                if (this.av == null) {
                    this.av = this.qv.j(4);
                }
                float f = this.h;
                if (f != 0.0f && ((i = this.mi) == 2 || i == 4)) {
                    this.sm = (float) Math.pow(f, 2.0d);
                    if (this.i == null) {
                        this.i = this.qv.j(10);
                    }
                    this.qv.j(this, this.i, 1);
                }
                zJ = this.qv.j(this, this.av, 1);
            }
            ae();
        } catch (Throwable unused) {
        }
        return zJ;
    }

    private void g() {
        this.vl.j(getType());
        this.xt = System.currentTimeMillis();
    }

    private int getType() {
        return this.x == 2 ? 2 : 1;
    }

    private float j(double d) {
        if (d <= 0.0d || d > 180.0d) {
            d = 50.0d;
        }
        return (float) d;
    }

    private boolean j(float f, float f2) {
        return f2 > 0.0f && f > f2;
    }

    private boolean j(int i, int i2) {
        return (i | i2) == 3;
    }

    private boolean j(int i, int i2, int i3) {
        return i2 == 3 && (i | i3) == 3;
    }

    private int m(float f) {
        return f < 0.0f ? 1 : 2;
    }

    private void m() {
        this.tj = 0L;
        this.f = false;
        this.v = false;
        this.ol = 0;
        this.hh = 0;
        this.z = 0;
        this.hl = 0;
        this.f8098b = 0;
        this.e = 0;
    }

    private void oq() {
        this.vl.j(getType());
        this.xt = System.currentTimeMillis();
        this.tj = 0L;
        this.v = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean r() {
        if (this.qv == null || this.q) {
            return false;
        }
        int i = this.x;
        if (i == 1) {
            return xt();
        }
        if (i == 2) {
            return cw();
        }
        return false;
    }

    private boolean tl() {
        return this.w > this.tl;
    }

    private void up() {
        tj tjVar = this.qv;
        if (tjVar == null) {
            return;
        }
        tjVar.j(this);
    }

    private boolean xt() {
        tj tjVar = this.qv;
        if (tjVar == null) {
            return false;
        }
        try {
            if (this.oq == 4) {
                return cw();
            }
            if (this.ws == null) {
                this.ws = tjVar.j(1);
            }
            boolean zJ = this.qv.j(this, this.ws, 3);
            m();
            return zJ;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        cw cwVar = this.xq;
        if (cwVar != null) {
            cwVar.j();
        }
        int type = sensorEvent.sensor.getType();
        float[] fArr = sensorEvent.values;
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[1]);
        float fAbs3 = Math.abs(fArr[2]);
        if (type == 1) {
            if (this.vl == null || System.currentTimeMillis() - this.xt <= 2000) {
                return;
            }
            int i = this.oq;
            if (i == 1) {
                double dSqrt = Math.sqrt(Math.pow(fAbs, 2.0d) + Math.pow(fAbs2, 2.0d) + Math.pow(fAbs3, 2.0d));
                j(dSqrt > ((double) this.tl), dSqrt);
                return;
            } else if (i == 2) {
                xt(Math.sqrt((Math.pow((double) fAbs, 2.0d) + Math.pow((double) fAbs2, 2.0d)) + Math.pow((double) fAbs3, 2.0d)) > ((double) this.tl), sensorEvent);
                return;
            } else if (i == 3) {
                j(Math.sqrt((Math.pow((double) fAbs, 2.0d) + Math.pow((double) fAbs2, 2.0d)) + Math.pow((double) fAbs3, 2.0d)) > ((double) this.tl), sensorEvent);
                return;
            } else {
                double dJ = j(fAbs, fAbs2, fAbs3);
                j(dJ > ((double) this.tl), dJ);
                return;
            }
        }
        if (type == 4) {
            int i2 = this.mi;
            if (i2 == 3) {
                xt(sensorEvent);
                return;
            } else {
                if (i2 == 2 || i2 == 4 || i2 == 7) {
                    j(sensorEvent);
                    return;
                }
                return;
            }
        }
        if (type == 10) {
            float[] fArr2 = sensorEvent.values;
            this.la = (float) (Math.pow(fArr2[0], 2.0d) + Math.pow(fArr2[1], 2.0d) + Math.pow(fArr2[2], 2.0d));
            return;
        }
        if (type != 15) {
            return;
        }
        float fAbs4 = Math.abs(fArr[0]);
        float fAbs5 = Math.abs(fArr[1]);
        float fAbs6 = Math.abs(fArr[2]);
        xt xtVar = this.jy;
        if (xtVar != null) {
            xtVar.j(fArr[0], fArr[1], fArr[2]);
        }
        if (fAbs4 == 0.0f && fAbs5 == 0.0f && fAbs6 == 0.0f) {
            return;
        }
        if (!this.m) {
            this.m = true;
            this.cw = fAbs4;
            this.r = fAbs5;
            this.up = fAbs6;
            return;
        }
        float fAbs7 = Math.abs(fAbs4 - this.cw) * 180.0f;
        float fAbs8 = Math.abs(fAbs5 - this.r) * 180.0f;
        float fAbs9 = Math.abs(fAbs6 - this.up) * 180.0f;
        if (!this.uf) {
            float f = this.g;
            if ((fAbs7 > f || fAbs8 > f || fAbs9 > f) && this.vl != null && System.currentTimeMillis() - this.ae > 2000) {
                this.vl.j(getType());
                this.ae = System.currentTimeMillis();
                this.m = false;
                return;
            }
            return;
        }
        boolean z = this.ed && fAbs7 > this.f8099c;
        boolean z2 = this.gx && fAbs8 > this.n;
        boolean z3 = this.nd && fAbs9 > this.rh;
        if ((z || z2 || z3) && this.vl != null && System.currentTimeMillis() - this.ae > 2000) {
            this.vl.j(getType());
            this.ae = System.currentTimeMillis();
            this.m = false;
        }
    }

    public void j(boolean z) {
        Context context;
        StringBuilder sb = new StringBuilder("cus:");
        sb.append(z);
        sb.append(" m:");
        sb.append(this.k);
        sb.append(" equ:");
        sb.append(this.qv != null);
        vl.j("xgcc", sb.toString());
        if (z) {
            if (this.k || this.qv != null || (context = this.ff) == null) {
                return;
            }
            this.qv = tj.j(context);
            return;
        }
        tj tjVar = this.qv;
        if (tjVar != null) {
            tjVar.j(this);
            this.qv = null;
        }
    }

    public void up(int i) {
        this.oq = i;
    }

    private void ae(float f) {
        if (!j(this.mi == 7, f) || System.currentTimeMillis() - this.ae <= 2000) {
            return;
        }
        xt(false);
        this.vl.j(getType());
        this.ae = System.currentTimeMillis();
    }

    private void up(float f) {
        if (System.currentTimeMillis() - this.tj >= 500) {
            this.f = false;
            oq();
        } else if (f >= this.w) {
            this.f = true;
            oq();
        }
    }

    public void r(int i) {
        this.q = true;
        xt(i);
    }

    private void r(float f) {
        if (!j(this.mi == 4, f) || System.currentTimeMillis() - this.ae <= 2000) {
            return;
        }
        this.vl.j(getType());
        this.ae = System.currentTimeMillis();
    }

    public void j(j jVar) {
        this.vl = jVar;
    }

    public void xt(int i) {
        up();
        v vVar = ry;
        if (vVar != null) {
            vVar.j(i, hashCode());
        }
    }

    public void j(xt xtVar) {
        this.jy = xtVar;
    }

    public static void j(v vVar) {
        ry = vVar;
    }

    public void m(int i) {
        tj tjVar = this.qv;
        if (tjVar == null) {
            return;
        }
        if (i == 3 || i == 2 || i == 4 || i == 7) {
            if (this.av == null && tjVar != null) {
                this.av = tjVar.j(4);
            }
            if (this.av != null) {
                this.mi = i;
                return;
            }
        }
        this.mi = 0;
    }

    private void xt(SensorEvent sensorEvent) {
        boolean z;
        float f = this.s;
        if (f != 0.0f) {
            float f2 = (sensorEvent.timestamp - f) * 1.0E-9f;
            float[] fArr = this.f8097a;
            float f3 = fArr[0];
            float[] fArr2 = sensorEvent.values;
            float f4 = f3 + (fArr2[0] * f2);
            fArr[0] = f4;
            fArr[1] = fArr[1] + (fArr2[1] * f2);
            fArr[2] = fArr[2] + (fArr2[2] * f2);
            float fAbs = Math.abs((float) Math.toDegrees(f4));
            float fAbs2 = Math.abs((float) Math.toDegrees(this.f8097a[1]));
            float fAbs3 = Math.abs((float) Math.toDegrees(this.f8097a[2]));
            if (this.uf) {
                boolean z2 = this.ed && j(fAbs, this.f8099c);
                boolean z3 = this.gx && j(fAbs2, this.n);
                boolean z4 = this.nd && j(fAbs3, this.rh);
                if (z2 || z3 || z4) {
                    float[] fArr3 = this.f8097a;
                    fArr3[0] = 0.0f;
                    fArr3[1] = 0.0f;
                    fArr3[2] = 0.0f;
                    z = true;
                }
                z = false;
            } else {
                if (j(fAbs, this.g) || j(fAbs2, this.g) || j(fAbs3, this.g)) {
                    float[] fArr4 = this.f8097a;
                    fArr4[0] = 0.0f;
                    fArr4[1] = 0.0f;
                    fArr4[2] = 0.0f;
                    z = true;
                }
                z = false;
            }
            if (z && System.currentTimeMillis() - this.ae > 2000) {
                this.vl.j(getType());
                this.ae = System.currentTimeMillis();
            }
            xt xtVar = this.jy;
            if (xtVar != null) {
                float[] fArr5 = this.f8097a;
                xtVar.j(fArr5[0], fArr5[1], fArr5[2]);
            }
        }
        this.s = sensorEvent.timestamp;
    }

    public boolean j(int i) {
        v vVar;
        if (i > 0 && (vVar = ry) != null && !vVar.j(i)) {
            ry.j(i, hashCode(), new Runnable() { // from class: com.bytedance.sdk.component.utils.f.1
                @Override // java.lang.Runnable
                public void run() {
                    f.this.r();
                }
            });
            return true;
        }
        return r();
    }

    private void j(SensorEvent sensorEvent) {
        if (this.l != 0) {
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            float f4 = (sensorEvent.timestamp - r0) * 1.0E-9f;
            float f5 = this.p;
            if (f5 != 0.0f) {
                if (xt(f5, f) && xt(this.p, f2) && xt(this.p, f3)) {
                    j(f, f2, f3, f4);
                } else {
                    xt(true);
                }
            } else {
                float f6 = this.sm;
                if (f6 != 0.0f && this.la >= f6) {
                    xt(true);
                } else {
                    j(f, f2, f3, f4);
                }
            }
            if (this.mi == 7) {
                ae(this.g);
            } else {
                r(this.g);
            }
            xt xtVar = this.jy;
            if (xtVar != null) {
                float[] fArr2 = this.gq;
                xtVar.j(fArr2[0], fArr2[1], fArr2[2]);
            }
        }
        this.l = sensorEvent.timestamp;
    }

    public void cw(int i) {
        this.q = false;
        j(i);
    }

    public void cw(JSONObject jSONObject) {
        if (this.x != 1) {
            return;
        }
        if (jSONObject == null) {
            this.qb = 0;
            this.ya = 0;
        } else {
            this.qb = jSONObject.optInt("double_direct_conf", 0);
            this.ya = jSONObject.optInt("double_direct_match", 0);
        }
    }

    public void cw(float f) {
        this.w = f;
    }

    private boolean j(boolean z, float f) {
        float fAbs = Math.abs((float) Math.toDegrees(this.gq[0]));
        float fAbs2 = Math.abs((float) Math.toDegrees(this.gq[1]));
        float fAbs3 = Math.abs((float) Math.toDegrees(this.gq[2]));
        if (this.uf) {
            boolean z2 = this.ed && j(fAbs, this.f8099c);
            boolean z3 = this.gx && j(fAbs2, this.n);
            boolean z4 = this.nd && j(fAbs3, this.rh);
            if (z2 || z3 || z4) {
                return j(z, z2, z3, z4);
            }
            return false;
        }
        boolean zJ = j(fAbs, f);
        boolean zJ2 = j(fAbs2, f);
        boolean zJ3 = j(fAbs3, f);
        if (zJ || zJ2 || zJ3) {
            return j(z, zJ, zJ2, zJ3);
        }
        return false;
    }

    private boolean xt(float f, float f2) {
        return Math.abs(f2) < f;
    }

    private void xt(boolean z) {
        float[] fArr = this.gq;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
    }

    public void xt(float f) {
        this.g = f;
    }

    public void xt(JSONObject jSONObject) {
        if (this.x != 2) {
            return;
        }
        if (jSONObject == null) {
            this.ya = 0;
        } else {
            this.ya = jSONObject.optInt("double_direct_match", 0);
        }
    }

    private void xt(boolean z, SensorEvent sensorEvent) {
        if (z) {
            float[] fArr = sensorEvent.values;
            int iJ = j(fArr[0], this.ol);
            int iJ2 = j(fArr[1], this.hh);
            int iJ3 = j(fArr[2], this.z);
            if (xt(iJ, iJ2, iJ3, true)) {
                j(iJ, iJ2, iJ3, true);
                g();
            } else if (this.ya == 1) {
                this.ol = iJ;
                this.hh = iJ2;
                this.z = iJ3;
            } else {
                this.ol = iJ | this.ol;
                this.hh |= iJ2;
                this.z = iJ3 | this.z;
            }
        }
    }

    private void j(float f, float f2, float f3, float f4) {
        float[] fArr = this.gq;
        fArr[0] = fArr[0] + (f * f4);
        fArr[1] = fArr[1] + (f2 * f4);
        fArr[2] = fArr[2] + (f3 * f4);
    }

    public void j(float f) {
        this.tl = f;
    }

    public void j(cw cwVar) {
        this.xq = cwVar;
    }

    public void j(JSONObject jSONObject) {
        if (this.x != 2) {
            return;
        }
        this.wq = jSONObject;
        if (jSONObject == null) {
            this.ed = false;
            this.gx = false;
            this.nd = false;
        } else {
            this.ed = jSONObject.has("x_threshold");
            this.f8099c = j(this.wq.optDouble("x_threshold", 50.0d));
            this.gx = this.wq.has("y_threshold");
            this.n = j(this.wq.optDouble("y_threshold", 50.0d));
            this.nd = this.wq.has("z_threshold");
            this.rh = j(this.wq.optDouble("z_threshold", 50.0d));
        }
        this.uf = this.ed || this.gx || this.nd;
    }

    private boolean xt(int i, int i2, int i3, boolean z) {
        boolean zJ;
        boolean zJ2;
        boolean zJ3;
        boolean zJ4;
        int i4 = this.qb;
        if (i4 == 1) {
            int i5 = this.z;
            zJ = z ? j(i3, i5) : j(i3, i5, this.e);
        } else if (i4 == 2) {
            int i6 = this.hh;
            zJ = z ? j(i2, i6) : j(i2, i6, this.f8098b);
        } else {
            if (i4 != 4) {
                if (i4 != 7) {
                    if (z) {
                        zJ2 = j(i, this.ol);
                        zJ3 = j(i2, this.hh);
                        zJ4 = j(i3, this.z);
                    } else {
                        zJ2 = j(i, this.ol, this.hl);
                        zJ3 = j(i2, this.hh, this.f8098b);
                        zJ4 = j(i3, this.z, this.e);
                    }
                    if (zJ2 || zJ3 || zJ4) {
                        return true;
                    }
                } else if (z) {
                    if (j(i, this.ol) && j(i2, this.hh) && j(i3, this.z)) {
                        return true;
                    }
                } else if (j(i, this.ol, this.hl) && j(i2, this.hh, this.f8098b) && j(i3, this.z, this.e)) {
                    return true;
                }
                return false;
            }
            int i7 = this.ol;
            zJ = z ? j(i, i7) : j(i, i7, this.hl);
        }
        return zJ;
    }

    public boolean j() {
        return this.f;
    }

    private float j(float f, float f2, float f3) {
        return Math.max(Math.max(f2, f), f3);
    }

    private void j(boolean z, double d) {
        if (!tl() && z) {
            g();
            return;
        }
        if (z) {
            this.tj = System.currentTimeMillis();
            this.v = true;
            up((float) d);
        } else {
            if (!this.v || System.currentTimeMillis() - this.tj < 500) {
                return;
            }
            this.f = false;
            oq();
        }
    }

    private void j(boolean z, SensorEvent sensorEvent) {
        if (z) {
            float[] fArr = sensorEvent.values;
            int iJ = j(fArr[0], this.ol);
            int iJ2 = j(fArr[1], this.hh);
            int iJ3 = j(fArr[2], this.z);
            if (xt(iJ, iJ2, iJ3, false)) {
                j(iJ, iJ2, iJ3, true);
                g();
                return;
            }
            this.ol |= iJ;
            if (iJ <= 0) {
                iJ = this.hl;
            }
            this.hl = iJ;
            this.hh |= iJ2;
            if (iJ2 <= 0) {
                iJ2 = this.f8098b;
            }
            this.f8098b = iJ2;
            this.z |= iJ3;
            if (iJ3 <= 0) {
                iJ3 = this.e;
            }
            this.e = iJ3;
        }
    }

    private boolean j(boolean z, boolean z2, boolean z3, boolean z4) {
        if (!z) {
            xt(false);
            return true;
        }
        int iM = z2 ? m(this.gq[0]) : 0;
        int iM2 = z3 ? m(this.gq[1]) : 0;
        int iM3 = z4 ? m(this.gq[2]) : 0;
        if (this.mi != 7) {
            xt(false);
        }
        if (!j(iM, this.ol) && !j(iM2, this.hh) && !j(iM3, this.z)) {
            if (this.ya != 1) {
                j(iM, iM2, iM3, false);
            } else if (z2 || z3 || z4) {
                this.ol = iM;
                this.hh = iM2;
                this.z = iM3;
            }
            return false;
        }
        j(iM, iM2, iM3, true);
        return true;
    }

    private void j(int i, int i2, int i3, boolean z) {
        if (z) {
            this.ol = 0;
            this.hh = 0;
            this.z = 0;
            this.hl = 0;
            this.f8098b = 0;
            this.e = 0;
            return;
        }
        if (i == 0) {
            i = this.ol;
        }
        this.ol = i;
        if (i2 == 0) {
            i2 = this.hh;
        }
        this.hh = i2;
        if (i3 == 0) {
            i3 = this.z;
        }
        this.z = i3;
    }

    private int j(float f, int i) {
        if (f != 0.0f) {
            return m(f);
        }
        if (i == 0) {
            return 0;
        }
        return i == 2 ? 1 : 2;
    }
}
