package com.bytedance.adsdk.xt.xt.cw.j;

import java.util.Deque;

/* JADX INFO: loaded from: classes2.dex */
public class up extends m {
    @Override // com.bytedance.adsdk.xt.xt.cw.j.m
    public int j(String str, int i, Deque<com.bytedance.adsdk.xt.xt.xt.j> deque, com.bytedance.adsdk.xt.xt.cw.j jVar) {
        char cJ;
        int i2 = i;
        while (true) {
            cJ = j(i2, str);
            if (!com.bytedance.adsdk.xt.xt.up.j.xt(cJ) && !com.bytedance.adsdk.xt.xt.up.j.cw(cJ)) {
                break;
            }
            i2++;
        }
        if (cJ != '(') {
            return jVar.j(str, i, deque);
        }
        deque.push(new com.bytedance.adsdk.xt.xt.xt.j.oq(str.substring(i, i2)));
        return i2 + 1;
    }
}
