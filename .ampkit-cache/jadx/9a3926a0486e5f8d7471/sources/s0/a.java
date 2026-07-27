package s0;

import android.graphics.Color;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f13346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f13347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float[] f13348c = new float[3];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float[] f13349d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f13350e;

    public a(float f6, float f7, float[] fArr) {
        f(f6, f7, fArr);
    }

    public int a() {
        return this.f13350e;
    }

    public float[] b() {
        return this.f13348c;
    }

    public float[] c(float f6) {
        if (this.f13349d == null) {
            this.f13349d = (float[]) this.f13348c.clone();
        }
        float[] fArr = this.f13349d;
        float[] fArr2 = this.f13348c;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        fArr[2] = f6;
        return fArr;
    }

    public float d() {
        return this.f13346a;
    }

    public float e() {
        return this.f13347b;
    }

    public void f(float f6, float f7, float[] fArr) {
        this.f13346a = f6;
        this.f13347b = f7;
        float[] fArr2 = this.f13348c;
        fArr2[0] = fArr[0];
        fArr2[1] = fArr[1];
        fArr2[2] = fArr[2];
        this.f13350e = Color.HSVToColor(fArr2);
    }

    public double g(float f6, float f7) {
        double d6 = this.f13346a - f6;
        double d7 = this.f13347b - f7;
        return (d6 * d6) + (d7 * d7);
    }
}
