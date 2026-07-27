package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* JADX INFO: loaded from: classes3.dex */
final class c implements DynamiteModule.a.InterfaceC0447a {
    c() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.a.InterfaceC0447a
    public final int a(Context context, String str, boolean z) throws DynamiteModule.LoadingException {
        return DynamiteModule.e(context, str, z);
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.a.InterfaceC0447a
    public final int b(Context context, String str) {
        return DynamiteModule.a(context, str);
    }
}
