package com.bytedance.adsdk.xt.xt.cw.j;

import com.bytedance.adsdk.xt.xt.xt.j.f;
import java.util.Deque;

/* JADX INFO: loaded from: classes2.dex */
public class cw extends m {
    @Override // com.bytedance.adsdk.xt.xt.cw.j.m
    public int j(String str, int i, Deque<com.bytedance.adsdk.xt.xt.xt.j> deque, com.bytedance.adsdk.xt.xt.cw.j jVar) {
        char cJ = j(i, str);
        return (com.bytedance.adsdk.xt.xt.up.j.xt(cJ) || cJ == '$') ? j(str, i, deque) : jVar.j(str, i, deque);
    }

    private int j(String str, int i, Deque<com.bytedance.adsdk.xt.xt.xt.j> deque) {
        int i2;
        int i3 = 0;
        while (true) {
            i2 = i3 + i;
            char cJ = j(i2, str);
            if (!com.bytedance.adsdk.xt.xt.up.j.xt(cJ) && !com.bytedance.adsdk.xt.xt.up.j.cw(cJ) && '.' != cJ && '[' != cJ && ']' != cJ && '_' != cJ && '-' != cJ && '$' != cJ) {
                break;
            }
            i3++;
        }
        String strSubstring = str.substring(i, i2);
        if (com.bytedance.adsdk.xt.xt.r.j.j(strSubstring) != null) {
            deque.push(new com.bytedance.adsdk.xt.xt.xt.j.ae(strSubstring));
        } else {
            deque.push(new f(strSubstring));
        }
        return i2;
    }
}
