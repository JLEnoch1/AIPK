package com.bytedance.sdk.openadsdk.core.ch;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class r extends tl {
    public r(SparseArray<Object> sparseArray, int i) {
        super(sparseArray, i);
    }

    public boolean j() {
        if (cw() != null) {
            return cw().j();
        }
        return false;
    }

    public m xt() {
        PluginValueSet pluginValueSetR;
        if (cw() == null || (pluginValueSetR = cw().r()) == null) {
            return null;
        }
        return new m((JSONObject) pluginValueSetR.objectValue(4, JSONObject.class));
    }
}
