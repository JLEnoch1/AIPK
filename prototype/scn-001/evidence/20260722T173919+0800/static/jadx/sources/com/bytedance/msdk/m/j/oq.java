package com.bytedance.msdk.m.j;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class oq extends r {
    protected String j;

    public oq() {
        super(null);
        com.bytedance.msdk.core.oq.j jVarAe = ae();
        if (jVarAe != null) {
            this.j = jVarAe.j();
        }
        if (TextUtils.isEmpty(this.j)) {
            this.j = com.bytedance.msdk.core.j.qv().vl();
        }
    }

    public static oq g() {
        return com.bytedance.msdk.core.j.qv().uf() ? new qv() : new g();
    }

    public static oq xt(com.bytedance.msdk.api.r.qv qvVar) {
        return com.bytedance.msdk.core.j.qv().uf() ? new qv(qvVar) : new g(qvVar);
    }

    @Override // com.bytedance.msdk.m.j.cw
    protected String cw() {
        if (!TextUtils.isEmpty(this.j)) {
            return "";
        }
        com.bytedance.msdk.core.oq.j jVarAe = ae();
        if (jVarAe != null) {
            this.j = jVarAe.j();
        }
        return TextUtils.isEmpty(this.j) ? "appId为空" : "";
    }

    @Override // com.bytedance.msdk.m.j.cw
    protected Map<String, Object> j() {
        HashMap map = new HashMap();
        map.put("app_id", this.j);
        map.put("pangle_app_name", com.bytedance.msdk.core.j.qv().tj());
        map.put("pangle_is_pangle_paid", Boolean.valueOf(com.bytedance.msdk.core.j.qv().az()));
        map.put("pangle_title_bar_theme", Integer.valueOf(com.bytedance.msdk.core.j.qv().f()));
        map.put("pangle_is_pangle_allow_show_notify", Boolean.valueOf(com.bytedance.msdk.core.j.qv().ws()));
        map.put("pangle_is_pangle_allow_show_page_when_screen_lock", Boolean.valueOf(com.bytedance.msdk.core.j.qv().kt()));
        map.put("pangle_direct_download_networktype", com.bytedance.msdk.core.j.qv().mi());
        map.put("pangle_need_clear_task_reset", com.bytedance.msdk.core.j.qv().v());
        map.put("pangle_keywords", com.bytedance.msdk.core.j.qv().a());
        map.put("pangle_support_multi_process", Boolean.valueOf(com.bytedance.msdk.core.j.qv().jy()));
        return map;
    }

    public oq(com.bytedance.msdk.api.r.qv qvVar) {
        super(qvVar);
        if (qvVar != null) {
            this.j = qvVar.cw();
        }
    }
}
