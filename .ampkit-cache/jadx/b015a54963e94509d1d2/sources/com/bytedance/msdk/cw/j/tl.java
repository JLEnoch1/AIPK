package com.bytedance.msdk.cw.j;

import android.app.Activity;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.umeng.analytics.pro.q;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class tl extends r {
    public tl(com.bytedance.msdk.cw.m.xt.j jVar) {
        super(jVar);
    }

    private com.bytedance.msdk.api.r.j.tl.j os() {
        return (com.bytedance.msdk.api.r.j.tl.j) this.ae;
    }

    private com.bytedance.msdk.api.r.j.tl.j to() {
        return (com.bytedance.msdk.api.r.j.tl.j) this.tl;
    }

    @Override // com.bytedance.msdk.xt.cw
    public void j(Activity activity, Object obj, String str) {
        super.j(activity, obj, str);
        if (((r) this).g != null) {
            ((r) this).g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8113).j(Void.class).j(20033, activity).xt());
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public boolean lx() {
        if (((r) this).g == null) {
            return super.lx();
        }
        Object objApply = ((r) this).g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(q.a.C).j(Boolean.class).xt());
        return objApply instanceof Boolean ? ((Boolean) objApply).booleanValue() : super.lx();
    }

    @Override // com.bytedance.msdk.xt.cw
    public Integer m() {
        return com.bytedance.msdk.core.j.j.up.j(zz(), ((r) this).g);
    }

    @Override // com.bytedance.msdk.xt.cw
    public String o() {
        if (((r) this).g == null) {
            return super.o();
        }
        Object objApply = ((r) this).g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8147).j(String.class).xt());
        if (objApply instanceof String) {
            return objApply.toString();
        }
        return null;
    }

    @Override // com.bytedance.msdk.cw.j.r
    public <T> T j(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        String strStringValue;
        if (i == 8115) {
            if (this.ae instanceof com.bytedance.msdk.api.r.j.tl.j) {
                os().j_();
            }
        } else if (i == 8116) {
            if (this.ae instanceof com.bytedance.msdk.api.r.j.tl.j) {
                os().cw();
            }
        } else if (i == 8117) {
            if (this.ae instanceof com.bytedance.msdk.api.r.j.tl.j) {
                os().up();
            }
        } else if (i == 8118) {
            if (this.ae instanceof com.bytedance.msdk.api.r.j.tl.j) {
                os().r();
            }
        } else if (i == 8119) {
            if (this.ae instanceof com.bytedance.msdk.api.r.j.tl.j) {
                os().m();
            }
        } else if (i == 8230) {
            if (this.ae instanceof com.bytedance.msdk.api.r.j.tl.j) {
                os().i_();
            }
        } else if (i == 8231) {
            if (this.ae instanceof com.bytedance.msdk.api.r.j.tl.j) {
                final boolean zBooleanValue = pluginValueSet.booleanValue(8017);
                final float fIntValue = pluginValueSet.intValue(8018);
                final String strStringValue2 = pluginValueSet.stringValue(8019);
                Map map = (Map) pluginValueSet.objectValue(8020, Map.class);
                final HashMap map2 = new HashMap();
                if (map != null) {
                    map2.putAll(map);
                }
                com.bytedance.msdk.api.cw.j jVar = new com.bytedance.msdk.api.cw.j() { // from class: com.bytedance.msdk.cw.j.tl.1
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
                        return fIntValue;
                    }
                };
                com.bytedance.sdk.gromore.j.j.up.r.j(jVar, "GMRewardAd reward verify");
                os().j(jVar);
            }
        } else if (i == 1017) {
            if (this.ae instanceof com.bytedance.msdk.api.r.j.tl.j) {
                int iIntValue = 0;
                if (pluginValueSet != null) {
                    iIntValue = pluginValueSet.intValue(8014, 0);
                    strStringValue = pluginValueSet.stringValue(8015);
                } else {
                    strStringValue = "";
                }
                os().j(new com.bytedance.msdk.api.j(iIntValue, strStringValue));
            }
        } else if (i == 8232) {
            if (this.tl instanceof com.bytedance.msdk.api.r.j.tl.j) {
                to().j_();
            }
        } else if (i == 8233) {
            if (this.tl instanceof com.bytedance.msdk.api.r.j.tl.j) {
                to().cw();
            }
        } else if (i == 8234) {
            if (this.tl instanceof com.bytedance.msdk.api.r.j.tl.j) {
                to().up();
            }
        } else if (i == 8235) {
            if (this.tl instanceof com.bytedance.msdk.api.r.j.tl.j) {
                to().r();
            }
        } else if (i == 8236) {
            if (this.tl instanceof com.bytedance.msdk.api.r.j.tl.j) {
                to().m();
            }
        } else if (i == 8237) {
            if (this.tl instanceof com.bytedance.msdk.api.r.j.tl.j) {
                to().i_();
            }
        } else if (i == 8238) {
            if (this.tl instanceof com.bytedance.msdk.api.r.j.tl.j) {
                final boolean zBooleanValue2 = pluginValueSet.booleanValue(8017);
                final float fIntValue2 = pluginValueSet.intValue(8018);
                final String strStringValue3 = pluginValueSet.stringValue(8019);
                Map map3 = (Map) pluginValueSet.objectValue(8020, Map.class);
                final HashMap map4 = new HashMap();
                if (map3 != null) {
                    map4.putAll(map3);
                }
                com.bytedance.msdk.api.cw.j jVar2 = new com.bytedance.msdk.api.cw.j() { // from class: com.bytedance.msdk.cw.j.tl.2
                    @Override // com.bytedance.msdk.api.cw.j
                    public String cw() {
                        return strStringValue3;
                    }

                    @Override // com.bytedance.msdk.api.cw.j
                    public boolean j() {
                        return zBooleanValue2;
                    }

                    @Override // com.bytedance.msdk.api.cw.j
                    public Map<String, Object> r() {
                        return map4;
                    }

                    @Override // com.bytedance.msdk.api.cw.j
                    public float xt() {
                        return fIntValue2;
                    }
                };
                com.bytedance.sdk.gromore.j.j.up.r.j(jVar2, "GMRewardAd play again reward verify");
                to().j(jVar2);
            }
        } else if (i == 8111) {
            j(pluginValueSet.doubleValue(8016));
        }
        return (T) com.bytedance.msdk.core.av.j.j(cls);
    }
}
