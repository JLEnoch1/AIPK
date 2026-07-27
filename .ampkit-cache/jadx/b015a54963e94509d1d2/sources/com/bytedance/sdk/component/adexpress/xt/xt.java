package com.bytedance.sdk.component.adexpress.xt;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.adexpress.xt.oq;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements oq {
    private ThemeStatusBroadcastReceiver cw;
    private Context j;
    private int m;
    private tl r;
    private jy up;
    private com.bytedance.sdk.component.adexpress.dynamic.j.j xt;

    public xt(Context context, jy jyVar, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, com.bytedance.sdk.component.adexpress.dynamic.r.tl tlVar, tl tlVar2, com.bytedance.sdk.component.adexpress.dynamic.up.j jVar) {
        this(context, jyVar, themeStatusBroadcastReceiver, z, tlVar, tlVar2, jVar, null);
    }

    public xt(Context context, jy jyVar, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, com.bytedance.sdk.component.adexpress.dynamic.r.tl tlVar, tl tlVar2, com.bytedance.sdk.component.adexpress.dynamic.up.j jVar, com.bytedance.sdk.component.adexpress.dynamic.j.j jVar2) {
        this.j = context;
        this.up = jyVar;
        this.cw = themeStatusBroadcastReceiver;
        this.r = tlVar2;
        if (jVar2 != null) {
            this.xt = jVar2;
        } else {
            this.xt = new com.bytedance.sdk.component.adexpress.dynamic.j.j(context, themeStatusBroadcastReceiver, z, tlVar, jyVar, jVar);
        }
        this.xt.j(this.r);
        if (tlVar instanceof com.bytedance.sdk.component.adexpress.dynamic.r.ae) {
            this.m = 3;
        } else {
            this.m = 2;
        }
    }

    public void j(boolean z) {
        this.xt.xt(z);
    }

    public com.bytedance.sdk.component.adexpress.dynamic.r xt() {
        com.bytedance.sdk.component.adexpress.dynamic.j.j jVar = this.xt;
        if (jVar != null) {
            return jVar.m();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.oq
    public boolean j(final oq.j jVar) {
        this.up.ae().j(this.m);
        this.xt.j(new ae() { // from class: com.bytedance.sdk.component.adexpress.xt.xt.1
            @Override // com.bytedance.sdk.component.adexpress.xt.ae
            public void j(View view, ws wsVar) {
                if (jVar.cw()) {
                    return;
                }
                xt.this.up.ae().up(xt.this.m);
                xt.this.up.ae().m(xt.this.m);
                xt.this.up.ae().jy();
                az azVarXt = jVar.xt();
                if (azVarXt == null) {
                    return;
                }
                azVarXt.j(xt.this.xt, wsVar);
                jVar.j(true);
            }

            @Override // com.bytedance.sdk.component.adexpress.xt.ae
            public void j(int i, String str) {
                xt.this.up.ae().j(xt.this.m, i, str, jVar.xt(xt.this));
                if (jVar.xt(xt.this)) {
                    jVar.j(xt.this);
                    return;
                }
                az azVarXt = jVar.xt();
                if (azVarXt == null) {
                    return;
                }
                azVarXt.a_(i);
            }
        });
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.oq
    public void j() {
        com.bytedance.sdk.component.adexpress.dynamic.j.j jVar = this.xt;
        if (jVar != null) {
            jVar.xt();
        }
    }
}
