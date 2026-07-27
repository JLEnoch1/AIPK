package com.bytedance.msdk.cw.j;

import android.app.Activity;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.umeng.analytics.pro.q;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class up extends r {
    public up(com.bytedance.msdk.cw.m.xt.j jVar) {
        super(jVar);
    }

    private com.bytedance.msdk.api.r.j.r.j os() {
        return (com.bytedance.msdk.api.r.j.r.j) this.ae;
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
            return (String) objApply;
        }
        return null;
    }

    @Override // com.bytedance.msdk.cw.j.r
    public <T> T j(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        String strStringValue;
        if (i == 8143) {
            return (T) Double.valueOf(t());
        }
        if (i == 8111) {
            if (pluginValueSet == null) {
                return null;
            }
            if (!m123if() && !yl()) {
                return null;
            }
            j(pluginValueSet.doubleValue(8016));
            return null;
        }
        int iIntValue = 0;
        if (i == 8129) {
            if (pluginValueSet == null) {
                return null;
            }
            ae(Boolean.valueOf(pluginValueSet.booleanValue(8033, false)).booleanValue());
            return null;
        }
        if (i == 1008) {
            if (os() == null) {
                return null;
            }
            os().g_();
            return null;
        }
        if (i == 1017) {
            if (os() == null) {
                return null;
            }
            if (pluginValueSet != null) {
                iIntValue = pluginValueSet.intValue(8014, 0);
                strStringValue = pluginValueSet.stringValue(8015);
            } else {
                strStringValue = "";
            }
            os().j(new com.bytedance.msdk.api.j(iIntValue, strStringValue));
            return null;
        }
        if (i == 1009) {
            if (os() == null) {
                return null;
            }
            os().h_();
            return null;
        }
        if (i == 1014) {
            if (os() == null) {
                return null;
            }
            os().cw();
            return null;
        }
        if (i == 1026) {
            if (os() == null) {
                return null;
            }
            os().r();
            return null;
        }
        if (i == 1021) {
            if (os() == null) {
                return null;
            }
            os().up();
            return null;
        }
        if (i == 1037) {
            if (os() == null) {
                return null;
            }
            os().m();
            return null;
        }
        if (i != 1018 || os() == null) {
            return null;
        }
        final boolean zBooleanValue = pluginValueSet.booleanValue(8017);
        final float fIntValue = pluginValueSet.intValue(8018);
        final String strStringValue2 = pluginValueSet.stringValue(8019);
        os().j(new com.bytedance.msdk.api.cw.j() { // from class: com.bytedance.msdk.cw.j.up.1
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
                return null;
            }

            @Override // com.bytedance.msdk.api.cw.j
            public float xt() {
                return fIntValue;
            }
        });
        return null;
    }
}
