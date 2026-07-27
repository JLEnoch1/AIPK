package com.bytedance.sdk.openadsdk.ae;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.v;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private static volatile j j;

    private j() {
    }

    public static j j() {
        if (j == null) {
            synchronized (j.class) {
                if (j == null) {
                    j = new j();
                }
            }
        }
        return j;
    }

    private void xt(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Intent intent = new Intent("com.bytedance.minigame.preload.action");
            r rVarJ = xt.j().j(context);
            intent.putExtra("key_preload_info", cw.j(rVarJ.xt, rVarJ.j, str));
            intent.putExtra("key_preload_code", rVarJ.cw);
            context.sendBroadcast(intent);
            vl.r("onPreloadFinish", "tryPreload finish1");
        } catch (Exception unused) {
        }
    }

    public void j(Context context, String str) {
        if (!v.xt().ae() || TextUtils.isEmpty(str)) {
            return;
        }
        j().xt(context, str);
    }
}
