package com.bytedance.sdk.openadsdk.core.qv.cw.cw;

import android.content.Context;
import com.bytedance.sdk.component.utils.a;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.component.utils.ws;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.tj;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j {
    protected int cw;
    protected Context j;
    protected boolean r = true;
    protected n xt;

    abstract boolean cw();

    public void j(Context context) {
        this.j = context;
    }

    protected boolean r() {
        int iCw = ws.cw(this.j);
        n nVar = this.xt;
        if (nVar == null) {
            return false;
        }
        int iAz = tj.az(nVar);
        if (iAz == -1) {
            return !oq.i().cw(iCw);
        }
        if (iAz == 0) {
            return false;
        }
        if (iAz != 2) {
            if (iAz != 3) {
                if (oq.i().cw(iCw)) {
                    return false;
                }
                com.bytedance.sdk.openadsdk.core.tj.up upVarBy = this.xt.by();
                if (((upVarBy == null || upVarBy.ae() <= 0) ? 104857600 : upVarBy.ae()) <= tj.av(this.xt)) {
                    return false;
                }
            }
        } else if (iCw == 4) {
            return false;
        }
        return true;
    }

    public int xt() {
        return this.cw;
    }

    public void j(n nVar) {
        this.xt = nVar;
    }

    public void j(boolean z) {
        this.r = z;
    }

    public boolean j() {
        Context context;
        if (this.xt == null || (context = this.j) == null) {
            return true;
        }
        if (!this.r) {
            return false;
        }
        if (ws.cw(context) == 0) {
            try {
                Context context2 = this.j;
                a.j(context2, kt.j(context2, "tt_no_network"), 0);
            } catch (Throwable unused) {
            }
        }
        boolean zCw = cw();
        if (zCw) {
            m.j = true;
            m.cw = true;
        }
        return zCw;
    }
}
