package com.bytedance.adsdk.ugeno.cw;

import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class qv implements ae {
    private vl ae;
    private AtomicInteger cw;
    private mi g;
    private AtomicInteger j;
    private float m;
    private AtomicInteger r;
    private f tl;
    private AtomicInteger up;
    private AtomicInteger xt;

    public boolean cw() {
        return this.j.get() > 0;
    }

    public void j(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if ((TextUtils.equals(str, MapBundleKey.MapObjKey.OBJ_SRC) || TextUtils.equals(str, "backgroundImage")) && str2.startsWith("http")) {
            this.xt.incrementAndGet();
        }
    }

    public int xt() {
        int i = (int) (this.m * this.xt.get());
        this.j.set(i);
        return i;
    }

    @Override // com.bytedance.adsdk.ugeno.cw.ae
    public void xt(com.bytedance.adsdk.ugeno.xt.cw cwVar, String str) {
        int iIncrementAndGet = this.up.incrementAndGet();
        if (iIncrementAndGet > this.xt.get() - this.j.get()) {
            synchronized (this) {
                if (iIncrementAndGet > this.xt.get() - this.j.get() && this.g != null) {
                    tj tjVar = new tj();
                    tjVar.j(-3);
                    tjVar.j("image download fail");
                    tjVar.j(cwVar.xt(cwVar));
                }
            }
        }
    }

    public void j(mi miVar) {
        this.g = miVar;
    }

    public void j(f fVar) {
        this.tl = fVar;
    }

    @Override // com.bytedance.adsdk.ugeno.cw.ae
    public void j() {
        this.r.incrementAndGet();
        if (this.r.get() == 1) {
            synchronized (this) {
                this.r.get();
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.cw.ae
    public void j(com.bytedance.adsdk.ugeno.xt.cw cwVar, String str) {
        if (this.cw.incrementAndGet() == this.j.get()) {
            synchronized (this) {
                if (this.cw.get() == this.j.get()) {
                    if (this.ae != null) {
                        this.xt.get();
                    }
                    if (this.g != null) {
                        tj tjVar = new tj();
                        tjVar.j(0);
                        tjVar.j(cwVar.xt(cwVar));
                    }
                }
            }
        }
    }
}
