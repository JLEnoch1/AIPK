package com.bytedance.j.xt.r;

import android.content.Context;
import com.bytedance.j.xt.tl.r;
import com.bytedance.j.xt.up.j.up;

/* JADX INFO: loaded from: classes2.dex */
public class cw implements xt {
    private Context j;

    public cw(Context context) {
        this.j = context;
    }

    @Override // com.bytedance.j.xt.r.xt
    public void j(long j, Thread thread, Throwable th) throws Throwable {
        com.bytedance.j.xt.cw.j jVarJ = com.bytedance.j.xt.cw.j.j(j, this.j, thread, th);
        Context context = this.j;
        com.bytedance.j.xt.cw cwVar = com.bytedance.j.xt.cw.JAVA;
        r.j(context, cwVar.j(), Thread.currentThread().getName());
        com.bytedance.j.xt.ae.j.j().j(up.j().j(cwVar, jVarJ).j());
    }

    @Override // com.bytedance.j.xt.r.xt
    public boolean j(Throwable th) {
        return true;
    }
}
