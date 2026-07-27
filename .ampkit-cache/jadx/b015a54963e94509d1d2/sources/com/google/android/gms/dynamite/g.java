package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* JADX INFO: loaded from: classes3.dex */
final class g implements DynamiteModule.a {
    g() {
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b A[PHI: r4
      0x001b: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:3:0x0014, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.dynamite.DynamiteModule.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final DynamiteModule.a.b a(Context context, String str, DynamiteModule.a.InterfaceC0447a interfaceC0447a) throws DynamiteModule.LoadingException {
        DynamiteModule.a.b bVar = new DynamiteModule.a.b();
        bVar.f10611a = interfaceC0447a.b(context, str);
        int i = 1;
        int iA = interfaceC0447a.a(context, str, true);
        bVar.f10612b = iA;
        int i2 = bVar.f10611a;
        if (i2 == 0) {
            i2 = 0;
            if (iA == 0) {
                i = 0;
            } else if (i2 >= iA) {
                i = -1;
            }
        }
        bVar.f10613c = i;
        return bVar;
    }
}
