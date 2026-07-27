package com.bytedance.sdk.openadsdk.core.qv.cw;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity;
import com.bytedance.sdk.openadsdk.core.ed;
import com.bytedance.sdk.openadsdk.core.multipro.xt.j;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.n;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public abstract class cw implements com.bytedance.sdk.openadsdk.core.qv.xt.cw {
    protected boolean j = true;
    protected WeakReference<j.InterfaceC0343j> xt;

    private String m() {
        j.InterfaceC0343j interfaceC0343j;
        com.bytedance.sdk.openadsdk.core.multipro.xt.j jVarLa;
        WeakReference<j.InterfaceC0343j> weakReference = this.xt;
        if (weakReference == null || (interfaceC0343j = weakReference.get()) == null || (jVarLa = interfaceC0343j.la()) == null) {
            return null;
        }
        return jVarLa.j().toString();
    }

    public int ae() {
        return hashCode();
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void j(j.InterfaceC0343j interfaceC0343j) {
        this.xt = new WeakReference<>(interfaceC0343j);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void xt(boolean z) {
        this.j = z;
    }

    protected boolean j(Context context, n nVar, String str) {
        if (!this.j || !com.bytedance.sdk.openadsdk.core.rn.m.j(nVar) || !ed.j(context, nVar, uf.xt(str), str, m())) {
            return false;
        }
        TTNativePageActivity.j(this);
        return true;
    }
}
