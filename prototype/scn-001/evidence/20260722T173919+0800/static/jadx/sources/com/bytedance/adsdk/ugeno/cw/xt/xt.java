package com.bytedance.adsdk.ugeno.cw.xt;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.cw.av;
import com.bytedance.adsdk.ugeno.cw.jy;
import com.bytedance.adsdk.ugeno.cw.w;
import com.bytedance.adsdk.ugeno.m.g;
import com.bytedance.sdk.component.utils.vl;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements g.j {
    private Context cw;
    private int j;
    private Handler m = new g(Looper.getMainLooper(), this);
    private av r;
    private com.bytedance.adsdk.ugeno.xt.cw up;
    private w xt;

    public xt(Context context, av avVar, com.bytedance.adsdk.ugeno.xt.cw cwVar) {
        this.cw = context;
        this.r = avVar;
        this.up = cwVar;
    }

    public void j(w wVar) {
        this.xt = wVar;
    }

    public void j() {
        av avVar = this.r;
        if (avVar == null) {
            return;
        }
        try {
            int i = Integer.parseInt(com.bytedance.adsdk.ugeno.r.xt.j(avVar.cw().optString("delay"), this.up.oq()));
            this.j = i;
            this.m.sendEmptyMessageDelayed(1001, i);
        } catch (NumberFormatException e) {
            vl.j(e);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.m.g.j
    public void j(Message message) {
        if (message.what != 1001) {
            return;
        }
        JSONObject jSONObjectCw = this.r.cw();
        if (TextUtils.equals(jSONObjectCw.optString("type"), "onAnimation")) {
            String strOptString = jSONObjectCw.optString("nodeId");
            com.bytedance.adsdk.ugeno.xt.cw cwVar = this.up;
            com.bytedance.adsdk.ugeno.xt.cw cwVarR = cwVar.xt(cwVar).r(strOptString);
            new jy(cwVarR.g(), com.bytedance.adsdk.ugeno.cw.j.j(jSONObjectCw.optJSONObject("animatorSet"), cwVarR)).j();
        } else {
            w wVar = this.xt;
            if (wVar != null) {
                av avVar = this.r;
                com.bytedance.adsdk.ugeno.xt.cw cwVar2 = this.up;
                wVar.j(avVar, cwVar2, cwVar2);
            }
        }
        this.m.removeMessages(1001);
    }
}
