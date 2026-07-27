package com.bytedance.msdk.m.xt;

import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class tl extends com.bytedance.sdk.openadsdk.core.wq.r {
    private com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.cw j;

    public tl(com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.cw cwVar) {
        this.j = cwVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.r
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == -99999986) {
            return (T) j().sparseArray();
        }
        return null;
    }

    public PluginValueSet j() {
        o95 o95VarA = o95.a();
        com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.cw cwVar = this.j;
        o95VarA.f(8468, cwVar != null ? cwVar.j() : new HashMap<>());
        com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.cw cwVar2 = this.j;
        o95VarA.e(8469, cwVar2 != null ? cwVar2.up() : 0);
        com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.cw cwVar3 = this.j;
        o95VarA.g(8470, cwVar3 != null ? cwVar3.cw() : "");
        com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.cw cwVar4 = this.j;
        o95VarA.g(8471, cwVar4 != null ? cwVar4.r() : "");
        com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.cw cwVar5 = this.j;
        o95VarA.g(8472, cwVar5 != null ? cwVar5.xt() : "");
        com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.cw cwVar6 = this.j;
        o95VarA.g(8473, cwVar6 != null ? cwVar6.m() : "");
        com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.cw cwVar7 = this.j;
        o95VarA.g(8474, cwVar7 != null ? cwVar7.ae() : "");
        return o95VarA.k();
    }
}
