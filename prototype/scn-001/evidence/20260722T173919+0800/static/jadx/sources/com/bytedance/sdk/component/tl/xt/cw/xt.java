package com.bytedance.sdk.component.tl.xt.cw;

import com.bytedance.sdk.component.tl.j.r;
import com.bytedance.sdk.component.tl.j.up;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    public static void j(AtomicLong atomicLong, int i, up upVar) {
        r rVarR = upVar.r();
        if (rVarR == null || !rVarR.cw() || atomicLong == null) {
            return;
        }
        atomicLong.getAndAdd(i);
    }
}
