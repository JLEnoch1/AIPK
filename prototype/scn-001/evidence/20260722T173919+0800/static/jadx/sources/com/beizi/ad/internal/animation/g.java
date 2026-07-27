package com.beizi.ad.internal.animation;

/* JADX INFO: loaded from: classes2.dex */
public enum g {
    UP,
    DOWN,
    RIGHT,
    LEFT;

    public static g a(int i) {
        for (g gVar : values()) {
            if (gVar.ordinal() == i) {
                return gVar;
            }
        }
        return UP;
    }
}
