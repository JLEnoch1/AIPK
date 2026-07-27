package com.google.zxing.pdf417.decoder;

import defpackage.cp2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Integer, Integer> f11866a = new HashMap();

    b() {
    }

    int[] a() {
        ArrayList arrayList = new ArrayList();
        int iIntValue = -1;
        for (Map.Entry<Integer, Integer> entry : this.f11866a.entrySet()) {
            if (entry.getValue().intValue() > iIntValue) {
                iIntValue = entry.getValue().intValue();
                arrayList.clear();
                arrayList.add(entry.getKey());
            } else if (entry.getValue().intValue() == iIntValue) {
                arrayList.add(entry.getKey());
            }
        }
        return cp2.b(arrayList);
    }

    void b(int i) {
        Integer num = this.f11866a.get(Integer.valueOf(i));
        if (num == null) {
            num = 0;
        }
        this.f11866a.put(Integer.valueOf(i), Integer.valueOf(num.intValue() + 1));
    }
}
