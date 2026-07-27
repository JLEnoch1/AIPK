package com.bytedance.adsdk.xt.xt.cw.j;

import com.bytedance.adsdk.xt.xt.xt.j.av;
import java.util.Deque;

/* JADX INFO: loaded from: classes2.dex */
public class tl extends m {
    @Override // com.bytedance.adsdk.xt.xt.cw.j.m
    public int j(String str, int i, Deque<com.bytedance.adsdk.xt.xt.xt.j> deque, com.bytedance.adsdk.xt.xt.cw.j jVar) {
        if (!com.bytedance.adsdk.xt.xt.up.j.r(j(i, str))) {
            return jVar.j(str, i, deque);
        }
        int i2 = i + 1;
        String str2 = new String(new char[]{j(i, str), j(i2, str)});
        if (com.bytedance.adsdk.xt.xt.r.cw.j(str2) != null) {
            deque.push(new av(com.bytedance.adsdk.xt.xt.r.cw.j(str2)));
            return i + 2;
        }
        String strValueOf = String.valueOf(j(i, str));
        if (com.bytedance.adsdk.xt.xt.r.cw.j(strValueOf) != null) {
            deque.push(new av(com.bytedance.adsdk.xt.xt.r.cw.j(strValueOf)));
            return i2;
        }
        throw new IllegalArgumentException("Unrecognized:" + strValueOf + "examine:" + str.substring(0, i));
    }
}
