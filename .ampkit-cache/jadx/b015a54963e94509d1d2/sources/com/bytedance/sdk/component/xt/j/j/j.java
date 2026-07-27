package com.bytedance.sdk.component.xt.j.j;

import com.bytedance.sdk.component.cw.xt.v;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.xt.j.j.j.m;
import com.bytedance.sdk.component.xt.j.j.xt.cw;
import com.bytedance.sdk.component.xt.j.vl;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static volatile j j;
    private static AtomicBoolean xt = new AtomicBoolean(true);

    private j() {
    }

    public static j j() {
        if (j == null) {
            synchronized (j.class) {
                if (j == null) {
                    j = new j();
                }
            }
        }
        return j;
    }

    public boolean xt() {
        AtomicBoolean atomicBoolean = xt;
        if (atomicBoolean == null) {
            return true;
        }
        return atomicBoolean.get();
    }

    public void j(boolean z) {
        vl.j("NetClientAdapter", "set useOkHttp:".concat(String.valueOf(z)));
        xt.set(z);
    }

    public static com.bytedance.sdk.component.xt.j.vl j(vl.j jVar) {
        return new cw(jVar);
    }

    public static com.bytedance.sdk.component.xt.j.vl j(v.j jVar) {
        return new m(jVar);
    }
}
