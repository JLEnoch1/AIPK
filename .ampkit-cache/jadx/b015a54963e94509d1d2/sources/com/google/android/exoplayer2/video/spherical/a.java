package com.google.android.exoplayer2.video.spherical;

import android.opengl.Matrix;
import com.google.android.exoplayer2.util.GlUtil;
import defpackage.sx3;

/* JADX INFO: loaded from: classes3.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f10221a = new float[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f10222b = new float[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final sx3<float[]> f10223c = new sx3<>();
    private boolean d;

    public static void a(float[] fArr, float[] fArr2) {
        GlUtil.j(fArr);
        float f = fArr2[10];
        float f2 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f * f) + (f2 * f2));
        float f3 = fArr2[10];
        fArr[0] = f3 / fSqrt;
        float f4 = fArr2[8];
        fArr[2] = f4 / fSqrt;
        fArr[8] = (-f4) / fSqrt;
        fArr[10] = f3 / fSqrt;
    }

    private static void b(float[] fArr, float[] fArr2) {
        float f = fArr2[0];
        float f2 = -fArr2[1];
        float f3 = -fArr2[2];
        float length = Matrix.length(f, f2, f3);
        if (length != 0.0f) {
            Matrix.setRotateM(fArr, 0, (float) Math.toDegrees(length), f / length, f2 / length, f3 / length);
        } else {
            GlUtil.j(fArr);
        }
    }

    public boolean c(float[] fArr, long j) {
        float[] fArrJ = this.f10223c.j(j);
        if (fArrJ == null) {
            return false;
        }
        b(this.f10222b, fArrJ);
        if (!this.d) {
            a(this.f10221a, this.f10222b);
            this.d = true;
        }
        Matrix.multiplyMM(fArr, 0, this.f10221a, 0, this.f10222b, 0);
        return true;
    }

    public void d() {
        this.f10223c.c();
        this.d = false;
    }

    public void e(long j, float[] fArr) {
        this.f10223c.a(j, fArr);
    }
}
