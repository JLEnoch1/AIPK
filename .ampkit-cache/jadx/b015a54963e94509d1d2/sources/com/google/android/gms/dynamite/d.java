package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* JADX INFO: loaded from: classes3.dex */
final class d implements DynamiteModule.a {
    d() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.a
    public final DynamiteModule.a.b a(Context context, String str, DynamiteModule.a.InterfaceC0447a interfaceC0447a) throws DynamiteModule.LoadingException {
        DynamiteModule.a.b bVar = new DynamiteModule.a.b();
        int iA = interfaceC0447a.a(context, str, true);
        bVar.f10612b = iA;
        if (iA != 0) {
            bVar.f10613c = 1;
        } else {
            int iB = interfaceC0447a.b(context, str);
            bVar.f10611a = iB;
            if (iB != 0) {
                bVar.f10613c = -1;
            }
        }
        return bVar;
    }
}
