package com.baidu.mapapi.map;

/* JADX INFO: loaded from: classes.dex */
public class HeatMapAnimation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AnimationType f4708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f4709c;

    public enum AnimationType {
        Linear,
        InQuad,
        OutQuad,
        InOutQuad,
        OutInQuad,
        InCubic,
        OutCubic,
        InOutCubic,
        OutInCubic,
        InQuart,
        OutQuart,
        InOutQuart,
        OutInQuart,
        InQuint,
        OutQuint,
        InOutQuint,
        OutInQuint,
        InSine,
        OutSine,
        InOutSine,
        OutInSine,
        InExpo,
        OutExpo,
        InOutExpo,
        OutInExpo,
        InCirc,
        OutCirc,
        InOutCirc,
        OutInCirc,
        InElastic,
        OutElastic,
        InOutElastic,
        OutInElastic,
        InBack,
        OutBack,
        InOutBack,
        OutInBack,
        InBounce,
        OutBounce,
        InOutBounce,
        OutInBounce,
        InCurve,
        OutCurve,
        SineCurve,
        CosineCurve
    }

    public HeatMapAnimation(boolean z, int i, AnimationType animationType) {
        this.f4707a = 100;
        this.f4708b = AnimationType.Linear;
        if (i >= 0) {
            this.f4707a = i;
        }
        this.f4708b = animationType;
        this.f4709c = z;
    }

    public int getAnimationType() {
        return this.f4708b.ordinal();
    }

    public int getDuration() {
        return this.f4707a;
    }

    public boolean getIsAnimation() {
        return this.f4709c;
    }

    public void setAnimation(boolean z) {
        this.f4709c = z;
    }

    public void setAnimationType(AnimationType animationType) {
        this.f4708b = animationType;
    }

    public void setDuration(int i) {
        this.f4707a = i;
    }
}
