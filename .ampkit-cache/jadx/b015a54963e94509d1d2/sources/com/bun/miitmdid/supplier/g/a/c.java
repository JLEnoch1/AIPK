package com.bun.miitmdid.supplier.g.a;

import android.database.ContentObserver;

/* JADX INFO: loaded from: classes2.dex */
public class c extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f7979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f7981c;

    public c(b bVar, int i, String str) {
        super(null);
        this.f7981c = bVar;
        this.f7980b = i;
        this.f7979a = str;
    }

    @Override // android.database.ContentObserver
    public native void onChange(boolean z);
}
