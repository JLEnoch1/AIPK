package com.bytedance.sdk.component.adexpress.dynamic.r;

import com.bytedance.sdk.component.adexpress.dynamic.r.xt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class oq {
    public static float j(float f) {
        return (float) Math.ceil((f * 16.0f) / 16.0f);
    }

    public static List<xt.j> j(float f, List<xt.j> list) {
        ArrayList<xt.j> arrayList = new ArrayList();
        Iterator<xt.j> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((xt.j) it.next().clone());
        }
        boolean z = true;
        int i = 0;
        int i2 = 0;
        for (xt.j jVar : arrayList) {
            if (jVar.xt) {
                i = (int) (i + jVar.j);
            } else {
                i2 = (int) (i2 + jVar.j);
                z = false;
            }
        }
        if (z && f > i) {
            return arrayList;
        }
        float f2 = i;
        float f3 = f < f2 ? f / f2 : 1.0f;
        float f4 = f > f2 ? (f - f2) / i2 : 0.0f;
        if (f4 > 1.0f) {
            ArrayList arrayList2 = new ArrayList();
            boolean z2 = false;
            for (xt.j jVar2 : arrayList) {
                if (!jVar2.xt) {
                    float f5 = jVar2.cw;
                    if (f5 != 0.0f && jVar2.j * f4 > f5) {
                        jVar2.j = f5;
                        jVar2.xt = true;
                        z2 = true;
                    }
                }
                arrayList2.add(jVar2);
            }
            if (z2) {
                return j(f, arrayList2);
            }
        }
        int i3 = 0;
        for (xt.j jVar3 : arrayList) {
            if (jVar3.xt) {
                jVar3.j = j(jVar3.j * f3);
            } else {
                jVar3.j = j(jVar3.j * f4);
            }
            i3 = (int) (i3 + jVar3.j);
        }
        float f6 = i3;
        if (f6 < f) {
            float f7 = f - f6;
            for (int size = 0; size < arrayList.size() && f7 > 0.0f; size = (size + 1) % arrayList.size()) {
                xt.j jVar4 = (xt.j) arrayList.get(size);
                if ((f < f2 && jVar4.xt) || (f > f2 && !jVar4.xt)) {
                    jVar4.j += 0.0625f;
                    f7 -= 0.0625f;
                }
            }
        }
        return arrayList;
    }
}
