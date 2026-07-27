package com.bytedance.sdk.component.widget.recycler;

import com.bytedance.sdk.component.widget.recycler.RecyclerView;
import com.bytedance.sdk.component.widget.recycler.ae;
import com.bytedance.sdk.component.widget.recycler.j.xt.r;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class j implements ae.j {
    private r.j<xt> ae;
    final InterfaceC0298j cw;
    final ArrayList<xt> j;
    final ae m;
    Runnable r;
    private int tl;
    final boolean up;
    final ArrayList<xt> xt;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.widget.recycler.j$j, reason: collision with other inner class name */
    interface InterfaceC0298j {
        void cw(int i, int i2);

        RecyclerView.v j(int i);

        void j(int i, int i2);

        void j(int i, int i2, Object obj);

        void r(int i, int i2);

        void xt(int i, int i2);
    }

    static class xt {
        Object cw;
        int j;
        int r;
        int xt;

        xt(int i, int i2, int i3, Object obj) {
            this.j = i;
            this.xt = i2;
            this.r = i3;
            this.cw = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            xt xtVar = (xt) obj;
            int i = this.j;
            if (i != xtVar.j) {
                return false;
            }
            if (i == 8 && Math.abs(this.r - this.xt) == 1 && this.r == xtVar.xt && this.xt == xtVar.r) {
                return true;
            }
            if (this.r != xtVar.r || this.xt != xtVar.xt) {
                return false;
            }
            Object obj2 = this.cw;
            if (obj2 != null) {
                if (!obj2.equals(xtVar.cw)) {
                    return false;
                }
            } else if (xtVar.cw != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.j * 31) + this.xt) * 31) + this.r;
        }

        String j() {
            int i = this.j;
            return i != 1 ? i != 2 ? i != 4 ? i != 8 ? "??" : "mv" : "up" : "rm" : "add";
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + j() + ",s:" + this.xt + "c:" + this.r + ",p:" + this.cw + "]";
        }
    }

    j(InterfaceC0298j interfaceC0298j) {
        this(interfaceC0298j, false);
    }

    private void ae(xt xtVar) {
        this.xt.add(xtVar);
        int i = xtVar.j;
        if (i == 1) {
            this.cw.cw(xtVar.xt, xtVar.r);
            return;
        }
        if (i == 2) {
            this.cw.xt(xtVar.xt, xtVar.r);
        } else if (i == 4) {
            this.cw.j(xtVar.xt, xtVar.r, xtVar.cw);
        } else {
            if (i != 8) {
                throw new IllegalArgumentException("Unknown update op type for ".concat(String.valueOf(xtVar)));
            }
            this.cw.r(xtVar.xt, xtVar.r);
        }
    }

    private void m(xt xtVar) {
        ae(xtVar);
    }

    private void r(xt xtVar) {
        int i = xtVar.xt;
        int i2 = xtVar.r + i;
        int i3 = i;
        byte b2 = -1;
        int i4 = 0;
        while (i < i2) {
            if (this.cw.j(i) != null || r(i)) {
                if (b2 == 0) {
                    up(j(4, i3, i4, xtVar.cw));
                    i3 = i;
                    i4 = 0;
                }
                b2 = 1;
            } else {
                if (b2 == 1) {
                    ae(j(4, i3, i4, xtVar.cw));
                    i3 = i;
                    i4 = 0;
                }
                b2 = 0;
            }
            i4++;
            i++;
        }
        if (i4 != xtVar.r) {
            Object obj = xtVar.cw;
            j(xtVar);
            xtVar = j(4, i3, i4, obj);
        }
        if (b2 == 0) {
            up(xtVar);
        } else {
            ae(xtVar);
        }
    }

    private void up(xt xtVar) {
        int i;
        int i2 = xtVar.j;
        if (i2 == 1 || i2 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iXt = xt(xtVar.xt, i2);
        int i3 = xtVar.xt;
        int i4 = xtVar.j;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                throw new IllegalArgumentException("op should be remove or update.".concat(String.valueOf(xtVar)));
            }
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < xtVar.r; i6++) {
            int iXt2 = xt(xtVar.xt + (i * i6), xtVar.j);
            int i7 = xtVar.j;
            if (i7 == 2 ? iXt2 == iXt : i7 == 4 && iXt2 == iXt + 1) {
                i5++;
            } else {
                xt xtVarJ = j(i7, iXt, i5, xtVar.cw);
                j(xtVarJ, i3);
                j(xtVarJ);
                if (xtVar.j == 4) {
                    i3 += i5;
                }
                iXt = iXt2;
                i5 = 1;
            }
        }
        Object obj = xtVar.cw;
        j(xtVar);
        if (i5 > 0) {
            xt xtVarJ2 = j(xtVar.j, iXt, i5, obj);
            j(xtVarJ2, i3);
            j(xtVarJ2);
        }
    }

    void cw() {
        int size = this.xt.size();
        for (int i = 0; i < size; i++) {
            this.xt.get(i);
        }
        j(this.xt);
        this.tl = 0;
    }

    void j() {
        j(this.j);
        j(this.xt);
        this.tl = 0;
    }

    void xt() {
        this.m.j(this.j);
        int size = this.j.size();
        for (int i = 0; i < size; i++) {
            xt xtVar = this.j.get(i);
            int i2 = xtVar.j;
            if (i2 == 1) {
                m(xtVar);
            } else if (i2 == 2) {
                cw(xtVar);
            } else if (i2 == 4) {
                r(xtVar);
            } else if (i2 == 8) {
                xt(xtVar);
            }
            Runnable runnable = this.r;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.j.clear();
    }

    j(InterfaceC0298j interfaceC0298j, boolean z) {
        this.ae = new r.xt(30);
        this.j = new ArrayList<>();
        this.xt = new ArrayList<>();
        this.tl = 0;
        this.cw = interfaceC0298j;
        this.up = z;
        this.m = new ae(this);
    }

    boolean m() {
        return (this.xt.isEmpty() || this.j.isEmpty()) ? false : true;
    }

    void j(xt xtVar, int i) {
        int i2 = xtVar.j;
        if (i2 == 2) {
            this.cw.j(i, xtVar.r);
        } else {
            if (i2 == 4) {
                this.cw.j(i, xtVar.r, xtVar.cw);
                return;
            }
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        }
    }

    private void cw(xt xtVar) {
        boolean z;
        byte b2;
        int i = xtVar.xt;
        int i2 = xtVar.r + i;
        byte b3 = -1;
        int i3 = i;
        int i4 = 0;
        while (i3 < i2) {
            if (this.cw.j(i3) != null || r(i3)) {
                if (b3 == 0) {
                    up(j(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                b2 = 1;
            } else {
                if (b3 == 1) {
                    ae(j(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                b2 = 0;
            }
            if (z) {
                i3 -= i4;
                i2 -= i4;
                i4 = 1;
            } else {
                i4++;
            }
            i3++;
            b3 = b2;
        }
        if (i4 != xtVar.r) {
            j(xtVar);
            xtVar = j(2, i, i4, null);
        }
        if (b3 == 0) {
            up(xtVar);
        } else {
            ae(xtVar);
        }
    }

    boolean j(int i) {
        return (i & this.tl) != 0;
    }

    int j(int i, int i2) {
        int size = this.xt.size();
        while (i2 < size) {
            xt xtVar = this.xt.get(i2);
            int i3 = xtVar.j;
            if (i3 == 8) {
                int i4 = xtVar.xt;
                if (i4 == i) {
                    i = xtVar.r;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (xtVar.r <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = xtVar.xt;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = xtVar.r;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += xtVar.r;
                }
            }
            i2++;
        }
        return i;
    }

    private void xt(xt xtVar) {
        ae(xtVar);
    }

    private int xt(int i, int i2) {
        int i3;
        int i4;
        for (int size = this.xt.size() - 1; size >= 0; size--) {
            xt xtVar = this.xt.get(size);
            int i5 = xtVar.j;
            if (i5 == 8) {
                int i6 = xtVar.xt;
                int i7 = xtVar.r;
                if (i6 < i7) {
                    i4 = i6;
                    i3 = i7;
                } else {
                    i3 = i6;
                    i4 = i7;
                }
                if (i < i4 || i > i3) {
                    if (i < i6) {
                        if (i2 == 1) {
                            xtVar.xt = i6 + 1;
                            xtVar.r = i7 + 1;
                        } else if (i2 == 2) {
                            xtVar.xt = i6 - 1;
                            xtVar.r = i7 - 1;
                        }
                    }
                } else if (i4 == i6) {
                    if (i2 == 1) {
                        xtVar.r = i7 + 1;
                    } else if (i2 == 2) {
                        xtVar.r = i7 - 1;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        xtVar.xt = i6 + 1;
                    } else if (i2 == 2) {
                        xtVar.xt = i6 - 1;
                    }
                    i--;
                }
            } else {
                int i8 = xtVar.xt;
                if (i8 <= i) {
                    if (i5 == 1) {
                        i -= xtVar.r;
                    } else if (i5 == 2) {
                        i += xtVar.r;
                    }
                } else if (i2 == 1) {
                    xtVar.xt = i8 + 1;
                } else if (i2 == 2) {
                    xtVar.xt = i8 - 1;
                }
            }
        }
        for (int size2 = this.xt.size() - 1; size2 >= 0; size2--) {
            xt xtVar2 = this.xt.get(size2);
            if (xtVar2.j == 8) {
                int i9 = xtVar2.r;
                if (i9 == xtVar2.xt || i9 < 0) {
                    this.xt.remove(size2);
                    j(xtVar2);
                }
            } else if (xtVar2.r <= 0) {
                this.xt.remove(size2);
                j(xtVar2);
            }
        }
        return i;
    }

    private boolean r(int i) {
        int size = this.xt.size();
        for (int i2 = 0; i2 < size; i2++) {
            xt xtVar = this.xt.get(i2);
            int i3 = xtVar.j;
            if (i3 == 8) {
                if (j(xtVar.r, i2 + 1) == i) {
                    return true;
                }
            } else if (i3 == 1) {
                int i4 = xtVar.xt;
                int i5 = xtVar.r + i4;
                while (i4 < i5) {
                    if (j(i4, i2 + 1) == i) {
                        return true;
                    }
                    i4++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public int cw(int i) {
        int size = this.j.size();
        for (int i2 = 0; i2 < size; i2++) {
            xt xtVar = this.j.get(i2);
            int i3 = xtVar.j;
            if (i3 != 1) {
                if (i3 == 2) {
                    int i4 = xtVar.xt;
                    if (i4 <= i) {
                        int i5 = xtVar.r;
                        if (i4 + i5 > i) {
                            return -1;
                        }
                        i -= i5;
                    } else {
                        continue;
                    }
                } else if (i3 == 8) {
                    int i6 = xtVar.xt;
                    if (i6 == i) {
                        i = xtVar.r;
                    } else {
                        if (i6 < i) {
                            i--;
                        }
                        if (xtVar.r <= i) {
                            i++;
                        }
                    }
                }
            } else if (xtVar.xt <= i) {
                i += xtVar.r;
            }
        }
        return i;
    }

    boolean j(int i, int i2, Object obj) {
        if (i2 <= 0) {
            return false;
        }
        this.j.add(j(4, i, i2, obj));
        this.tl |= 4;
        return this.j.size() == 1;
    }

    void up() {
        cw();
        int size = this.j.size();
        for (int i = 0; i < size; i++) {
            xt xtVar = this.j.get(i);
            int i2 = xtVar.j;
            if (i2 == 1) {
                this.cw.cw(xtVar.xt, xtVar.r);
            } else if (i2 == 2) {
                this.cw.j(xtVar.xt, xtVar.r);
            } else if (i2 == 4) {
                this.cw.j(xtVar.xt, xtVar.r, xtVar.cw);
            } else if (i2 == 8) {
                this.cw.r(xtVar.xt, xtVar.r);
            }
            Runnable runnable = this.r;
            if (runnable != null) {
                runnable.run();
            }
        }
        j(this.j);
        this.tl = 0;
    }

    @Override // com.bytedance.sdk.component.widget.recycler.ae.j
    public xt j(int i, int i2, int i3, Object obj) {
        xt xtVarJ = this.ae.j();
        if (xtVarJ == null) {
            return new xt(i, i2, i3, obj);
        }
        xtVarJ.j = i;
        xtVarJ.xt = i2;
        xtVarJ.r = i3;
        xtVarJ.cw = obj;
        return xtVarJ;
    }

    boolean r() {
        return this.j.size() > 0;
    }

    @Override // com.bytedance.sdk.component.widget.recycler.ae.j
    public void j(xt xtVar) {
        if (this.up) {
            return;
        }
        xtVar.cw = null;
        this.ae.j(xtVar);
    }

    void j(List<xt> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            j(list.get(i));
        }
        list.clear();
    }

    int xt(int i) {
        return j(i, 0);
    }
}
