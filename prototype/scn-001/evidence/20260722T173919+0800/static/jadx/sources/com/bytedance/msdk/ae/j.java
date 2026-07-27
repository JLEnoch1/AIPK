package com.bytedance.msdk.ae;

import com.bytedance.msdk.core.xt;
import com.bytedance.msdk.tl.l;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    public static l cw() {
        return l.j("tt_sdk_mediation_mp_settings", xt.getContext());
    }

    public static l j() {
        return l.j("tt_sdk_new_settings_" + com.bytedance.msdk.core.j.qv().vl(), xt.getContext());
    }

    public static l m() {
        return l.j("sp_gm_sdk_init_" + com.bytedance.msdk.core.j.qv().vl(), xt.getContext());
    }

    public static l r() {
        return l.j("tt_sdk_adn_init_settings_" + com.bytedance.msdk.core.j.qv().vl(), xt.getContext());
    }

    public static l up() {
        return l.j("tt_sdk_gm_data_" + com.bytedance.msdk.core.j.qv().vl(), xt.getContext());
    }

    public static l xt() {
        return l.j("tt_sdk_app_common_settings_" + com.bytedance.msdk.core.j.qv().vl(), xt.getContext());
    }

    public static l j(int i) {
        return l.j("tt_sdk_rit_settings_" + com.bytedance.msdk.core.j.qv().vl() + HXBridgeUtil.UNDERLINE_STR + com.bytedance.msdk.xt.j.xt(i), xt.getContext());
    }
}
