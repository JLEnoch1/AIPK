package com.bytedance.adsdk.j.j.j;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class r {

    static class j extends IOException {
        j() {
            super("APNG Format error");
        }
    }

    public static List<up> j(com.bytedance.adsdk.j.j.xt.j jVar) throws IOException {
        if (!jVar.j("\u0089PNG") || !jVar.j("\r\n\u001a\n")) {
            throw new j();
        }
        ArrayList arrayList = new ArrayList();
        while (jVar.r() > 0) {
            arrayList.add(xt(jVar));
        }
        return arrayList;
    }

    private static up xt(com.bytedance.adsdk.j.j.xt.j jVar) throws IOException {
        int iCw = jVar.cw();
        int iXt = jVar.xt();
        int iB_ = jVar.b_();
        up jVar2 = iB_ == com.bytedance.adsdk.j.j.j.j.j ? new com.bytedance.adsdk.j.j.j.j() : iB_ == m.j ? new m() : iB_ == ae.j ? new ae() : iB_ == oq.j ? new oq() : iB_ == qv.j ? new qv() : iB_ == vl.j ? new vl() : new up();
        jVar2.ae = iCw;
        jVar2.up = iB_;
        jVar2.r = iXt;
        jVar2.xt(jVar);
        jVar2.m = jVar.xt();
        return jVar2;
    }
}
