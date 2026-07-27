package com.bytedance.adsdk.lottie;

import android.util.Pair;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class w {
    private boolean j = false;
    private final Set<Object> xt = new j();
    private final Map<String, com.bytedance.adsdk.lottie.up.ae> cw = new HashMap();
    private final Comparator<Pair<String, Float>> r = new Comparator<Pair<String, Float>>() { // from class: com.bytedance.adsdk.lottie.w.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public int compare(Pair<String, Float> pair, Pair<String, Float> pair2) {
            float fFloatValue = ((Float) pair.second).floatValue();
            float fFloatValue2 = ((Float) pair2.second).floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    };

    void j(boolean z) {
        this.j = z;
    }

    public void j(String str, float f) {
        if (this.j) {
            com.bytedance.adsdk.lottie.up.ae aeVar = this.cw.get(str);
            if (aeVar == null) {
                aeVar = new com.bytedance.adsdk.lottie.up.ae();
                this.cw.put(str, aeVar);
            }
            aeVar.j(f);
            if (str.equals("__container")) {
                Iterator<Object> it = this.xt.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        }
    }
}
