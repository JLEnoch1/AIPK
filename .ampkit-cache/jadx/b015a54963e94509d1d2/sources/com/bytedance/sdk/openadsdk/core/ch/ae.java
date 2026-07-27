package com.bytedance.sdk.openadsdk.core.ch;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.core.kt;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.v;
import defpackage.o95;
import java.util.UUID;
import java.util.function.LongSupplier;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ae extends com.bytedance.sdk.openadsdk.core.wq.r implements LongSupplier {
    @Override // com.bytedance.sdk.openadsdk.core.wq.r
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        j(i, (SparseArray<Object>) pluginValueSet.objectValue(-99999979, SparseArray.class));
        return null;
    }

    public PluginValueSet cw(int i, SparseArray<Object> sparseArray) {
        JSONObject jSONObjectRr = v.xt().rr();
        if (jSONObjectRr != null) {
            return o95.a().f(33, jSONObjectRr).k();
        }
        return null;
    }

    @Override // java.util.function.LongSupplier
    public long getAsLong() {
        return -99999981L;
    }

    public PluginValueSet j(int i, SparseArray<Object> sparseArray) {
        if (i == 1) {
            return j(i);
        }
        if (i == 6) {
            return j(i, new r(sparseArray, i));
        }
        if (i == 3) {
            return cw(i, sparseArray);
        }
        if (i == 4) {
            return xt(i);
        }
        switch (i) {
            case 8:
                return j(i, new tl(sparseArray, i));
            case 9:
                return xt(i, sparseArray);
            case 10:
                j(sparseArray);
                return null;
            default:
                return null;
        }
    }

    protected PluginValueSet j(int i, r rVar) {
        return null;
    }

    protected PluginValueSet j(int i, tl tlVar) {
        return null;
    }

    public PluginValueSet xt(int i) {
        return o95.a().g(32, String.valueOf(uf.up())).k();
    }

    protected PluginValueSet xt(int i, SparseArray<Object> sparseArray) {
        return null;
    }

    private void j(SparseArray<Object> sparseArray) {
        if (sparseArray != null) {
            try {
                PluginValueSet pluginValueSetR = new com.bytedance.sdk.openadsdk.i.j(sparseArray).r();
                if (pluginValueSetR != null) {
                    String strStringValue = pluginValueSetR.stringValue(6);
                    JSONObject jSONObject = (JSONObject) pluginValueSetR.objectValue(7, JSONObject.class);
                    jSONObject.put("label", strStringValue);
                    com.bytedance.sdk.component.tl.xt.r.j.j jVar = new com.bytedance.sdk.component.tl.xt.r.j.j(UUID.randomUUID().toString(), jSONObject);
                    jVar.j((byte) 0);
                    jVar.xt((byte) 2);
                    com.bytedance.sdk.component.tl.xt.j.j(jVar, "csj");
                }
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.vl.j(e);
            }
        }
    }

    public PluginValueSet j(int i) {
        return o95.a().g(31, kt.cw()).k();
    }
}
