package com.bytedance.sdk.openadsdk.cw;

import android.app.Application;
import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.TTAppContextHolder;
import com.bytedance.sdk.openadsdk.cw.j;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements Function<SparseArray<Object>, Object> {
    private static volatile r j;
    private final j cw = new j();
    private cw xt;

    private r() {
    }

    public static r j() {
        if (j == null) {
            synchronized (r.class) {
                if (j == null) {
                    j = new r();
                }
            }
        }
        return j;
    }

    public Application.ActivityLifecycleCallbacks xt() {
        return this.cw;
    }

    public void j(cw cwVar) {
        this.xt = cwVar;
    }

    private void j(final xt xtVar) {
        this.cw.j(new j.InterfaceC0377j() { // from class: com.bytedance.sdk.openadsdk.cw.r.1
            @Override // com.bytedance.sdk.openadsdk.cw.j.InterfaceC0377j
            public void j() {
                xtVar.j();
            }

            @Override // com.bytedance.sdk.openadsdk.cw.j.InterfaceC0377j
            public void xt() {
                xtVar.xt();
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        Function<SparseArray<Object>, Object> functionJ;
        int iIntValue = ((Integer) sparseArray.get(-99999987)).intValue();
        if (iIntValue == -99999986) {
            SparseArray sparseArray2 = new SparseArray();
            sparseArray2.put(10000, 5);
            return sparseArray2;
        }
        if (iIntValue != 14) {
            switch (iIntValue) {
                case 2:
                    return this.cw.j();
                case 3:
                    return TTAppContextHolder.getContext();
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    cw cwVar = this.xt;
                    if (cwVar != null && (functionJ = cwVar.j(4)) != null) {
                        return functionJ.apply(sparseArray);
                    }
                    return null;
                case 9:
                    Object obj = sparseArray.get(0);
                    if (obj instanceof Function) {
                        j(new xt((Function) obj));
                    }
                    return null;
                case 10:
                    cw cwVar2 = this.xt;
                    if (cwVar2 == null) {
                        return null;
                    }
                    return cwVar2.j(((Integer) sparseArray.get(0)).intValue());
                default:
                    return null;
            }
        }
        return this.cw.xt();
    }
}
