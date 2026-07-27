package com.bytedance.sdk.openadsdk.core.v;

import android.annotation.SuppressLint;
import android.content.Context;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bytedance.sdk.component.g.j;
import com.bytedance.sdk.openadsdk.core.tj.gq;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.v.j;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class up {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile up j;
    private com.bytedance.sdk.openadsdk.ws.j.j cw;
    private final com.bytedance.sdk.component.g.j r;
    private Context xt;

    private up(Context context) {
        this.xt = context == null ? v.getContext() : context.getApplicationContext();
        j.C0286j c0286j = new j.C0286j();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        com.bytedance.sdk.component.g.j jVarJ = c0286j.j(ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT, timeUnit).xt(ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT, timeUnit).cw(ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT, timeUnit).j(new j.C0365j()).j(gq.j()).j(gq.xt()).j(true).j();
        this.r = jVarJ;
        com.bytedance.sdk.component.xt.j.r rVarJ = jVarJ.m().j();
        if (rVarJ != null) {
            rVarJ.j(32);
            rVarJ.xt(com.bytedance.sdk.openadsdk.core.cw.cw.j().up());
        }
    }

    public static up j() {
        if (j == null) {
            synchronized (up.class) {
                if (j == null) {
                    com.bytedance.sdk.component.xt.j.j.j.j().j(com.bytedance.sdk.openadsdk.core.cw.cw.j().m() != 2);
                    j = new up(v.getContext());
                }
            }
        }
        return j;
    }

    private void r() {
        if (this.cw == null) {
            this.cw = new com.bytedance.sdk.openadsdk.ws.j.j();
        }
    }

    public com.bytedance.sdk.openadsdk.ws.j.j cw() {
        r();
        return this.cw;
    }

    public com.bytedance.sdk.component.g.j xt() {
        return this.r;
    }
}
