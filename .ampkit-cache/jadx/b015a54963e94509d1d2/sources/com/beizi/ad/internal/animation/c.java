package com.beizi.ad.internal.animation;

import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.TranslateAnimation;

/* JADX INFO: loaded from: classes2.dex */
public class c implements f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float[] f6425c = {0.0f, 0.0f, 1.0f, 0.0f};
    private static final float[] d = {0.0f, 0.0f, -1.0f, 0.0f};
    private static final float[] e = {-1.0f, 0.0f, 0.0f, 0.0f};
    private static final float[] f = {1.0f, 0.0f, 0.0f, 0.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Animation f6426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Animation f6427b;

    /* JADX INFO: renamed from: com.beizi.ad.internal.animation.c$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6428a;

        static {
            int[] iArr = new int[g.values().length];
            f6428a = iArr;
            try {
                iArr[g.UP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6428a[g.DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6428a[g.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6428a[g.LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public c(long j, g gVar) {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        a(a(gVar), linearInterpolator, j);
        b(a(gVar), linearInterpolator, j);
    }

    private float[] a(g gVar) {
        int i = AnonymousClass1.f6428a[gVar.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? f6425c : f : e : d : f6425c;
    }

    private void b(float[] fArr, Interpolator interpolator, long j) {
        TranslateAnimation translateAnimation = new TranslateAnimation(2, 0.0f, 2, -1.0f, 2, 0.0f, 2, 0.0f);
        this.f6427b = translateAnimation;
        translateAnimation.setFillAfter(true);
        this.f6427b.setDuration(j);
        this.f6427b.setInterpolator(interpolator);
    }

    @Override // com.beizi.ad.internal.animation.f
    public Animation b() {
        return this.f6427b;
    }

    private void a(float[] fArr, Interpolator interpolator, long j) {
        TranslateAnimation translateAnimation = new TranslateAnimation(2, fArr[0], 2, fArr[1], 2, fArr[2], 2, fArr[3]);
        this.f6426a = translateAnimation;
        translateAnimation.setInterpolator(interpolator);
        this.f6426a.setFillAfter(true);
        this.f6426a.setDuration(j);
    }

    @Override // com.beizi.ad.internal.animation.f
    public Animation a() {
        return this.f6426a;
    }
}
