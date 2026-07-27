package com.bytedance.msdk.cw.tl;

import com.bytedance.msdk.core.oq.oq;

/* JADX INFO: loaded from: classes2.dex */
public class up {
    public static void j(com.bytedance.msdk.xt.cw cwVar, String str, String str2) {
        oq oqVarUp = com.bytedance.msdk.core.up.j.j.j().up(str, str2);
        if (cwVar == null || oqVarUp == null) {
            return;
        }
        cwVar.i(oqVarUp.x());
        cwVar.av(oqVarUp.ch());
        cwVar.az(oqVarUp.ws());
        cwVar.az(oqVarUp.mi());
        cwVar.j(oqVarUp.v());
        cwVar.up(oqVarUp.m());
    }
}
