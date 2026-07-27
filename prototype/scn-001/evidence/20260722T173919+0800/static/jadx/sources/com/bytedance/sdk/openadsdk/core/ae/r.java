package com.bytedance.sdk.openadsdk.core.ae;

import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.tools.LogAdapter;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes3.dex */
public class r {
    private static r up = new r();
    private int cw;
    private n j;
    private volatile com.bytedance.sdk.component.j r;
    private int xt;

    private String cw() {
        n nVar = this.j;
        return nVar != null ? com.bytedance.sdk.component.utils.j.j(nVar.tv()).toString() : "";
    }

    public static r j() {
        return up;
    }

    private boolean xt() {
        this.r = LogAdapter.j;
        return this.r != null;
    }

    public r j(n nVar) {
        if (xt()) {
            this.j = nVar;
        }
        return this;
    }

    public r xt(int i) {
        if (xt()) {
            this.cw = i;
        }
        return this;
    }

    public r j(int i) {
        if (xt()) {
            this.xt = i;
        }
        return this;
    }

    public void j(Thread thread, Throwable th) {
        String str;
        if (xt()) {
            if (thread != null) {
                str = thread.getName() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + thread.getId();
            } else {
                str = "";
            }
            this.r.j(str, "-------fatal----------");
            this.r.j(str, "last show rit:" + this.cw);
            this.r.j(str, "last show adtype:" + this.xt);
            this.r.j(str, cw());
            this.r.j(str, th);
            this.r.j(str, "-------finish----------");
            LogAdapter.j.j().j();
        }
    }
}
