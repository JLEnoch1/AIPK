package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* JADX INFO: loaded from: classes3.dex */
final class l implements DynamiteModule.a.InterfaceC0447a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10615a;

    public l(int i, int i2) {
        this.f10615a = i;
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.a.InterfaceC0447a
    public final int a(Context context, String str, boolean z) {
        return 0;
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.a.InterfaceC0447a
    public final int b(Context context, String str) {
        return this.f10615a;
    }
}
