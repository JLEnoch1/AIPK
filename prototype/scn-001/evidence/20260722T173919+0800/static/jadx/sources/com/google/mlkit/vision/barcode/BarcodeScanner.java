package com.google.mlkit.vision.barcode;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.google.mlkit.vision.interfaces.Detector;
import defpackage.Task1;
import defpackage.bk;
import defpackage.jo2;
import defpackage.kl1;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface BarcodeScanner extends Detector<List<bk>>, jo2 {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    void close();

    @NonNull
    Task1<List<bk>> j(@NonNull kl1 kl1Var);
}
