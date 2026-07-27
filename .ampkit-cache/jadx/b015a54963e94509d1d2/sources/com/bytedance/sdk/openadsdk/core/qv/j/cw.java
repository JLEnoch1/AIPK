package com.bytedance.sdk.openadsdk.core.qv.j;

import android.text.TextUtils;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.core.h;
import defpackage.dz4;
import defpackage.eg5;
import defpackage.ji5;
import defpackage.o95;
import defpackage.w95;
import java.util.function.Function;
import java.util.function.LongSupplier;

/* JADX INFO: loaded from: classes3.dex */
public abstract class cw extends com.bytedance.sdk.openadsdk.core.wq.r implements eg5, LongSupplier {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.bytedance.sdk.openadsdk.core.wq.r
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (pluginValueSet == null) {
            return null;
        }
        if (!com.bytedance.sdk.openadsdk.i.cw.r.j(h.xt)) {
            pluginValueSet = o95.i((SparseArray) pluginValueSet.objectValue(-99999979, SparseArray.class)).k();
        }
        switch (i) {
            case 223600:
                j();
                return null;
            case 223601:
                if (pluginValueSet != null) {
                    PluginValueSet pluginValueSetK = o95.i((SparseArray) pluginValueSet.objectValue(-999902, SparseArray.class)).k();
                    onDownloadStart((Function<SparseArray<Object>, Object>) pluginValueSetK.objectValue(223201, Function.class), (Function<SparseArray<Object>, Object>) pluginValueSetK.objectValue(223203, Function.class));
                }
                return null;
            case 223602:
                if (pluginValueSet != null) {
                    PluginValueSet pluginValueSetK2 = o95.i((SparseArray) pluginValueSet.objectValue(-999902, SparseArray.class)).k();
                    onDownloadActive((Function<SparseArray<Object>, Object>) pluginValueSetK2.objectValue(223607, Function.class), ((Integer) pluginValueSetK2.objectValue(223608, Integer.class)).intValue());
                }
                return null;
            case 223603:
                if (pluginValueSet != null) {
                    PluginValueSet pluginValueSetK3 = o95.i((SparseArray) pluginValueSet.objectValue(-999902, SparseArray.class)).k();
                    onDownloadPaused((Function<SparseArray<Object>, Object>) pluginValueSetK3.objectValue(223607, Function.class), ((Integer) pluginValueSetK3.objectValue(223608, Integer.class)).intValue());
                }
                return null;
            case 223604:
                if (pluginValueSet != null) {
                    onDownloadFailed((Function<SparseArray<Object>, Object>) o95.i((SparseArray) pluginValueSet.objectValue(-999902, SparseArray.class)).k().objectValue(223607, Function.class));
                }
                return null;
            case 223605:
                if (pluginValueSet != null) {
                    onInstalled((Function<SparseArray<Object>, Object>) o95.i((SparseArray) pluginValueSet.objectValue(-999902, SparseArray.class)).k().objectValue(223607, Function.class));
                }
                return null;
            case 223606:
                if (pluginValueSet != null) {
                    onDownloadFinished((Function<SparseArray<Object>, Object>) o95.i((SparseArray) pluginValueSet.objectValue(-999902, SparseArray.class)).k().objectValue(223607, Function.class));
                }
                return null;
            default:
                return null;
        }
    }

    @Override // java.util.function.LongSupplier
    public long getAsLong() {
        return -99999981L;
    }

    public abstract /* synthetic */ void j();

    public abstract void onDownloadActive(long j, long j2, String str);

    @Override // defpackage.eg5
    public void onDownloadActive(ji5 ji5Var, int i) {
        if (ji5Var == null) {
            return;
        }
        onDownloadActive(ji5Var.f23090c, ji5Var.d, ji5Var.e);
    }

    public abstract void onDownloadFailed(long j, long j2, String str);

    @Override // defpackage.eg5
    public void onDownloadFailed(ji5 ji5Var) {
        if (ji5Var == null) {
            return;
        }
        onDownloadFailed(ji5Var.f23090c, ji5Var.d, ji5Var.e);
    }

    public abstract void onDownloadFinished(long j, long j2, String str);

    @Override // defpackage.eg5
    public void onDownloadFinished(ji5 ji5Var) {
        if (ji5Var == null) {
            return;
        }
        onDownloadFinished(ji5Var.f23090c, ji5Var.d, ji5Var.e);
    }

    public abstract void onDownloadPaused(long j, long j2, String str);

    @Override // defpackage.eg5
    public void onDownloadPaused(ji5 ji5Var, int i) {
        if (ji5Var == null) {
            return;
        }
        onDownloadPaused(ji5Var.f23090c, ji5Var.d, ji5Var.e);
    }

    public abstract void onDownloadStart();

    @Override // defpackage.eg5
    public void onDownloadStart(dz4 dz4Var, w95 w95Var) {
        if (dz4Var == null) {
            return;
        }
        onDownloadStart();
    }

    public abstract void onInstalled(long j, long j2, String str);

    @Override // defpackage.eg5
    public void onInstalled(ji5 ji5Var) {
        if (ji5Var == null) {
            return;
        }
        String str = ji5Var.e;
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        onInstalled(ji5Var.f23090c, ji5Var.d, str);
    }

    private void onDownloadActive(Function<SparseArray<Object>, Object> function, int i) {
        PluginValueSet pluginValueSetXt;
        if (function == null || (pluginValueSetXt = com.bytedance.sdk.openadsdk.i.cw.xt(function)) == null) {
            return;
        }
        onDownloadActive(pluginValueSetXt.longValue(223704), pluginValueSetXt.longValue(223705), pluginValueSetXt.stringValue(223706));
    }

    private void onDownloadFailed(Function<SparseArray<Object>, Object> function) {
        PluginValueSet pluginValueSetXt;
        if (function == null || (pluginValueSetXt = com.bytedance.sdk.openadsdk.i.cw.xt(function)) == null) {
            return;
        }
        onDownloadFailed(pluginValueSetXt.longValue(223704), pluginValueSetXt.longValue(223705), pluginValueSetXt.stringValue(223706));
    }

    private void onDownloadFinished(Function<SparseArray<Object>, Object> function) {
        PluginValueSet pluginValueSetXt;
        if (function == null || (pluginValueSetXt = com.bytedance.sdk.openadsdk.i.cw.xt(function)) == null) {
            return;
        }
        onDownloadFinished(pluginValueSetXt.longValue(223704), pluginValueSetXt.longValue(223705), pluginValueSetXt.stringValue(223706));
    }

    private void onDownloadPaused(Function<SparseArray<Object>, Object> function, int i) {
        PluginValueSet pluginValueSetXt;
        if (function == null || (pluginValueSetXt = com.bytedance.sdk.openadsdk.i.cw.xt(function)) == null) {
            return;
        }
        onDownloadPaused(pluginValueSetXt.longValue(223704), pluginValueSetXt.longValue(223705), pluginValueSetXt.stringValue(223706));
    }

    private void onDownloadStart(Function<SparseArray<Object>, Object> function, Function<SparseArray<Object>, Object> function2) {
        if (function == null || com.bytedance.sdk.openadsdk.i.cw.xt(function) == null) {
            return;
        }
        onDownloadStart();
    }

    private void onInstalled(Function<SparseArray<Object>, Object> function) {
        PluginValueSet pluginValueSetXt;
        if (function == null || (pluginValueSetXt = com.bytedance.sdk.openadsdk.i.cw.xt(function)) == null) {
            return;
        }
        long jLongValue = pluginValueSetXt.longValue(223704);
        long jLongValue2 = pluginValueSetXt.longValue(223705);
        String strStringValue = pluginValueSetXt.stringValue(223706);
        if (strStringValue == null) {
            strStringValue = "";
        }
        onInstalled(jLongValue, jLongValue2, strStringValue);
    }
}
