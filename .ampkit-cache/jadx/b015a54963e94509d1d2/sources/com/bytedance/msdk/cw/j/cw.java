package com.bytedance.msdk.cw.j;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.msdk.api.r.j.ae.oq;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class cw extends r {
    public cw(com.bytedance.msdk.cw.m.xt.j jVar) {
        super(jVar);
    }

    private com.bytedance.msdk.api.r.j.j.j os() {
        return (com.bytedance.msdk.api.r.j.j.j) this.ae;
    }

    @Override // com.bytedance.msdk.xt.cw
    public View g() {
        if (((r) this).g == null) {
            return super.g();
        }
        Object objApply = ((r) this).g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(6081).j(View.class).xt());
        if (objApply instanceof View) {
            return (View) objApply;
        }
        return null;
    }

    @Override // com.bytedance.msdk.xt.cw
    public void j(Activity activity, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, oq oqVar, List<View> list4) {
        if (((r) this).g != null) {
            ((r) this).g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8159).j(Void.class).j(20033, activity).j(8067, viewGroup).j(8068, list).j(8069, list2).j(8070, list3).j(8071, oq.j(oqVar)).xt());
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public boolean kt() {
        try {
            if (((r) this).g != null) {
                Object objApply = ((r) this).g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8135).j(Boolean.class).xt());
                if (objApply instanceof Boolean) {
                    return ((Boolean) objApply).booleanValue();
                }
                return false;
            }
        } catch (Exception unused) {
        }
        return super.kt();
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
        if (i == 1008) {
            if (!(this.ae instanceof com.bytedance.msdk.api.r.j.j.j)) {
                return null;
            }
            os().xt(null);
            return null;
        }
        if (i != 1009) {
            if (i != 1014) {
                if (i == 1016) {
                    boolean z = this.ae instanceof com.bytedance.msdk.api.r.j.j.j;
                } else if (i == 8111) {
                    j(pluginValueSet.doubleValue(8016));
                } else if (i == 8140) {
                    String strStringValue = pluginValueSet.stringValue(8045);
                    String strStringValue2 = pluginValueSet.stringValue(8046);
                    int iIntValue = pluginValueSet.intValue(8047);
                    String strStringValue3 = pluginValueSet.stringValue(8048);
                    String strStringValue4 = pluginValueSet.stringValue(8049);
                    String strStringValue5 = pluginValueSet.stringValue(8050);
                    int iIntValue2 = pluginValueSet.intValue(8051);
                    int iIntValue3 = pluginValueSet.intValue(8052);
                    List<String> list = (List) pluginValueSet.objectValue(8053, List.class);
                    String strStringValue6 = pluginValueSet.stringValue(8054);
                    boolean zBooleanValue = pluginValueSet.booleanValue(8055);
                    String strStringValue7 = pluginValueSet.stringValue(8056);
                    String strStringValue8 = pluginValueSet.stringValue(8057);
                    Object objObjectValue = pluginValueSet.objectValue(8036, Object.class);
                    String strStringValue9 = pluginValueSet.stringValue(8058);
                    double dDoubleValue = pluginValueSet.doubleValue(8016);
                    boolean zBooleanValue2 = pluginValueSet.booleanValue(8033);
                    int iIntValue4 = pluginValueSet.intValue(8060);
                    String strStringValue10 = pluginValueSet.stringValue(8061);
                    String strStringValue11 = pluginValueSet.stringValue(8061);
                    long jLongValue = pluginValueSet.longValue(8078);
                    String strStringValue12 = pluginValueSet.stringValue(8079);
                    Map<String, String> map = (Map) pluginValueSet.objectValue(8427, Map.class);
                    String strStringValue13 = pluginValueSet.stringValue(8080);
                    String strStringValue14 = pluginValueSet.stringValue(8081);
                    double dDoubleValue2 = pluginValueSet.doubleValue(8082);
                    int iIntValue5 = pluginValueSet.intValue(8059);
                    String strStringValue15 = pluginValueSet.stringValue(8551);
                    String strStringValue16 = pluginValueSet.stringValue(8559);
                    la(strStringValue);
                    gq(strStringValue2);
                    kt(iIntValue);
                    a(strStringValue3);
                    rn(strStringValue4);
                    l(strStringValue5);
                    mi(iIntValue2);
                    w(iIntValue3);
                    j(list);
                    h(strStringValue6);
                    tl(zBooleanValue);
                    f(strStringValue7);
                    v(strStringValue8);
                    if (TextUtils.equals(ff(), MediationConstant.ADN_BAIDU)) {
                        j(MediationConstant.BAIDU_DISLIKE_INFO, objObjectValue);
                    }
                    ws(strStringValue9);
                    j(dDoubleValue);
                    ae(zBooleanValue2);
                    qv(iIntValue4);
                    vl(iIntValue5);
                    p(strStringValue10);
                    tj(strStringValue11);
                    xt(jLongValue);
                    x(strStringValue12);
                    up(map);
                    ch(strStringValue13);
                    s(strStringValue14);
                    r(dDoubleValue2);
                    vl(strStringValue15);
                    oq(strStringValue16);
                } else if (i == 8207) {
                    ws(pluginValueSet.stringValue(8058));
                }
            } else if (this.ae instanceof com.bytedance.msdk.api.r.j.j.j) {
                com.bytedance.msdk.cw.m.xt.j jVar = ((r) this).oq;
                if (jVar != null) {
                    com.bytedance.msdk.core.xt.j.j(jVar.xt());
                }
                os().f_();
            }
        } else if (this.ae instanceof com.bytedance.msdk.api.r.j.j.j) {
            os().j((View) null);
            return null;
        }
        return null;
    }
}
