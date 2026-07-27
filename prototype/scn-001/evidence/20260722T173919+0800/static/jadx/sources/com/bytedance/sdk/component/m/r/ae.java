package com.bytedance.sdk.component.m.r;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ae extends j {
    @Override // com.bytedance.sdk.component.m.r.g
    public String j() {
        return "check_duplicate";
    }

    @Override // com.bytedance.sdk.component.m.r.g
    public void j(com.bytedance.sdk.component.m.cw.cw cwVar) {
        List<com.bytedance.sdk.component.m.cw.cw> linkedList;
        String strX = cwVar.x();
        Map<String, List<com.bytedance.sdk.component.m.cw.cw>> mapAe = cwVar.kt().ae();
        synchronized (mapAe) {
            linkedList = mapAe.get(strX);
            if (linkedList == null) {
                linkedList = new LinkedList<>();
            }
        }
        synchronized (linkedList) {
            linkedList.add(cwVar);
            mapAe.put(strX, linkedList);
            if (linkedList.size() <= 1) {
                cwVar.j(new r());
            }
        }
    }
}
