package com.bytedance.msdk.j.r.j;

import android.content.Context;
import android.util.SparseArray;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.msdk.api.r.j.xt.cw.xt;
import com.bytedance.msdk.m.xt.cw;
import com.bytedance.msdk.m.xt.up;
import com.bytedance.sdk.openadsdk.i.r;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class j extends com.bytedance.msdk.api.r.j.xt.m.j {
    private final Function<SparseArray<Object>, Object> cw = cw.j(com.bytedance.msdk.core.j.qv().ol()).j();
    private Function<SparseArray<Object>, Object> r;

    @Override // com.bytedance.sdk.openadsdk.core.wq.r
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == 8216) {
            this.r = (Function) pluginValueSet.objectValue(8402, Function.class);
        } else if (i == 8219) {
            cw();
        } else {
            if (i == 8220) {
                return (T) Boolean.valueOf(r());
            }
            if (i == 8270) {
                long jLongValue = pluginValueSet.longValue(8073);
                this.xt = pluginValueSet.intValue(8557);
                this.j = jLongValue;
            }
        }
        return (T) com.bytedance.msdk.core.av.j.j(cls);
    }

    @Override // com.bytedance.msdk.api.r.j.xt.m.j
    public void j(Context context, xt xtVar, Map<String, Object> map) {
        if (xtVar != null) {
            r rVarJ = r.j().j(8100).j(Void.class).j(8089, com.bytedance.msdk.core.j.qv().ol().sparseArray()).j(8545, com.bytedance.sdk.openadsdk.i.cw.r.j(xtVar.j())).j(8400, map).j(8401, this).j(8098, Boolean.TRUE);
            up.j(rVarJ);
            this.cw.apply(rVarJ.xt());
        }
    }

    @Override // com.bytedance.msdk.api.r.j.xt.m.j
    public String xt() {
        return "0.0";
    }

    @Override // com.bytedance.msdk.api.r.j.xt.m.j
    public String xt(Context context, Map<String, Object> map) {
        if (this.r == null) {
            return super.xt(context, map);
        }
        Object objApply = this.r.apply(r.j().j(AVMDLDataLoader.KeyIsLoaderFactoryXYLibValue).j(String.class).j(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, context).j(8075, map).xt());
        return objApply instanceof String ? (String) objApply : "";
    }

    @Override // com.bytedance.msdk.api.r.j.xt.m.j
    public String j(Context context, Map<String, Object> map) {
        if (this.r != null) {
            Object objApply = this.r.apply(r.j().j(8139).j(String.class).j(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, context).j(8075, map).xt());
            return objApply instanceof String ? (String) objApply : "";
        }
        return super.j(context, map);
    }

    @Override // com.bytedance.msdk.api.r.j.xt.m.j
    public String j() {
        if (this.r == null) {
            return null;
        }
        Object objApply = this.r.apply(r.j().j(AVMDLDataLoader.KeyIsLoaderFactoryP2PStragetyLevel).j(String.class).xt());
        return objApply instanceof String ? (String) objApply : "";
    }
}
