package com.fluttercandies.photo_manager.core.entity;

/* JADX INFO: loaded from: classes3.dex */
public enum PermissionResult {
    NotDetermined(0),
    Denied(2),
    Authorized(3);

    private final int value;

    PermissionResult(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
