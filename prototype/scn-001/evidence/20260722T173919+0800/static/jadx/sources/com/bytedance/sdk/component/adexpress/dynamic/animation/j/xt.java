package com.bytedance.sdk.component.adexpress.dynamic.animation.j;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements com.bytedance.sdk.component.adexpress.dynamic.dynamicview.up {
    List<r> j = new ArrayList();

    public xt(View view, List<com.bytedance.sdk.component.adexpress.dynamic.cw.j> list) {
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.cw.j> it = list.iterator();
        while (it.hasNext()) {
            r rVarJ = cw.j().j(view, it.next());
            if (rVarJ != null) {
                this.j.add(rVarJ);
            }
        }
    }

    public void j() {
        Iterator<r> it = this.j.iterator();
        while (it.hasNext()) {
            try {
                it.next().cw();
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.up
    public void xt() {
        Iterator<r> it = this.j.iterator();
        while (it.hasNext()) {
            try {
                it.next().xt();
            } catch (Exception unused) {
            }
        }
    }
}
