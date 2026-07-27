package com.bytedance.sdk.openadsdk.core.ch.cw;

import android.content.Context;
import com.bytedance.sdk.component.utils.ws;
import com.bytedance.sdk.openadsdk.ats.cw;
import com.bytedance.sdk.openadsdk.core.ch.g;
import com.bytedance.sdk.openadsdk.core.ch.tl;
import com.bytedance.sdk.openadsdk.core.ch.xt;
import com.bytedance.sdk.openadsdk.core.v;
import com.umeng.analytics.pro.bt;
import java.util.Calendar;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j extends g implements xt {
    private static volatile j j;
    private AtomicBoolean xt = new AtomicBoolean(false);

    private j() {
    }

    public static j cw() {
        if (j == null) {
            synchronized (j.class) {
                if (j == null) {
                    j = new j();
                }
            }
        }
        return j;
    }

    public static String r() {
        return "q_" + Calendar.getInstance().get(11) + (ws.r(v.getContext()) ? "w" : bt.aD);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ch.xt
    public String j() {
        return "network";
    }

    @Override // com.bytedance.sdk.openadsdk.core.ch.xt
    public String j(String str) {
        return cw.xt(j()).xt(r(), "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.ch.g
    public void j(int i, tl tlVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.ch.g
    public JSONObject xt(Context context) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ch.g
    public boolean xt() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ch.xt
    public void j(String str, String str2) {
        cw.xt(j()).j(str, str2);
    }
}
