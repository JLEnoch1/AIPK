package com.bytedance.adsdk.xt.xt.cw.j;

import com.icinfo.fastjson.parser.JSONLexer;
import java.util.Deque;

/* JADX INFO: loaded from: classes2.dex */
public abstract class m {
    protected int getIdentifier(int i, String str) {
        int i2 = 0;
        while (true) {
            int i3 = i2 + i;
            char cJ = j(i3, str);
            if (!com.bytedance.adsdk.xt.xt.up.j.xt(cJ) && !com.bytedance.adsdk.xt.xt.up.j.cw(cJ)) {
                return i3;
            }
            i2++;
        }
    }

    protected char j(int i, String str) {
        return i >= str.length() ? JSONLexer.EOI : str.charAt(i);
    }

    public abstract int j(String str, int i, Deque<com.bytedance.adsdk.xt.xt.xt.j> deque, com.bytedance.adsdk.xt.xt.cw.j jVar);

    protected int xt(int i, String str) {
        while (com.bytedance.adsdk.xt.xt.up.j.j(j(i, str))) {
            i++;
        }
        return i;
    }
}
