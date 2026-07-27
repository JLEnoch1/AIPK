package com.bytedance.sdk.openadsdk.core.xt.j.j;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.qv.cw.up;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.n;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class j extends com.bytedance.sdk.openadsdk.core.xt.j.j {
    xt up = new xt();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.xt.j.j.j$j, reason: collision with other inner class name */
    public interface InterfaceC0376j {
        void j(View view, int i);
    }

    public void cw(boolean z) {
        this.up.cw(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.xt.j.j
    public int j(Map<String, Object> map, com.bytedance.sdk.openadsdk.core.xt.j.cw cwVar) {
        return 0;
    }

    public void j(int i) {
        this.up.xt(i);
    }

    public void r(boolean z) {
        this.up.xt(z);
    }

    public void xt(boolean z) {
        this.up.r(z);
    }

    protected void cw() {
        if (this.up.xt() && this.up.r()) {
            com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVarM = this.up.m();
            if (cwVarM instanceof up) {
                ((up) cwVarM).m(true);
            }
        }
    }

    public void j(Map<String, Object> map) {
        this.up.j(map);
    }

    protected void r() {
        if (this.up.r()) {
            com.bytedance.sdk.openadsdk.f.j.xt.j.j jVarUp = this.up.up();
            if (!uf.cw(this.j) || jVarUp == null) {
                return;
            }
            jVarUp.xt();
        }
    }

    protected void xt(int i) {
        if (this.up.r()) {
            this.up.j(i);
        }
    }

    public void j(String str) {
        this.up.j(str);
    }

    public void j(boolean z) {
        this.up.j(z);
    }

    public xt xt() {
        return this.up;
    }

    public void j(n nVar) {
        this.j = nVar;
        this.up.j(nVar);
    }

    public void j(Context context) {
        this.xt = context;
        this.up.j(context);
    }

    public void j(com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVar) {
        this.up.j(cwVar);
    }

    public com.bytedance.sdk.openadsdk.core.qv.xt.cw j() {
        return this.up.m();
    }

    public void j(Object obj) {
        this.up.j(obj);
    }

    public void j(com.bytedance.sdk.openadsdk.f.j.xt.j.j jVar) {
        this.up.j(jVar);
    }

    public void j(InterfaceC0376j interfaceC0376j) {
        this.up.j(interfaceC0376j);
    }

    public void j(long j) {
        this.up.j(j);
    }

    public void j(com.bytedance.sdk.openadsdk.core.video.xt.xt xtVar) {
        this.up.j(xtVar);
    }
}
