package com.bytedance.sdk.openadsdk.ats;

import android.util.Pair;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
@ATS(single = true, value = {"system_info"})
public class up implements com.bytedance.sdk.component.r.up {
    private static HashMap<String, j> j = new HashMap<>();
    private com.bytedance.sdk.component.r.up xt = new com.bytedance.sdk.openadsdk.ats.j.cw();

    private static final class j {
        long cw;
        String j;
        boolean r;
        int xt;

        private j() {
        }
    }

    private Pair<j, Boolean> up(String str) {
        j jVar = j.get(str);
        if (jVar != null) {
            return new Pair<>(jVar, Boolean.FALSE);
        }
        j jVar2 = new j();
        j.put(str, jVar2);
        return new Pair<>(jVar2, Boolean.TRUE);
    }

    @Override // com.bytedance.sdk.component.r.up
    @ATSMethod(3)
    public long cw(String str) {
        Pair<j, Boolean> pairUp = up(str);
        if (((Boolean) pairUp.second).booleanValue()) {
            ((j) pairUp.first).cw = this.xt.cw(str);
        }
        return ((j) pairUp.first).cw;
    }

    @Override // com.bytedance.sdk.component.r.up
    @ATSMethod(1)
    public String j(String str) {
        Pair<j, Boolean> pairUp = up(str);
        if (((Boolean) pairUp.second).booleanValue()) {
            ((j) pairUp.first).j = this.xt.j(str);
        }
        return ((j) pairUp.first).j;
    }

    @Override // com.bytedance.sdk.component.r.up
    @ATSMethod(4)
    public boolean r(String str) {
        Pair<j, Boolean> pairUp = up(str);
        if (((Boolean) pairUp.second).booleanValue()) {
            ((j) pairUp.first).r = this.xt.r(str);
        }
        return ((j) pairUp.first).r;
    }

    @Override // com.bytedance.sdk.component.r.up
    @ATSMethod(2)
    public int xt(String str) {
        Pair<j, Boolean> pairUp = up(str);
        if (((Boolean) pairUp.second).booleanValue()) {
            ((j) pairUp.first).xt = this.xt.xt(str);
        }
        return ((j) pairUp.first).xt;
    }

    @Override // com.bytedance.sdk.component.r.up
    @ATSMethod(5)
    public void j(String str, String str2) {
        this.xt.j(str, str2);
    }
}
