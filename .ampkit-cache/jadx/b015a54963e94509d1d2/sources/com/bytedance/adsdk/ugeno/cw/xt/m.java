package com.bytedance.adsdk.ugeno.cw.xt;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.adsdk.ugeno.cw.av;
import com.bytedance.adsdk.ugeno.cw.w;
import com.bytedance.adsdk.ugeno.m.g;
import com.bytedance.sdk.component.utils.vl;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class m implements g.j {
    private Handler ae = new g(Looper.getMainLooper(), this);
    private w cw;
    private boolean j;
    private com.bytedance.adsdk.ugeno.xt.cw m;
    private Context r;
    private av up;
    private int xt;

    public m(Context context, av avVar, com.bytedance.adsdk.ugeno.xt.cw cwVar) {
        this.r = context;
        this.up = avVar;
        this.m = cwVar;
    }

    public void j(w wVar) {
        this.cw = wVar;
    }

    public void j() {
        av avVar = this.up;
        if (avVar == null) {
            return;
        }
        JSONObject jSONObjectCw = avVar.cw();
        try {
            this.xt = Integer.parseInt(com.bytedance.adsdk.ugeno.r.xt.j(jSONObjectCw.optString("interval", "8000"), this.m.oq()));
            this.j = jSONObjectCw.optBoolean("repeat");
            this.ae.sendEmptyMessageDelayed(1001, this.xt);
        } catch (NumberFormatException e) {
            vl.j(e);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.m.g.j
    public void j(Message message) {
        if (message.what != 1001) {
            return;
        }
        w wVar = this.cw;
        if (wVar != null) {
            av avVar = this.up;
            com.bytedance.adsdk.ugeno.xt.cw cwVar = this.m;
            wVar.j(avVar, cwVar, cwVar);
        }
        if (this.j) {
            this.ae.sendEmptyMessageDelayed(1001, this.xt);
        } else {
            this.ae.removeMessages(1001);
        }
    }
}
