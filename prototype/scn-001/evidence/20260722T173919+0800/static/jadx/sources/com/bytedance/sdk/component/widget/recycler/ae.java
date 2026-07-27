package com.bytedance.sdk.component.widget.recycler;

import com.bytedance.sdk.component.widget.recycler.j;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class ae {
    final j j;

    interface j {
        j.xt j(int i, int i2, int i3, Object obj);

        void j(j.xt xtVar);
    }

    ae(j jVar) {
        this.j = jVar;
    }

    private void cw(List<j.xt> list, int i, j.xt xtVar, int i2, j.xt xtVar2) {
        int i3 = xtVar.r;
        int i4 = xtVar2.xt;
        int i5 = i3 < i4 ? -1 : 0;
        int i6 = xtVar.xt;
        if (i6 < i4) {
            i5++;
        }
        if (i4 <= i6) {
            xtVar.xt = i6 + xtVar2.r;
        }
        int i7 = xtVar2.xt;
        if (i7 <= i3) {
            xtVar.r = i3 + xtVar2.r;
        }
        xtVar2.xt = i7 + i5;
        list.set(i, xtVar2);
        list.set(i2, xtVar);
    }

    void j(List<j.xt> list) {
        while (true) {
            int iXt = xt(list);
            if (iXt == -1) {
                return;
            } else {
                j(list, iXt, iXt + 1);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void xt(java.util.List<com.bytedance.sdk.component.widget.recycler.j.xt> r9, int r10, com.bytedance.sdk.component.widget.recycler.j.xt r11, int r12, com.bytedance.sdk.component.widget.recycler.j.xt r13) {
        /*
            r8 = this;
            int r0 = r11.r
            int r1 = r13.xt
            r2 = 4
            r3 = 1
            r4 = 0
            if (r0 >= r1) goto Ld
            int r1 = r1 - r3
            r13.xt = r1
            goto L20
        Ld:
            int r5 = r13.r
            int r1 = r1 + r5
            if (r0 >= r1) goto L20
            int r5 = r5 - r3
            r13.r = r5
            com.bytedance.sdk.component.widget.recycler.ae$j r0 = r8.j
            int r1 = r11.xt
            java.lang.Object r5 = r13.cw
            com.bytedance.sdk.component.widget.recycler.j$xt r0 = r0.j(r2, r1, r3, r5)
            goto L21
        L20:
            r0 = r4
        L21:
            int r1 = r11.xt
            int r5 = r13.xt
            if (r1 > r5) goto L2b
            int r5 = r5 + r3
            r13.xt = r5
            goto L41
        L2b:
            int r6 = r13.r
            int r7 = r5 + r6
            if (r1 >= r7) goto L41
            int r5 = r5 + r6
            int r5 = r5 - r1
            com.bytedance.sdk.component.widget.recycler.ae$j r4 = r8.j
            int r1 = r1 + r3
            java.lang.Object r3 = r13.cw
            com.bytedance.sdk.component.widget.recycler.j$xt r4 = r4.j(r2, r1, r5, r3)
            int r1 = r13.r
            int r1 = r1 - r5
            r13.r = r1
        L41:
            r9.set(r12, r11)
            int r11 = r13.r
            if (r11 <= 0) goto L4c
            r9.set(r10, r13)
            goto L54
        L4c:
            r9.remove(r10)
            com.bytedance.sdk.component.widget.recycler.ae$j r11 = r8.j
            r11.j(r13)
        L54:
            if (r0 == 0) goto L59
            r9.add(r10, r0)
        L59:
            if (r4 == 0) goto L5e
            r9.add(r10, r4)
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.widget.recycler.ae.xt(java.util.List, int, com.bytedance.sdk.component.widget.recycler.j$xt, int, com.bytedance.sdk.component.widget.recycler.j$xt):void");
    }

    private void j(List<j.xt> list, int i, int i2) {
        j.xt xtVar = list.get(i);
        j.xt xtVar2 = list.get(i2);
        int i3 = xtVar2.j;
        if (i3 == 1) {
            cw(list, i, xtVar, i2, xtVar2);
        } else if (i3 == 2) {
            j(list, i, xtVar, i2, xtVar2);
        } else {
            if (i3 != 4) {
                return;
            }
            xt(list, i, xtVar, i2, xtVar2);
        }
    }

    void j(List<j.xt> list, int i, j.xt xtVar, int i2, j.xt xtVar2) {
        boolean z;
        int i3 = xtVar.xt;
        int i4 = xtVar.r;
        boolean z2 = false;
        if (i3 < i4) {
            if (xtVar2.xt == i3 && xtVar2.r == i4 - i3) {
                z = false;
                z2 = true;
            } else {
                z = false;
            }
        } else if (xtVar2.xt == i4 + 1 && xtVar2.r == i3 - i4) {
            z = true;
            z2 = true;
        } else {
            z = true;
        }
        int i5 = xtVar2.xt;
        if (i4 < i5) {
            xtVar2.xt = i5 - 1;
        } else {
            int i6 = xtVar2.r;
            if (i4 < i5 + i6) {
                xtVar2.r = i6 - 1;
                xtVar.j = 2;
                xtVar.r = 1;
                if (xtVar2.r == 0) {
                    list.remove(i2);
                    this.j.j(xtVar2);
                    return;
                }
                return;
            }
        }
        int i7 = xtVar.xt;
        int i8 = xtVar2.xt;
        j.xt xtVarJ = null;
        if (i7 <= i8) {
            xtVar2.xt = i8 + 1;
        } else {
            int i9 = xtVar2.r;
            if (i7 < i8 + i9) {
                xtVarJ = this.j.j(2, i7 + 1, (i8 + i9) - i7, null);
                xtVar2.r = xtVar.xt - xtVar2.xt;
            }
        }
        if (z2) {
            list.set(i, xtVar2);
            list.remove(i2);
            this.j.j(xtVar);
            return;
        }
        if (z) {
            if (xtVarJ != null) {
                int i10 = xtVar.xt;
                if (i10 > xtVarJ.xt) {
                    xtVar.xt = i10 - xtVarJ.r;
                }
                int i11 = xtVar.r;
                if (i11 > xtVarJ.xt) {
                    xtVar.r = i11 - xtVarJ.r;
                }
            }
            int i12 = xtVar.xt;
            if (i12 > xtVar2.xt) {
                xtVar.xt = i12 - xtVar2.r;
            }
            int i13 = xtVar.r;
            if (i13 > xtVar2.xt) {
                xtVar.r = i13 - xtVar2.r;
            }
        } else {
            if (xtVarJ != null) {
                int i14 = xtVar.xt;
                if (i14 >= xtVarJ.xt) {
                    xtVar.xt = i14 - xtVarJ.r;
                }
                int i15 = xtVar.r;
                if (i15 >= xtVarJ.xt) {
                    xtVar.r = i15 - xtVarJ.r;
                }
            }
            int i16 = xtVar.xt;
            if (i16 >= xtVar2.xt) {
                xtVar.xt = i16 - xtVar2.r;
            }
            int i17 = xtVar.r;
            if (i17 >= xtVar2.xt) {
                xtVar.r = i17 - xtVar2.r;
            }
        }
        list.set(i, xtVar2);
        if (xtVar.xt != xtVar.r) {
            list.set(i2, xtVar);
        } else {
            list.remove(i2);
        }
        if (xtVarJ != null) {
            list.add(i, xtVarJ);
        }
    }

    private int xt(List<j.xt> list) {
        boolean z = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).j != 8) {
                z = true;
            } else if (z) {
                return size;
            }
        }
        return -1;
    }
}
