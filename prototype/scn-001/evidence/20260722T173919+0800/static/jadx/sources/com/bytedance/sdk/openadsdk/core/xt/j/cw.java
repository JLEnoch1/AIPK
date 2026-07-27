package com.bytedance.sdk.openadsdk.core.xt.j;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.tj.qv;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class cw {
    private final com.bytedance.sdk.openadsdk.core.xt.r ae;
    private qv cw;
    private View r;
    private volatile int up;
    private List<j> j = new ArrayList();
    private Map<String, Object> xt = new HashMap();
    private volatile int m = 0;

    public cw(com.bytedance.sdk.openadsdk.core.xt.r rVar) {
        this.ae = rVar;
    }

    private void xt() {
        this.up = 0;
        this.m = 0;
    }

    public void j(View view) {
        this.r = view;
    }

    public void j(j jVar) {
        this.j.add(jVar);
    }

    public void j(qv qvVar) {
        this.cw = qvVar;
        Iterator<j> it = this.j.iterator();
        while (it.hasNext()) {
            it.next().j(this.cw);
        }
    }

    public void j() {
        ((com.bytedance.sdk.openadsdk.core.xt.j.cw.j) this.ae.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class)).j(false);
        xt();
        j(0);
    }

    private void j(int i) {
        int size = this.j.size();
        while (i < size) {
            int i2 = i + 1;
            this.up = i2;
            j jVar = this.j.get(i);
            jVar.j(this.r);
            this.m = jVar.j(this.xt, this);
            if (this.m != 0) {
                if (this.m == 2) {
                    ((com.bytedance.sdk.openadsdk.core.xt.j.cw.j) this.ae.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class)).j(this.xt, this);
                    return;
                }
                return;
            }
            i = i2;
        }
    }

    public <T extends j> T j(Class<T> cls) {
        return (T) this.ae.j(cls);
    }
}
