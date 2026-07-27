package com.bytedance.adsdk.xt.xt.cw.j;

import java.util.Deque;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes2.dex */
public class g extends m {
    @Override // com.bytedance.adsdk.xt.xt.cw.j.m
    public int j(String str, int i, Deque<com.bytedance.adsdk.xt.xt.xt.j> deque, com.bytedance.adsdk.xt.xt.cw.j jVar) {
        com.bytedance.adsdk.xt.xt.xt.j jVarPollFirst;
        if (')' != j(i, str)) {
            return jVar.j(str, i, deque);
        }
        LinkedList<com.bytedance.adsdk.xt.xt.xt.j> linkedList = new LinkedList();
        while (true) {
            jVarPollFirst = deque.pollFirst();
            if (jVarPollFirst == null || jVarPollFirst.j() == com.bytedance.adsdk.xt.xt.r.xt.METHOD || jVarPollFirst.j() == com.bytedance.adsdk.xt.xt.r.r.LEFT_PAREN) {
                break;
            }
            linkedList.addFirst(jVarPollFirst);
        }
        if (jVarPollFirst == null) {
            throw new IllegalArgumentException(str.substring(0, i));
        }
        if (jVarPollFirst.j() != com.bytedance.adsdk.xt.xt.r.xt.METHOD) {
            deque.push(com.bytedance.adsdk.xt.xt.up.xt.j(linkedList, str, i));
            return i + 1;
        }
        com.bytedance.adsdk.xt.xt.xt.j.oq oqVar = (com.bytedance.adsdk.xt.xt.xt.j.oq) jVarPollFirst;
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        for (com.bytedance.adsdk.xt.xt.xt.j jVar2 : linkedList) {
            if (jVar2.j() == com.bytedance.adsdk.xt.xt.r.r.COMMA) {
                linkedList2.add(com.bytedance.adsdk.xt.xt.up.xt.j(linkedList3, str, i));
                linkedList3.clear();
            } else {
                linkedList3.addLast(jVar2);
            }
        }
        if (!linkedList3.isEmpty()) {
            linkedList2.add(com.bytedance.adsdk.xt.xt.up.xt.j(linkedList3, str, i));
        }
        oqVar.j((com.bytedance.adsdk.xt.xt.xt.j[]) linkedList2.toArray(new com.bytedance.adsdk.xt.xt.xt.j[linkedList2.size()]));
        int i2 = i + 1;
        deque.push(oqVar);
        return i2;
    }
}
