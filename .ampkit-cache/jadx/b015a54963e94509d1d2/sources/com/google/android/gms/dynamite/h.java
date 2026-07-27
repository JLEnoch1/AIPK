package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* JADX INFO: loaded from: classes3.dex */
final class h implements DynamiteModule.a {
    h() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.a
    public final DynamiteModule.a.b a(Context context, String str, DynamiteModule.a.InterfaceC0447a interfaceC0447a) throws DynamiteModule.LoadingException {
        int iA;
        DynamiteModule.a.b bVar = new DynamiteModule.a.b();
        int iB = interfaceC0447a.b(context, str);
        bVar.f10611a = iB;
        int i = 1;
        int i2 = 0;
        if (iB != 0) {
            iA = interfaceC0447a.a(context, str, false);
            bVar.f10612b = iA;
        } else {
            iA = interfaceC0447a.a(context, str, true);
            bVar.f10612b = iA;
        }
        int i3 = bVar.f10611a;
        if (i3 == 0) {
            if (iA == 0) {
                i = 0;
            }
            bVar.f10613c = i;
            return bVar;
        }
        i2 = i3;
        if (i2 >= iA) {
            i = -1;
        }
        bVar.f10613c = i;
        return bVar;
    }
}
