package com.bytedance.sdk.openadsdk.core.live.r;

import com.bytedance.sdk.openadsdk.core.x;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    public final String j;
    public final List<String> xt = new ArrayList();

    public j(String str) {
        this.j = str;
    }

    public static void j(String str, String str2) {
        j jVar = (j) x.j(str, j.class);
        if (jVar != null) {
            jVar.j(str2);
            return;
        }
        j jVar2 = new j(str);
        jVar2.j(str2);
        x.j(str, jVar2, j.class);
    }

    public void j(String str) {
        this.xt.add(str);
    }
}
