package com.baidu.mapapi.map;

/* JADX INFO: loaded from: classes.dex */
public enum CollisionBehavior {
    NOT_COLLIDE(0),
    ALWAYS_SHOW(1),
    HIDE_BY_PRIORITY(2),
    COLLIDE_WITH_INNER(4),
    COLLIDE_WITH_BASEPOI(8),
    COLLIDE_INNER_AND_BASEPOI(12);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4683b;

    CollisionBehavior(int i) {
        this.f4683b = i;
    }

    public int getNumber() {
        return this.f4683b;
    }
}
