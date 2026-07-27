package com.bytedance.msdk.cw.j;

import android.text.TextUtils;
import android.util.SparseArray;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r extends com.bytedance.msdk.xt.cw {
    protected Function<SparseArray<Object>, Object> g;
    protected com.bytedance.msdk.cw.m.xt.j oq;

    public r(com.bytedance.msdk.cw.m.xt.j jVar) {
        this.oq = jVar;
    }

    @Override // com.bytedance.msdk.xt.cw, com.bytedance.sdk.openadsdk.core.wq.r
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == 8128) {
            this.g = (Function) pluginValueSet.objectValue(8035, Function.class);
        } else if (i == 8208) {
            String strStringValue = pluginValueSet.stringValue(8058);
            if (!TextUtils.isEmpty(strStringValue)) {
                ws(strStringValue);
            }
        } else if (i == 8209) {
            qv(pluginValueSet.intValue(8060));
        } else if (i == 8140) {
            vl(pluginValueSet.intValue(8059));
        }
        return (T) j(i, pluginValueSet, cls);
    }

    @Override // com.bytedance.msdk.xt.cw
    public void av() {
        super.av();
        if (this.g != null) {
            this.g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8149).j(Void.class).xt());
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public void i() {
        super.i();
        if (this.g != null) {
            this.g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8148).j(Void.class).xt());
        }
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public boolean m123if() {
        com.bytedance.msdk.cw.m.xt.j jVar = this.oq;
        if (jVar != null) {
            return jVar.j();
        }
        return false;
    }

    @Override // com.bytedance.msdk.xt.cw
    public long ig() {
        if (this.g == null) {
            return super.ig();
        }
        Object objApply = this.g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8245).j(Long.class).xt());
        if (objApply instanceof Long) {
            return ((Long) objApply).longValue();
        }
        return 0L;
    }

    public abstract <T> T j(int i, PluginValueSet pluginValueSet, Class<T> cls);

    @Override // com.bytedance.msdk.xt.cw
    public void j(Map<String, Object> map) {
        if (oy()) {
            Object obj = map.get("bidding_lose_reason_NUM");
            int iIntValue = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
            if (iIntValue <= 0) {
                iIntValue = 10001;
            }
            map.put(MediationConstant.BIDDING_LOSE_REASON_DEX_ADAPTER, Integer.valueOf(com.bytedance.msdk.core.j.j.up.j(zz(), iIntValue)));
            if (this.g != null) {
                this.g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8144).j(Void.class).j(AVMDLDataLoader.KeyIsLiveCacheThresholdHttpToP2p, map).xt());
            }
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public Map<String, Object> p() {
        if (this.g != null) {
            Object objApply = this.g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8239).j(Map.class).xt());
            cw(objApply instanceof Map ? (Map) objApply : null);
        }
        return super.p();
    }

    @Override // com.bytedance.msdk.xt.cw
    public boolean up() {
        if (this.g == null) {
            return false;
        }
        this.g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8120).j(Boolean.class).xt());
        return false;
    }

    @Override // com.bytedance.msdk.xt.cw
    public void w() {
        super.w();
        if (this.g != null) {
            this.g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8109).j(Void.class).xt());
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public void xt(Map<String, Object> map) {
        if (oy() && this.g != null) {
            this.g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8142).j(Void.class).j(AVMDLDataLoader.KeyIsLiveCacheThresholdHttpToP2p, map).xt());
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public long yb() {
        if (this.g == null) {
            return super.yb();
        }
        Object objApply = this.g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8246).j(Long.class).xt());
        if (objApply instanceof Long) {
            return ((Long) objApply).longValue();
        }
        return 0L;
    }
}
