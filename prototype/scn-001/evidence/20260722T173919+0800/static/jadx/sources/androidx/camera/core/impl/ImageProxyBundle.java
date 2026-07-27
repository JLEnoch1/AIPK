package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.camera.core.ImageProxy;
import defpackage.gv1;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface ImageProxyBundle {
    @NonNull
    List<Integer> getCaptureIds();

    @NonNull
    gv1<ImageProxy> getImageProxy(int i);
}
