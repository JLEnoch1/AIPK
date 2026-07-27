package com.bytedance.j.xt.m;

import android.os.Handler;
import android.text.TextUtils;
import com.bytedance.j.xt.tl;
import com.bytedance.j.xt.tl.oq;

/* JADX INFO: loaded from: classes2.dex */
public class xt extends j {
    xt(Handler handler, long j, long j2) {
        super(handler, j, j2);
    }

    @Override // java.lang.Runnable
    public void run() {
        String strUp = tl.j().up();
        if (TextUtils.isEmpty(strUp) || "0".equals(strUp)) {
            j(cw());
            oq.j("[DeviceIdTask] did is null, continue check.");
        } else {
            tl.cw().j(strUp);
            oq.j("[DeviceIdTask] did is ".concat(String.valueOf(strUp)));
        }
    }
}
