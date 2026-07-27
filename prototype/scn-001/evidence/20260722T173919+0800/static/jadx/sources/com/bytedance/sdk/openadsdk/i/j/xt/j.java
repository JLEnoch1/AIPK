package com.bytedance.sdk.openadsdk.i.j.xt;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.downloadnew.core.ExitInstallListener;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class j implements Function<SparseArray<Object>, Object> {
    private final ExitInstallListener j;

    public j(ExitInstallListener exitInstallListener) {
        this.j = exitInstallListener;
    }

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.j != null && xy4.j(sparseArray).k().intValue(-99999987) == 223101) {
            this.j.onExitInstall();
        }
        return null;
    }
}
