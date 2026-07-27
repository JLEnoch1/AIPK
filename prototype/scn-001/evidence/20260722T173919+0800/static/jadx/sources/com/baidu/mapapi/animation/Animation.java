package com.baidu.mapapi.animation;

import android.view.animation.Interpolator;
import com.baidu.mapsdkplatform.comapi.animation.BDAnimation;
import com.baidu.platform.comapi.bmsdk.animation.BmAnimation;

/* JADX INFO: loaded from: classes.dex */
public abstract class Animation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    RepeatMode f4582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f4583b;
    public BDAnimation bdAnimation;
    public BmAnimation bmAnimation;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f4584c;

    public interface AnimationListener {
        void onAnimationCancel();

        void onAnimationEnd();

        void onAnimationRepeat();

        void onAnimationStart();
    }

    public enum RepeatMode {
        RESTART,
        REVERSE
    }

    protected Animation() {
    }

    public abstract void cancel();

    public long getDuration() {
        return this.f4584c;
    }

    public int getRepeatCount() {
        return this.f4583b;
    }

    public RepeatMode getRepeatMode() {
        return this.f4582a;
    }

    public abstract void setAnimationListener(AnimationListener animationListener);

    public abstract void setDuration(long j);

    public abstract void setInterpolator(Interpolator interpolator);
}
