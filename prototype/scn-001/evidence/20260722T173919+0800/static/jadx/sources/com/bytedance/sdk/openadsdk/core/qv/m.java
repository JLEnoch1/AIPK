package com.bytedance.sdk.openadsdk.core.qv;

import com.bytedance.sdk.openadsdk.core.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class m implements r {
    private List<r> j = new ArrayList();
    private cw xt;

    public m() {
        cw cwVar = new cw(v.xt().qa());
        this.xt = cwVar;
        this.j.add(new up(cwVar));
        this.j.add(new ae(this.xt));
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.r
    public boolean j(String str, String str2, String str3, int i, String str4, String str5, int i2, String str6, String str7) {
        Iterator<r> it = this.j.iterator();
        while (it.hasNext()) {
            if (it.next().j(str, str2, str3, i, str4, str5, i2, str6, str7)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.r
    public boolean j(String str, String str2, String str3, String str4, int i, String str5, String str6) {
        Iterator<r> it = this.j.iterator();
        while (it.hasNext()) {
            if (it.next().j(str, str2, str3, str4, i, str5, str6)) {
                return true;
            }
        }
        return false;
    }
}
