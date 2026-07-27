package com.bytedance.j.cw.j.xt;

import com.bytedance.j.cw.j.xt.xt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public abstract class cw implements xt, Comparable<cw>, Runnable {
    private xt.j j = xt.j.NORMAL;
    private String xt = UUID.randomUUID().toString() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + String.valueOf(System.nanoTime());

    public xt.j j() {
        return this.j;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public int compareTo(cw cwVar) {
        if (j().j() < cwVar.j().j()) {
            return 1;
        }
        return j().j() > cwVar.j().j() ? -1 : 0;
    }
}
