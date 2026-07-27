package com.bytedance.sdk.component.m.r;

import com.bytedance.sdk.component.m.av;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class tl extends j {
    private String cw;
    private Throwable j;
    private int xt;

    public tl(int i, String str, Throwable th) {
        this.xt = i;
        this.cw = str;
        this.j = th;
    }

    private void xt(com.bytedance.sdk.component.m.cw.cw cwVar) {
        av avVarQv = cwVar.qv();
        if (avVarQv != null) {
            avVarQv.j(this.xt, this.cw, this.j);
        }
    }

    @Override // com.bytedance.sdk.component.m.r.g
    public String j() {
        return "failed";
    }

    @Override // com.bytedance.sdk.component.m.r.g
    public void j(com.bytedance.sdk.component.m.cw.cw cwVar) {
        cwVar.j(new com.bytedance.sdk.component.m.cw.j(this.xt, this.cw, this.j));
        String strX = cwVar.x();
        Map<String, List<com.bytedance.sdk.component.m.cw.cw>> mapAe = cwVar.kt().ae();
        List<com.bytedance.sdk.component.m.cw.cw> list = mapAe.get(strX);
        if (list == null) {
            xt(cwVar);
            return;
        }
        synchronized (list) {
            Iterator<com.bytedance.sdk.component.m.cw.cw> it = list.iterator();
            while (it.hasNext()) {
                xt(it.next());
            }
            list.clear();
            mapAe.remove(strX);
        }
    }
}
