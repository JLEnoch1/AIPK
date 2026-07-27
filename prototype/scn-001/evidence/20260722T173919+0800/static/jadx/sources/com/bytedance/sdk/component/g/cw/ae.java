package com.bytedance.sdk.component.g.cw;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class ae {
    private static HashMap<Integer, j> cw;
    private static volatile ae j;
    private static HashMap<Integer, up> xt;

    private ae() {
        xt = new HashMap<>();
        cw = new HashMap<>();
    }

    public static synchronized ae j() {
        if (j == null) {
            synchronized (ae.class) {
                if (j == null) {
                    j = new ae();
                }
            }
        }
        return j;
    }

    public up j(int i) {
        up upVar = xt.get(Integer.valueOf(i));
        if (upVar != null) {
            return upVar;
        }
        up upVar2 = new up(i);
        xt.put(Integer.valueOf(i), upVar2);
        return upVar2;
    }

    public j j(int i, Context context) {
        j jVar = cw.get(Integer.valueOf(i));
        if (jVar != null) {
            return jVar;
        }
        j jVar2 = new j(context, i);
        cw.put(Integer.valueOf(i), jVar2);
        return jVar2;
    }
}
