package com.bytedance.msdk.cw.cw.xt.j.j;

import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.msdk.api.r.j.xt.xt.j;
import com.bytedance.msdk.cw.j.j.g;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ae extends xt {
    private volatile com.bytedance.msdk.cw.j.j.cw g;

    public ae(String str, com.bytedance.msdk.cw.j.xt xtVar) {
        super(str, xtVar);
    }

    public final void av() {
        if (this.g != null) {
            j(new j.InterfaceC0225j() { // from class: com.bytedance.msdk.cw.cw.xt.j.j.ae.5
                @Override // com.bytedance.msdk.api.r.j.xt.xt.j.InterfaceC0225j
                public void j() {
                    com.bytedance.msdk.api.r.j.tl.j jVar = (com.bytedance.msdk.api.r.j.tl.j) ae.this.g.ym();
                    if (jVar != null) {
                        jVar.up();
                    }
                }
            });
        }
    }

    public final void az() {
        if (this.g != null) {
            j(new j.InterfaceC0225j() { // from class: com.bytedance.msdk.cw.cw.xt.j.j.ae.4
                @Override // com.bytedance.msdk.api.r.j.xt.xt.j.InterfaceC0225j
                public void j() {
                    com.bytedance.msdk.api.r.j.tl.j jVar = (com.bytedance.msdk.api.r.j.tl.j) ae.this.g.ym();
                    if (jVar != null) {
                        jVar.r();
                    }
                }
            });
        }
    }

    public void cw() {
        if (this.g == null) {
            this.g = new g(this, ((xt) this).cw);
        }
        j(this.g, (com.bytedance.msdk.api.j) null);
    }

    public final void i() {
        if (this.g != null) {
            j(new j.InterfaceC0225j() { // from class: com.bytedance.msdk.cw.cw.xt.j.j.ae.6
                @Override // com.bytedance.msdk.api.r.j.xt.xt.j.InterfaceC0225j
                public void j() {
                    com.bytedance.msdk.api.r.j.tl.j jVar = (com.bytedance.msdk.api.r.j.tl.j) ae.this.g.ym();
                    if (jVar != null) {
                        jVar.m();
                    }
                }
            });
        }
    }

    public void r() {
        if (this.g != null) {
            j(new j.InterfaceC0225j() { // from class: com.bytedance.msdk.cw.cw.xt.j.j.ae.1
                @Override // com.bytedance.msdk.api.r.j.xt.xt.j.InterfaceC0225j
                public void j() {
                    ae.this.xt(new j.InterfaceC0225j() { // from class: com.bytedance.msdk.cw.cw.xt.j.j.ae.1.1
                        @Override // com.bytedance.msdk.api.r.j.xt.xt.j.InterfaceC0225j
                        public void j() {
                            com.bytedance.msdk.api.r.j.tl.j jVar = (com.bytedance.msdk.api.r.j.tl.j) ae.this.g.ym();
                            if (jVar != null) {
                                jVar.i_();
                            }
                        }
                    });
                }
            });
        }
    }

    public final void up() {
        if (this.g != null) {
            j(new j.InterfaceC0225j() { // from class: com.bytedance.msdk.cw.cw.xt.j.j.ae.2
                @Override // com.bytedance.msdk.api.r.j.xt.xt.j.InterfaceC0225j
                public void j() {
                    ae.this.cw(new j.InterfaceC0225j() { // from class: com.bytedance.msdk.cw.cw.xt.j.j.ae.2.1
                        @Override // com.bytedance.msdk.api.r.j.xt.xt.j.InterfaceC0225j
                        public void j() {
                            com.bytedance.msdk.api.r.j.tl.j jVar = (com.bytedance.msdk.api.r.j.tl.j) ae.this.g.ym();
                            if (jVar != null) {
                                jVar.j_();
                            }
                        }
                    });
                }
            });
        }
    }

    public final void ws() {
        if (this.g != null) {
            j(new j.InterfaceC0225j() { // from class: com.bytedance.msdk.cw.cw.xt.j.j.ae.3
                @Override // com.bytedance.msdk.api.r.j.xt.xt.j.InterfaceC0225j
                public void j() {
                    com.bytedance.msdk.api.r.j.tl.j jVar = (com.bytedance.msdk.api.r.j.tl.j) ae.this.g.ym();
                    if (jVar != null) {
                        jVar.cw();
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
        if (this.g == null) {
            this.g = new g(this, ((xt) this).cw);
        }
        j(this.g, d, map);
    }

    public final void j(final com.bytedance.msdk.api.cw.j jVar) {
        if (this.g != null) {
            j(new j.InterfaceC0225j() { // from class: com.bytedance.msdk.cw.cw.xt.j.j.ae.7
                @Override // com.bytedance.msdk.api.r.j.xt.xt.j.InterfaceC0225j
                public void j() {
                    com.bytedance.msdk.api.r.j.tl.j jVar2 = (com.bytedance.msdk.api.r.j.tl.j) ae.this.g.ym();
                    if (jVar2 != null) {
                        jVar2.j(jVar);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.msdk.cw.cw.xt.j.j.xt
    public <T> T j(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        double dDoubleValue;
        Map<String, Object> map;
        if (i == 8123) {
            int iIntValue = pluginValueSet.intValue(8014);
            String strStringValue = pluginValueSet.stringValue(8015);
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom reward loader : callLoaderFail  code:" + iIntValue + " msg:" + strStringValue);
            j(iIntValue, strStringValue);
        } else if (i == 8107) {
            if (pluginValueSet != null) {
                dDoubleValue = pluginValueSet.doubleValue(8409);
                map = (Map) pluginValueSet.objectValue(8075, Map.class);
            } else {
                dDoubleValue = 0.0d;
                map = null;
            }
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom reward loader : callLoadSucceed price:" + dDoubleValue + " mextraMsg:" + map);
            j(dDoubleValue, map);
        } else if (i == 8112) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom reward loader : callAdVideoCache");
            cw();
        } else if (i == 1008) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom reward loader : callRewardedAdShow");
            r();
        } else if (i == 1009) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom reward loader : callRewardClick");
            up();
        } else if (i == 1014) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom reward loader : callRewardedAdClosed");
            ws();
        } else if (i == 1026) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom reward loader : callRewardVideoComplete");
            az();
        } else if (i == 1021) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom reward loader : callRewardVideoError");
            av();
        } else if (i == 1037) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom reward loader : callRewardSkippedVideo");
            i();
        } else if (i == 1018 && pluginValueSet != null) {
            final boolean zBooleanValue = pluginValueSet.booleanValue(8017);
            final float fFloatValue = pluginValueSet.floatValue(8018);
            final String strStringValue2 = pluginValueSet.stringValue(8019);
            final Map map2 = (Map) pluginValueSet.objectValue(8075, Map.class);
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom reward loader : callRewardVerify rewardVerify:" + zBooleanValue + " amount:" + fFloatValue + " name:" + strStringValue2 + " map:" + map2);
            j(new com.bytedance.msdk.api.cw.j() { // from class: com.bytedance.msdk.cw.cw.xt.j.j.ae.8
                @Override // com.bytedance.msdk.api.cw.j
                public String cw() {
                    return strStringValue2;
                }

                @Override // com.bytedance.msdk.api.cw.j
                public boolean j() {
                    return zBooleanValue;
                }

                @Override // com.bytedance.msdk.api.cw.j
                public Map<String, Object> r() {
                    return map2;
                }

                @Override // com.bytedance.msdk.api.cw.j
                public float xt() {
                    return fFloatValue;
                }
            });
        }
        return null;
    }
}
