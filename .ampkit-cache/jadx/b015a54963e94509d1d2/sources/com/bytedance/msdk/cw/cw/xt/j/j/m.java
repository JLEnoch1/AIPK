package com.bytedance.msdk.cw.cw.xt.j.j;

import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.msdk.api.r.j.xt.xt.j;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class m extends xt {
    private com.bytedance.msdk.cw.j.j.cw g;

    public m(String str, com.bytedance.msdk.cw.j.xt xtVar) {
        super(str, xtVar);
    }

    public void az() {
        if (this.g != null) {
            j(new j.InterfaceC0225j() { // from class: com.bytedance.msdk.cw.cw.xt.j.j.m.5
                @Override // com.bytedance.msdk.api.r.j.xt.xt.j.InterfaceC0225j
                public void j() {
                    com.bytedance.msdk.api.r.j.up.j jVar = (com.bytedance.msdk.api.r.j.up.j) m.this.g.ym();
                    if (jVar != null) {
                        jVar.up();
                    }
                }
            });
        }
    }

    public void cw() {
        if (this.g != null) {
            j(new j.InterfaceC0225j() { // from class: com.bytedance.msdk.cw.cw.xt.j.j.m.1
                @Override // com.bytedance.msdk.api.r.j.xt.xt.j.InterfaceC0225j
                public void j() {
                    m.this.xt(new j.InterfaceC0225j() { // from class: com.bytedance.msdk.cw.cw.xt.j.j.m.1.1
                        @Override // com.bytedance.msdk.api.r.j.xt.xt.j.InterfaceC0225j
                        public void j() {
                            com.bytedance.msdk.api.r.j.up.j jVar = (com.bytedance.msdk.api.r.j.up.j) m.this.g.ym();
                            if (jVar != null) {
                                jVar.j();
                            }
                        }
                    });
                }
            });
        }
    }

    public void r() {
        if (this.g != null) {
            j(new j.InterfaceC0225j() { // from class: com.bytedance.msdk.cw.cw.xt.j.j.m.2
                @Override // com.bytedance.msdk.api.r.j.xt.xt.j.InterfaceC0225j
                public void j() {
                    m.this.cw(new j.InterfaceC0225j() { // from class: com.bytedance.msdk.cw.cw.xt.j.j.m.2.1
                        @Override // com.bytedance.msdk.api.r.j.xt.xt.j.InterfaceC0225j
                        public void j() {
                            com.bytedance.msdk.api.r.j.up.j jVar = (com.bytedance.msdk.api.r.j.up.j) m.this.g.ym();
                            if (jVar != null) {
                                jVar.xt();
                            }
                        }
                    });
                }
            });
        }
    }

    public void up() {
        if (this.g != null) {
            j(new j.InterfaceC0225j() { // from class: com.bytedance.msdk.cw.cw.xt.j.j.m.3
                @Override // com.bytedance.msdk.api.r.j.xt.xt.j.InterfaceC0225j
                public void j() {
                    com.bytedance.msdk.api.r.j.up.j jVar = (com.bytedance.msdk.api.r.j.up.j) m.this.g.ym();
                    if (jVar != null) {
                        jVar.cw();
                    }
                }
            });
        }
    }

    public void ws() {
        if (this.g != null) {
            j(new j.InterfaceC0225j() { // from class: com.bytedance.msdk.cw.cw.xt.j.j.m.4
                @Override // com.bytedance.msdk.api.r.j.xt.xt.j.InterfaceC0225j
                public void j() {
                    com.bytedance.msdk.api.r.j.up.j jVar = (com.bytedance.msdk.api.r.j.up.j) m.this.g.ym();
                    if (jVar != null) {
                        jVar.r();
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
        com.bytedance.msdk.cw.j.j.ae aeVar = new com.bytedance.msdk.cw.j.j.ae(this, ((xt) this).cw);
        this.g = aeVar;
        j(aeVar, d, map);
    }

    @Override // com.bytedance.msdk.cw.cw.xt.j.j.xt
    public <T> T j(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        double dDoubleValue;
        Map<String, Object> map;
        if (i == 8123) {
            int iIntValue = pluginValueSet.intValue(8014);
            String strStringValue = pluginValueSet.stringValue(8015);
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom interstitial loader : callLoaderFail  code:" + iIntValue + " msg:" + strStringValue);
            j(iIntValue, strStringValue);
        } else if (i == 8107) {
            if (pluginValueSet != null) {
                dDoubleValue = pluginValueSet.doubleValue(8409);
                map = (Map) pluginValueSet.objectValue(8075, Map.class);
            } else {
                dDoubleValue = 0.0d;
                map = null;
            }
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom interstitial loader : callLoadSucceed price:" + dDoubleValue + " mextraMsg:" + map);
            j(dDoubleValue, map);
        } else if (i == 1008) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom interstitial loader : callInterstitialShow");
            cw();
        } else if (i == 1009) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom interstitial loader : callInterstitialAdClick");
            r();
        } else if (i == 1014) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom interstitial loader : callInterstitialClosed");
            up();
        } else if (i == 1015) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom interstitial loader : callInterstitialAdOpened");
            ws();
        } else if (i == 1016) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom interstitial loader : callInterstitialAdLeftApplication");
            az();
        }
        return null;
    }
}
