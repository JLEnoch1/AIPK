package com.bytedance.sdk.openadsdk.i.j.j;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.DownloadStatusController;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class up implements DownloadStatusController {
    private final Function<SparseArray<Object>, Object> j;

    public up(Function<SparseArray<Object>, Object> function) {
        this.j = function == null ? xy4.e : function;
    }

    @Override // com.bytedance.sdk.openadsdk.DownloadStatusController
    public void cancelDownload() {
        SparseArray sparseArray = new SparseArray(1);
        sparseArray.put(-99999987, 222102);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }

    @Override // com.bytedance.sdk.openadsdk.DownloadStatusController
    public void changeDownloadStatus() {
        SparseArray sparseArray = new SparseArray(1);
        sparseArray.put(-99999987, 222101);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }
}
