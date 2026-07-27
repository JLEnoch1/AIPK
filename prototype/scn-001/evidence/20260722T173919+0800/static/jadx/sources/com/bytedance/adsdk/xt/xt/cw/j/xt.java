package com.bytedance.adsdk.xt.xt.cw.j;

import com.bytedance.adsdk.xt.xt.xt.j.kt;
import java.util.Deque;

/* JADX INFO: loaded from: classes2.dex */
public class xt extends m {
    @Override // com.bytedance.adsdk.xt.xt.cw.j.m
    public int j(String str, int i, Deque<com.bytedance.adsdk.xt.xt.xt.j> deque, com.bytedance.adsdk.xt.xt.cw.j jVar) {
        if ('\'' != j(i, str)) {
            return jVar.j(str, i, deque);
        }
        int i2 = i + 1;
        int length = str.length();
        int i3 = i2;
        while (i3 < length && j(i3, str) != '\'') {
            i3++;
        }
        if (j(i3, str) != '\'') {
            throw new com.bytedance.adsdk.xt.j.j("String expression not surrounded by '", str.substring(i2 - 1));
        }
        deque.push(new kt(str.substring(i2, i3)));
        return i3 + 1;
    }
}
