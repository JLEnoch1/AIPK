package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.jz5;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class d2 extends h2 {
    d2() {
        super(null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.h2
    public final void a() {
        if (!j()) {
            for (int i = 0; i < c(); i++) {
                ((jz5) ((e2) g(i)).a()).G();
            }
            Iterator it = d().iterator();
            while (it.hasNext()) {
                ((jz5) ((Map.Entry) it.next()).getKey()).G();
            }
        }
        super.a();
    }
}
