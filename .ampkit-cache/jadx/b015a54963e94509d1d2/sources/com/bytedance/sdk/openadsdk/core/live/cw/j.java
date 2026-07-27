package com.bytedance.sdk.openadsdk.core.live.cw;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.jy.cw;
import com.bytedance.sdk.openadsdk.core.jy.m;
import com.bytedance.sdk.openadsdk.core.tj;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private String j = "";

    public j j(String str) {
        this.j = str;
        return this;
    }

    public void j(final Context context, final n nVar) {
        if (nVar == null || nVar.m125if() == null || TextUtils.isEmpty(nVar.m125if().xt())) {
            return;
        }
        tj.m().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.live.cw.j.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse(nVar.m125if().xt()));
                    intent.addFlags(268435456);
                    if (com.bytedance.sdk.component.utils.xt.j(context, intent, null, TextUtils.equals("main", UMModuleRegister.INNER))) {
                        cw.j(nVar, j.this.j, "deeplink_success_realtime", (Throwable) null);
                    } else {
                        cw.j(nVar, j.this.j, "deeplink_fail_realtime", (Throwable) null);
                    }
                    HashMap map = new HashMap();
                    map.put("source", "LiveDoubleOpenProcessor");
                    cw.tl(nVar, j.this.j, "open_url_app", map);
                    m.j().j(nVar, j.this.j, false);
                } catch (Throwable th) {
                    vl.j(th);
                }
            }
        }, 50L);
    }
}
