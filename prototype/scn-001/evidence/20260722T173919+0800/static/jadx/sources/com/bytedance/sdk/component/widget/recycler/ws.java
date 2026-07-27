package com.bytedance.sdk.component.widget.recycler;

import com.bytedance.sdk.component.widget.recycler.RecyclerView;
import com.bytedance.sdk.component.widget.recycler.j.xt.r;

/* JADX INFO: loaded from: classes2.dex */
class ws {
    final com.bytedance.sdk.component.widget.recycler.j.xt.j<RecyclerView.v, j> j = new com.bytedance.sdk.component.widget.recycler.j.xt.j<>();
    final com.bytedance.sdk.component.widget.recycler.j.xt.cw<RecyclerView.v> xt = new com.bytedance.sdk.component.widget.recycler.j.xt.cw<>();

    interface xt {
        void cw(RecyclerView.v vVar, RecyclerView.m.xt xtVar, RecyclerView.m.xt xtVar2);

        void j(RecyclerView.v vVar);

        void j(RecyclerView.v vVar, RecyclerView.m.xt xtVar, RecyclerView.m.xt xtVar2);

        void xt(RecyclerView.v vVar, RecyclerView.m.xt xtVar, RecyclerView.m.xt xtVar2);
    }

    ws() {
    }

    void ae(RecyclerView.v vVar) {
        int iXt = this.xt.xt() - 1;
        while (true) {
            if (iXt < 0) {
                break;
            }
            if (vVar == this.xt.cw(iXt)) {
                this.xt.j(iXt);
                break;
            }
            iXt--;
        }
        j jVarRemove = this.j.remove(vVar);
        if (jVarRemove != null) {
            j.j(jVarRemove);
        }
    }

    RecyclerView.m.xt cw(RecyclerView.v vVar) {
        return j(vVar, 8);
    }

    void j() {
        this.j.clear();
        this.xt.cw();
    }

    void m(RecyclerView.v vVar) {
        j jVar = this.j.get(vVar);
        if (jVar != null) {
            jVar.j &= -2;
        }
    }

    boolean r(RecyclerView.v vVar) {
        j jVar = this.j.get(vVar);
        return (jVar == null || (jVar.j & 4) == 0) ? false : true;
    }

    public void tl(RecyclerView.v vVar) {
        m(vVar);
    }

    void up(RecyclerView.v vVar) {
        j jVarJ = this.j.get(vVar);
        if (jVarJ == null) {
            jVarJ = j.j();
            this.j.put(vVar, jVarJ);
        }
        jVarJ.j |= 1;
    }

    RecyclerView.m.xt xt(RecyclerView.v vVar) {
        return j(vVar, 4);
    }

    static class j {
        static r.j<j> r = new r.xt(20);
        RecyclerView.m.xt cw;
        int j;
        RecyclerView.m.xt xt;

        private j() {
        }

        static j j() {
            j jVarJ = r.j();
            return jVarJ == null ? new j() : jVarJ;
        }

        static void xt() {
            while (r.j() != null) {
            }
        }

        static void j(j jVar) {
            jVar.j = 0;
            jVar.xt = null;
            jVar.cw = null;
            r.j(jVar);
        }
    }

    void cw(RecyclerView.v vVar, RecyclerView.m.xt xtVar) {
        j jVarJ = this.j.get(vVar);
        if (jVarJ == null) {
            jVarJ = j.j();
            this.j.put(vVar, jVarJ);
        }
        jVarJ.cw = xtVar;
        jVarJ.j |= 8;
    }

    void xt(RecyclerView.v vVar, RecyclerView.m.xt xtVar) {
        j jVarJ = this.j.get(vVar);
        if (jVarJ == null) {
            jVarJ = j.j();
            this.j.put(vVar, jVarJ);
        }
        jVarJ.j |= 2;
        jVarJ.xt = xtVar;
    }

    void j(RecyclerView.v vVar, RecyclerView.m.xt xtVar) {
        j jVarJ = this.j.get(vVar);
        if (jVarJ == null) {
            jVarJ = j.j();
            this.j.put(vVar, jVarJ);
        }
        jVarJ.xt = xtVar;
        jVarJ.j |= 4;
    }

    void xt() {
        j.xt();
    }

    boolean j(RecyclerView.v vVar) {
        j jVar = this.j.get(vVar);
        return (jVar == null || (jVar.j & 1) == 0) ? false : true;
    }

    private RecyclerView.m.xt j(RecyclerView.v vVar, int i) {
        j jVarXt;
        RecyclerView.m.xt xtVar;
        int iJ = this.j.j(vVar);
        if (iJ >= 0 && (jVarXt = this.j.xt(iJ)) != null) {
            int i2 = jVarXt.j;
            if ((i2 & i) != 0) {
                int i3 = (~i) & i2;
                jVarXt.j = i3;
                if (i == 4) {
                    xtVar = jVarXt.xt;
                } else if (i == 8) {
                    xtVar = jVarXt.cw;
                } else {
                    throw new IllegalArgumentException("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    this.j.cw(iJ);
                    j.j(jVarXt);
                }
                return xtVar;
            }
        }
        return null;
    }

    void j(long j2, RecyclerView.v vVar) {
        this.xt.xt(j2, vVar);
    }

    RecyclerView.v j(long j2) {
        return this.xt.j(j2);
    }

    void j(xt xtVar) {
        for (int size = this.j.size() - 1; size >= 0; size--) {
            RecyclerView.v vVarJ = this.j.j(size);
            j jVarCw = this.j.cw(size);
            int i = jVarCw.j;
            if ((i & 3) == 3) {
                xtVar.j(vVarJ);
            } else if ((i & 1) != 0) {
                RecyclerView.m.xt xtVar2 = jVarCw.xt;
                if (xtVar2 == null) {
                    xtVar.j(vVarJ);
                } else {
                    xtVar.j(vVarJ, xtVar2, jVarCw.cw);
                }
            } else if ((i & 14) == 14) {
                xtVar.xt(vVarJ, jVarCw.xt, jVarCw.cw);
            } else if ((i & 12) == 12) {
                xtVar.cw(vVarJ, jVarCw.xt, jVarCw.cw);
            } else if ((i & 4) != 0) {
                xtVar.j(vVarJ, jVarCw.xt, null);
            } else if ((i & 8) != 0) {
                xtVar.xt(vVarJ, jVarCw.xt, jVarCw.cw);
            }
            j.j(jVarCw);
        }
    }
}
