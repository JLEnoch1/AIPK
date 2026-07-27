package com.bytedance.sdk.openadsdk.core.r;

import com.bytedance.sdk.component.utils.tl;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.oq;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private long cw;
    private int j = 10000;
    private Runnable r;
    private String xt;

    public xt(String str) {
        this.xt = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cw(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
    }

    public void xt(final Runnable runnable) {
        this.cw = System.currentTimeMillis();
        if (!j.up()) {
            xt(1);
            cw(runnable);
        } else if (oq.i().la()) {
            xt(2);
            j();
        } else if (j.j()) {
            tl.j().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.r.xt.1
                @Override // java.lang.Runnable
                public void run() {
                    if (oq.i().la()) {
                        xt.this.xt(2);
                        xt.this.j();
                    } else {
                        xt.this.xt(1);
                        xt.this.cw(runnable);
                    }
                }
            }, this.j);
        } else {
            xt(1);
            cw(runnable);
        }
    }

    public xt j(int i) {
        this.j = i <= 0 ? 10000 : i * 1000;
        return this;
    }

    public xt j(Runnable runnable) {
        this.r = runnable;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        Runnable runnable = this.r;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(">> tk: ");
        sb.append(this.xt);
        sb.append(i == 1 ? " run" : " cancel");
        sb.append(", isBst: true, tmgap: ");
        sb.append((System.currentTimeMillis() - this.cw) / 1000);
        if (i == 1) {
            vl.j("bstsdk", sb.toString());
        } else {
            vl.xt("bstsdk", sb.toString());
        }
    }
}
