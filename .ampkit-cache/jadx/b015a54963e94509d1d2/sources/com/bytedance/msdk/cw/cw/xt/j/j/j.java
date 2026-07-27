package com.bytedance.msdk.cw.cw.xt.j.j;

import android.view.View;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.msdk.api.r.j.xt.xt.j;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class j extends xt {
    private com.bytedance.msdk.cw.j.j.cw g;

    public j(String str, com.bytedance.msdk.cw.j.xt xtVar) {
        super(str, xtVar);
    }

    public void cw() {
        if (this.g != null) {
            j(new j.InterfaceC0225j() { // from class: com.bytedance.msdk.cw.cw.xt.j.j.j.1
                @Override // com.bytedance.msdk.api.r.j.xt.xt.j.InterfaceC0225j
                public void j() {
                    com.bytedance.msdk.api.r.j.j.j jVar = (com.bytedance.msdk.api.r.j.j.j) j.this.g.ym();
                    if (jVar != null) {
                        jVar.xt(null);
                    }
                }
            });
        }
    }

    public void r() {
        if (this.g != null) {
            j(new j.InterfaceC0225j() { // from class: com.bytedance.msdk.cw.cw.xt.j.j.j.2
                @Override // com.bytedance.msdk.api.r.j.xt.xt.j.InterfaceC0225j
                public void j() {
                    j.this.cw(new j.InterfaceC0225j() { // from class: com.bytedance.msdk.cw.cw.xt.j.j.j.2.1
                        @Override // com.bytedance.msdk.api.r.j.xt.xt.j.InterfaceC0225j
                        public void j() {
                            com.bytedance.msdk.api.r.j.j.j jVar = (com.bytedance.msdk.api.r.j.j.j) j.this.g.ym();
                            if (jVar != null) {
                                jVar.j((View) null);
                            }
                        }
                    });
                }
            });
        }
    }

    public void up() {
        if (this.g != null) {
            j(new j.InterfaceC0225j() { // from class: com.bytedance.msdk.cw.cw.xt.j.j.j.3
                @Override // com.bytedance.msdk.api.r.j.xt.xt.j.InterfaceC0225j
                public void j() {
                    com.bytedance.msdk.api.r.j.j.j jVar = (com.bytedance.msdk.api.r.j.j.j) j.this.g.ym();
                    if (jVar != null) {
                        jVar.f_();
                    }
                }
            });
        }
    }

    public void j(double d, Map<String, Object> map) {
        if (xt()) {
            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "自定义Adapter 加载成功或者失败回调只能调用一次");
            return;
        }
        com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "自定义Adapter callLoadSuccess");
        com.bytedance.msdk.cw.j.j.xt xtVar = new com.bytedance.msdk.cw.j.j.xt(this, ((xt) this).cw);
        this.g = xtVar;
        xtVar.cw(this.up);
        this.g.ws(this.r.s());
        if (d > 0.0d && g() == 1) {
            this.g.j(d);
        }
        if (map != null) {
            this.up.putAll(map);
        }
        this.g.r(this.up);
        j(this.g);
    }

    @Override // com.bytedance.msdk.cw.cw.xt.j.j.xt
    public <T> T j(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        double dDoubleValue;
        Map<String, Object> map;
        if (i == 8123) {
            int iIntValue = pluginValueSet.intValue(8014);
            String strStringValue = pluginValueSet.stringValue(8015);
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom banner loader : callLoaderFail  code:" + iIntValue + " msg:" + strStringValue);
            j(iIntValue, strStringValue);
        } else if (i == 8107) {
            if (pluginValueSet != null) {
                dDoubleValue = pluginValueSet.doubleValue(8409);
                map = (Map) pluginValueSet.objectValue(8075, Map.class);
            } else {
                dDoubleValue = 0.0d;
                map = null;
            }
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom banner loader : callLoadSucceed price:" + dDoubleValue + " mextraMsg:" + map);
            j(dDoubleValue, map);
        } else if (i == 1008) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom banner loader : callBannerAdShow");
            cw();
        } else if (i == 1009) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom banner loader : callBannerAdClick");
            r();
        } else if (i == 1014) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom banner loader : callBannerAdClosed");
            up();
        }
        return null;
    }
}
