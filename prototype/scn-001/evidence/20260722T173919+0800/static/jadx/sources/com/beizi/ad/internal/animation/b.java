package com.beizi.ad.internal.animation;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes2.dex */
public class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Animation f6423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Animation f6424b;

    public b(long j) {
        AccelerateInterpolator accelerateInterpolator = new AccelerateInterpolator();
        a(accelerateInterpolator, j);
        b(accelerateInterpolator, j);
    }

    private void a(Interpolator interpolator, long j) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        this.f6423a = alphaAnimation;
        alphaAnimation.setDuration(j);
        this.f6423a.setInterpolator(interpolator);
    }

    private void b(Interpolator interpolator, long j) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        this.f6424b = alphaAnimation;
        alphaAnimation.setDuration(j);
        this.f6424b.setInterpolator(interpolator);
    }

    @Override // com.beizi.ad.internal.animation.f
    public Animation a() {
        return this.f6423a;
    }

    @Override // com.beizi.ad.internal.animation.f
    public Animation b() {
        return this.f6424b;
    }
}
