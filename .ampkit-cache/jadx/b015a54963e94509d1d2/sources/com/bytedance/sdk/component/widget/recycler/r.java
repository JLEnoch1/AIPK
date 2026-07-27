package com.bytedance.sdk.component.widget.recycler;

import androidx.core.location.LocationRequestCompat;
import com.bytedance.sdk.component.widget.recycler.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class r implements Runnable {
    static final ThreadLocal<r> j = new ThreadLocal<>();
    static Comparator<xt> up = new Comparator<xt>() { // from class: com.bytedance.sdk.component.widget.recycler.r.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public int compare(xt xtVar, xt xtVar2) {
            RecyclerView recyclerView = xtVar.r;
            if ((recyclerView == null) != (xtVar2.r == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z = xtVar.j;
            if (z != xtVar2.j) {
                return z ? -1 : 1;
            }
            int i = xtVar2.xt - xtVar.xt;
            if (i != 0) {
                return i;
            }
            int i2 = xtVar.cw - xtVar2.cw;
            if (i2 != 0) {
                return i2;
            }
            return 0;
        }
    };
    long cw;
    long r;
    ArrayList<RecyclerView> xt = new ArrayList<>();
    private ArrayList<xt> m = new ArrayList<>();

    static class xt {
        public int cw;
        public boolean j;
        public RecyclerView r;
        public int up;
        public int xt;

        xt() {
        }

        public void j() {
            this.j = false;
            this.xt = 0;
            this.cw = 0;
            this.r = null;
            this.up = 0;
        }
    }

    r() {
    }

    public void j(RecyclerView recyclerView) {
        this.xt.add(recyclerView);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            com.bytedance.sdk.component.widget.recycler.j.j.j.j("RV Prefetch");
            if (!this.xt.isEmpty()) {
                int size = this.xt.size();
                long jMax = 0;
                for (int i = 0; i < size; i++) {
                    RecyclerView recyclerView = this.xt.get(i);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    j(TimeUnit.MILLISECONDS.toNanos(jMax) + this.r);
                }
            }
        } finally {
            this.cw = 0L;
            com.bytedance.sdk.component.widget.recycler.j.j.j.j();
        }
    }

    public void xt(RecyclerView recyclerView) {
        this.xt.remove(recyclerView);
    }

    static class j implements RecyclerView.g.j {
        int[] cw;
        int j;
        int r;
        int xt;

        j() {
        }

        void j(int i, int i2) {
            this.j = i;
            this.xt = i2;
        }

        @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.g.j
        public void xt(int i, int i2) {
            if (i < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i2 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i3 = this.r * 2;
            int[] iArr = this.cw;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.cw = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i3 >= iArr.length) {
                int[] iArr3 = new int[i3 * 2];
                this.cw = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.cw;
            iArr4[i3] = i;
            iArr4[i3 + 1] = i2;
            this.r++;
        }

        void j(RecyclerView recyclerView, boolean z) {
            this.r = 0;
            int[] iArr = this.cw;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.g gVar = recyclerView.ws;
            if (recyclerView.jy == null || gVar == null || !gVar.ws()) {
                return;
            }
            if (z) {
                if (!recyclerView.m.r()) {
                    gVar.j(recyclerView.jy.j(), this);
                }
            } else if (!recyclerView.tj()) {
                gVar.j(this.j, this.xt, recyclerView.p, this);
            }
            int i = this.r;
            if (i > gVar.av) {
                gVar.av = i;
                gVar.i = z;
                recyclerView.up.xt();
            }
        }

        boolean j(int i) {
            if (this.cw != null) {
                int i2 = this.r * 2;
                for (int i3 = 0; i3 < i2; i3 += 2) {
                    if (this.cw[i3] == i) {
                        return true;
                    }
                }
            }
            return false;
        }

        void j() {
            int[] iArr = this.cw;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.r = 0;
        }
    }

    private void xt(long j2) {
        for (int i = 0; i < this.m.size(); i++) {
            xt xtVar = this.m.get(i);
            if (xtVar.r == null) {
                return;
            }
            j(xtVar, j2);
            xtVar.j();
        }
    }

    void j(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.isAttachedToWindow() && this.cw == 0) {
            this.cw = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.l.j(i, i2);
    }

    private void j() {
        xt xtVar;
        int size = this.xt.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView = this.xt.get(i2);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.l.j(recyclerView, false);
                i += recyclerView.l.r;
            }
        }
        this.m.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView2 = this.xt.get(i4);
            if (recyclerView2.getWindowVisibility() == 0) {
                j jVar = recyclerView2.l;
                int iAbs = Math.abs(jVar.j) + Math.abs(jVar.xt);
                for (int i5 = 0; i5 < jVar.r * 2; i5 += 2) {
                    if (i3 >= this.m.size()) {
                        xtVar = new xt();
                        this.m.add(xtVar);
                    } else {
                        xtVar = this.m.get(i3);
                    }
                    int[] iArr = jVar.cw;
                    int i6 = iArr[i5 + 1];
                    xtVar.j = i6 <= iAbs;
                    xtVar.xt = iAbs;
                    xtVar.cw = i6;
                    xtVar.r = recyclerView2;
                    xtVar.up = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(this.m, up);
    }

    static boolean j(RecyclerView recyclerView, int i) {
        int iCw = recyclerView.ae.cw();
        for (int i2 = 0; i2 < iCw; i2++) {
            RecyclerView.v vVarUp = RecyclerView.up(recyclerView.ae.r(i2));
            if (vVarUp.cw == i && !vVarUp.ws()) {
                return true;
            }
        }
        return false;
    }

    private RecyclerView.v j(RecyclerView recyclerView, int i, long j2) {
        if (j(recyclerView, i)) {
            return null;
        }
        RecyclerView.av avVar = recyclerView.up;
        try {
            recyclerView.vl();
            RecyclerView.v vVarJ = avVar.j(i, false, j2);
            if (vVarJ != null) {
                if (vVarJ.av() && !vVarJ.ws()) {
                    avVar.j(vVarJ.j);
                } else {
                    avVar.j(vVarJ, false);
                }
            }
            return vVarJ;
        } finally {
            recyclerView.xt(false);
        }
    }

    private void j(RecyclerView recyclerView, long j2) {
        if (recyclerView != null) {
            if (recyclerView.v && recyclerView.ae.cw() != 0) {
                recyclerView.cw();
            }
            j jVar = recyclerView.l;
            jVar.j(recyclerView, true);
            if (jVar.r != 0) {
                try {
                    com.bytedance.sdk.component.widget.recycler.j.j.j.j("RV Nested Prefetch");
                    recyclerView.p.j(recyclerView.jy);
                    for (int i = 0; i < jVar.r * 2; i += 2) {
                        j(recyclerView, jVar.cw[i], j2);
                    }
                } finally {
                    com.bytedance.sdk.component.widget.recycler.j.j.j.j();
                }
            }
        }
    }

    private void j(xt xtVar, long j2) {
        RecyclerView.v vVarJ = j(xtVar.r, xtVar.up, xtVar.j ? LocationRequestCompat.PASSIVE_INTERVAL : j2);
        if (vVarJ == null || vVarJ.xt == null || !vVarJ.av() || vVarJ.ws()) {
            return;
        }
        j(vVarJ.xt.get(), j2);
    }

    void j(long j2) {
        j();
        xt(j2);
    }
}
