package com.bytedance.msdk.r;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bytedance.msdk.tl.r.cw;
import com.bytedance.sdk.component.g.j;
import com.bytedance.sdk.component.xt.j.r;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class xt {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile xt j;
    private final com.bytedance.sdk.component.g.j cw;
    private Context xt;

    private xt(Context context) {
        Map<String, Object> map;
        this.xt = context == null ? com.bytedance.msdk.core.xt.getContext() : context.getApplicationContext();
        j.C0286j c0286j = new j.C0286j();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        j.C0286j c0286jJ = c0286j.j(ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT, timeUnit).xt(ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT, timeUnit).cw(ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT, timeUnit).j(true);
        if (cw.j() && (map = cw.j) != null) {
            Object obj = map.get("case_id");
            if ((obj instanceof String) && !TextUtils.isEmpty((String) obj)) {
                c0286jJ.j(new cw.j());
            }
        }
        com.bytedance.sdk.component.g.j jVarJ = c0286jJ.j();
        this.cw = jVarJ;
        r rVarJ = jVarJ.m().j();
        if (rVarJ != null) {
            rVarJ.j(16);
        }
    }

    public static xt j() {
        if (j == null) {
            synchronized (xt.class) {
                if (j == null) {
                    j = new xt(com.bytedance.msdk.core.xt.getContext());
                }
            }
        }
        return j;
    }

    public com.bytedance.sdk.component.g.j xt() {
        return this.cw;
    }
}
