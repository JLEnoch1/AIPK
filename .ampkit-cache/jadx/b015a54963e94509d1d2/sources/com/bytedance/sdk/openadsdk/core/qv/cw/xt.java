package com.bytedance.sdk.openadsdk.core.qv.cw;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.i;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class xt extends m {
    public xt(Context context, n nVar, String str, boolean z) {
        super(context, nVar, str, z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.cw.up
    public boolean m() {
        if (this.up.m125if() == null) {
            return false;
        }
        String strXt = this.up.m125if().xt();
        if (!TextUtils.isEmpty(strXt)) {
            i.j((String) null);
            Uri uri = Uri.parse(strXt);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            uf.xt(intent);
            if (this.i) {
                com.bytedance.sdk.openadsdk.core.jy.cw.xt(this.up, this.m, "lp_open_dpl", j(strXt));
            }
            try {
                Context context = getContext();
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                if (!j(this.m, "open_url_app", this.up)) {
                    HashMap map = new HashMap();
                    map.put("source", "AndroidRDMLicManager");
                    com.bytedance.sdk.openadsdk.core.jy.cw.tl(this.up, this.m, "open_url_app", map);
                }
                uf.j(this.i, this.up, this.m);
                com.bytedance.sdk.component.utils.xt.startActivity(context, intent, TextUtils.equals("main", UMModuleRegister.INNER));
                com.bytedance.sdk.openadsdk.core.jy.m.j().j(this.up, this.m, this.i);
                if (this.i) {
                    com.bytedance.sdk.openadsdk.core.jy.cw.cw(this.up, this.m, "lp_openurl");
                    com.bytedance.sdk.openadsdk.core.jy.cw.j(this.up, this.m, "lp_deeplink_success_realtime", (Throwable) null);
                } else {
                    com.bytedance.sdk.openadsdk.core.jy.cw.j(this.up, this.m, "deeplink_success_realtime", (Throwable) null);
                }
                return true;
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.core.jy.cw.cw(this.up, this.m, "open_fallback_download");
                if (this.i) {
                    com.bytedance.sdk.openadsdk.core.jy.cw.cw(this.up, this.m, "lp_openurl_failed");
                    j(this.up, this.m, "lp_deeplink_fail_realtime", th);
                } else {
                    j(this.up, this.m, "deeplink_fail_realtime", th);
                }
            }
        }
        if (this.ae.get() == 4 || this.ae.get() == 3) {
            return false;
        }
        if (this.g && !this.tl.get()) {
            return false;
        }
        this.g = true;
        if (j(this.m, "open_fallback_url", this.up)) {
            return false;
        }
        com.bytedance.sdk.openadsdk.core.jy.cw.tl(this.up, this.m, "open_fallback_url", null);
        return false;
    }
}
