package com.baidu.mapapi.map;

/* JADX INFO: loaded from: classes.dex */
public enum ParticleEffectType {
    UnKnow(-1),
    Snow(0),
    RainStorm(4),
    Smog(5),
    SandStorm(7),
    Fireworks(8),
    Flower(14);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4799b;

    ParticleEffectType(int i) {
        this.f4799b = i;
    }

    public int getType() {
        return this.f4799b;
    }
}
