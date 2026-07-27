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
    */
    void xt(List<j.xt> list, int i, j.xt xtVar, int i2, j.xt xtVar2) {
        j.xt xtVarJ;
        int i3;
        int i4;
        int i5 = xtVar.r;
        int i6 = xtVar2.xt;
        j.xt xtVarJ2 = null;
        if (i5 >= i6) {
            int i7 = xtVar2.r;
            if (i5 < i6 + i7) {
                xtVar2.r = i7 - 1;
                xtVarJ = this.j.j(4, xtVar.xt, 1, xtVar2.cw);
            }
            i3 = xtVar.xt;
            i4 = xtVar2.xt;
            if (i3 > i4) {
                xtVar2.xt = i4 + 1;
            } else {
                int i8 = xtVar2.r;
                if (i3 < i4 + i8) {
                    int i9 = (i4 + i8) - i3;
                    xtVarJ2 = this.j.j(4, i3 + 1, i9, xtVar2.cw);
                    xtVar2.r -= i9;
                }
            }
            list.set(i2, xtVar);
            if (xtVar2.r <= 0) {
                list.set(i, xtVar2);
            } else {
                list.remove(i);
                this.j.j(xtVar2);
            }
            if (xtVarJ != null) {
                list.add(i, xtVarJ);
            }
            if (xtVarJ2 == null) {
                list.add(i, xtVarJ2);
                return;
            }
            return;
        }
        xtVar2.xt = i6 - 1;
        xtVarJ = null;
        i3 = xtVar.xt;
        i4 = xtVar2.xt;
        if (i3 > i4) {
        }
        list.set(i2, xtVar);
        if (xtVar2.r <= 0) {
        }
        if (xtVarJ != null) {
        }
        if (xtVarJ2 == null) {
        }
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
