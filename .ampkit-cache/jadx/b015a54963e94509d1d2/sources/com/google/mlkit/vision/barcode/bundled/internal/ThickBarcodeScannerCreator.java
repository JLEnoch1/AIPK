package com.google.mlkit.vision.barcode.bundled.internal;

import android.content.Context;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzba;
import defpackage.cv5;
import defpackage.gv5;
import defpackage.ml2;
import defpackage.wf1;

/* JADX INFO: loaded from: classes4.dex */
@DynamiteApi
public class ThickBarcodeScannerCreator extends gv5 {
    @Override // defpackage.iv5
    public cv5 newBarcodeScanner(wf1 wf1Var, zzba zzbaVar) {
        return new a((Context) ml2.c(wf1Var), zzbaVar);
    }
}
