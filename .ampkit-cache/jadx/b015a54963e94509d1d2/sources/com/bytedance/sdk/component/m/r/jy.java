package com.bytedance.sdk.component.m.r;

import com.bytedance.sdk.component.m.av;
import com.taobao.agoo.a.a.b;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class jy<T> extends j {
    private boolean cw;
    private T j;
    private byte[] r;
    private com.bytedance.sdk.component.m.m xt;

    public jy(T t, byte[] bArr, com.bytedance.sdk.component.m.m mVar, boolean z) {
        this.j = t;
        this.xt = mVar;
        this.cw = z;
        this.r = bArr;
    }

    private Map<String, String> xt() {
        com.bytedance.sdk.component.m.m mVar = this.xt;
        if (mVar != null) {
            return mVar.up();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.m.r.g
    public String j() {
        return b.JSON_SUCCESS;
    }

    @Override // com.bytedance.sdk.component.m.r.g
    public void j(com.bytedance.sdk.component.m.cw.cw cwVar) {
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

    private void xt(com.bytedance.sdk.component.m.cw.cw cwVar) {
        av avVarQv = cwVar.qv();
        int iJy = cwVar.jy();
        if (avVarQv != null) {
            T t = this.j;
            if (iJy == 3) {
                com.bytedance.sdk.component.m.xt xtVarTj = cwVar.tj();
                if (this.r == null && xtVarTj.ae()) {
                    this.r = cwVar.kt().xt(xtVarTj).j(cwVar.m());
                }
                T t2 = (T) this.r;
                if (t2 == null) {
                    t2 = this.j;
                }
                t = (T) t2;
                if (!(t instanceof byte[])) {
                    avVarQv.j(2000, "final data is not raw", new RuntimeException("final data is not raw"));
                }
            } else if (iJy == 2 && (t instanceof byte[])) {
                try {
                    t = (T) cwVar.kt().j(cwVar).j((byte[]) t);
                } catch (Throwable th) {
                    avVarQv.j(2000, "decode failed", th);
                    return;
                }
            }
            avVarQv.j(new com.bytedance.sdk.component.m.cw.r().j(cwVar, t, xt(), this.cw));
        }
    }
}
