package com.bytedance.sdk.openadsdk.core.g.j.j.j;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.CountDownTimer;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.tj;
import com.netease.nimlib.sdk.SDKOptions;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ae implements com.bytedance.sdk.openadsdk.core.g.j.j.j {
    private n cw;
    private com.bytedance.sdk.openadsdk.core.tj.up j;
    private String r;
    private Context xt;

    public ae(com.bytedance.sdk.openadsdk.core.tj.up upVar, Context context) {
        this.j = upVar;
        this.xt = context;
    }

    private void xt() {
        new CountDownTimer(SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL, SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL) { // from class: com.bytedance.sdk.openadsdk.core.g.j.j.j.ae.1
            @Override // android.os.CountDownTimer
            public void onFinish() {
                if (oq.i() == null || oq.i().j()) {
                    ae.this.j(true);
                } else {
                    ae.this.j(false);
                }
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j) {
            }
        }.start();
    }

    public void j(n nVar) {
        this.cw = nVar;
    }

    public void j(String str) {
        this.r = str;
    }

    public boolean xt(String str) {
        if (this.xt == null) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            intent.addFlags(268435456);
            intent.putExtra("open_url", str);
            com.bytedance.sdk.component.utils.xt.startActivity(this.xt, intent, TextUtils.equals("main", UMModuleRegister.INNER));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.g.j.j.j
    public boolean j(Map<String, Object> map) {
        return j();
    }

    private boolean j() {
        com.bytedance.sdk.openadsdk.core.tj.up upVar = this.j;
        if (upVar == null) {
            return false;
        }
        String strJ = upVar.j();
        if (tj.m(this.cw) != 3 || TextUtils.isEmpty(strJ)) {
            return false;
        }
        boolean zXt = xt(strJ);
        if (zXt) {
            xt();
        } else {
            j(false);
        }
        return zXt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(boolean z) {
        if (z) {
            com.bytedance.sdk.openadsdk.core.jy.cw.xt(this.cw, this.r, "quickapp_success");
        } else {
            com.bytedance.sdk.openadsdk.core.jy.cw.xt(this.cw, this.r, "quickapp_fail");
        }
    }
}
