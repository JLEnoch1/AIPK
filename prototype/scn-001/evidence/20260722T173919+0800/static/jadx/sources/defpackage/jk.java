package defpackage;

import androidx.annotation.NonNull;
import com.google.mlkit.vision.barcode.BarcodeScanner;
import com.google.mlkit.vision.barcode.internal.e;

/* JADX INFO: loaded from: classes4.dex */
public class jk {
    @NonNull
    public static BarcodeScanner a(@NonNull ik ikVar) {
        mz2.l(ikVar, "You must provide a valid BarcodeScannerOptions.");
        return ((e) hb2.c().a(e.class)).a(ikVar);
    }
}
