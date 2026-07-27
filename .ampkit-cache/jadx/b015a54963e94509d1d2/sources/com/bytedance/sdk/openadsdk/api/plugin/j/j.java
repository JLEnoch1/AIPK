package com.bytedance.sdk.openadsdk.api.plugin.j;

import android.text.TextUtils;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.sdk.openadsdk.TTAppContextHolder;
import com.bytedance.sdk.openadsdk.TTPluginListener;
import com.bytedance.sdk.openadsdk.api.plugin.g;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements Function<SparseArray<Object>, Object> {
    private static volatile j j;

    public static j j() {
        if (j == null) {
            synchronized (j.class) {
                if (j == null) {
                    j = new j();
                }
            }
        }
        return j;
    }

    private Plugin j(ValueSet valueSet) {
        if (valueSet == null) {
            return null;
        }
        String strStringValue = valueSet.stringValue(0);
        if (TextUtils.isEmpty(strStringValue)) {
            return null;
        }
        return Zeus.getPlugin(strStringValue);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a4  */
    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object apply(SparseArray<Object> sparseArray) {
        String strJ;
        if (sparseArray == null) {
            return null;
        }
        ValueSet valueSetK = xy4.j(sparseArray).k();
        int iIntValue = valueSetK.intValue(-99999987);
        if (iIntValue != -99999986) {
            if (iIntValue != 13) {
                switch (iIntValue) {
                    case 4:
                        break;
                    case 5:
                        break;
                    case 6:
                        break;
                    case 7:
                        break;
                    case 8:
                        String strStringValue = valueSetK.stringValue(0);
                        if (TextUtils.isEmpty(strStringValue)) {
                            strJ = "";
                        } else {
                            strJ = g.j(strStringValue);
                            if (TextUtils.isEmpty(strJ)) {
                                strJ = g.xt(strStringValue);
                            }
                        }
                        if (TextUtils.isEmpty(strJ)) {
                        }
                        break;
                    default:
                        switch (iIntValue) {
                            case 100:
                                Zeus.unInstallPlugin(valueSetK.stringValue(0));
                                break;
                            case 101:
                                Plugin pluginJ = j(valueSetK);
                                if (pluginJ != null) {
                                }
                                break;
                            case 102:
                                Plugin pluginJ2 = j(valueSetK);
                                if (pluginJ2 != null) {
                                }
                                break;
                            case 103:
                                Plugin pluginJ3 = j(valueSetK);
                                if (pluginJ3 != null) {
                                }
                                break;
                            case 106:
                                TTPluginListener tTPluginListener = (TTPluginListener) valueSetK.objectValue(0, TTPluginListener.class);
                                if (tTPluginListener != null) {
                                    g.j(TTAppContextHolder.getContext()).xt(tTPluginListener);
                                }
                                break;
                        }
                        break;
                }
                return null;
            }
            Plugin pluginJ4 = j(valueSetK);
            if (pluginJ4 != null) {
                return pluginJ4.getJsonConfig();
            }
        }
        return xy4.a().e(10000, 4).k().sparseArray();
    }
}
