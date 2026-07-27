package com.bytedance.msdk.cw.cw.xt.j.j;

import android.content.Context;
import android.util.SparseArray;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.msdk.api.r.j.xt.xt.j;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public abstract class xt extends com.bytedance.msdk.cw.cw.xt.j.xt {
    protected int ae;
    protected Function<SparseArray<Object>, Object> cw;
    private String g;
    protected boolean m;
    private String oq;
    private com.bytedance.msdk.api.j.xt qv;
    protected com.bytedance.msdk.cw.m.xt.xt r;
    protected int tl;
    protected Map<String, Object> up;
    protected com.bytedance.msdk.api.r.j.xt.cw.cw xt;

    public xt(String str, com.bytedance.msdk.cw.j.xt xtVar) {
        super(xtVar);
        this.up = new ConcurrentHashMap();
        this.m = false;
        this.ae = 0;
        this.tl = 0;
        this.oq = str;
    }

    public String ae() {
        com.bytedance.msdk.cw.m.xt.xt xtVar = this.r;
        return xtVar != null ? xtVar.ch() : "";
    }

    @Override // com.bytedance.msdk.cw.cw.xt.j.xt, com.bytedance.sdk.openadsdk.core.wq.r
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == 8221) {
            this.cw = (Function) pluginValueSet.objectValue(8405, Function.class);
        } else {
            if (i == 8137) {
                T t = (T) ae();
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom loader : getAdm = ".concat(String.valueOf(t)));
                return t;
            }
            if (i == 8224) {
                T t2 = (T) tl();
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom loader : getExtraDataNoParse = ".concat(String.valueOf(t2)));
                return t2;
            }
            if (i == 8226) {
                T t3 = (T) Integer.valueOf(g());
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom loader : getBiddingType = ".concat(String.valueOf(t3)));
                return t3;
            }
            if (i == 8227 && pluginValueSet != null) {
                Map<String, Object> map = (Map) pluginValueSet.objectValue(8075, Map.class);
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom loader : setExtraInfo map =".concat(String.valueOf(map)));
                j(map);
            }
        }
        return (T) j(i, pluginValueSet, cls);
    }

    public final void cw(j.InterfaceC0225j interfaceC0225j) {
        int i = this.tl;
        if (i >= 60) {
            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "自定义Adapter click方法回调次数需要小于60次");
            return;
        }
        this.tl = i + 1;
        if (interfaceC0225j != null) {
            interfaceC0225j.j();
        }
    }

    public int g() {
        com.bytedance.msdk.cw.m.xt.xt xtVar = this.r;
        if (xtVar != null) {
            return xtVar.mi();
        }
        return 0;
    }

    public abstract <T> T j(int i, PluginValueSet pluginValueSet, Class<T> cls);

    public void j(int i, String str) {
        j(new com.bytedance.msdk.api.j(i, str));
    }

    public void jy() {
        if (this.cw != null) {
            this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8109).j(Void.class).xt());
        }
    }

    public void m() {
        this.m = true;
    }

    public Integer oq() {
        if (this.cw == null) {
            return 1;
        }
        Integer numJ = com.bytedance.sdk.openadsdk.core.wq.j.j.j(this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8121).j(Object.class).j(20068, 1).xt()));
        if (numJ == null) {
            return 1;
        }
        return numJ;
    }

    public void qv() {
        if (this.cw != null) {
            this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8149).j(Void.class).xt());
        }
    }

    public Object tl() {
        com.bytedance.msdk.cw.m.xt.xt xtVar = this.r;
        return xtVar != null ? xtVar.uf() : "";
    }

    public void vl() {
        if (this.cw != null) {
            this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8148).j(Void.class).xt());
        }
    }

    @Override // com.bytedance.msdk.cw.cw.xt.j.xt
    public final void xt(Context context, com.bytedance.msdk.cw.m.xt.xt xtVar, com.bytedance.msdk.api.j.xt xtVar2, Map<String, Object> map) {
        this.r = xtVar;
        this.qv = xtVar2;
        this.xt = new com.bytedance.msdk.api.r.j.xt.cw.cw(xtVar.f(), xtVar.vl(), xtVar.ws(), xtVar.az(), xtVar.wq());
        com.bytedance.msdk.api.r.j.xt.m.j jVarJ = com.bytedance.msdk.m.xt.j.j(xtVar.jy());
        this.g = jVarJ != null ? jVarJ.j() : "";
        com.bytedance.sdk.openadsdk.i.r rVarJ = com.bytedance.sdk.openadsdk.i.r.j();
        rVarJ.j(AVMDLDataLoader.KeyIsLiveMobileDownloadAllow, this);
        if (com.bytedance.sdk.gromore.init.j.j() >= 5900) {
            rVarJ.j(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, com.bytedance.msdk.j.up.j.j(context));
        } else {
            rVarJ.j(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, context);
        }
        rVarJ.j(AVMDLDataLoader.KeyIsLiveMobileUploadAllow, this.oq);
        rVarJ.j(8546, com.bytedance.sdk.openadsdk.i.cw.r.j(this.xt.j()));
        if (xtVar2.gx() != null) {
            rVarJ.j(8548, com.bytedance.sdk.openadsdk.i.cw.r.j(xtVar2.gx()));
        }
        Function<SparseArray<Object>, Object> functionAe = com.bytedance.msdk.core.qv.j.j().ae();
        if (functionAe == null) {
            j(new com.bytedance.msdk.api.j("Adn custom class loader is null"));
            return;
        }
        rVarJ.j(Void.class);
        rVarJ.j(8106);
        functionAe.apply(rVarJ.xt());
    }

    @Override // com.bytedance.msdk.cw.j.j
    public String j(String str) {
        return this.g;
    }

    public void j(Map<String, Object> map) {
        if (map != null) {
            this.up.clear();
            this.up.putAll(map);
        }
    }

    public void j(boolean z, double d, int i, Map<String, Object> map) {
        if (this.cw != null) {
            this.cw.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8225).j(Void.class).j(8406, Boolean.valueOf(z)).j(8407, Double.valueOf(d)).j(8408, Integer.valueOf(i)).j(8075, map).xt());
        }
    }

    public final void j(j.InterfaceC0225j interfaceC0225j) {
        if (!xt()) {
            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "自定义Adapter 调用错误需要在load成功之后才可以调用");
        } else if (interfaceC0225j != null) {
            interfaceC0225j.j();
        }
    }

    @Override // com.bytedance.msdk.cw.cw.xt.j.xt
    public void j(com.bytedance.msdk.xt.cw cwVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(cwVar);
        j(arrayList);
    }

    protected void j(com.bytedance.msdk.xt.cw cwVar, double d, Map<String, Object> map) {
        if (d > 0.0d && g() == 1) {
            cwVar.j(d);
        }
        if (map != null) {
            this.up.putAll(map);
        }
        cwVar.r(this.up);
        j(cwVar);
    }

    public final void xt(j.InterfaceC0225j interfaceC0225j) {
        if (this.m) {
            int i = this.ae;
            if (i < 2) {
                this.ae = i + 1;
                if (interfaceC0225j != null) {
                    interfaceC0225j.j();
                    return;
                }
                return;
            }
            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "自定义Adapter show方法回调次数需要小于2次");
            return;
        }
        com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "自定义Adapter show方法回调必须由GroMore触发show时才会生效");
    }

    @Override // com.bytedance.msdk.cw.cw.xt.j.xt, com.bytedance.msdk.cw.j.xt
    public void j(List<com.bytedance.msdk.xt.cw> list) {
        for (com.bytedance.msdk.xt.cw cwVar : list) {
            cwVar.cw(this.up);
            cwVar.ws(this.r.s());
        }
        super.j(list);
    }
}
