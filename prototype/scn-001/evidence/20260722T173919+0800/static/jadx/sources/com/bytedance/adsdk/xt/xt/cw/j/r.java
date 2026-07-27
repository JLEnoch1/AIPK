package com.bytedance.adsdk.xt.xt.cw.j;

import com.bytedance.adsdk.xt.xt.xt.j.tj;
import java.util.Deque;

/* JADX INFO: loaded from: classes2.dex */
public class r extends m {
    @Override // com.bytedance.adsdk.xt.xt.cw.j.m
    public int j(String str, int i, Deque<com.bytedance.adsdk.xt.xt.xt.j> deque, com.bytedance.adsdk.xt.xt.cw.j jVar) {
        if ('(' != j(i, str)) {
            return jVar.j(str, i, deque);
        }
        deque.push(new tj(com.bytedance.adsdk.xt.xt.r.r.LEFT_PAREN));
        return i + 1;
    }
}
