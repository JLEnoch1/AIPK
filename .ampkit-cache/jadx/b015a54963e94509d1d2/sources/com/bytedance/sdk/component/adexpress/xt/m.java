package com.bytedance.sdk.component.adexpress.xt;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.xt.oq;

/* JADX INFO: loaded from: classes2.dex */
public class m implements oq {
    private jy cw;
    private Context j;
    private j xt;

    public m(Context context, jy jyVar, j jVar) {
        this.j = context;
        this.xt = jVar;
        this.cw = jyVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.oq
    public void j() {
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.oq
    public boolean j(final oq.j jVar) {
        this.cw.ae().g();
        this.xt.j(new ae() { // from class: com.bytedance.sdk.component.adexpress.xt.m.1
            @Override // com.bytedance.sdk.component.adexpress.xt.ae
            public void j(View view, ws wsVar) {
                if (jVar.cw()) {
                    return;
                }
                az azVarXt = jVar.xt();
                if (azVarXt != null) {
                    azVarXt.j(m.this.xt, wsVar);
                }
                jVar.j(true);
            }

            @Override // com.bytedance.sdk.component.adexpress.xt.ae
            public void j(int i, String str) {
                az azVarXt = jVar.xt();
                if (azVarXt != null) {
                    azVarXt.a_(i);
                }
            }
        });
        return true;
    }

    public void j(cw cwVar) {
        this.xt.j(cwVar);
    }
}
