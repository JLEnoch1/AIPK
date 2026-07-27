package com.google.mlkit.vision.barcode.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_vision_barcode.zzcs;
import com.google.mlkit.vision.barcode.internal.f;
import defpackage.a10;
import defpackage.c10;
import defpackage.hb2;
import defpackage.qh0;
import defpackage.r00;
import defpackage.w00;
import defpackage.yq0;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class BarcodeRegistrar implements c10 {
    @Override // defpackage.c10
    @NonNull
    public final List a() {
        return zzcs.zzh(r00.a(f.class).b(qh0.g(hb2.class)).d(new a10() { // from class: yv5
            @Override // defpackage.a10
            public final Object a(w00 w00Var) {
                return new f((hb2) w00Var.get(hb2.class));
            }
        }).c(), r00.a(e.class).b(qh0.g(f.class)).b(qh0.g(yq0.class)).b(qh0.g(hb2.class)).d(new a10() { // from class: com.google.mlkit.vision.barcode.internal.c
            @Override // defpackage.a10
            public final Object a(w00 w00Var) {
                return new e((f) w00Var.get(f.class), (yq0) w00Var.get(yq0.class), (hb2) w00Var.get(hb2.class));
            }
        }).c());
    }
}
