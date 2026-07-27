package com.bytedance.sdk.component.m.j;

import com.bytedance.sdk.component.m.g;
import com.bytedance.sdk.component.m.vl;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    public static vl j() {
        return new vl() { // from class: com.bytedance.sdk.component.m.j.xt.1
            private WeakHashMap<String, String> j = new WeakHashMap<>();

            @Override // com.bytedance.sdk.component.m.vl
            public String j(g gVar) {
                return j(gVar.xt() + "#width=" + gVar.cw() + "#height=" + gVar.r() + "#scaletype=" + gVar.up() + "#bitmapConfig=" + gVar.tl());
            }

            @Override // com.bytedance.sdk.component.m.vl
            public String xt(g gVar) {
                return j(gVar.xt());
            }

            private String j(String str) {
                String str2 = this.j.get(str);
                if (str2 != null) {
                    return str2;
                }
                String strJ = com.bytedance.sdk.component.m.cw.cw.cw.j(str);
                this.j.put(str, strJ);
                return strJ;
            }
        };
    }
}
