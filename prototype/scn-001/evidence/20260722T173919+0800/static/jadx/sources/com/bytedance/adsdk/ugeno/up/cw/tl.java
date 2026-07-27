package com.bytedance.adsdk.ugeno.up.cw;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.m.g;
import com.bytedance.adsdk.ugeno.up.qv;

/* JADX INFO: loaded from: classes2.dex */
public class tl extends xt implements g.j {
    private int qv;
    private Handler vl;

    public tl(Context context) {
        super(context);
        this.qv = 500;
        this.vl = new g(Looper.getMainLooper(), this);
    }

    @Override // com.bytedance.adsdk.ugeno.up.cw.xt
    public boolean j(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        MotionEvent motionEvent = (MotionEvent) objArr[0];
        this.qv = com.bytedance.adsdk.ugeno.m.cw.j(this.up.get("delay"), 500);
        return j(this.xt, motionEvent);
    }

    private boolean j(com.bytedance.adsdk.ugeno.xt.cw cwVar, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.vl.sendEmptyMessageDelayed(1101, this.qv);
            return false;
        }
        if (action != 1 && action != 3) {
            return false;
        }
        this.vl.removeMessages(1101);
        return false;
    }

    @Override // com.bytedance.adsdk.ugeno.m.g.j
    public void j(Message message) {
        if (message.what != 1101) {
            return;
        }
        qv qvVar = this.j;
        if (qvVar != null) {
            qvVar.j(this.xt, this.m, this.cw.xt());
        }
        Handler handler = this.vl;
        if (handler != null) {
            handler.removeMessages(1101);
        }
    }
}
