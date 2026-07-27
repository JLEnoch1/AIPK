package com.bytedance.msdk.cw.j;

import android.app.Activity;
import com.bykv.vk.openvk.api.proto.PluginValueSet;

/* JADX INFO: loaded from: classes2.dex */
public class m extends r {
    public m(com.bytedance.msdk.cw.m.xt.j jVar) {
        super(jVar);
    }

    private com.bytedance.msdk.api.r.j.up.j os() {
        return (com.bytedance.msdk.api.r.j.up.j) this.ae;
    }

    @Override // com.bytedance.msdk.xt.cw
    public void j(Activity activity, Object obj, String str) {
        super.j(activity, obj, str);
        if (((r) this).g != null) {
            ((r) this).g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8113).j(Void.class).j(20033, activity).xt());
        }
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
            os().j();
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
            os().xt();
            return null;
        }
        if (i == 1014) {
            if (os() == null) {
                return null;
            }
            os().cw();
            return null;
        }
        if (i == 1015) {
            if (os() == null) {
                return null;
            }
            os().r();
            return null;
        }
        if (i != 1016 || os() == null) {
            return null;
        }
        os().up();
        return null;
    }
}
