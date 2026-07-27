package com.bytedance.embedapplog;

import java.util.LinkedList;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static final LinkedList<ya> j = new LinkedList<>();
    private static final LinkedList<ya> xt = new LinkedList<>();

    public static void j(ya yaVar) {
        LinkedList<ya> linkedList = j;
        synchronized (linkedList) {
            if (linkedList.size() > 200) {
                ya yaVarPoll = linkedList.poll();
                uc.xt("drop event in cache", null);
                xt.add(yaVarPoll);
            }
            linkedList.add(yaVar);
        }
    }

    public static void j() {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList<ya> linkedList3 = j;
        synchronized (linkedList3) {
            linkedList.addAll(linkedList3);
            LinkedList<ya> linkedList4 = xt;
            linkedList2.addAll(linkedList4);
            linkedList3.clear();
            linkedList4.clear();
        }
        while (!linkedList.isEmpty()) {
            f.j((ya) linkedList.poll());
        }
    }
}
