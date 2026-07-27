package com.bytedance.sdk.component.widget.recycler;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.component.widget.recycler.RecyclerView;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class up extends RecyclerView.g implements RecyclerView.mi.xt {
    final j ae;
    private int ch;
    boolean cw;
    private boolean f;
    int j;
    private boolean kt;
    r m;
    private boolean mi;
    int r;
    private boolean tj;
    int up;
    private boolean v;
    private cw w;
    private final xt x;
    tl xt;

    static class cw {
        int ae;
        int cw;
        int m;
        int oq;
        int r;
        int up;
        boolean vl;
        int xt;
        boolean j = true;
        int tl = 0;
        boolean g = false;
        List<RecyclerView.v> qv = null;

        cw() {
        }

        private View xt() {
            int size = this.qv.size();
            for (int i = 0; i < size; i++) {
                View view = this.qv.get(i).j;
                RecyclerView.oq oqVar = (RecyclerView.oq) view.getLayoutParams();
                if (!oqVar.xt() && this.r == oqVar.r()) {
                    j(view);
                    return view;
                }
            }
            return null;
        }

        boolean j(RecyclerView.kt ktVar) {
            int i = this.r;
            return i >= 0 && i < ktVar.r();
        }

        View j(RecyclerView.av avVar) {
            if (this.qv != null) {
                return xt();
            }
            View viewXt = avVar.xt(this.r);
            this.r += this.up;
            return viewXt;
        }

        public void j() {
            j((View) null);
        }

        public View xt(View view) {
            int iR;
            int size = this.qv.size();
            View view2 = null;
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < size; i2++) {
                View view3 = this.qv.get(i2).j;
                RecyclerView.oq oqVar = (RecyclerView.oq) view3.getLayoutParams();
                if (view3 != view && !oqVar.xt() && (iR = (oqVar.r() - this.r) * this.up) >= 0 && iR < i) {
                    view2 = view3;
                    if (iR == 0) {
                        break;
                    }
                    i = iR;
                }
            }
            return view2;
        }

        public void j(View view) {
            View viewXt = xt(view);
            if (viewXt == null) {
                this.r = -1;
            } else {
                this.r = ((RecyclerView.oq) viewXt.getLayoutParams()).r();
            }
        }
    }

    static class j {
        int cw;
        tl j;
        boolean r;
        boolean up;
        int xt;

        j() {
            j();
        }

        void j() {
            this.xt = -1;
            this.cw = Integer.MIN_VALUE;
            this.r = false;
            this.up = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.xt + ", mCoordinate=" + this.cw + ", mLayoutFromEnd=" + this.r + ", mValid=" + this.up + '}';
        }

        void xt() {
            this.cw = this.r ? this.j.r() : this.j.cw();
        }

        public void xt(View view, int i) {
            if (this.r) {
                this.cw = this.j.xt(view) + this.j.xt();
            } else {
                this.cw = this.j.j(view);
            }
            this.xt = i;
        }

        boolean j(View view, RecyclerView.kt ktVar) {
            RecyclerView.oq oqVar = (RecyclerView.oq) view.getLayoutParams();
            return !oqVar.xt() && oqVar.r() >= 0 && oqVar.r() < ktVar.r();
        }

        public void j(View view, int i) {
            int iXt = this.j.xt();
            if (iXt >= 0) {
                xt(view, i);
                return;
            }
            this.xt = i;
            if (this.r) {
                int iR = (this.j.r() - iXt) - this.j.xt(view);
                this.cw = this.j.r() - iR;
                if (iR > 0) {
                    int iUp = this.cw - this.j.up(view);
                    int iCw = this.j.cw();
                    int iMin = iUp - (iCw + Math.min(this.j.j(view) - iCw, 0));
                    if (iMin < 0) {
                        this.cw += Math.min(iR, -iMin);
                        return;
                    }
                    return;
                }
                return;
            }
            int iJ = this.j.j(view);
            int iCw2 = iJ - this.j.cw();
            this.cw = iJ;
            if (iCw2 > 0) {
                int iR2 = (this.j.r() - Math.min(0, (this.j.r() - iXt) - this.j.xt(view))) - (iJ + this.j.up(view));
                if (iR2 < 0) {
                    this.cw -= Math.min(iCw2, -iR2);
                }
            }
        }
    }

    public static class r implements Parcelable {
        public static final Parcelable.Creator<r> CREATOR = new Parcelable.Creator<r>() { // from class: com.bytedance.sdk.component.widget.recycler.up.r.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public r createFromParcel(Parcel parcel) {
                return new r(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public r[] newArray(int i) {
                return new r[i];
            }
        };
        boolean cw;
        int j;
        int xt;

        public r() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        boolean j() {
            return this.j >= 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.j);
            parcel.writeInt(this.xt);
            parcel.writeInt(this.cw ? 1 : 0);
        }

        void xt() {
            this.j = -1;
        }

        r(Parcel parcel) {
            this.j = parcel.readInt();
            this.xt = parcel.readInt();
            this.cw = parcel.readInt() == 1;
        }
    }

    protected static class xt {
        public boolean cw;
        public int j;
        public boolean r;
        public boolean xt;

        protected xt() {
        }

        void j() {
            this.j = 0;
            this.xt = false;
            this.cw = false;
            this.r = false;
        }
    }

    public up(Context context) {
        this(context, 1, false);
    }

    private void ae(int i, int i2) {
        this.w.cw = i2 - this.xt.cw();
        cw cwVar = this.w;
        cwVar.r = i;
        cwVar.up = this.cw ? 1 : -1;
        cwVar.m = -1;
        cwVar.xt = i2;
        cwVar.ae = Integer.MIN_VALUE;
    }

    private View ed() {
        return tl(this.cw ? 0 : mi() - 1);
    }

    private int g(RecyclerView.kt ktVar) {
        if (mi() == 0) {
            return 0;
        }
        m();
        return oq.j(ktVar, this.xt, j(!this.f, true), xt(!this.f, true), this, this.f, this.cw);
    }

    private void m(int i, int i2) {
        this.w.cw = this.xt.r() - i2;
        cw cwVar = this.w;
        cwVar.up = this.cw ? -1 : 1;
        cwVar.r = i;
        cwVar.m = 1;
        cwVar.xt = i2;
        cwVar.ae = Integer.MIN_VALUE;
    }

    private int oq(RecyclerView.kt ktVar) {
        if (mi() == 0) {
            return 0;
        }
        m();
        return oq.j(ktVar, this.xt, j(!this.f, true), xt(!this.f, true), this, this.f);
    }

    private int qv(RecyclerView.kt ktVar) {
        if (mi() == 0) {
            return 0;
        }
        m();
        return oq.xt(ktVar, this.xt, j(!this.f, true), xt(!this.f, true), this, this.f);
    }

    private View uf() {
        return tl(this.cw ? mi() - 1 : 0);
    }

    private void wq() {
        if (this.j == 1 || !up()) {
            this.cw = this.kt;
        } else {
            this.cw = !this.kt;
        }
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    public boolean cw() {
        return this.j == 0;
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    public void j(RecyclerView recyclerView, RecyclerView.av avVar) {
        super.j(recyclerView, avVar);
        if (this.v) {
            cw(avVar);
            avVar.j();
        }
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    public boolean j() {
        return true;
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    public boolean r() {
        return this.j == 1;
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    public int tl(RecyclerView.kt ktVar) {
        return qv(ktVar);
    }

    protected boolean up() {
        return i() == 1;
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    public boolean vl() {
        return this.m == null && this.mi == this.tj;
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    public RecyclerView.oq xt() {
        return new RecyclerView.oq(-2, -2);
    }

    public up(Context context, int i, boolean z) {
        this.j = 1;
        this.kt = false;
        this.cw = false;
        this.tj = false;
        this.f = true;
        this.r = -1;
        this.up = Integer.MIN_VALUE;
        this.m = null;
        this.ae = new j();
        this.x = new xt();
        this.ch = 2;
        j(i);
        j(z);
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.mi.xt
    public PointF cw(int i) {
        if (mi() == 0) {
            return null;
        }
        int i2 = (i < r(tl(0))) != this.cw ? -1 : 1;
        return this.j == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    public void r(int i) {
        this.r = i;
        this.up = Integer.MIN_VALUE;
        r rVar = this.m;
        if (rVar != null) {
            rVar.xt();
        }
        jy();
    }

    boolean tl() {
        return this.xt.tl() == 0 && this.xt.up() == 0;
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    public int up(RecyclerView.kt ktVar) {
        return oq(ktVar);
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    public View xt(int i) {
        int iMi = mi();
        if (iMi == 0) {
            return null;
        }
        int iR = i - r(tl(0));
        if (iR >= 0 && iR < iMi) {
            View viewTl = tl(iR);
            if (r(viewTl) == i) {
                return viewTl;
            }
        }
        return super.xt(i);
    }

    private View tl(RecyclerView.av avVar, RecyclerView.kt ktVar) {
        return j(0, mi());
    }

    int up(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.j == 1) ? 1 : Integer.MIN_VALUE : this.j == 0 ? 1 : Integer.MIN_VALUE : this.j == 1 ? -1 : Integer.MIN_VALUE : this.j == 0 ? -1 : Integer.MIN_VALUE : (this.j != 1 && up()) ? -1 : 1 : (this.j != 1 && up()) ? 1 : -1;
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    boolean g() {
        return (tj() == 1073741824 || kt() == 1073741824 || !rn()) ? false : true;
    }

    public int oq() {
        View viewJ = j(0, mi(), false, true);
        if (viewJ == null) {
            return -1;
        }
        return r(viewJ);
    }

    public int qv() {
        View viewJ = j(mi() - 1, -1, false, true);
        if (viewJ == null) {
            return -1;
        }
        return r(viewJ);
    }

    private View g(RecyclerView.av avVar, RecyclerView.kt ktVar) {
        return j(mi() - 1, -1);
    }

    public void j(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("invalid orientation:".concat(String.valueOf(i)));
        }
        j((String) null);
        if (i != this.j || this.xt == null) {
            tl tlVarJ = tl.j(this, i);
            this.xt = tlVarJ;
            this.ae.j = tlVarJ;
            this.j = i;
            jy();
        }
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    public int cw(RecyclerView.kt ktVar) {
        return g(ktVar);
    }

    cw ae() {
        return new cw();
    }

    int cw(int i, RecyclerView.av avVar, RecyclerView.kt ktVar) {
        if (mi() == 0 || i == 0) {
            return 0;
        }
        this.w.j = true;
        m();
        int i2 = i > 0 ? 1 : -1;
        int iAbs = Math.abs(i);
        j(i2, iAbs, true, ktVar);
        cw cwVar = this.w;
        int iJ = cwVar.ae + j(avVar, cwVar, ktVar, false);
        if (iJ < 0) {
            return 0;
        }
        if (iAbs > iJ) {
            i = i2 * iJ;
        }
        this.xt.j(-i);
        this.w.oq = i;
        return i;
    }

    void m() {
        if (this.w == null) {
            this.w = ae();
        }
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    public int r(RecyclerView.kt ktVar) {
        return g(ktVar);
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    public void xt(RecyclerView.kt ktVar) {
        super.xt(ktVar);
        this.m = null;
        this.r = -1;
        this.up = Integer.MIN_VALUE;
        this.ae.j();
    }

    private View r(RecyclerView.av avVar, RecyclerView.kt ktVar) {
        return j(avVar, ktVar, 0, mi(), ktVar.r());
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    public int ae(RecyclerView.kt ktVar) {
        return qv(ktVar);
    }

    private View ae(RecyclerView.av avVar, RecyclerView.kt ktVar) {
        return this.cw ? g(avVar, ktVar) : tl(avVar, ktVar);
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    public int m(RecyclerView.kt ktVar) {
        return oq(ktVar);
    }

    private View m(RecyclerView.av avVar, RecyclerView.kt ktVar) {
        return this.cw ? tl(avVar, ktVar) : g(avVar, ktVar);
    }

    private View up(RecyclerView.av avVar, RecyclerView.kt ktVar) {
        return j(avVar, ktVar, mi() - 1, -1, ktVar.r());
    }

    private void xt(RecyclerView.av avVar, RecyclerView.kt ktVar, int i, int i2) {
        if (!ktVar.xt() || mi() == 0 || ktVar.j() || !vl()) {
            return;
        }
        List<RecyclerView.v> listCw = avVar.cw();
        int size = listCw.size();
        int iR = r(tl(0));
        int iUp = 0;
        int iUp2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            RecyclerView.v vVar = listCw.get(i3);
            if (!vVar.i()) {
                if (((vVar.r() < iR) != this.cw ? (byte) -1 : (byte) 1) == -1) {
                    iUp += this.xt.up(vVar.j);
                } else {
                    iUp2 += this.xt.up(vVar.j);
                }
            }
        }
        this.w.qv = listCw;
        if (iUp > 0) {
            ae(r(uf()), i);
            cw cwVar = this.w;
            cwVar.tl = iUp;
            cwVar.cw = 0;
            cwVar.j();
            j(avVar, this.w, ktVar, false);
        }
        if (iUp2 > 0) {
            m(r(ed()), i2);
            cw cwVar2 = this.w;
            cwVar2.tl = iUp2;
            cwVar2.cw = 0;
            cwVar2.j();
            j(avVar, this.w, ktVar, false);
        }
        this.w.qv = null;
    }

    public void j(boolean z) {
        j((String) null);
        if (z != this.kt) {
            this.kt = z;
            jy();
        }
    }

    private View cw(RecyclerView.av avVar, RecyclerView.kt ktVar) {
        return this.cw ? up(avVar, ktVar) : r(avVar, ktVar);
    }

    protected int j(RecyclerView.kt ktVar) {
        if (ktVar.cw()) {
            return this.xt.m();
        }
        return 0;
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    public void j(RecyclerView recyclerView, RecyclerView.kt ktVar, int i) {
        m mVar = new m(recyclerView.getContext());
        mVar.cw(i);
        j(mVar);
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    public void j(RecyclerView.av avVar, RecyclerView.kt ktVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int iJ;
        int i6;
        View viewXt;
        int iJ2;
        int iR;
        if ((this.m != null || this.r != -1) && ktVar.r() == 0) {
            cw(avVar);
            return;
        }
        r rVar = this.m;
        if (rVar != null && rVar.j()) {
            this.r = this.m.j;
        }
        m();
        this.w.j = false;
        wq();
        View viewL = l();
        j jVar = this.ae;
        if (jVar.up && this.r == -1 && this.m == null) {
            if (viewL != null && (this.xt.j(viewL) >= this.xt.r() || this.xt.xt(viewL) <= this.xt.cw())) {
                this.ae.j(viewL, r(viewL));
            }
        } else {
            jVar.j();
            j jVar2 = this.ae;
            jVar2.r = this.cw ^ this.tj;
            j(avVar, ktVar, jVar2);
            this.ae.up = true;
        }
        int iJ3 = j(ktVar);
        if (this.w.oq >= 0) {
            i = iJ3;
            iJ3 = 0;
        } else {
            i = 0;
        }
        int iCw = iJ3 + this.xt.cw();
        int iAe = i + this.xt.ae();
        if (ktVar.j() && (i6 = this.r) != -1 && this.up != Integer.MIN_VALUE && (viewXt = xt(i6)) != null) {
            if (this.cw) {
                iR = this.xt.r() - this.xt.xt(viewXt);
                iJ2 = this.up;
            } else {
                iJ2 = this.xt.j(viewXt) - this.xt.cw();
                iR = this.up;
            }
            int i7 = iR - iJ2;
            if (i7 > 0) {
                iCw += i7;
            } else {
                iAe -= i7;
            }
        }
        j(avVar);
        this.w.vl = tl();
        this.w.g = ktVar.j();
        j jVar3 = this.ae;
        if (jVar3.r) {
            xt(jVar3);
            cw cwVar = this.w;
            cwVar.tl = iCw;
            j(avVar, cwVar, ktVar, false);
            cw cwVar2 = this.w;
            i3 = cwVar2.xt;
            int i8 = cwVar2.r;
            int i9 = cwVar2.cw;
            if (i9 > 0) {
                iAe += i9;
            }
            j(this.ae);
            cw cwVar3 = this.w;
            cwVar3.tl = iAe;
            cwVar3.r += cwVar3.up;
            j(avVar, cwVar3, ktVar, false);
            cw cwVar4 = this.w;
            i2 = cwVar4.xt;
            int i10 = cwVar4.cw;
            if (i10 > 0) {
                ae(i8, i3);
                cw cwVar5 = this.w;
                cwVar5.tl = i10;
                j(avVar, cwVar5, ktVar, false);
                i3 = this.w.xt;
            }
        } else {
            j(jVar3);
            cw cwVar6 = this.w;
            cwVar6.tl = iAe;
            j(avVar, cwVar6, ktVar, false);
            cw cwVar7 = this.w;
            i2 = cwVar7.xt;
            int i11 = cwVar7.r;
            int i12 = cwVar7.cw;
            if (i12 > 0) {
                iCw += i12;
            }
            xt(this.ae);
            cw cwVar8 = this.w;
            cwVar8.tl = iCw;
            cwVar8.r += cwVar8.up;
            j(avVar, cwVar8, ktVar, false);
            cw cwVar9 = this.w;
            i3 = cwVar9.xt;
            int i13 = cwVar9.cw;
            if (i13 > 0) {
                m(i11, i2);
                cw cwVar10 = this.w;
                cwVar10.tl = i13;
                j(avVar, cwVar10, ktVar, false);
                i2 = this.w.xt;
            }
        }
        if (mi() > 0) {
            if (this.cw ^ this.tj) {
                int iJ4 = j(i2, avVar, ktVar, true);
                i4 = i3 + iJ4;
                i5 = i2 + iJ4;
                iJ = xt(i4, avVar, ktVar, false);
            } else {
                int iXt = xt(i3, avVar, ktVar, true);
                i4 = i3 + iXt;
                i5 = i2 + iXt;
                iJ = j(i5, avVar, ktVar, false);
            }
            i3 = i4 + iJ;
            i2 = i5 + iJ;
        }
        xt(avVar, ktVar, i3, i2);
        if (!ktVar.j()) {
            this.xt.j();
        } else {
            this.ae.j();
        }
        this.mi = this.tj;
    }

    private boolean xt(RecyclerView.av avVar, RecyclerView.kt ktVar, j jVar) {
        if (mi() == 0) {
            return false;
        }
        View viewL = l();
        if (viewL != null && jVar.j(viewL, ktVar)) {
            jVar.j(viewL, r(viewL));
            return true;
        }
        if (this.mi != this.tj) {
            return false;
        }
        View viewXt = jVar.r ? xt(avVar, ktVar) : cw(avVar, ktVar);
        if (viewXt == null) {
            return false;
        }
        jVar.xt(viewXt, r(viewXt));
        if (!ktVar.j() && vl()) {
            if (this.xt.j(viewXt) >= this.xt.r() || this.xt.xt(viewXt) < this.xt.cw()) {
                jVar.cw = jVar.r ? this.xt.r() : this.xt.cw();
            }
        }
        return true;
    }

    private int xt(int i, RecyclerView.av avVar, RecyclerView.kt ktVar, boolean z) {
        int iCw;
        int iCw2 = i - this.xt.cw();
        if (iCw2 <= 0) {
            return 0;
        }
        int i2 = -cw(iCw2, avVar, ktVar);
        int i3 = i + i2;
        if (!z || (iCw = i3 - this.xt.cw()) <= 0) {
            return i2;
        }
        this.xt.j(-iCw);
        return i2 - iCw;
    }

    private void xt(j jVar) {
        ae(jVar.xt, jVar.cw);
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    public int xt(int i, RecyclerView.av avVar, RecyclerView.kt ktVar) {
        if (this.j == 0) {
            return 0;
        }
        return cw(i, avVar, ktVar);
    }

    private void xt(RecyclerView.av avVar, int i) {
        int iMi = mi();
        if (i >= 0) {
            int iUp = this.xt.up() - i;
            if (this.cw) {
                for (int i2 = 0; i2 < iMi; i2++) {
                    View viewTl = tl(i2);
                    if (this.xt.j(viewTl) < iUp || this.xt.r(viewTl) < iUp) {
                        j(avVar, 0, i2);
                        return;
                    }
                }
                return;
            }
            int i3 = iMi - 1;
            for (int i4 = i3; i4 >= 0; i4--) {
                View viewTl2 = tl(i4);
                if (this.xt.j(viewTl2) < iUp || this.xt.r(viewTl2) < iUp) {
                    j(avVar, i3, i4);
                    return;
                }
            }
        }
    }

    private View xt(boolean z, boolean z2) {
        int iMi;
        int iMi2;
        if (this.cw) {
            iMi = 0;
            iMi2 = mi();
        } else {
            iMi = mi() - 1;
            iMi2 = -1;
        }
        return j(iMi, iMi2, z, z2);
    }

    private View xt(RecyclerView.av avVar, RecyclerView.kt ktVar) {
        return this.cw ? r(avVar, ktVar) : up(avVar, ktVar);
    }

    private void j(RecyclerView.av avVar, RecyclerView.kt ktVar, j jVar) {
        if (j(ktVar, jVar) || xt(avVar, ktVar, jVar)) {
            return;
        }
        jVar.xt();
        jVar.xt = this.tj ? ktVar.r() - 1 : 0;
    }

    private boolean j(RecyclerView.kt ktVar, j jVar) {
        int i;
        if (!ktVar.j() && (i = this.r) != -1) {
            if (i >= 0 && i < ktVar.r()) {
                jVar.xt = this.r;
                r rVar = this.m;
                if (rVar != null && rVar.j()) {
                    boolean z = this.m.cw;
                    jVar.r = z;
                    if (z) {
                        jVar.cw = this.xt.r() - this.m.xt;
                    } else {
                        jVar.cw = this.xt.cw() + this.m.xt;
                    }
                    return true;
                }
                if (this.up == Integer.MIN_VALUE) {
                    View viewXt = xt(this.r);
                    if (viewXt != null) {
                        if (this.xt.up(viewXt) > this.xt.m()) {
                            jVar.xt();
                            return true;
                        }
                        if (this.xt.j(viewXt) - this.xt.cw() < 0) {
                            jVar.cw = this.xt.cw();
                            jVar.r = false;
                            return true;
                        }
                        if (this.xt.r() - this.xt.xt(viewXt) < 0) {
                            jVar.cw = this.xt.r();
                            jVar.r = true;
                            return true;
                        }
                        jVar.cw = jVar.r ? this.xt.xt(viewXt) + this.xt.xt() : this.xt.j(viewXt);
                    } else {
                        if (mi() > 0) {
                            jVar.r = (this.r < r(tl(0))) == this.cw;
                        }
                        jVar.xt();
                    }
                    return true;
                }
                boolean z2 = this.cw;
                jVar.r = z2;
                if (z2) {
                    jVar.cw = this.xt.r() - this.up;
                } else {
                    jVar.cw = this.xt.cw() + this.up;
                }
                return true;
            }
            this.r = -1;
            this.up = Integer.MIN_VALUE;
        }
        return false;
    }

    private int j(int i, RecyclerView.av avVar, RecyclerView.kt ktVar, boolean z) {
        int iR;
        int iR2 = this.xt.r() - i;
        if (iR2 <= 0) {
            return 0;
        }
        int i2 = -cw(-iR2, avVar, ktVar);
        int i3 = i + i2;
        if (!z || (iR = this.xt.r() - i3) <= 0) {
            return i2;
        }
        this.xt.j(iR);
        return iR + i2;
    }

    private void j(j jVar) {
        m(jVar.xt, jVar.cw);
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    public int j(int i, RecyclerView.av avVar, RecyclerView.kt ktVar) {
        if (this.j == 1) {
            return 0;
        }
        return cw(i, avVar, ktVar);
    }

    private void j(int i, int i2, boolean z, RecyclerView.kt ktVar) {
        int iCw;
        this.w.vl = tl();
        this.w.tl = j(ktVar);
        cw cwVar = this.w;
        cwVar.m = i;
        if (i == 1) {
            cwVar.tl += this.xt.ae();
            View viewEd = ed();
            cw cwVar2 = this.w;
            cwVar2.up = this.cw ? -1 : 1;
            int iR = r(viewEd);
            cw cwVar3 = this.w;
            cwVar2.r = iR + cwVar3.up;
            cwVar3.xt = this.xt.xt(viewEd);
            iCw = this.xt.xt(viewEd) - this.xt.r();
        } else {
            View viewUf = uf();
            this.w.tl += this.xt.cw();
            cw cwVar4 = this.w;
            cwVar4.up = this.cw ? 1 : -1;
            int iR2 = r(viewUf);
            cw cwVar5 = this.w;
            cwVar4.r = iR2 + cwVar5.up;
            cwVar5.xt = this.xt.j(viewUf);
            iCw = (-this.xt.j(viewUf)) + this.xt.cw();
        }
        cw cwVar6 = this.w;
        cwVar6.cw = i2;
        if (z) {
            cwVar6.cw = i2 - iCw;
        }
        cwVar6.ae = iCw;
    }

    void j(RecyclerView.kt ktVar, cw cwVar, RecyclerView.g.j jVar) {
        int i = cwVar.r;
        if (i < 0 || i >= ktVar.r()) {
            return;
        }
        jVar.xt(i, Math.max(0, cwVar.ae));
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    public void j(int i, RecyclerView.g.j jVar) {
        boolean z;
        int i2;
        r rVar = this.m;
        if (rVar != null && rVar.j()) {
            r rVar2 = this.m;
            z = rVar2.cw;
            i2 = rVar2.j;
        } else {
            wq();
            z = this.cw;
            i2 = this.r;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.ch && i2 >= 0 && i2 < i; i4++) {
            jVar.xt(i2, 0);
            i2 += i3;
        }
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    public void j(int i, int i2, RecyclerView.kt ktVar, RecyclerView.g.j jVar) {
        if (this.j != 0) {
            i = i2;
        }
        if (mi() == 0 || i == 0) {
            return;
        }
        m();
        j(i > 0 ? 1 : -1, Math.abs(i), true, ktVar);
        j(ktVar, this.w, jVar);
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    public void j(String str) {
        if (this.m == null) {
            super.j(str);
        }
    }

    private void j(RecyclerView.av avVar, int i, int i2) {
        if (i != i2) {
            if (i2 <= i) {
                while (i > i2) {
                    j(i, avVar);
                    i--;
                }
            } else {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    j(i3, avVar);
                }
            }
        }
    }

    private void j(RecyclerView.av avVar, int i) {
        if (i >= 0) {
            int iMi = mi();
            if (!this.cw) {
                for (int i2 = 0; i2 < iMi; i2++) {
                    View viewTl = tl(i2);
                    if (this.xt.xt(viewTl) > i || this.xt.cw(viewTl) > i) {
                        j(avVar, 0, i2);
                        return;
                    }
                }
                return;
            }
            int i3 = iMi - 1;
            for (int i4 = i3; i4 >= 0; i4--) {
                View viewTl2 = tl(i4);
                if (this.xt.xt(viewTl2) > i || this.xt.cw(viewTl2) > i) {
                    j(avVar, i3, i4);
                    return;
                }
            }
        }
    }

    private void j(RecyclerView.av avVar, cw cwVar) {
        if (!cwVar.j || cwVar.vl) {
            return;
        }
        if (cwVar.m == -1) {
            xt(avVar, cwVar.ae);
        } else {
            j(avVar, cwVar.ae);
        }
    }

    int j(RecyclerView.av avVar, cw cwVar, RecyclerView.kt ktVar, boolean z) {
        int i = cwVar.cw;
        int i2 = cwVar.ae;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                cwVar.ae = i2 + i;
            }
            j(avVar, cwVar);
        }
        int i3 = cwVar.cw + cwVar.tl;
        xt xtVar = this.x;
        while (true) {
            if ((!cwVar.vl && i3 <= 0) || !cwVar.j(ktVar)) {
                break;
            }
            xtVar.j();
            j(avVar, ktVar, cwVar, xtVar);
            if (!xtVar.xt) {
                cwVar.xt += xtVar.j * cwVar.m;
                if (!xtVar.cw || this.w.qv != null || !ktVar.j()) {
                    int i4 = cwVar.cw;
                    int i5 = xtVar.j;
                    cwVar.cw = i4 - i5;
                    i3 -= i5;
                }
                int i6 = cwVar.ae;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + xtVar.j;
                    cwVar.ae = i7;
                    int i8 = cwVar.cw;
                    if (i8 < 0) {
                        cwVar.ae = i7 + i8;
                    }
                    j(avVar, cwVar);
                }
                if (z && xtVar.r) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - cwVar.cw;
    }

    void j(RecyclerView.av avVar, RecyclerView.kt ktVar, cw cwVar, xt xtVar) {
        int i;
        int i2;
        int i3;
        int iX;
        int iM;
        View viewJ = cwVar.j(avVar);
        if (viewJ == null) {
            xtVar.xt = true;
            return;
        }
        RecyclerView.oq oqVar = (RecyclerView.oq) viewJ.getLayoutParams();
        if (cwVar.qv == null) {
            if (this.cw == (cwVar.m == -1)) {
                xt(viewJ);
            } else {
                xt(viewJ, 0);
            }
        } else {
            if (this.cw == (cwVar.m == -1)) {
                j(viewJ);
            } else {
                j(viewJ, 0);
            }
        }
        j(viewJ, 0, 0);
        xtVar.j = this.xt.up(viewJ);
        if (this.j == 1) {
            if (up()) {
                iM = f() - s();
                iX = iM - this.xt.m(viewJ);
            } else {
                iX = x();
                iM = this.xt.m(viewJ) + iX;
            }
            if (cwVar.m == -1) {
                int i4 = cwVar.xt;
                i3 = i4;
                i2 = iM;
                i = i4 - xtVar.j;
            } else {
                int i5 = cwVar.xt;
                i = i5;
                i2 = iM;
                i3 = xtVar.j + i5;
            }
        } else {
            int iCh = ch();
            int iM2 = this.xt.m(viewJ) + iCh;
            if (cwVar.m == -1) {
                int i6 = cwVar.xt;
                i2 = i6;
                i = iCh;
                i3 = iM2;
                iX = i6 - xtVar.j;
            } else {
                int i7 = cwVar.xt;
                i = iCh;
                i2 = xtVar.j + i7;
                i3 = iM2;
                iX = i7;
            }
        }
        j(viewJ, iX, i, i2, i3);
        if (oqVar.xt() || oqVar.cw()) {
            xtVar.cw = true;
        }
        xtVar.r = viewJ.hasFocusable();
    }

    private View j(boolean z, boolean z2) {
        int iMi;
        int iMi2;
        if (this.cw) {
            iMi = mi() - 1;
            iMi2 = -1;
        } else {
            iMi = 0;
            iMi2 = mi();
        }
        return j(iMi, iMi2, z, z2);
    }

    View j(RecyclerView.av avVar, RecyclerView.kt ktVar, int i, int i2, int i3) {
        m();
        int iCw = this.xt.cw();
        int iR = this.xt.r();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View viewTl = tl(i);
            int iR2 = r(viewTl);
            if (iR2 >= 0 && iR2 < i3) {
                if (((RecyclerView.oq) viewTl.getLayoutParams()).xt()) {
                    if (view2 == null) {
                        view2 = viewTl;
                    }
                } else {
                    if (this.xt.j(viewTl) < iR && this.xt.xt(viewTl) >= iCw) {
                        return viewTl;
                    }
                    if (view == null) {
                        view = viewTl;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    View j(int i, int i2, boolean z, boolean z2) {
        m();
        int i3 = MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_RENDER_TIME;
        int i4 = z ? 24579 : MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_RENDER_TIME;
        if (!z2) {
            i3 = 0;
        }
        return (this.j == 0 ? this.oq : this.qv).j(i, i2, i4, i3);
    }

    View j(int i, int i2) {
        int i3;
        int i4;
        m();
        if ((i2 > i ? (byte) 1 : i2 < i ? (byte) -1 : (byte) 0) == 0) {
            return tl(i);
        }
        if (this.xt.j(tl(i)) < this.xt.cw()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        return (this.j == 0 ? this.oq : this.qv).j(i, i2, i3, i4);
    }

    @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.g
    public View j(View view, int i, RecyclerView.av avVar, RecyclerView.kt ktVar) {
        int iUp;
        View viewM;
        View viewEd;
        wq();
        if (mi() == 0 || (iUp = up(i)) == Integer.MIN_VALUE) {
            return null;
        }
        m();
        m();
        j(iUp, (int) (this.xt.m() * 0.33333334f), false, ktVar);
        cw cwVar = this.w;
        cwVar.ae = Integer.MIN_VALUE;
        cwVar.j = false;
        j(avVar, cwVar, ktVar, true);
        if (iUp == -1) {
            viewM = ae(avVar, ktVar);
        } else {
            viewM = m(avVar, ktVar);
        }
        if (iUp == -1) {
            viewEd = uf();
        } else {
            viewEd = ed();
        }
        if (!viewEd.hasFocusable()) {
            return viewM;
        }
        if (viewM == null) {
            return null;
        }
        return viewEd;
    }
}
