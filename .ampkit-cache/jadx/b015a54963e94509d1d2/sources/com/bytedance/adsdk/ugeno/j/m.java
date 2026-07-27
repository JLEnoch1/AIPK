package com.bytedance.adsdk.ugeno.j;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    private Context cw;
    private List<cw> j;
    private com.bytedance.adsdk.ugeno.xt.cw r;
    private List<j> xt;

    public m(Context context, com.bytedance.adsdk.ugeno.xt.cw cwVar, List<cw> list) {
        this.r = cwVar;
        this.cw = context;
        this.j = list;
        r();
    }

    private void r() {
        this.xt = new ArrayList();
        List<cw> list = this.j;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.j.size(); i++) {
            cw cwVar = this.j.get(i);
            if (cwVar != null) {
                this.xt.add(new j(this.cw, this.r, cwVar));
            }
        }
    }

    public void cw() {
        List<j> list = this.xt;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (j jVar : this.xt) {
            if (jVar != null) {
                jVar.cw();
            }
        }
    }

    public void j() {
        List<j> list = this.xt;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (j jVar : this.xt) {
            if (jVar != null) {
                jVar.r();
            }
        }
    }

    public void xt() {
        List<j> list = this.xt;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (j jVar : this.xt) {
            if (jVar != null) {
                jVar.j();
            }
        }
    }

    public void j(Canvas canvas) {
        List<j> list = this.xt;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (j jVar : this.xt) {
            if (jVar != null) {
                jVar.j(canvas);
            }
        }
    }

    public void j(int i, int i2) {
        List<j> list = this.xt;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (j jVar : this.xt) {
            if (jVar != null) {
                jVar.j(i, i2);
            }
        }
    }

    public j j(String str) {
        List<j> list = this.xt;
        if (list != null && !list.isEmpty()) {
            for (j jVar : this.xt) {
                if (jVar != null && TextUtils.equals(jVar.up(), str)) {
                    return jVar;
                }
            }
        }
        return null;
    }
}
