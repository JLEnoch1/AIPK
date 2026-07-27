package com.beizi.ad.internal.animation;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Interpolator;
import android.view.animation.TranslateAnimation;

/* JADX INFO: loaded from: classes2.dex */
public class e implements f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float[] f6433c = {0.0f, 0.0f, 0.0f, -1.0f};
    private static final float[] d = {0.0f, 0.0f, 0.0f, 1.0f};
    private static final float[] e = {0.0f, 1.0f, 0.0f, 0.0f};
    private static final float[] f = {0.0f, -1.0f, 0.0f, 0.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Animation f6434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Animation f6435b;

    /* JADX INFO: renamed from: com.beizi.ad.internal.animation.e$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6436a;

        static {
            int[] iArr = new int[g.values().length];
            f6436a = iArr;
            try {
                iArr[g.UP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6436a[g.DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6436a[g.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6436a[g.LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public e(long j, g gVar) {
        AccelerateInterpolator accelerateInterpolator = new AccelerateInterpolator();
        a(accelerateInterpolator, j);
        a(a(gVar), accelerateInterpolator, j);
    }

    private void a(Interpolator interpolator, long j) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        this.f6434a = alphaAnimation;
        alphaAnimation.setDuration(j);
        this.f6434a.setInterpolator(interpolator);
    }

    @Override // com.beizi.ad.internal.animation.f
    public Animation b() {
        return this.f6435b;
    }

    private void a(float[] fArr, Interpolator interpolator, long j) {
        TranslateAnimation translateAnimation = new TranslateAnimation(2, fArr[0], 2, fArr[1], 2, fArr[2], 2, fArr[3]);
        translateAnimation.setInterpolator(interpolator);
        translateAnimation.setDuration(j);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(j);
        alphaAnimation.setInterpolator(interpolator);
        AnimationSet animationSet = new AnimationSet(false);
        animationSet.addAnimation(translateAnimation);
        animationSet.addAnimation(alphaAnimation);
        this.f6435b = animationSet;
    }

    private float[] a(g gVar) {
        int i = AnonymousClass1.f6436a[gVar.ordinal()];
        if (i == 1) {
            return f6433c;
        }
        if (i == 2) {
            return d;
        }
        if (i == 3) {
            return e;
        }
        if (i != 4) {
            return f6433c;
        }
        return f;
    }

    @Override // com.beizi.ad.internal.animation.f
    public Animation a() {
        return this.f6434a;
    }
}
