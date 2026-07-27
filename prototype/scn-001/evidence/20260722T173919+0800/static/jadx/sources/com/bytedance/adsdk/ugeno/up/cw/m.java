package com.bytedance.adsdk.ugeno.up.cw;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.adsdk.ugeno.m.g;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class m extends xt implements g.j {
    private Handler jy;
    private int qv;
    private int vl;
    private int ws;

    public m(Context context) {
        super(context);
        this.vl = 0;
        this.jy = new g(Looper.getMainLooper(), this);
        this.ws = 0;
    }

    @Override // com.bytedance.adsdk.ugeno.up.cw.xt
    public boolean j(Object... objArr) {
        Map<String, String> map = this.up;
        if (map != null) {
            int iJ = com.bytedance.adsdk.ugeno.m.cw.j(map.get("loop"), 0);
            this.qv = iJ;
            if (iJ <= 0) {
                this.ws = -1;
            } else {
                this.ws = iJ;
            }
            this.vl = com.bytedance.adsdk.ugeno.m.cw.j(this.up.get("duration"), 0);
        }
        this.jy.sendEmptyMessageDelayed(1001, this.vl);
        return true;
    }

    @Override // com.bytedance.adsdk.ugeno.m.g.j
    public void j(Message message) {
        int i;
        int i2;
        if (message.what != 1001) {
            return;
        }
        this.j.j(this.xt, this.m, this.cw.xt());
        int i3 = this.ws - 1;
        this.ws = i3;
        if (i3 < 0 && (i2 = this.vl) != 0) {
            this.jy.sendEmptyMessageDelayed(1001, i2);
        } else if (i3 > 0 && (i = this.vl) != 0) {
            this.jy.sendEmptyMessageDelayed(1001, i);
        } else {
            this.jy.removeMessages(1001);
        }
    }
}
