package com.bytedance.adsdk.ugeno.up.cw;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.m.g;
import com.bytedance.adsdk.ugeno.up.qv;

/* JADX INFO: loaded from: classes2.dex */
public class ae extends xt implements g.j {
    private Handler jy;
    private int qv;
    private boolean vl;

    public ae(Context context) {
        super(context);
        this.qv = 500;
        this.jy = new g(Looper.getMainLooper(), this);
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
        qv qvVar;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.jy.sendEmptyMessageDelayed(1102, this.qv);
        } else {
            if (action == 1) {
                if (this.vl && (qvVar = this.j) != null) {
                    qvVar.j(this.xt, this.m, this.cw.xt());
                    this.vl = false;
                    Handler handler = this.jy;
                    if (handler != null) {
                        handler.removeMessages(1102);
                    }
                    return true;
                }
                Handler handler2 = this.jy;
                if (handler2 != null) {
                    handler2.removeMessages(1102);
                }
                this.vl = false;
                return false;
            }
            if (action == 3) {
                Handler handler3 = this.jy;
                if (handler3 != null) {
                    handler3.removeMessages(1102);
                }
                this.vl = false;
            }
        }
        return true;
    }

    @Override // com.bytedance.adsdk.ugeno.m.g.j
    public void j(Message message) {
        if (message.what != 1102) {
            return;
        }
        this.vl = true;
        Handler handler = this.jy;
        if (handler != null) {
            handler.removeMessages(1102);
        }
    }
}
