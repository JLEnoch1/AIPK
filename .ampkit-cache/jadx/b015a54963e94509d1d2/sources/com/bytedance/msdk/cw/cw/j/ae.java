package com.bytedance.msdk.cw.cw.j;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.msdk.cw.cw.j.j;
import com.bytedance.msdk.tl.p;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class ae implements j.InterfaceC0242j {
    private int cw;
    private List<j> j;
    private int r;
    private com.bytedance.msdk.cw.m.j.xt xt;

    public ae(List<j> list) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.j = copyOnWriteArrayList;
        this.cw = 0;
        this.r = 0;
        if (list != null) {
            copyOnWriteArrayList.addAll(list);
        }
    }

    static /* synthetic */ int m(ae aeVar) {
        int i = aeVar.r;
        aeVar.r = i + 1;
        return i;
    }

    static /* synthetic */ int r(ae aeVar) {
        int i = aeVar.cw;
        aeVar.cw = i + 1;
        return i;
    }

    @Override // com.bytedance.msdk.cw.cw.j.j.InterfaceC0242j
    public void j(com.bytedance.msdk.cw.m.j.xt xtVar) {
        if (this.xt != xtVar && xtVar != null) {
            this.xt = xtVar;
        }
        if (p.j(this.j)) {
            return;
        }
        com.bytedance.msdk.j.up.m.j(new Runnable() { // from class: com.bytedance.msdk.cw.cw.j.ae.1
            @Override // java.lang.Runnable
            public void run() {
                if (ae.this.cw == 0 && ae.this.xt != null) {
                    ae.this.xt.xt(SystemClock.elapsedRealtime());
                }
                if (ae.this.j.size() > ae.this.cw) {
                    ((j) ae.this.j.get(ae.r(ae.this))).j(ae.this);
                }
            }
        });
    }

    @Override // com.bytedance.msdk.cw.cw.j.j.InterfaceC0242j
    public com.bytedance.msdk.cw.m.j.xt j() {
        return this.xt;
    }

    @Override // com.bytedance.msdk.cw.cw.j.j.InterfaceC0242j
    public void j(String str) {
        com.bytedance.msdk.cw.m.j.xt xtVar;
        if (!TextUtils.isEmpty(str) && (xtVar = this.xt) != null) {
            xtVar.xt(str);
        }
        com.bytedance.msdk.j.up.m.j(new Runnable() { // from class: com.bytedance.msdk.cw.cw.j.ae.2
            @Override // java.lang.Runnable
            public void run() {
                if (ae.this.j.size() > ae.this.r) {
                    ((j) ae.this.j.get(ae.m(ae.this))).xt(ae.this);
                }
            }
        });
    }
}
