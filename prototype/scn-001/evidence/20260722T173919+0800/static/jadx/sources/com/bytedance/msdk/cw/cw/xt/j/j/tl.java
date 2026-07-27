package com.bytedance.msdk.cw.cw.xt.j.j;

import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.msdk.api.r.j.xt.xt.j;
import com.bytedance.msdk.cw.j.j.oq;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class tl extends xt {
    private com.bytedance.msdk.cw.j.j.cw g;

    public tl(String str, com.bytedance.msdk.cw.j.xt xtVar) {
        super(str, xtVar);
    }

    public void cw() {
        if (this.g != null) {
            j(new j.InterfaceC0225j() { // from class: com.bytedance.msdk.cw.cw.xt.j.j.tl.1
                @Override // com.bytedance.msdk.api.r.j.xt.xt.j.InterfaceC0225j
                public void j() {
                    tl.this.cw(new j.InterfaceC0225j() { // from class: com.bytedance.msdk.cw.cw.xt.j.j.tl.1.1
                        @Override // com.bytedance.msdk.api.r.j.xt.xt.j.InterfaceC0225j
                        public void j() {
                            com.bytedance.msdk.api.r.j.g.xt xtVar = (com.bytedance.msdk.api.r.j.g.xt) tl.this.g.ym();
                            if (xtVar != null) {
                                xtVar.r();
                            }
                        }
                    });
                }
            });
        }
    }

    public void r() {
        if (this.g != null) {
            j(new j.InterfaceC0225j() { // from class: com.bytedance.msdk.cw.cw.xt.j.j.tl.2
                @Override // com.bytedance.msdk.api.r.j.xt.xt.j.InterfaceC0225j
                public void j() {
                    tl.this.xt(new j.InterfaceC0225j() { // from class: com.bytedance.msdk.cw.cw.xt.j.j.tl.2.1
                        @Override // com.bytedance.msdk.api.r.j.xt.xt.j.InterfaceC0225j
                        public void j() {
                            com.bytedance.msdk.api.r.j.g.xt xtVar = (com.bytedance.msdk.api.r.j.g.xt) tl.this.g.ym();
                            if (xtVar != null) {
                                xtVar.up();
                            }
                        }
                    });
                }
            });
        }
    }

    public void up() {
        if (this.g != null) {
            j(new j.InterfaceC0225j() { // from class: com.bytedance.msdk.cw.cw.xt.j.j.tl.3
                @Override // com.bytedance.msdk.api.r.j.xt.xt.j.InterfaceC0225j
                public void j() {
                    com.bytedance.msdk.api.r.j.g.xt xtVar = (com.bytedance.msdk.api.r.j.g.xt) tl.this.g.ym();
                    if (xtVar != null) {
                        xtVar.j(1);
                    }
                }
            });
        }
    }

    public void ws() {
        if (this.g != null) {
            j(new j.InterfaceC0225j() { // from class: com.bytedance.msdk.cw.cw.xt.j.j.tl.4
                @Override // com.bytedance.msdk.api.r.j.xt.xt.j.InterfaceC0225j
                public void j() {
                    com.bytedance.msdk.api.r.j.g.xt xtVar = (com.bytedance.msdk.api.r.j.g.xt) tl.this.g.ym();
                    if (xtVar != null) {
                        xtVar.xt(2);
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
        oq oqVar = new oq(this, ((xt) this).cw);
        this.g = oqVar;
        j(oqVar, d, map);
    }

    @Override // com.bytedance.msdk.cw.cw.xt.j.j.xt
    public <T> T j(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        double dDoubleValue;
        Map<String, Object> map;
        if (i == 8123) {
            int iIntValue = pluginValueSet.intValue(8014);
            String strStringValue = pluginValueSet.stringValue(8015);
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom splash loader : callLoaderFail  code:" + iIntValue + " msg:" + strStringValue);
            j(iIntValue, strStringValue);
        } else if (i == 8107) {
            if (pluginValueSet != null) {
                dDoubleValue = pluginValueSet.doubleValue(8409);
                map = (Map) pluginValueSet.objectValue(8075, Map.class);
            } else {
                dDoubleValue = 0.0d;
                map = null;
            }
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom splash loader : callLoadSucceed price:" + dDoubleValue + " mextraMsg:" + map);
            j(dDoubleValue, map);
        } else if (i == 1009) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom splash loader : callSplashAdClicked");
            cw();
        } else if (i == 1008) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom splash loader : callSplashAdShow");
            r();
        } else if (i == 1019) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom splash loader : callSplashAdSkip");
            up();
        } else if (i == 1011) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom splash loader : callSplashAdDismiss");
            ws();
        }
        return null;
    }
}
