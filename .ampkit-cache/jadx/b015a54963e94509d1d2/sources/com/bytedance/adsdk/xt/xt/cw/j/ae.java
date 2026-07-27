package com.bytedance.adsdk.xt.xt.cw.j;

import com.bytedance.adsdk.xt.xt.xt.j.az;
import java.util.Deque;

/* JADX INFO: loaded from: classes2.dex */
public class ae extends m {
    private boolean j(String str, int i, Deque<com.bytedance.adsdk.xt.xt.xt.j> deque) {
        if ('-' != j(i, str)) {
            return com.bytedance.adsdk.xt.xt.up.j.cw(j(i, str));
        }
        if (deque.peek() != null && !com.bytedance.adsdk.xt.xt.r.cw.j(deque.peek().j())) {
            return false;
        }
        if (com.bytedance.adsdk.xt.xt.up.j.cw(j(i + 1, str))) {
            return true;
        }
        throw new IllegalArgumentException("Unrecognized - symbol, not a negative number or operator, problem range:" + str.substring(0, i));
    }

    @Override // com.bytedance.adsdk.xt.xt.cw.j.m
    public int j(String str, int i, Deque<com.bytedance.adsdk.xt.xt.xt.j> deque, com.bytedance.adsdk.xt.xt.cw.j jVar) {
        char cJ;
        if (!j(str, i, deque)) {
            return jVar.j(str, i, deque);
        }
        int i2 = j(i, str) == '-' ? i + 1 : i;
        boolean z = false;
        while (true) {
            cJ = j(i2, str);
            if (!com.bytedance.adsdk.xt.xt.up.j.cw(cJ) && (z || cJ != '.')) {
                break;
            }
            i2++;
            if (cJ == '.') {
                z = true;
            }
        }
        if (cJ != '.') {
            deque.push(new az(str.substring(i, i2)));
            return i2;
        }
        throw new IllegalArgumentException("Illegal negative number format, problem interval:" + str.substring(i, i2));
    }
}
