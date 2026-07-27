package com.bytedance.sdk.component.tl.xt.up;

import com.xiaomi.mipush.sdk.Constants;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public abstract class xt implements Comparable<xt>, Runnable {
    private String cw;
    private int j = 5;
    private String xt = UUID.randomUUID().toString() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + String.valueOf(System.nanoTime());

    public xt(String str) {
        this.cw = str;
    }

    public void j(int i) {
        this.j = i;
    }

    public int j() {
        return this.j;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public int compareTo(xt xtVar) {
        if (j() < xtVar.j()) {
            return 1;
        }
        return j() >= xtVar.j() ? -1 : 0;
    }
}
