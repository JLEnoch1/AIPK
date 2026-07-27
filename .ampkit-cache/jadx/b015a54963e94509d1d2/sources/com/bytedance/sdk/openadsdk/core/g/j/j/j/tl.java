package com.bytedance.sdk.openadsdk.core.g.j.j.j;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.xp;
import com.bytedance.sdk.openadsdk.core.xt.j.xt.up;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class tl implements com.bytedance.sdk.openadsdk.core.g.j.j.j {
    private Map<String, Object> ae;
    private Context cw;
    private int g;
    private com.bytedance.sdk.openadsdk.core.g.j.j.j j;
    private xp m;
    private boolean r;
    private com.bytedance.sdk.component.qv.j.j tl;
    private String up;
    private n xt;

    public tl(xp xpVar, Context context, boolean z, String str, Map<String, Object> map, com.bytedance.sdk.component.qv.j.j jVar, int i) {
        this.m = xpVar;
        this.cw = context;
        this.r = z;
        this.up = str;
        this.ae = map;
        this.tl = jVar;
        this.g = i;
    }

    public void j(n nVar) {
        this.xt = nVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.g.j.j.j
    public boolean j(final Map<String, Object> map) {
        boolean zJ = !com.bytedance.sdk.openadsdk.core.xt.j.xt.up.j() ? new com.bytedance.sdk.openadsdk.core.xt.j.xt.up(this.xt, this.cw).j(this.up).j(this.g).xt(this.r).j(new up.j() { // from class: com.bytedance.sdk.openadsdk.core.g.j.j.j.tl.1
            @Override // com.bytedance.sdk.openadsdk.core.xt.j.xt.up.j
            public void j() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.xt.j.xt.up.j
            public void xt() {
                if (tl.this.j != null ? tl.this.j.j(map) : false) {
                    return;
                }
                tl.this.tl.xt(tl.this.ae);
            }
        }) : false;
        com.bytedance.sdk.openadsdk.core.xt.j.xt.up.j(false);
        if (zJ) {
            return true;
        }
        com.bytedance.sdk.openadsdk.core.g.j.j.j jVar = this.j;
        return jVar != null && jVar.j(map);
    }
}
