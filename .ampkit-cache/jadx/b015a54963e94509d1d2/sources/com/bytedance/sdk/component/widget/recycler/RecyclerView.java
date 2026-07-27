package com.bytedance.sdk.component.widget.recycler;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.core.location.LocationRequestCompat;
import com.bytedance.sdk.component.widget.recycler.j;
import com.bytedance.sdk.component.widget.recycler.jy;
import com.bytedance.sdk.component.widget.recycler.r;
import com.bytedance.sdk.component.widget.recycler.ws;
import com.bytedance.sdk.component.widget.recycler.xt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RecyclerView extends ViewGroup implements com.bytedance.sdk.component.widget.recycler.j.cw.cw {
    static final boolean cw;
    static final Interpolator ed;
    static final boolean j;
    private static final boolean n;
    private static final boolean nd;
    static final boolean r;
    private static final Class<?>[] rh;
    static final boolean xt;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    com.bytedance.sdk.component.widget.recycler.r f8104a;
    com.bytedance.sdk.component.widget.recycler.xt ae;
    private int aq;
    final ArrayList<tl> av;
    i az;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8105b;
    m ch;
    private boolean e;
    boolean f;
    private EdgeEffect ff;
    boolean g;
    boolean gq;
    boolean h;
    private final Rect hh;
    private jy hl;
    boolean i;
    private m.j ik;
    private vl im;
    j jy;
    private up k;
    private r ka;
    private EdgeEffect kc;
    private boolean ki;
    boolean kt;
    r.j l;
    boolean la;
    private final int[] ll;
    private int ln;
    com.bytedance.sdk.component.widget.recycler.j m;
    boolean mi;
    private final int nt;
    private final w ol;
    final Runnable oq;
    private Runnable oy;
    final kt p;
    private int pz;
    private int q;
    private int qa;
    private final AccessibilityManager qb;
    private final int[] qo;
    final Rect qv;
    private float ri;
    final int[] rn;
    private int rr;
    private EdgeEffect ry;
    final f s;
    private int sm;
    private VelocityTracker st;
    private ws t;
    boolean tj;
    final com.bytedance.sdk.component.widget.recycler.ws tl;
    private final int[] u;
    private float uc;
    final List<v> uf;
    final av up;
    private List<ws> uq;
    boolean v;
    final RectF vl;
    boolean w;
    private int wf;
    private com.bytedance.sdk.component.widget.recycler.j.cw.r wo;
    final int[] wq;
    g ws;
    boolean x;
    private int xp;
    private int xq;
    private final int y;
    private List<qv> ya;
    private final ws.xt yl;
    private final ArrayList<jy> z;
    private EdgeEffect zz;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f8103c = {R.attr.nestedScrollingEnabled};
    private static final int[] gx = {R.attr.clipToPadding};

    private class ae implements m.j {
        ae() {
        }

        @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.m.j
        public void j(v vVar) {
            vVar.j(true);
            if (vVar.tl != null && vVar.g == null) {
                vVar.tl = null;
            }
            vVar.g = null;
            if (vVar.x() || RecyclerView.this.j(vVar.j) || !vVar.w()) {
                return;
            }
            RecyclerView.this.removeDetachedView(vVar.j, false);
        }
    }

    public final class av {
        private final List<v> ae;
        final ArrayList<v> cw;
        private tj g;
        final ArrayList<v> j;
        int r;
        private int tl;
        az up;
        ArrayList<v> xt;

        public av() {
            ArrayList<v> arrayList = new ArrayList<>();
            this.j = arrayList;
            this.xt = null;
            this.cw = new ArrayList<>();
            this.ae = Collections.unmodifiableList(arrayList);
            this.tl = 2;
            this.r = 2;
        }

        private void up(v vVar) {
            View view = vVar.j;
            if (view instanceof ViewGroup) {
                j((ViewGroup) view, false);
            }
        }

        az ae() {
            if (this.up == null) {
                this.up = new az();
            }
            return this.up;
        }

        public List<v> cw() {
            return this.ae;
        }

        void g() {
            int size = this.cw.size();
            for (int i = 0; i < size; i++) {
                this.cw.get(i).j();
            }
            int size2 = this.j.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.j.get(i2).j();
            }
            ArrayList<v> arrayList = this.xt;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    this.xt.get(i3).j();
                }
            }
        }

        public void j() {
            this.j.clear();
            r();
        }

        void m() {
            this.j.clear();
            ArrayList<v> arrayList = this.xt;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        void oq() {
            int size = this.cw.size();
            for (int i = 0; i < size; i++) {
                oq oqVar = (oq) this.cw.get(i).j.getLayoutParams();
                if (oqVar != null) {
                    oqVar.cw = true;
                }
            }
        }

        void r() {
            for (int size = this.cw.size() - 1; size >= 0; size--) {
                cw(size);
            }
            this.cw.clear();
            if (RecyclerView.r) {
                RecyclerView.this.l.j();
            }
        }

        void tl() {
            int size = this.cw.size();
            for (int i = 0; i < size; i++) {
                v vVar = this.cw.get(i);
                if (vVar != null) {
                    vVar.xt(6);
                    vVar.j((Object) null);
                }
            }
            j jVar = RecyclerView.this.jy;
            if (jVar == null || !jVar.xt()) {
                r();
            }
        }

        void xt() {
            g gVar = RecyclerView.this.ws;
            this.r = this.tl + (gVar != null ? gVar.av : 0);
            for (int size = this.cw.size() - 1; size >= 0 && this.cw.size() > this.r; size--) {
                cw(size);
            }
        }

        void cw(int i) {
            j(this.cw.get(i), true);
            this.cw.remove(i);
        }

        public void j(int i) {
            this.tl = i;
            xt();
        }

        int up() {
            return this.j.size();
        }

        v up(int i) {
            int size;
            int iXt;
            ArrayList<v> arrayList = this.xt;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    v vVar = this.xt.get(i2);
                    if (!vVar.qv() && vVar.r() == i) {
                        vVar.xt(32);
                        return vVar;
                    }
                }
                if (RecyclerView.this.jy.xt() && (iXt = RecyclerView.this.m.xt(i)) > 0 && iXt < RecyclerView.this.jy.j()) {
                    long jXt = RecyclerView.this.jy.xt(iXt);
                    for (int i3 = 0; i3 < size; i3++) {
                        v vVar2 = this.xt.get(i3);
                        if (!vVar2.qv() && vVar2.ae() == jXt) {
                            vVar2.xt(32);
                            return vVar2;
                        }
                    }
                }
            }
            return null;
        }

        void cw(View view) {
            v vVarUp = RecyclerView.up(view);
            if (!vVarUp.j(12) && vVarUp.s() && !RecyclerView.this.xt(vVarUp)) {
                if (this.xt == null) {
                    this.xt = new ArrayList<>();
                }
                vVarUp.j(this, true);
                this.xt.add(vVarUp);
                return;
            }
            if (vVarUp.ws() && !vVarUp.i() && !RecyclerView.this.jy.xt()) {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.j());
            }
            vVarUp.j(this, false);
            this.j.add(vVarUp);
        }

        boolean j(v vVar) {
            if (vVar.i()) {
                return RecyclerView.this.p.j();
            }
            int i = vVar.cw;
            if (i >= 0 && i < RecyclerView.this.jy.j()) {
                if (RecyclerView.this.p.j() || RecyclerView.this.jy.j(vVar.cw) == vVar.tl()) {
                    return !RecyclerView.this.jy.xt() || vVar.ae() == RecyclerView.this.jy.xt(vVar.cw);
                }
                return false;
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + vVar + RecyclerView.this.j());
        }

        public View xt(int i) {
            return j(i, false);
        }

        View r(int i) {
            return this.j.get(i).j;
        }

        void xt(v vVar) {
            boolean z;
            boolean z2 = true;
            if (!vVar.g() && vVar.j.getParent() == null) {
                if (!vVar.w()) {
                    if (!vVar.L_()) {
                        boolean zCh = vVar.ch();
                        j jVar = RecyclerView.this.jy;
                        if ((jVar != null && zCh && jVar.xt(vVar)) || vVar.v()) {
                            if (this.r <= 0 || vVar.j(526)) {
                                z = false;
                            } else {
                                int size = this.cw.size();
                                if (size >= this.r && size > 0) {
                                    cw(0);
                                    size--;
                                }
                                if (RecyclerView.r && size > 0 && !RecyclerView.this.l.j(vVar.cw)) {
                                    int i = size - 1;
                                    while (i >= 0) {
                                        if (!RecyclerView.this.l.j(this.cw.get(i).cw)) {
                                            break;
                                        } else {
                                            i--;
                                        }
                                    }
                                    size = i + 1;
                                }
                                this.cw.add(size, vVar);
                                z = true;
                            }
                            if (z) {
                                z = z;
                                z2 = false;
                            } else {
                                j(vVar, true);
                                z = z;
                            }
                        } else {
                            z2 = false;
                        }
                        RecyclerView.this.tl.ae(vVar);
                        if (z || z2 || !zCh) {
                            return;
                        }
                        vVar.av = null;
                        return;
                    }
                    throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.j());
                }
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + vVar + RecyclerView.this.j());
            }
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(vVar.g());
            sb.append(" isAttached:");
            sb.append(vVar.j.getParent() != null);
            sb.append(RecyclerView.this.j());
            throw new IllegalArgumentException(sb.toString());
        }

        void r(v vVar) {
            j jVar = RecyclerView.this.jy;
            if (jVar != null) {
                jVar.j(vVar);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.p != null) {
                recyclerView.tl.ae(vVar);
            }
        }

        private boolean j(v vVar, int i, int i2, long j) {
            vVar.av = RecyclerView.this;
            int iTl = vVar.tl();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j != LocationRequestCompat.PASSIVE_INTERVAL && !this.up.xt(iTl, nanoTime, j)) {
                return false;
            }
            RecyclerView.this.jy.xt(vVar, i);
            this.up.xt(vVar.tl(), RecyclerView.this.getNanoTime() - nanoTime);
            if (!RecyclerView.this.p.j()) {
                return true;
            }
            vVar.ae = i2;
            return true;
        }

        void cw(v vVar) {
            if (vVar.ws) {
                this.xt.remove(vVar);
            } else {
                this.j.remove(vVar);
            }
            vVar.jy = null;
            vVar.ws = false;
            vVar.vl();
        }

        void cw(int i, int i2) {
            int i3;
            int i4 = i2 + i;
            for (int size = this.cw.size() - 1; size >= 0; size--) {
                v vVar = this.cw.get(size);
                if (vVar != null && (i3 = vVar.cw) >= i && i3 < i4) {
                    vVar.xt(2);
                    cw(size);
                }
            }
        }

        View j(int i, boolean z) {
            return j(i, z, LocationRequestCompat.PASSIVE_INTERVAL).j;
        }

        /* JADX WARN: Removed duplicated region for block: B:100:0x0203  */
        /* JADX WARN: Removed duplicated region for block: B:106:0x021f A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:108:0x0222  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x0178 A[PHI: r1 r4
          0x0178: PHI (r1v12 com.bytedance.sdk.component.widget.recycler.RecyclerView$v) = 
          (r1v11 com.bytedance.sdk.component.widget.recycler.RecyclerView$v)
          (r1v31 com.bytedance.sdk.component.widget.recycler.RecyclerView$v)
         binds: [B:28:0x005d, B:59:0x00fc] A[DONT_GENERATE, DONT_INLINE]
          0x0178: PHI (r4v3 boolean) = (r4v2 boolean), (r4v7 boolean) binds: [B:28:0x005d, B:59:0x00fc] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:82:0x0199  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x01c5  */
        /* JADX WARN: Removed duplicated region for block: B:99:0x01f5  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        v j(int i, boolean z, long j) {
            v vVarXt;
            v vVar;
            boolean z2;
            ViewGroup.LayoutParams layoutParams;
            oq oqVar;
            RecyclerView recyclerViewOq;
            tj tjVar;
            View viewJ;
            if (i >= 0 && i < RecyclerView.this.p.r()) {
                if (RecyclerView.this.p.j()) {
                    vVarXt = up(i);
                    boolean z3 = vVarXt != null;
                    if (vVarXt == null && (vVarXt = xt(i, z)) != null) {
                        if (j(vVarXt)) {
                            if (!z) {
                                vVarXt.xt(4);
                                if (vVarXt.g()) {
                                    RecyclerView.this.removeDetachedView(vVarXt.j, false);
                                    vVarXt.oq();
                                } else if (vVarXt.qv()) {
                                    vVarXt.vl();
                                }
                                xt(vVarXt);
                            }
                            vVarXt = null;
                        } else {
                            z3 = true;
                        }
                    }
                    if (vVarXt != null) {
                        vVar = vVarXt;
                    } else {
                        int iXt = RecyclerView.this.m.xt(i);
                        if (iXt >= 0 && iXt < RecyclerView.this.jy.j()) {
                            int iJ = RecyclerView.this.jy.j(iXt);
                            if (RecyclerView.this.jy.xt() && (vVarXt = j(RecyclerView.this.jy.xt(iXt), iJ, z)) != null) {
                                vVarXt.cw = iXt;
                                z3 = true;
                            }
                            if (vVarXt == null && (tjVar = this.g) != null && (viewJ = tjVar.j(this, i, iJ)) != null) {
                                vVarXt = RecyclerView.this.xt(viewJ);
                                if (vVarXt != null) {
                                    if (vVarXt.L_()) {
                                        throw new IllegalArgumentException("getViewForPositionAndType returned a view that is ignored. You must call stopIgnoring before returning this view." + RecyclerView.this.j());
                                    }
                                } else {
                                    throw new IllegalArgumentException("getViewForPositionAndType returned a view which does not have a ViewHolder" + RecyclerView.this.j());
                                }
                            }
                            if (vVarXt == null) {
                                v vVarJ = ae().j(iJ);
                                if (vVarJ != null) {
                                    vVarJ.f();
                                    if (RecyclerView.j) {
                                        up(vVarJ);
                                    }
                                }
                                vVarXt = vVarJ;
                            }
                            if (vVarXt == null) {
                                long nanoTime = RecyclerView.this.getNanoTime();
                                if (j != LocationRequestCompat.PASSIVE_INTERVAL && !this.up.j(iJ, nanoTime, j)) {
                                    return null;
                                }
                                RecyclerView recyclerView = RecyclerView.this;
                                v vVarXt2 = recyclerView.jy.xt(recyclerView, iJ);
                                if (RecyclerView.r && (recyclerViewOq = RecyclerView.oq(vVarXt2.j)) != null) {
                                    vVarXt2.xt = new WeakReference<>(recyclerViewOq);
                                }
                                this.up.j(iJ, RecyclerView.this.getNanoTime() - nanoTime);
                                vVar = vVarXt2;
                            }
                        } else {
                            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i + "(offset:" + iXt + ").state:" + RecyclerView.this.p.r() + RecyclerView.this.j());
                        }
                    }
                    z2 = z3;
                    if (z2 && !RecyclerView.this.p.j() && vVar.j(8192)) {
                        vVar.j(0, 8192);
                        if (RecyclerView.this.p.oq) {
                            int iUp = m.up(vVar) | 4096;
                            RecyclerView recyclerView2 = RecyclerView.this;
                            RecyclerView.this.j(vVar, recyclerView2.ch.j(recyclerView2.p, vVar, iUp, vVar.tj()));
                        }
                    }
                    if (!RecyclerView.this.p.j() && vVar.av()) {
                        vVar.ae = i;
                    } else {
                        boolean zJ = (vVar.av() || vVar.az() || vVar.ws()) ? j(vVar, RecyclerView.this.m.xt(i), i, j) : false;
                        layoutParams = vVar.j.getLayoutParams();
                        if (layoutParams == null) {
                            oqVar = (oq) RecyclerView.this.generateDefaultLayoutParams();
                            vVar.j.setLayoutParams(oqVar);
                        } else if (!RecyclerView.this.checkLayoutParams(layoutParams)) {
                            oqVar = (oq) RecyclerView.this.generateLayoutParams(layoutParams);
                            vVar.j.setLayoutParams(oqVar);
                        } else {
                            oqVar = (oq) layoutParams;
                        }
                        oqVar.j = vVar;
                        oqVar.r = z2 && zJ;
                        return vVar;
                    }
                    layoutParams = vVar.j.getLayoutParams();
                    if (layoutParams == null) {
                    }
                    oqVar.j = vVar;
                    oqVar.r = z2 && zJ;
                    return vVar;
                }
                vVarXt = null;
                if (vVarXt == null) {
                    if (j(vVarXt)) {
                    }
                }
                if (vVarXt != null) {
                }
                z2 = z3;
                if (z2) {
                    vVar.j(0, 8192);
                    if (RecyclerView.this.p.oq) {
                    }
                }
                if (!RecyclerView.this.p.j()) {
                    if (vVar.av()) {
                    }
                }
                layoutParams = vVar.j.getLayoutParams();
                if (layoutParams == null) {
                }
                oqVar.j = vVar;
                oqVar.r = z2 && zJ;
                return vVar;
            }
            throw new IndexOutOfBoundsException("Invalid item position " + i + "(" + i + "). Item count:" + RecyclerView.this.p.r() + RecyclerView.this.j());
        }

        void xt(View view) {
            v vVarUp = RecyclerView.up(view);
            vVarUp.jy = null;
            vVarUp.ws = false;
            vVarUp.vl();
            xt(vVarUp);
        }

        v xt(int i, boolean z) {
            View viewCw;
            int size = this.j.size();
            for (int i2 = 0; i2 < size; i2++) {
                v vVar = this.j.get(i2);
                if (!vVar.qv() && vVar.r() == i && !vVar.ws() && (RecyclerView.this.p.ae || !vVar.i())) {
                    vVar.xt(32);
                    return vVar;
                }
            }
            if (!z && (viewCw = RecyclerView.this.ae.cw(i)) != null) {
                v vVarUp = RecyclerView.up(viewCw);
                RecyclerView.this.ae.up(viewCw);
                int iXt = RecyclerView.this.ae.xt(viewCw);
                if (iXt != -1) {
                    RecyclerView.this.ae.up(iXt);
                    cw(viewCw);
                    vVarUp.xt(8224);
                    return vVarUp;
                }
                throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + vVarUp + RecyclerView.this.j());
            }
            int size2 = this.cw.size();
            for (int i3 = 0; i3 < size2; i3++) {
                v vVar2 = this.cw.get(i3);
                if (!vVar2.ws() && vVar2.r() == i) {
                    if (!z) {
                        this.cw.remove(i3);
                    }
                    return vVar2;
                }
            }
            return null;
        }

        void xt(int i, int i2) {
            int size = this.cw.size();
            for (int i3 = 0; i3 < size; i3++) {
                v vVar = this.cw.get(i3);
                if (vVar != null && vVar.cw >= i) {
                    vVar.j(i2, true);
                }
            }
        }

        private void j(ViewGroup viewGroup, boolean z) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    j((ViewGroup) childAt, true);
                }
            }
            if (z) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        public void j(View view) {
            v vVarUp = RecyclerView.up(view);
            if (vVarUp.w()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (vVarUp.g()) {
                vVarUp.oq();
            } else if (vVarUp.qv()) {
                vVarUp.vl();
            }
            xt(vVarUp);
        }

        void j(v vVar, boolean z) {
            RecyclerView.cw(vVar);
            if (vVar.j(16384)) {
                vVar.j(0, 16384);
            }
            if (z) {
                r(vVar);
            }
            vVar.av = null;
            ae().j(vVar);
        }

        v j(long j, int i, boolean z) {
            for (int size = this.j.size() - 1; size >= 0; size--) {
                v vVar = this.j.get(size);
                if (vVar.ae() == j && !vVar.qv()) {
                    if (i == vVar.tl()) {
                        vVar.xt(32);
                        if (vVar.i() && !RecyclerView.this.p.j()) {
                            vVar.j(2, 14);
                        }
                        return vVar;
                    }
                    if (!z) {
                        this.j.remove(size);
                        RecyclerView.this.removeDetachedView(vVar.j, false);
                        xt(vVar.j);
                    }
                }
            }
            int size2 = this.cw.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                v vVar2 = this.cw.get(size2);
                if (vVar2.ae() == j) {
                    if (i == vVar2.tl()) {
                        if (!z) {
                            this.cw.remove(size2);
                        }
                        return vVar2;
                    }
                    if (!z) {
                        cw(size2);
                        return null;
                    }
                }
            }
        }

        void j(j jVar, j jVar2, boolean z) {
            j();
            ae().j(jVar, jVar2, z);
        }

        void j(int i, int i2) {
            int i3;
            int i4;
            int i5;
            int i6;
            if (i < i2) {
                i3 = -1;
                i5 = i;
                i4 = i2;
            } else {
                i3 = 1;
                i4 = i;
                i5 = i2;
            }
            int size = this.cw.size();
            for (int i7 = 0; i7 < size; i7++) {
                v vVar = this.cw.get(i7);
                if (vVar != null && (i6 = vVar.cw) >= i5 && i6 <= i4) {
                    if (i6 == i) {
                        vVar.j(i2 - i, false);
                    } else {
                        vVar.j(i3, false);
                    }
                }
            }
        }

        void j(int i, int i2, boolean z) {
            int i3 = i + i2;
            for (int size = this.cw.size() - 1; size >= 0; size--) {
                v vVar = this.cw.get(size);
                if (vVar != null) {
                    int i4 = vVar.cw;
                    if (i4 >= i3) {
                        vVar.j(-i2, z);
                    } else if (i4 >= i) {
                        vVar.xt(8);
                        cw(size);
                    }
                }
            }
        }

        void j(tj tjVar) {
            this.g = tjVar;
        }

        void j(az azVar) {
            az azVar2 = this.up;
            if (azVar2 != null) {
                azVar2.cw();
            }
            this.up = azVar;
            if (azVar == null || RecyclerView.this.getAdapter() == null) {
                return;
            }
            this.up.xt();
        }
    }

    public static abstract class cw {
        public void j() {
        }

        public void j(int i, int i2, Object obj) {
        }
    }

    class f implements Runnable {
        private boolean ae;
        OverScroller j;
        private boolean m;
        private int r;
        private int up;
        Interpolator xt;

        f() {
            Interpolator interpolator = RecyclerView.ed;
            this.xt = interpolator;
            this.m = false;
            this.ae = false;
            this.j = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        private void cw() {
            this.ae = false;
            this.m = true;
        }

        private void r() {
            this.m = false;
            if (this.ae) {
                j();
            }
        }

        void j() {
            if (this.m) {
                this.ae = true;
            } else {
                RecyclerView.this.removeCallbacks(this);
                com.bytedance.sdk.component.widget.recycler.j.cw.ae.j(RecyclerView.this, this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:43:0x00dc  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00df  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x00e6  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x00ef  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            if (RecyclerView.this.ws == null) {
                xt();
                return;
            }
            cw();
            RecyclerView.this.r();
            OverScroller overScroller = this.j;
            mi miVar = RecyclerView.this.ws.vl;
            if (overScroller.computeScrollOffset()) {
                int[] iArr = RecyclerView.this.rn;
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i6 = currX - this.r;
                int i7 = currY - this.up;
                this.r = currX;
                this.up = currY;
                if (RecyclerView.this.j(i6, i7, iArr, null, 1)) {
                    i6 -= iArr[0];
                    i7 -= iArr[1];
                }
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.jy != null) {
                    recyclerView.j(i6, i7, recyclerView.wq);
                    int[] iArr2 = RecyclerView.this.wq;
                    i2 = iArr2[0];
                    i = iArr2[1];
                    i3 = i6 - i2;
                    i4 = i7 - i;
                    if (miVar != null && !miVar.m() && miVar.ae()) {
                        int iR = RecyclerView.this.p.r();
                        if (iR == 0) {
                            miVar.up();
                        } else {
                            if (miVar.tl() >= iR) {
                                miVar.cw(iR - 1);
                            }
                            miVar.j(i6 - i3, i7 - i4);
                        }
                    }
                } else {
                    i = 0;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                }
                if (!RecyclerView.this.av.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.cw(i6, i7);
                }
                if (!RecyclerView.this.j(i2, i, i3, i4, (int[]) null, 1) && (i3 != 0 || i4 != 0)) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    if (i3 == currX) {
                        i5 = 0;
                        if (i4 == currY) {
                            currVelocity = 0;
                            if (RecyclerView.this.getOverScrollMode() != 2) {
                                RecyclerView.this.r(i5, currVelocity);
                            }
                            if ((i5 == 0 || i3 == currX || overScroller.getFinalX() == 0) && (currVelocity != 0 || i4 == currY || overScroller.getFinalY() == 0)) {
                                overScroller.abortAnimation();
                            }
                        } else {
                            if (i4 < 0) {
                                currVelocity = -currVelocity;
                            } else if (i4 <= 0) {
                            }
                            if (RecyclerView.this.getOverScrollMode() != 2) {
                            }
                            if (i5 == 0) {
                                overScroller.abortAnimation();
                            } else {
                                overScroller.abortAnimation();
                            }
                        }
                    } else {
                        if (i3 < 0) {
                            i5 = -currVelocity;
                        } else if (i3 > 0) {
                            i5 = currVelocity;
                        }
                        if (i4 == currY) {
                        }
                    }
                }
                if (i2 != 0 || i != 0) {
                    RecyclerView.this.tl(i2, i);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z = (i6 == 0 && i7 == 0) || (i6 != 0 && RecyclerView.this.ws.cw() && i2 == i6) || (i7 != 0 && RecyclerView.this.ws.r() && i == i7);
                if (overScroller.isFinished() || !(z || RecyclerView.this.g(1))) {
                    RecyclerView.this.setScrollState(0);
                    if (RecyclerView.r) {
                        RecyclerView.this.l.j();
                    }
                    RecyclerView.this.tl(1);
                } else {
                    j();
                    RecyclerView recyclerView2 = RecyclerView.this;
                    com.bytedance.sdk.component.widget.recycler.r rVar = recyclerView2.f8104a;
                    if (rVar != null) {
                        rVar.j(recyclerView2, i6, i7);
                    }
                }
            }
            if (miVar != null) {
                if (miVar.m()) {
                    miVar.j(0, 0);
                }
                if (!this.ae) {
                    miVar.up();
                }
            }
            r();
        }

        public void xt(int i, int i2) {
            j(i, i2, 0, 0);
        }

        private int xt(int i, int i2, int i3, int i4) {
            int iRound;
            int iAbs = Math.abs(i);
            int iAbs2 = Math.abs(i2);
            boolean z = iAbs > iAbs2;
            int iSqrt = (int) Math.sqrt((i3 * i3) + (i4 * i4));
            int iSqrt2 = (int) Math.sqrt((i * i) + (i2 * i2));
            RecyclerView recyclerView = RecyclerView.this;
            int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
            int i5 = width / 2;
            float f = width;
            float f2 = i5;
            float fJ = f2 + (j(Math.min(1.0f, (iSqrt2 * 1.0f) / f)) * f2);
            if (iSqrt > 0) {
                iRound = Math.round(Math.abs(fJ / iSqrt) * 1000.0f) * 4;
            } else {
                if (!z) {
                    iAbs = iAbs2;
                }
                iRound = (int) (((iAbs / f) + 1.0f) * 300.0f);
            }
            return Math.min(iRound, 2000);
        }

        public void j(int i, int i2) {
            RecyclerView.this.setScrollState(2);
            this.up = 0;
            this.r = 0;
            this.j.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            j();
        }

        public void j(int i, int i2, int i3, int i4) {
            j(i, i2, xt(i, i2, i3, i4));
        }

        private float j(float f) {
            return (float) Math.sin((f - 0.5f) * 0.47123894f);
        }

        public void j(int i, int i2, int i3) {
            j(i, i2, i3, RecyclerView.ed);
        }

        public void j(int i, int i2, Interpolator interpolator) {
            int iXt = xt(i, i2, 0, 0);
            if (interpolator == null) {
                interpolator = RecyclerView.ed;
            }
            j(i, i2, iXt, interpolator);
        }

        public void xt() {
            RecyclerView.this.removeCallbacks(this);
            this.j.abortAnimation();
        }

        public void j(int i, int i2, int i3, Interpolator interpolator) {
            if (this.xt != interpolator) {
                this.xt = interpolator;
                this.j = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            RecyclerView.this.setScrollState(2);
            this.up = 0;
            this.r = 0;
            this.j.startScroll(0, 0, i, i2, i3);
            if (Build.VERSION.SDK_INT < 23) {
                this.j.computeScrollOffset();
            }
            j();
        }
    }

    public static abstract class g {
        private int ae;
        int av;
        boolean az;
        private boolean cw;
        RecyclerView g;
        boolean i;
        private final jy.xt j;
        boolean jy;
        private int m;
        com.bytedance.sdk.component.widget.recycler.jy oq;
        com.bytedance.sdk.component.widget.recycler.jy qv;
        private boolean r;
        com.bytedance.sdk.component.widget.recycler.xt tl;
        private int up;
        mi vl;
        private int w;
        boolean ws;
        private final jy.xt xt;

        public interface j {
            void xt(int i, int i2);
        }

        public g() {
            jy.xt xtVar = new jy.xt() { // from class: com.bytedance.sdk.component.widget.recycler.RecyclerView.g.1
                @Override // com.bytedance.sdk.component.widget.recycler.jy.xt
                public View j(int i) {
                    return g.this.tl(i);
                }

                @Override // com.bytedance.sdk.component.widget.recycler.jy.xt
                public int xt() {
                    return g.this.f() - g.this.s();
                }

                @Override // com.bytedance.sdk.component.widget.recycler.jy.xt
                public int j() {
                    return g.this.x();
                }

                @Override // com.bytedance.sdk.component.widget.recycler.jy.xt
                public int xt(View view) {
                    return g.this.g(view) + ((ViewGroup.MarginLayoutParams) ((oq) view.getLayoutParams())).rightMargin;
                }

                @Override // com.bytedance.sdk.component.widget.recycler.jy.xt
                public int j(View view) {
                    return g.this.ae(view) - ((ViewGroup.MarginLayoutParams) ((oq) view.getLayoutParams())).leftMargin;
                }
            };
            this.j = xtVar;
            jy.xt xtVar2 = new jy.xt() { // from class: com.bytedance.sdk.component.widget.recycler.RecyclerView.g.2
                @Override // com.bytedance.sdk.component.widget.recycler.jy.xt
                public View j(int i) {
                    return g.this.tl(i);
                }

                @Override // com.bytedance.sdk.component.widget.recycler.jy.xt
                public int xt() {
                    return g.this.v() - g.this.a();
                }

                @Override // com.bytedance.sdk.component.widget.recycler.jy.xt
                public int j() {
                    return g.this.ch();
                }

                @Override // com.bytedance.sdk.component.widget.recycler.jy.xt
                public int xt(View view) {
                    return g.this.oq(view) + ((ViewGroup.MarginLayoutParams) ((oq) view.getLayoutParams())).bottomMargin;
                }

                @Override // com.bytedance.sdk.component.widget.recycler.jy.xt
                public int j(View view) {
                    return g.this.tl(view) - ((ViewGroup.MarginLayoutParams) ((oq) view.getLayoutParams())).topMargin;
                }
            };
            this.xt = xtVar2;
            this.oq = new com.bytedance.sdk.component.widget.recycler.jy(xtVar);
            this.qv = new com.bytedance.sdk.component.widget.recycler.jy(xtVar2);
            this.jy = false;
            this.ws = false;
            this.az = false;
            this.cw = true;
            this.r = true;
        }

        public int a() {
            RecyclerView recyclerView = this.g;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public int ae(kt ktVar) {
            return 0;
        }

        public void ae(int i) {
            j(i, tl(i));
        }

        public boolean av() {
            mi miVar = this.vl;
            return miVar != null && miVar.ae();
        }

        public boolean az() {
            RecyclerView recyclerView = this.g;
            return recyclerView != null && recyclerView.g;
        }

        public int ch() {
            RecyclerView recyclerView = this.g;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public int cw(kt ktVar) {
            return 0;
        }

        void cw(int i, int i2) {
            int iMi = mi();
            if (iMi == 0) {
                this.g.up(i, i2);
                return;
            }
            int i3 = Integer.MIN_VALUE;
            int i4 = Integer.MIN_VALUE;
            int i5 = Integer.MAX_VALUE;
            int i6 = Integer.MAX_VALUE;
            for (int i7 = 0; i7 < iMi; i7++) {
                View viewTl = tl(i7);
                Rect rect = this.g.qv;
                j(viewTl, rect);
                int i8 = rect.left;
                if (i8 < i5) {
                    i5 = i8;
                }
                int i9 = rect.right;
                if (i9 > i3) {
                    i3 = i9;
                }
                int i10 = rect.top;
                if (i10 < i6) {
                    i6 = i10;
                }
                int i11 = rect.bottom;
                if (i11 > i4) {
                    i4 = i11;
                }
            }
            this.g.qv.set(i5, i6, i3, i4);
            j(this.g.qv, i, i2);
        }

        public void cw(RecyclerView recyclerView) {
        }

        public boolean cw() {
            return false;
        }

        public int f() {
            return this.ae;
        }

        public void g(int i) {
            RecyclerView recyclerView = this.g;
            if (recyclerView != null) {
                recyclerView.m(i);
            }
        }

        boolean g() {
            return false;
        }

        void gq() {
            mi miVar = this.vl;
            if (miVar != null) {
                miVar.up();
            }
        }

        public int h() {
            return com.bytedance.sdk.component.widget.recycler.j.cw.ae.r(this.g);
        }

        public int i() {
            return com.bytedance.sdk.component.widget.recycler.j.cw.ae.j(this.g);
        }

        public int j(int i, av avVar, kt ktVar) {
            return 0;
        }

        public View j(View view, int i, av avVar, kt ktVar) {
            return null;
        }

        public void j(int i, int i2, kt ktVar, j jVar) {
        }

        public void j(int i, j jVar) {
        }

        void j(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.g = null;
                this.tl = null;
                this.ae = 0;
                this.w = 0;
            } else {
                this.g = recyclerView;
                this.tl = recyclerView.ae;
                this.ae = recyclerView.getWidth();
                this.w = recyclerView.getHeight();
            }
            this.up = 1073741824;
            this.m = 1073741824;
        }

        public void j(RecyclerView recyclerView, av avVar) {
        }

        public boolean j(oq oqVar) {
            return oqVar != null;
        }

        public boolean j(RecyclerView recyclerView, ArrayList<View> arrayList, int i, int i2) {
            return false;
        }

        public void jy() {
            RecyclerView recyclerView = this.g;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public int kt() {
            return this.up;
        }

        public View l() {
            View focusedChild;
            RecyclerView recyclerView = this.g;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.tl.cw(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public int la() {
            return com.bytedance.sdk.component.widget.recycler.j.cw.ae.up(this.g);
        }

        public int m(kt ktVar) {
            return 0;
        }

        public void m(int i) {
            if (tl(i) != null) {
                this.tl.j(i);
            }
        }

        public int mi() {
            com.bytedance.sdk.component.widget.recycler.xt xtVar = this.tl;
            if (xtVar != null) {
                return xtVar.xt();
            }
            return 0;
        }

        public void oq(int i) {
            RecyclerView recyclerView = this.g;
            if (recyclerView != null) {
                recyclerView.up(i);
            }
        }

        public int p() {
            RecyclerView recyclerView = this.g;
            j adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.j();
            }
            return 0;
        }

        public int qv(View view) {
            return ((oq) view.getLayoutParams()).xt.top;
        }

        public void qv(int i) {
        }

        public int r(View view) {
            return ((oq) view.getLayoutParams()).r();
        }

        public int r(kt ktVar) {
            return 0;
        }

        public View r(View view, int i) {
            return null;
        }

        public void r(int i) {
        }

        public boolean r() {
            return false;
        }

        boolean rn() {
            int iMi = mi();
            for (int i = 0; i < iMi; i++) {
                ViewGroup.LayoutParams layoutParams = tl(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        public int s() {
            RecyclerView recyclerView = this.g;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public int tj() {
            return this.m;
        }

        public int tl(kt ktVar) {
            return 0;
        }

        public View tl(int i) {
            com.bytedance.sdk.component.widget.recycler.xt xtVar = this.tl;
            if (xtVar != null) {
                return xtVar.xt(i);
            }
            return null;
        }

        public int up(View view) {
            Rect rect = ((oq) view.getLayoutParams()).xt;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public int up(kt ktVar) {
            return 0;
        }

        public int v() {
            return this.w;
        }

        public int vl(View view) {
            return ((oq) view.getLayoutParams()).xt.bottom;
        }

        public boolean vl() {
            return false;
        }

        public int w() {
            return -1;
        }

        public final boolean ws() {
            return this.r;
        }

        public int x() {
            RecyclerView recyclerView = this.g;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public int xt(int i, av avVar, kt ktVar) {
            return 0;
        }

        public abstract oq xt();

        void xt(int i, int i2) {
            this.ae = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            this.up = mode;
            if (mode == 0 && !RecyclerView.xt) {
                this.ae = 0;
            }
            this.w = View.MeasureSpec.getSize(i2);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.m = mode2;
            if (mode2 != 0 || RecyclerView.xt) {
                return;
            }
            this.w = 0;
        }

        public void xt(kt ktVar) {
        }

        public int ae(View view) {
            return view.getLeft() - jy(view);
        }

        public void r(int i, int i2) {
            View viewTl = tl(i);
            if (viewTl != null) {
                ae(i);
                cw(viewTl, i2);
            } else {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i + this.g.toString());
            }
        }

        public int tl(View view) {
            return view.getTop() - qv(view);
        }

        public int ws(View view) {
            return ((oq) view.getLayoutParams()).xt.right;
        }

        public int g(View view) {
            return view.getRight() + ws(view);
        }

        public int jy(View view) {
            return ((oq) view.getLayoutParams()).xt.left;
        }

        public int m(View view) {
            Rect rect = ((oq) view.getLayoutParams()).xt;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public int oq(View view) {
            return view.getBottom() + vl(view);
        }

        public void up(int i, int i2) {
            this.g.setMeasuredDimension(i, i2);
        }

        void r(RecyclerView recyclerView) {
            xt(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        void xt(RecyclerView recyclerView) {
            this.ws = true;
            cw(recyclerView);
        }

        public void j(Rect rect, int i, int i2) {
            up(j(i, rect.width() + x() + s(), h()), j(i2, rect.height() + ch() + a(), la()));
        }

        void xt(RecyclerView recyclerView, av avVar) {
            this.ws = false;
            j(recyclerView, avVar);
        }

        public void cw(View view) {
            this.tl.j(view);
        }

        public void cw(View view, int i) {
            j(view, i, (oq) view.getLayoutParams());
        }

        public void xt(View view) {
            xt(view, -1);
        }

        public void cw(av avVar) {
            for (int iMi = mi() - 1; iMi >= 0; iMi--) {
                if (!RecyclerView.up(tl(iMi)).L_()) {
                    j(iMi, avVar);
                }
            }
        }

        public void xt(View view, int i) {
            j(view, i, false);
        }

        public View xt(int i) {
            int iMi = mi();
            for (int i2 = 0; i2 < iMi; i2++) {
                View viewTl = tl(i2);
                v vVarUp = RecyclerView.up(viewTl);
                if (vVarUp != null && vVarUp.r() == i && !vVarUp.L_() && (this.g.p.j() || !vVarUp.i())) {
                    return viewTl;
                }
            }
            return null;
        }

        public static int j(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i2, i3) : size;
            }
            return Math.min(size, Math.max(i2, i3));
        }

        void xt(av avVar) {
            int iUp = avVar.up();
            for (int i = iUp - 1; i >= 0; i--) {
                View viewR = avVar.r(i);
                v vVarUp = RecyclerView.up(viewR);
                if (!vVarUp.L_()) {
                    vVarUp.j(false);
                    if (vVarUp.w()) {
                        this.g.removeDetachedView(viewR, false);
                    }
                    m mVar = this.g.ch;
                    if (mVar != null) {
                        mVar.r(vVarUp);
                    }
                    vVarUp.j(true);
                    avVar.xt(viewR);
                }
            }
            avVar.m();
            if (iUp > 0) {
                this.g.invalidate();
            }
        }

        public void j(String str) {
            RecyclerView recyclerView = this.g;
            if (recyclerView != null) {
                recyclerView.j(str);
            }
        }

        public boolean j() {
            return this.az;
        }

        public void j(av avVar, kt ktVar) {
            com.bytedance.sdk.component.utils.vl.r("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public oq j(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof oq) {
                return new oq((oq) layoutParams);
            }
            return layoutParams instanceof ViewGroup.MarginLayoutParams ? new oq((ViewGroup.MarginLayoutParams) layoutParams) : new oq(layoutParams);
        }

        public oq j(Context context, AttributeSet attributeSet) {
            return new oq(context, attributeSet);
        }

        public void j(RecyclerView recyclerView, kt ktVar, int i) {
            com.bytedance.sdk.component.utils.vl.r("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public void j(mi miVar) {
            mi miVar2 = this.vl;
            if (miVar2 != null && miVar != miVar2 && miVar2.ae()) {
                this.vl.up();
            }
            this.vl = miVar;
            miVar.j(this.g, this);
        }

        private static boolean xt(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (i3 > 0 && i != i3) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i;
            }
            return true;
        }

        public void j(View view) {
            j(view, -1);
        }

        private int[] xt(RecyclerView recyclerView, View view, Rect rect, boolean z) {
            int[] iArr = new int[2];
            int iX = x();
            int iCh = ch();
            int iF = f() - s();
            int iV = v() - a();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i = left - iX;
            int iMin = Math.min(0, i);
            int i2 = top - iCh;
            int iMin2 = Math.min(0, i2);
            int i3 = iWidth - iF;
            int iMax = Math.max(0, i3);
            int iMax2 = Math.max(0, iHeight - iV);
            if (i() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i3);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i2, iMax2);
            }
            iArr[0] = iMax;
            iArr[1] = iMin2;
            return iArr;
        }

        public void j(View view, int i) {
            j(view, i, true);
        }

        private void j(View view, int i, boolean z) {
            v vVarUp = RecyclerView.up(view);
            if (!z && !vVarUp.i()) {
                this.g.tl.m(vVarUp);
            } else {
                this.g.tl.up(vVarUp);
            }
            oq oqVar = (oq) view.getLayoutParams();
            if (!vVarUp.qv() && !vVarUp.g()) {
                if (view.getParent() == this.g) {
                    int iXt = this.tl.xt(view);
                    if (i == -1) {
                        i = this.tl.xt();
                    }
                    if (iXt == -1) {
                        throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.g.indexOfChild(view) + this.g.j());
                    }
                    if (iXt != i) {
                        this.g.ws.r(iXt, i);
                    }
                } else {
                    this.tl.j(view, i, false);
                    oqVar.cw = true;
                    mi miVar = this.vl;
                    if (miVar != null && miVar.ae()) {
                        this.vl.xt(view);
                    }
                }
            } else {
                if (vVarUp.g()) {
                    vVarUp.oq();
                } else {
                    vVarUp.vl();
                }
                this.tl.j(view, i, view.getLayoutParams(), false);
            }
            if (oqVar.r) {
                vVarUp.j.invalidate();
                oqVar.r = false;
            }
        }

        void xt(mi miVar) {
            if (this.vl == miVar) {
                this.vl = null;
            }
        }

        private void j(int i, View view) {
            this.tl.up(i);
        }

        public void j(View view, int i, oq oqVar) {
            v vVarUp = RecyclerView.up(view);
            if (vVarUp.i()) {
                this.g.tl.up(vVarUp);
            } else {
                this.g.tl.m(vVarUp);
            }
            this.tl.j(view, i, oqVar, vVarUp.i());
        }

        public void j(View view, av avVar) {
            cw(view);
            avVar.j(view);
        }

        public void j(int i, av avVar) {
            View viewTl = tl(i);
            m(i);
            avVar.j(viewTl);
        }

        public void j(av avVar) {
            for (int iMi = mi() - 1; iMi >= 0; iMi--) {
                j(avVar, iMi, tl(iMi));
            }
        }

        private void j(av avVar, int i, View view) {
            v vVarUp = RecyclerView.up(view);
            if (vVarUp.L_()) {
                return;
            }
            if (vVarUp.ws() && !vVarUp.i() && !this.g.jy.xt()) {
                m(i);
                avVar.xt(vVarUp);
            } else {
                ae(i);
                avVar.cw(view);
                this.g.tl.tl(vVarUp);
            }
        }

        boolean j(View view, int i, int i2, oq oqVar) {
            return (!view.isLayoutRequested() && this.cw && xt(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) oqVar).width) && xt(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) oqVar).height)) ? false : true;
        }

        public void j(View view, int i, int i2) {
            oq oqVar = (oq) view.getLayoutParams();
            Rect rectG = this.g.g(view);
            int i3 = i + rectG.left + rectG.right;
            int i4 = i2 + rectG.top + rectG.bottom;
            int iJ = j(f(), kt(), x() + s() + ((ViewGroup.MarginLayoutParams) oqVar).leftMargin + ((ViewGroup.MarginLayoutParams) oqVar).rightMargin + i3, ((ViewGroup.MarginLayoutParams) oqVar).width, cw());
            int iJ2 = j(v(), tj(), ch() + a() + ((ViewGroup.MarginLayoutParams) oqVar).topMargin + ((ViewGroup.MarginLayoutParams) oqVar).bottomMargin + i4, ((ViewGroup.MarginLayoutParams) oqVar).height, r());
            if (j(view, iJ, iJ2, oqVar)) {
                view.measure(iJ, iJ2);
            }
        }

        public static int j(int i, int i2, int i3, int i4, boolean z) {
            int iMax = Math.max(0, i - i3);
            if (z) {
                if (i4 < 0) {
                    if (i4 == -1 && (i2 == Integer.MIN_VALUE || i2 == 1073741824)) {
                        i4 = iMax;
                    } else {
                        i2 = 0;
                        i4 = 0;
                    }
                }
                i2 = 1073741824;
            } else {
                if (i4 < 0) {
                    if (i4 != -1) {
                        if (i4 == -2) {
                            i2 = (i2 == Integer.MIN_VALUE || i2 == 1073741824) ? Integer.MIN_VALUE : 0;
                        }
                        i2 = 0;
                        i4 = 0;
                    }
                    i4 = iMax;
                }
                i2 = 1073741824;
            }
            return View.MeasureSpec.makeMeasureSpec(i4, i2);
        }

        public void j(View view, int i, int i2, int i3, int i4) {
            oq oqVar = (oq) view.getLayoutParams();
            Rect rect = oqVar.xt;
            view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) oqVar).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) oqVar).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) oqVar).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) oqVar).bottomMargin);
        }

        public void j(View view, boolean z, Rect rect) {
            Matrix matrix;
            if (z) {
                Rect rect2 = ((oq) view.getLayoutParams()).xt;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.g != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.g.vl;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public void j(View view, Rect rect) {
            RecyclerView.j(view, rect);
        }

        public boolean j(RecyclerView recyclerView, View view, Rect rect, boolean z) {
            return j(recyclerView, view, rect, z, false);
        }

        public boolean j(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            int[] iArrXt = xt(recyclerView, view, rect, z);
            int i = iArrXt[0];
            int i2 = iArrXt[1];
            if ((z2 && !j(recyclerView, i, i2)) || (i == 0 && i2 == 0)) {
                return false;
            }
            if (z) {
                recyclerView.scrollBy(i, i2);
            } else {
                recyclerView.j(i, i2);
            }
            return true;
        }

        private boolean j(RecyclerView recyclerView, int i, int i2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int iX = x();
            int iCh = ch();
            int iF = f() - s();
            int iV = v() - a();
            Rect rect = this.g.qv;
            j(focusedChild, rect);
            return rect.left - i < iF && rect.right - i > iX && rect.top - i2 < iV && rect.bottom - i2 > iCh;
        }

        @Deprecated
        public boolean j(RecyclerView recyclerView, View view, View view2) {
            return av() || recyclerView.ws();
        }

        public boolean j(RecyclerView recyclerView, kt ktVar, View view, View view2) {
            return j(recyclerView, view, view2);
        }

        public void j(av avVar, kt ktVar, int i, int i2) {
            this.g.up(i, i2);
        }
    }

    public interface i {
    }

    public static abstract class j<VH extends v> {
        private final xt j = new xt();
        private boolean xt = false;

        public final void cw() {
            this.j.j();
        }

        public abstract int j();

        public int j(int i) {
            return 0;
        }

        public abstract VH j(ViewGroup viewGroup, int i);

        public void j(VH vh) {
        }

        public abstract void j(VH vh, int i);

        public void j(VH vh, int i, List<Object> list) {
            j(vh, i);
        }

        public long xt(int i) {
            return -1L;
        }

        public final VH xt(ViewGroup viewGroup, int i) {
            try {
                com.bytedance.sdk.component.widget.recycler.j.j.j.j("RV CreateView");
                VH vh = (VH) j(viewGroup, i);
                if (vh.j.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                vh.m = i;
                return vh;
            } finally {
                com.bytedance.sdk.component.widget.recycler.j.j.j.j();
            }
        }

        public boolean xt(VH vh) {
            return false;
        }

        public void j(cw cwVar) {
            this.j.registerObserver(cwVar);
        }

        public final void j(int i, Object obj) {
            this.j.j(i, 1, obj);
        }

        public final void j(int i, int i2) {
            this.j.j(i, i2);
        }

        public final void xt(VH vh, int i) {
            vh.cw = i;
            if (xt()) {
                vh.up = xt(i);
            }
            vh.j(1, 519);
            com.bytedance.sdk.component.widget.recycler.j.j.j.j("RV OnBindView");
            j(vh, i, vh.tj());
            vh.kt();
            ViewGroup.LayoutParams layoutParams = vh.j.getLayoutParams();
            if (layoutParams instanceof oq) {
                ((oq) layoutParams).cw = true;
            }
            com.bytedance.sdk.component.widget.recycler.j.j.j.j();
        }

        public final boolean xt() {
            return this.xt;
        }

        public void xt(cw cwVar) {
            this.j.unregisterObserver(cwVar);
        }
    }

    public interface jy {
        boolean j(RecyclerView recyclerView, MotionEvent motionEvent);
    }

    public static abstract class m {
        private j j = null;
        private ArrayList<Object> xt = new ArrayList<>();
        private long cw = 120;
        private long r = 120;
        private long up = 250;
        private long m = 250;

        interface j {
            void j(v vVar);
        }

        public static class xt {
            public int cw;
            public int j;
            public int r;
            public int xt;

            public xt j(v vVar) {
                return j(vVar, 0);
            }

            public xt j(v vVar, int i) {
                View view = vVar.j;
                this.j = view.getLeft();
                this.xt = view.getTop();
                this.cw = view.getRight();
                this.r = view.getBottom();
                return this;
            }
        }

        public long ae() {
            return this.r;
        }

        public boolean ae(v vVar) {
            return true;
        }

        public abstract boolean cw(v vVar, xt xtVar, xt xtVar2);

        public final void g() {
            int size = this.xt.size();
            for (int i = 0; i < size; i++) {
                this.xt.get(i);
            }
            this.xt.clear();
        }

        public abstract void j();

        void j(j jVar) {
            this.j = jVar;
        }

        public abstract boolean j(v vVar, xt xtVar, xt xtVar2);

        public abstract boolean j(v vVar, v vVar2, xt xtVar, xt xtVar2);

        public long m() {
            return this.cw;
        }

        public xt oq() {
            return new xt();
        }

        public abstract void r();

        public abstract void r(v vVar);

        public long tl() {
            return this.m;
        }

        public long up() {
            return this.up;
        }

        public abstract boolean xt();

        public abstract boolean xt(v vVar, xt xtVar, xt xtVar2);

        static int up(v vVar) {
            int i = vVar.oq & 14;
            if (vVar.ws()) {
                return 4;
            }
            if ((i & 4) != 0) {
                return i;
            }
            int iM = vVar.m();
            int iUp = vVar.up();
            return (iM == -1 || iUp == -1 || iM == iUp) ? i : i | 2048;
        }

        public xt j(kt ktVar, v vVar, int i, List<Object> list) {
            return oq().j(vVar);
        }

        public final void m(v vVar) {
            j jVar = this.j;
            if (jVar != null) {
                jVar.j(vVar);
            }
        }

        public xt j(kt ktVar, v vVar) {
            return oq().j(vVar);
        }

        public boolean j(v vVar, List<Object> list) {
            return ae(vVar);
        }
    }

    public interface qv {
        void j(View view);

        void xt(View view);
    }

    public interface r {
        int j(int i, int i2);
    }

    public static abstract class tj {
        public abstract View j(av avVar, int i, int i2);
    }

    public static abstract class tl {
        @Deprecated
        public void j(Rect rect, int i, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        public void j(Rect rect, View view, RecyclerView recyclerView, kt ktVar) {
            j(rect, ((oq) view.getLayoutParams()).r(), recyclerView);
        }
    }

    public static class up {
        protected EdgeEffect j(RecyclerView recyclerView, int i) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    public static abstract class vl {
        public abstract boolean j(int i, int i2);
    }

    public static abstract class ws {
        public void j(RecyclerView recyclerView, int i) {
        }

        public void j(RecyclerView recyclerView, int i, int i2) {
        }
    }

    static {
        int i2 = Build.VERSION.SDK_INT;
        j = false;
        xt = i2 >= 23;
        cw = true;
        r = true;
        n = false;
        nd = false;
        Class<?> cls = Integer.TYPE;
        rh = new Class[]{Context.class, AttributeSet.class, cls, cls};
        ed = new Interpolator() { // from class: com.bytedance.sdk.component.widget.recycler.RecyclerView.6
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f2) {
                float f3 = f2 - 1.0f;
                return (f3 * f3 * f3 * f3 * f3) + 1.0f;
            }
        };
    }

    public RecyclerView(Context context) {
        this(context, null);
    }

    private void a() {
        this.s.xt();
        g gVar = this.ws;
        if (gVar != null) {
            gVar.gq();
        }
    }

    private void c() {
        View viewFindViewById;
        if (!this.ki || this.jy == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (!nd || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.ae.cw(focusedChild)) {
                    return;
                }
            } else if (this.ae.xt() == 0) {
                requestFocus();
                return;
            }
        }
        View viewEd = null;
        v vVarJ = (this.p.jy == -1 || !this.jy.xt()) ? null : j(this.p.jy);
        if (vVarJ != null && !this.ae.cw(vVarJ.j) && vVarJ.j.hasFocusable()) {
            viewEd = vVarJ.j;
        } else if (this.ae.xt() > 0) {
            viewEd = ed();
        }
        if (viewEd != null) {
            int i2 = this.p.ws;
            if (i2 != -1 && (viewFindViewById = viewEd.findViewById(i2)) != null && viewFindViewById.isFocusable()) {
                viewEd = viewFindViewById;
            }
            viewEd.requestFocus();
        }
    }

    private void ch() {
        this.ae = new com.bytedance.sdk.component.widget.recycler.xt(new xt.InterfaceC0299xt() { // from class: com.bytedance.sdk.component.widget.recycler.RecyclerView.4
            @Override // com.bytedance.sdk.component.widget.recycler.xt.InterfaceC0299xt
            public void cw(int i2) {
                v vVarUp;
                View viewXt = xt(i2);
                if (viewXt != null && (vVarUp = RecyclerView.up(viewXt)) != null) {
                    if (vVarUp.w() && !vVarUp.L_()) {
                        throw new IllegalArgumentException("called detach on an already detached child " + vVarUp + RecyclerView.this.j());
                    }
                    vVarUp.xt(256);
                }
                RecyclerView.this.detachViewFromParent(i2);
            }

            @Override // com.bytedance.sdk.component.widget.recycler.xt.InterfaceC0299xt
            public int j() {
                return RecyclerView.this.getChildCount();
            }

            @Override // com.bytedance.sdk.component.widget.recycler.xt.InterfaceC0299xt
            public void r(View view) {
                v vVarUp = RecyclerView.up(view);
                if (vVarUp != null) {
                    vVarUp.xt(RecyclerView.this);
                }
            }

            @Override // com.bytedance.sdk.component.widget.recycler.xt.InterfaceC0299xt
            public View xt(int i2) {
                return RecyclerView.this.getChildAt(i2);
            }

            @Override // com.bytedance.sdk.component.widget.recycler.xt.InterfaceC0299xt
            public void j(View view, int i2) {
                RecyclerView.this.addView(view, i2);
                RecyclerView.this.vl(view);
            }

            @Override // com.bytedance.sdk.component.widget.recycler.xt.InterfaceC0299xt
            public void xt() {
                int iJ = j();
                for (int i2 = 0; i2 < iJ; i2++) {
                    View viewXt = xt(i2);
                    RecyclerView.this.qv(viewXt);
                    viewXt.clearAnimation();
                }
                RecyclerView.this.removeAllViews();
            }

            @Override // com.bytedance.sdk.component.widget.recycler.xt.InterfaceC0299xt
            public int j(View view) {
                return RecyclerView.this.indexOfChild(view);
            }

            @Override // com.bytedance.sdk.component.widget.recycler.xt.InterfaceC0299xt
            public void j(int i2) {
                View childAt = RecyclerView.this.getChildAt(i2);
                if (childAt != null) {
                    RecyclerView.this.qv(childAt);
                    childAt.clearAnimation();
                }
                RecyclerView.this.removeViewAt(i2);
            }

            @Override // com.bytedance.sdk.component.widget.recycler.xt.InterfaceC0299xt
            public void cw(View view) {
                v vVarUp = RecyclerView.up(view);
                if (vVarUp != null) {
                    vVarUp.j(RecyclerView.this);
                }
            }

            @Override // com.bytedance.sdk.component.widget.recycler.xt.InterfaceC0299xt
            public v xt(View view) {
                return RecyclerView.up(view);
            }

            @Override // com.bytedance.sdk.component.widget.recycler.xt.InterfaceC0299xt
            public void j(View view, int i2, ViewGroup.LayoutParams layoutParams) {
                v vVarUp = RecyclerView.up(view);
                if (vVarUp != null) {
                    if (!vVarUp.w() && !vVarUp.L_()) {
                        throw new IllegalArgumentException("Called attach on a child which is not detached: " + vVarUp + RecyclerView.this.j());
                    }
                    vVarUp.jy();
                }
                RecyclerView.this.attachViewToParent(view, i2, layoutParams);
            }
        });
    }

    private View ed() {
        v vVarR;
        kt ktVar = this.p;
        int i2 = ktVar.vl;
        if (i2 == -1) {
            i2 = 0;
        }
        int iR = ktVar.r();
        for (int i3 = i2; i3 < iR; i3++) {
            v vVarR2 = r(i3);
            if (vVarR2 == null) {
                break;
            }
            if (vVarR2.j.hasFocusable()) {
                return vVarR2.j;
            }
        }
        int iMin = Math.min(iR, i2);
        do {
            iMin--;
            if (iMin < 0 || (vVarR = r(iMin)) == null) {
                return null;
            }
        } while (!vVarR.j.hasFocusable());
        return vVarR.j;
    }

    private com.bytedance.sdk.component.widget.recycler.j.cw.r getScrollingChildHelper() {
        if (this.wo == null) {
            this.wo = new com.bytedance.sdk.component.widget.recycler.j.cw.r(this);
        }
        return this.wo;
    }

    private boolean gq() {
        return this.ch != null && this.ws.vl();
    }

    private void gx() {
        this.p.j(1);
        j(this.p);
        this.p.g = false;
        up();
        this.tl.j();
        vl();
        rn();
        wq();
        kt ktVar = this.p;
        ktVar.tl = ktVar.oq && this.la;
        this.la = false;
        this.h = false;
        ktVar.ae = ktVar.qv;
        ktVar.up = this.jy.j();
        j(this.u);
        if (this.p.oq) {
            int iXt = this.ae.xt();
            for (int i2 = 0; i2 < iXt; i2++) {
                v vVarUp = up(this.ae.xt(i2));
                if (!vVarUp.L_() && (!vVarUp.ws() || this.jy.xt())) {
                    this.tl.j(vVarUp, this.ch.j(this.p, vVarUp, m.up(vVarUp), vVarUp.tj()));
                    if (this.p.tl && vVarUp.s() && !vVarUp.i() && !vVarUp.L_() && !vVarUp.ws()) {
                        this.tl.j(j(vVarUp), vVarUp);
                    }
                }
            }
        }
        if (this.p.qv) {
            w();
            kt ktVar2 = this.p;
            boolean z = ktVar2.m;
            ktVar2.m = false;
            this.ws.j(this.up, ktVar2);
            this.p.m = z;
            for (int i3 = 0; i3 < this.ae.xt(); i3++) {
                v vVarUp2 = up(this.ae.xt(i3));
                if (!vVarUp2.L_() && !this.tl.r(vVarUp2)) {
                    int iUp = m.up(vVarUp2);
                    boolean zJ = vVarUp2.j(8192);
                    if (!zJ) {
                        iUp |= 4096;
                    }
                    m.xt xtVarJ = this.ch.j(this.p, vVarUp2, iUp, vVarUp2.tj());
                    if (zJ) {
                        j(vVarUp2, xtVarJ);
                    } else {
                        this.tl.xt(vVarUp2, xtVarJ);
                    }
                }
            }
            mi();
        } else {
            mi();
        }
        jy();
        j(false);
        this.p.r = 2;
    }

    private void h() {
        p();
        setScrollState(0);
    }

    private void l() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.ff;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.ff.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.ry;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.ry.isFinished();
        }
        EdgeEffect edgeEffect3 = this.zz;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.zz.isFinished();
        }
        EdgeEffect edgeEffect4 = this.kc;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.kc.isFinished();
        }
        if (zIsFinished) {
            com.bytedance.sdk.component.widget.recycler.j.cw.ae.cw(this);
        }
    }

    private void la() {
        this.q = 0;
    }

    private void n() {
        up();
        vl();
        this.p.j(6);
        this.m.up();
        this.p.up = this.jy.j();
        kt ktVar = this.p;
        ktVar.cw = 0;
        ktVar.ae = false;
        this.ws.j(this.up, ktVar);
        kt ktVar2 = this.p;
        ktVar2.m = false;
        ktVar2.oq = ktVar2.oq && this.ch != null;
        ktVar2.r = 4;
        jy();
        j(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void nd() {
        this.p.j(4);
        up();
        vl();
        kt ktVar = this.p;
        ktVar.r = 1;
        if (ktVar.oq) {
            for (int iXt = this.ae.xt() - 1; iXt >= 0; iXt--) {
                v vVarUp = up(this.ae.xt(iXt));
                if (!vVarUp.L_()) {
                    long j2 = j(vVarUp);
                    m.xt xtVarJ = this.ch.j(this.p, vVarUp);
                    v vVarJ = this.tl.j(j2);
                    if (vVarJ == null || vVarJ.L_()) {
                        this.tl.cw(vVarUp, xtVarJ);
                    } else {
                        boolean zJ = this.tl.j(vVarJ);
                        boolean zJ2 = this.tl.j(vVarUp);
                        if (!zJ || vVarJ != vVarUp) {
                            m.xt xtVarXt = this.tl.xt(vVarJ);
                            this.tl.cw(vVarUp, xtVarJ);
                            m.xt xtVarCw = this.tl.cw(vVarUp);
                            if (xtVarXt == null) {
                                j(j2, vVarUp, vVarJ);
                            } else {
                                j(vVarJ, vVarUp, xtVarXt, xtVarCw, zJ, zJ2);
                            }
                        }
                    }
                }
            }
            this.tl.j(this.yl);
        }
        this.ws.xt(this.up);
        kt ktVar2 = this.p;
        ktVar2.xt = ktVar2.up;
        this.v = false;
        this.x = false;
        ktVar2.oq = false;
        ktVar2.qv = false;
        this.ws.jy = false;
        ArrayList<v> arrayList = this.up.xt;
        if (arrayList != null) {
            arrayList.clear();
        }
        g gVar = this.ws;
        if (gVar.i) {
            gVar.av = 0;
            gVar.i = false;
            this.up.xt();
        }
        this.ws.xt(this.p);
        jy();
        j(false);
        this.tl.j();
        int[] iArr = this.u;
        if (oq(iArr[0], iArr[1])) {
            tl(0, 0);
        }
        c();
        uf();
    }

    private void p() {
        VelocityTracker velocityTracker = this.st;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        tl(0);
        l();
    }

    private void rn() {
        boolean z;
        if (this.v) {
            this.m.j();
        }
        if (gq()) {
            this.m.xt();
        } else {
            this.m.up();
        }
        boolean z2 = false;
        boolean z3 = this.h || this.la;
        this.p.oq = this.mi && this.ch != null && ((z = this.v) || z3 || this.ws.jy) && (!z || this.jy.xt());
        kt ktVar = this.p;
        if (ktVar.oq && z3 && !this.v && gq()) {
            z2 = true;
        }
        ktVar.qv = z2;
    }

    private boolean s() {
        int iXt = this.ae.xt();
        for (int i2 = 0; i2 < iXt; i2++) {
            v vVarUp = up(this.ae.xt(i2));
            if (vVarUp != null && !vVarUp.L_() && vVarUp.s()) {
                return true;
            }
        }
        return false;
    }

    private void uf() {
        kt ktVar = this.p;
        ktVar.jy = -1L;
        ktVar.vl = -1;
        ktVar.ws = -1;
    }

    private void up(v vVar) {
        View view = vVar.j;
        boolean z = view.getParent() == this;
        this.up.cw(xt(view));
        if (vVar.w()) {
            this.ae.j(view, -1, view.getLayoutParams(), true);
        } else if (z) {
            this.ae.r(view);
        } else {
            this.ae.j(view, true);
        }
    }

    private void wq() {
        View focusedChild = (this.ki && hasFocus() && this.jy != null) ? getFocusedChild() : null;
        v vVarR = focusedChild != null ? r(focusedChild) : null;
        if (vVarR == null) {
            uf();
            return;
        }
        this.p.jy = this.jy.xt() ? vVarR.ae() : -1L;
        this.p.vl = this.v ? -1 : vVarR.i() ? vVarR.r : vVarR.up();
        this.p.ws = jy(vVarR.j);
    }

    @SuppressLint({"InlinedApi"})
    private void x() {
        if (com.bytedance.sdk.component.widget.recycler.j.cw.ae.g(this) == 0) {
            com.bytedance.sdk.component.widget.recycler.j.cw.ae.xt(this, 8);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i2, int i3) {
        g gVar = this.ws;
        if (gVar == null || !gVar.j(this, arrayList, i2, i3)) {
            super.addFocusables(arrayList, i2, i3);
        }
    }

    void ae() {
        if (this.ff == null) {
            EdgeEffect edgeEffectJ = this.k.j(this, 0);
            this.ff = edgeEffectJ;
            if (this.g) {
                edgeEffectJ.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
            } else {
                edgeEffectJ.setSize(getMeasuredHeight(), getMeasuredWidth());
            }
        }
    }

    void av() {
        if (this.jy == null) {
            com.bytedance.sdk.component.utils.vl.r("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.ws == null) {
            com.bytedance.sdk.component.utils.vl.r("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        kt ktVar = this.p;
        ktVar.g = false;
        if (ktVar.r != 1) {
            if (!this.m.m() && this.ws.f() == getWidth() && this.ws.v() == getHeight()) {
                this.ws.r(this);
            }
            nd();
        }
        gx();
        this.ws.r(this);
        n();
        nd();
    }

    void az() {
        if (this.gq || !this.i) {
            return;
        }
        com.bytedance.sdk.component.widget.recycler.j.cw.ae.j(this, this.oy);
        this.gq = true;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof oq) && this.ws.j((oq) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        g gVar = this.ws;
        if (gVar != null && gVar.cw()) {
            return this.ws.up(this.p);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        g gVar = this.ws;
        if (gVar != null && gVar.cw()) {
            return this.ws.cw(this.p);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        g gVar = this.ws;
        if (gVar != null && gVar.cw()) {
            return this.ws.ae(this.p);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        g gVar = this.ws;
        if (gVar != null && gVar.r()) {
            return this.ws.m(this.p);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        g gVar = this.ws;
        if (gVar != null && gVar.r()) {
            return this.ws.r(this.p);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        g gVar = this.ws;
        if (gVar != null && gVar.r()) {
            return this.ws.tl(this.p);
        }
        return 0;
    }

    void cw() {
        m mVar = this.ch;
        if (mVar != null) {
            mVar.r();
        }
        g gVar = this.ws;
        if (gVar != null) {
            gVar.cw(this.up);
            this.ws.xt(this.up);
        }
        this.up.j();
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f2, float f3, boolean z) {
        return getScrollingChildHelper().j(f2, f3, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f2, float f3) {
        return getScrollingChildHelper().j(f2, f3);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().j(i2, i3, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr) {
        return getScrollingChildHelper().j(i2, i3, i4, i5, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z;
        super.draw(canvas);
        int size = this.av.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            this.av.get(i2);
        }
        EdgeEffect edgeEffect = this.ff;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.g ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.ff;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.ry;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.g) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.ry;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.zz;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.g ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.zz;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.kc;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.g) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.kc;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z2 = true;
            }
            z |= z2;
            canvas.restoreToCount(iSave4);
        }
        if ((z || this.ch == null || this.av.size() <= 0 || !this.ch.xt()) ? z : true) {
            com.bytedance.sdk.component.widget.recycler.j.cw.ae.cw(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j2) {
        return super.drawChild(canvas, view, j2);
    }

    void f() {
        v vVar;
        int iXt = this.ae.xt();
        for (int i2 = 0; i2 < iXt; i2++) {
            View viewXt = this.ae.xt(i2);
            v vVarXt = xt(viewXt);
            if (vVarXt != null && (vVar = vVarXt.g) != null) {
                View view = vVar.j;
                int left = viewXt.getLeft();
                int top = viewXt.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i2) {
        View viewJ;
        boolean z;
        View viewR = this.ws.r(view, i2);
        if (viewR != null) {
            return viewR;
        }
        boolean z2 = (this.jy == null || this.ws == null || ws() || this.tj) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z2 && (i2 == 2 || i2 == 1)) {
            if (this.ws.r()) {
                int i3 = i2 == 2 ? 130 : 33;
                z = focusFinder.findNextFocus(this, view, i3) == null;
                if (n) {
                    i2 = i3;
                }
            } else {
                z = false;
            }
            if (!z && this.ws.cw()) {
                int i4 = (this.ws.i() == 1) ^ (i2 == 2) ? 66 : 17;
                boolean z3 = focusFinder.findNextFocus(this, view, i4) == null;
                if (n) {
                    i2 = i4;
                }
                z = z3;
            }
            if (z) {
                r();
                if (cw(view) == null) {
                    return null;
                }
                up();
                this.ws.j(view, i2, this.up, this.p);
                j(false);
            }
            viewJ = focusFinder.findNextFocus(this, view, i2);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i2);
            if (viewFindNextFocus == null && z2) {
                r();
                if (cw(view) == null) {
                    return null;
                }
                up();
                viewJ = this.ws.j(view, i2, this.up, this.p);
                j(false);
            } else {
                viewJ = viewFindNextFocus;
            }
        }
        if (viewJ == null || viewJ.hasFocusable()) {
            return j(view, viewJ, i2) ? viewJ : super.focusSearch(view, i2);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i2);
        }
        j(viewJ, (View) null);
        return view;
    }

    void g() {
        if (this.ry == null) {
            EdgeEffect edgeEffectJ = this.k.j(this, 1);
            this.ry = edgeEffectJ;
            if (this.g) {
                edgeEffectJ.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
            } else {
                edgeEffectJ.setSize(getMeasuredWidth(), getMeasuredHeight());
            }
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        g gVar = this.ws;
        if (gVar != null) {
            return gVar.xt();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + j());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        g gVar = this.ws;
        if (gVar != null) {
            return gVar.j(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + j());
    }

    public j getAdapter() {
        return this.jy;
    }

    @Override // android.view.View
    public int getBaseline() {
        g gVar = this.ws;
        return gVar != null ? gVar.w() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i2, int i3) {
        r rVar = this.ka;
        return rVar == null ? super.getChildDrawingOrder(i2, i3) : rVar.j(i2, i3);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.g;
    }

    public up getEdgeEffectFactory() {
        return this.k;
    }

    public m getItemAnimator() {
        return this.ch;
    }

    public int getItemDecorationCount() {
        return this.av.size();
    }

    public g getLayoutManager() {
        return this.ws;
    }

    public int getMaxFlingVelocity() {
        return this.nt;
    }

    public int getMinFlingVelocity() {
        return this.y;
    }

    long getNanoTime() {
        if (r) {
            return System.nanoTime();
        }
        return 0L;
    }

    public vl getOnFlingListener() {
        return this.im;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.ki;
    }

    public az getRecycledViewPool() {
        return this.up.ae();
    }

    public int getScrollState() {
        return this.aq;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().xt();
    }

    void i() {
        int iCw = this.ae.cw();
        for (int i2 = 0; i2 < iCw; i2++) {
            ((oq) this.ae.r(i2).getLayoutParams()).cw = true;
        }
        this.up.oq();
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.i;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().j();
    }

    void jy() {
        xt(true);
    }

    void kt() {
        int iCw = this.ae.cw();
        for (int i2 = 0; i2 < iCw; i2++) {
            v vVarUp = up(this.ae.r(i2));
            if (vVarUp != null && !vVarUp.L_()) {
                vVarUp.xt(6);
            }
        }
        i();
        this.up.tl();
    }

    public void m() {
        setScrollState(0);
        a();
    }

    void mi() {
        int iCw = this.ae.cw();
        for (int i2 = 0; i2 < iCw; i2++) {
            v vVarUp = up(this.ae.r(i2));
            if (!vVarUp.L_()) {
                vVarUp.j();
            }
        }
        this.up.g();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.sm = 0;
        this.i = true;
        this.mi = this.mi && !isLayoutRequested();
        g gVar = this.ws;
        if (gVar != null) {
            gVar.xt(this);
        }
        this.gq = false;
        if (r) {
            ThreadLocal<com.bytedance.sdk.component.widget.recycler.r> threadLocal = com.bytedance.sdk.component.widget.recycler.r.j;
            com.bytedance.sdk.component.widget.recycler.r rVar = threadLocal.get();
            this.f8104a = rVar;
            if (rVar == null) {
                this.f8104a = new com.bytedance.sdk.component.widget.recycler.r();
                Display displayAe = com.bytedance.sdk.component.widget.recycler.j.cw.ae.ae(this);
                if (isInEditMode() || displayAe == null) {
                    refreshRate = 60.0f;
                    com.bytedance.sdk.component.widget.recycler.r rVar2 = this.f8104a;
                    rVar2.r = (long) (1.0E9f / refreshRate);
                    threadLocal.set(rVar2);
                } else {
                    refreshRate = displayAe.getRefreshRate();
                    if (refreshRate < 30.0f) {
                    }
                    com.bytedance.sdk.component.widget.recycler.r rVar22 = this.f8104a;
                    rVar22.r = (long) (1.0E9f / refreshRate);
                    threadLocal.set(rVar22);
                }
            }
            this.f8104a.j(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        com.bytedance.sdk.component.widget.recycler.r rVar;
        super.onDetachedFromWindow();
        m mVar = this.ch;
        if (mVar != null) {
            mVar.r();
        }
        m();
        this.i = false;
        g gVar = this.ws;
        if (gVar != null) {
            gVar.xt(this, this.up);
        }
        this.uf.clear();
        removeCallbacks(this.oy);
        this.tl.xt();
        if (!r || (rVar = this.f8104a) == null) {
            return;
        }
        rVar.xt(this);
        this.f8104a = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.av.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.av.get(i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0069  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f2;
        float axisValue;
        if (this.ws != null && !this.tj && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f2 = this.ws.r() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.ws.cw() ? motionEvent.getAxisValue(10) : 0.0f;
                if (f2 != 0.0f || axisValue != 0.0f) {
                    j((int) (axisValue * this.uc), (int) (f2 * this.ri), motionEvent);
                }
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                axisValue = motionEvent.getAxisValue(26);
                if (this.ws.r()) {
                    f2 = -axisValue;
                    if (f2 != 0.0f) {
                        j((int) (axisValue * this.uc), (int) (f2 * this.ri), motionEvent);
                    }
                } else {
                    if (this.ws.cw()) {
                        f2 = 0.0f;
                        if (f2 != 0.0f) {
                        }
                    }
                    f2 = 0.0f;
                    if (f2 != 0.0f) {
                    }
                }
            } else {
                f2 = 0.0f;
                if (f2 != 0.0f) {
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.tj) {
            return false;
        }
        if (j(motionEvent)) {
            h();
            return true;
        }
        g gVar = this.ws;
        if (gVar == null) {
            return false;
        }
        boolean zCw = gVar.cw();
        boolean zR = this.ws.r();
        if (this.st == null) {
            this.st = VelocityTracker.obtain();
        }
        this.st.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.e) {
                this.e = false;
            }
            this.rr = motionEvent.getPointerId(0);
            int x = (int) (motionEvent.getX() + 0.5f);
            this.wf = x;
            this.pz = x;
            int y = (int) (motionEvent.getY() + 0.5f);
            this.ln = y;
            this.qa = y;
            if (this.aq == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
            }
            int[] iArr = this.ll;
            iArr[1] = 0;
            iArr[0] = 0;
            int i2 = zCw;
            if (zR) {
                i2 = (zCw ? 1 : 0) | 2;
            }
            g(i2, 0);
        } else if (actionMasked == 1) {
            this.st.clear();
            tl(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.rr);
            if (iFindPointerIndex < 0) {
                com.bytedance.sdk.component.utils.vl.r("RecyclerView", "Error processing scroll; pointer index for id " + this.rr + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.aq != 1) {
                int i3 = x2 - this.pz;
                int i4 = y2 - this.qa;
                if (!zCw || Math.abs(i3) <= this.xp) {
                    z = false;
                } else {
                    this.wf = x2;
                    z = true;
                }
                if (zR && Math.abs(i4) > this.xp) {
                    this.ln = y2;
                    z = true;
                }
                if (z) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            h();
        } else if (actionMasked == 5) {
            this.rr = motionEvent.getPointerId(actionIndex);
            int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.wf = x3;
            this.pz = x3;
            int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.ln = y3;
            this.qa = y3;
        } else if (actionMasked == 6) {
            cw(motionEvent);
        }
        return this.aq == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        com.bytedance.sdk.component.widget.recycler.j.j.j.j("RV OnLayout");
        av();
        com.bytedance.sdk.component.widget.recycler.j.j.j.j();
        this.mi = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        g gVar = this.ws;
        if (gVar == null) {
            up(i2, i3);
            return;
        }
        boolean z = false;
        if (gVar.j()) {
            int mode = View.MeasureSpec.getMode(i2);
            int mode2 = View.MeasureSpec.getMode(i3);
            this.ws.j(this.up, this.p, i2, i3);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z = true;
            }
            if (z || this.jy == null) {
                return;
            }
            if (this.p.r == 1) {
                gx();
            }
            this.ws.xt(i2, i3);
            this.p.g = true;
            n();
            this.ws.cw(i2, i3);
            if (this.ws.g()) {
                this.ws.xt(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.p.g = true;
                n();
                this.ws.cw(i2, i3);
                return;
            }
            return;
        }
        if (this.w) {
            this.ws.j(this.up, this.p, i2, i3);
            return;
        }
        if (this.f) {
            up();
            vl();
            rn();
            jy();
            kt ktVar = this.p;
            if (ktVar.qv) {
                ktVar.ae = true;
            } else {
                this.m.up();
                this.p.ae = false;
            }
            this.f = false;
            j(false);
        } else if (this.p.qv) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        j jVar = this.jy;
        if (jVar != null) {
            this.p.up = jVar.j();
        } else {
            this.p.up = 0;
        }
        up();
        this.ws.j(this.up, this.p, i2, i3);
        j(false);
        this.p.ae = false;
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i2, Rect rect) {
        if (ws()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i2, rect);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 == i4 && i3 == i5) {
            return;
        }
        qv();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0104  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2 = false;
        if (this.tj || this.e) {
            return false;
        }
        if (xt(motionEvent)) {
            h();
            return true;
        }
        g gVar = this.ws;
        if (gVar == null) {
            return false;
        }
        boolean zCw = gVar.cw();
        boolean zR = this.ws.r();
        if (this.st == null) {
            this.st = VelocityTracker.obtain();
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.ll;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        int[] iArr2 = this.ll;
        motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
        if (actionMasked == 0) {
            this.rr = motionEvent.getPointerId(0);
            int x = (int) (motionEvent.getX() + 0.5f);
            this.wf = x;
            this.pz = x;
            int y = (int) (motionEvent.getY() + 0.5f);
            this.ln = y;
            this.qa = y;
            int i2 = zCw;
            if (zR) {
                i2 = (zCw ? 1 : 0) | 2;
            }
            g(i2, 0);
        } else if (actionMasked == 1) {
            this.st.addMovement(motionEventObtain);
            this.st.computeCurrentVelocity(1000, this.nt);
            float f2 = zCw ? -this.st.getXVelocity(this.rr) : 0.0f;
            float f3 = zR ? -this.st.getYVelocity(this.rr) : 0.0f;
            if ((f2 == 0.0f && f3 == 0.0f) || !xt((int) f2, (int) f3)) {
                setScrollState(0);
            }
            p();
            z2 = true;
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.rr);
            if (iFindPointerIndex < 0) {
                com.bytedance.sdk.component.utils.vl.r("RecyclerView", "Error processing scroll; pointer index for id " + this.rr + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            int i3 = this.wf - x2;
            int i4 = this.ln - y2;
            if (j(i3, i4, this.rn, this.qo, 0)) {
                int[] iArr3 = this.rn;
                i3 -= iArr3[0];
                i4 -= iArr3[1];
                int[] iArr4 = this.qo;
                motionEventObtain.offsetLocation(iArr4[0], iArr4[1]);
                int[] iArr5 = this.ll;
                int i5 = iArr5[0];
                int[] iArr6 = this.qo;
                iArr5[0] = i5 + iArr6[0];
                iArr5[1] = iArr5[1] + iArr6[1];
            }
            if (this.aq != 1) {
                if (zCw) {
                    int iAbs = Math.abs(i3);
                    int i6 = this.xp;
                    if (iAbs > i6) {
                        i3 = i3 > 0 ? i3 - i6 : i3 + i6;
                        z = true;
                    } else {
                        z = false;
                    }
                    if (zR) {
                        int iAbs2 = Math.abs(i4);
                        int i7 = this.xp;
                        if (iAbs2 > i7) {
                            i4 = i4 > 0 ? i4 - i7 : i4 + i7;
                            z = true;
                        }
                    }
                    if (z) {
                        setScrollState(1);
                    }
                }
            }
            if (this.aq == 1) {
                int[] iArr7 = this.qo;
                this.wf = x2 - iArr7[0];
                this.ln = y2 - iArr7[1];
                if (j(zCw ? i3 : 0, zR ? i4 : 0, motionEventObtain)) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                com.bytedance.sdk.component.widget.recycler.r rVar = this.f8104a;
                if (rVar != null && (i3 != 0 || i4 != 0)) {
                    rVar.j(this, i3, i4);
                }
            }
        } else if (actionMasked == 3) {
            h();
        } else if (actionMasked == 5) {
            this.rr = motionEvent.getPointerId(actionIndex);
            int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.wf = x3;
            this.pz = x3;
            int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.ln = y3;
            this.qa = y3;
        } else if (actionMasked == 6) {
            cw(motionEvent);
        }
        if (!z2) {
            this.st.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    void oq() {
        if (this.kc == null) {
            EdgeEffect edgeEffectJ = this.k.j(this, 3);
            this.kc = edgeEffectJ;
            if (this.g) {
                edgeEffectJ.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
            } else {
                edgeEffectJ.setSize(getMeasuredWidth(), getMeasuredHeight());
            }
        }
    }

    void qv() {
        this.kc = null;
        this.ry = null;
        this.zz = null;
        this.ff = null;
    }

    void r() {
        if (this.mi && !this.v) {
            if (!this.m.r()) {
                return;
            }
            if (this.m.j(4) && !this.m.j(11)) {
                com.bytedance.sdk.component.widget.recycler.j.j.j.j("RV PartialInvalidate");
                up();
                vl();
                this.m.xt();
                if (!this.kt) {
                    if (s()) {
                        av();
                    } else {
                        this.m.cw();
                    }
                }
                j(true);
                jy();
                com.bytedance.sdk.component.widget.recycler.j.j.j.j();
                return;
            }
            if (!this.m.r()) {
                return;
            }
        }
        com.bytedance.sdk.component.widget.recycler.j.j.j.j("RV FullInvalidate");
        av();
        com.bytedance.sdk.component.widget.recycler.j.j.j.j();
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View view, boolean z) {
        v vVarUp = up(view);
        if (vVarUp != null) {
            if (vVarUp.w()) {
                vVarUp.jy();
            } else if (!vVarUp.L_()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + vVarUp + j());
            }
        }
        view.clearAnimation();
        qv(view);
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.ws.j(this, this.p, view, view2) && view2 != null) {
            j(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.ws.j(this, view, rect, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        int size = this.z.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.z.get(i2);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f8105b != 0 || this.tj) {
            this.kt = true;
        } else {
            super.requestLayout();
        }
    }

    @Override // android.view.View
    public void scrollBy(int i2, int i3) {
        g gVar = this.ws;
        if (gVar == null) {
            com.bytedance.sdk.component.utils.vl.r("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.tj) {
            return;
        }
        boolean zCw = gVar.cw();
        boolean zR = this.ws.r();
        if (zCw || zR) {
            if (!zCw) {
                i2 = 0;
            }
            if (!zR) {
                i3 = 0;
            }
            j(i2, i3, (MotionEvent) null);
        }
    }

    public void setAdapter(j jVar) {
        setLayoutFrozen(false);
        j(jVar, false, true);
        cw(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(r rVar) {
        if (rVar != this.ka) {
            this.ka = rVar;
            setChildrenDrawingOrderEnabled(rVar != null);
        }
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.g) {
            qv();
        }
        this.g = z;
        super.setClipToPadding(z);
        if (this.mi) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(up upVar) {
        j(upVar);
        this.k = upVar;
        qv();
    }

    public void setHasFixedSize(boolean z) {
        this.w = z;
    }

    public void setItemAnimator(m mVar) {
        m mVar2 = this.ch;
        if (mVar2 != null) {
            mVar2.r();
            this.ch.j(null);
        }
        this.ch = mVar;
        if (mVar != null) {
            mVar.j(this.ik);
        }
    }

    public void setItemViewCacheSize(int i2) {
        this.up.j(i2);
    }

    public void setLayoutFrozen(boolean z) {
        if (z != this.tj) {
            j("Do not setLayoutFrozen in layout or scroll");
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.tj = true;
                this.e = true;
                m();
                return;
            }
            this.tj = false;
            if (this.kt && this.ws != null && this.jy != null) {
                requestLayout();
            }
            this.kt = false;
        }
    }

    public void setLayoutManager(g gVar) {
        if (gVar != this.ws) {
            m();
            if (this.ws != null) {
                m mVar = this.ch;
                if (mVar != null) {
                    mVar.r();
                }
                this.ws.cw(this.up);
                this.ws.xt(this.up);
                this.up.j();
                if (this.i) {
                    this.ws.xt(this, this.up);
                }
                this.ws.j((RecyclerView) null);
                this.ws = null;
            } else {
                this.up.j();
            }
            this.ae.j();
            this.ws = gVar;
            if (gVar != null) {
                if (gVar.g != null) {
                    throw new IllegalArgumentException("LayoutManager " + gVar + " is already attached to a RecyclerView:" + gVar.g.j());
                }
                gVar.j(this);
                if (this.i) {
                    this.ws.xt(this);
                }
            }
            this.up.xt();
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        getScrollingChildHelper().j(z);
    }

    public void setOnFlingListener(vl vlVar) {
        this.im = vlVar;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.ki = z;
    }

    public void setRecycledViewPool(az azVar) {
        this.up.j(azVar);
    }

    public void setRecyclerListener(i iVar) {
        this.az = iVar;
    }

    void setScrollState(int i2) {
        if (i2 != this.aq) {
            this.aq = i2;
            if (i2 != 2) {
                a();
            }
            ae(i2);
        }
    }

    public void setViewCacheExtension(tj tjVar) {
        this.up.j(tjVar);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i2) {
        return getScrollingChildHelper().xt(i2);
    }

    @Override // android.view.View, com.bytedance.sdk.component.widget.recycler.j.cw.xt
    public void stopNestedScroll() {
        getScrollingChildHelper().cw();
    }

    public boolean tj() {
        return !this.mi || this.v || this.m.r();
    }

    void tl() {
        if (this.zz == null) {
            EdgeEffect edgeEffectJ = this.k.j(this, 2);
            this.zz = edgeEffectJ;
            if (this.g) {
                edgeEffectJ.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
            } else {
                edgeEffectJ.setSize(getMeasuredHeight(), getMeasuredWidth());
            }
        }
    }

    void v() {
        int i2;
        for (int size = this.uf.size() - 1; size >= 0; size--) {
            v vVar = this.uf.get(size);
            if (vVar.j.getParent() == this && !vVar.L_() && (i2 = vVar.az) != -1) {
                com.bytedance.sdk.component.widget.recycler.j.cw.ae.j(vVar.j, i2);
                vVar.az = -1;
            }
        }
        this.uf.clear();
    }

    void vl() {
        this.sm++;
    }

    void w() {
        int iCw = this.ae.cw();
        for (int i2 = 0; i2 < iCw; i2++) {
            v vVarUp = up(this.ae.r(i2));
            if (!vVarUp.L_()) {
                vVarUp.xt();
            }
        }
    }

    public boolean ws() {
        return this.sm > 0;
    }

    void xt() {
        this.m = new com.bytedance.sdk.component.widget.recycler.j(new j.InterfaceC0298j() { // from class: com.bytedance.sdk.component.widget.recycler.RecyclerView.5
            @Override // com.bytedance.sdk.component.widget.recycler.j.InterfaceC0298j
            public void cw(int i2, int i3) {
                RecyclerView.this.ae(i2, i3);
                RecyclerView.this.h = true;
            }

            @Override // com.bytedance.sdk.component.widget.recycler.j.InterfaceC0298j
            public v j(int i2) {
                v vVarJ = RecyclerView.this.j(i2, true);
                if (vVarJ == null || RecyclerView.this.ae.cw(vVarJ.j)) {
                    return null;
                }
                return vVarJ;
            }

            @Override // com.bytedance.sdk.component.widget.recycler.j.InterfaceC0298j
            public void r(int i2, int i3) {
                RecyclerView.this.m(i2, i3);
                RecyclerView.this.h = true;
            }

            @Override // com.bytedance.sdk.component.widget.recycler.j.InterfaceC0298j
            public void xt(int i2, int i3) {
                RecyclerView.this.j(i2, i3, false);
                RecyclerView.this.h = true;
            }

            @Override // com.bytedance.sdk.component.widget.recycler.j.InterfaceC0298j
            public void j(int i2, int i3) {
                RecyclerView.this.j(i2, i3, true);
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.h = true;
                recyclerView.p.cw += i3;
            }

            @Override // com.bytedance.sdk.component.widget.recycler.j.InterfaceC0298j
            public void j(int i2, int i3, Object obj) {
                RecyclerView.this.j(i2, i3, obj);
                RecyclerView.this.la = true;
            }
        });
    }

    public static class az {
        SparseArray<j> j = new SparseArray<>();
        private int xt = 0;

        static class j {
            final ArrayList<v> j = new ArrayList<>();
            int xt = 5;
            long cw = 0;
            long r = 0;

            j() {
            }
        }

        void cw() {
            this.xt--;
        }

        public void j() {
            for (int i = 0; i < this.j.size(); i++) {
                this.j.valueAt(i).j.clear();
            }
        }

        void xt(int i, long j2) {
            j jVarXt = xt(i);
            jVarXt.r = j(jVarXt.r, j2);
        }

        boolean xt(int i, long j2, long j3) {
            long j4 = xt(i).r;
            return j4 == 0 || j2 + j4 < j3;
        }

        public v j(int i) {
            j jVar = this.j.get(i);
            if (jVar == null || jVar.j.isEmpty()) {
                return null;
            }
            return jVar.j.remove(r2.size() - 1);
        }

        void xt() {
            this.xt++;
        }

        private j xt(int i) {
            j jVar = this.j.get(i);
            if (jVar != null) {
                return jVar;
            }
            j jVar2 = new j();
            this.j.put(i, jVar2);
            return jVar2;
        }

        public void j(v vVar) {
            int iTl = vVar.tl();
            ArrayList<v> arrayList = xt(iTl).j;
            if (this.j.get(iTl).xt > arrayList.size()) {
                vVar.f();
                arrayList.add(vVar);
            }
        }

        long j(long j2, long j3) {
            return j2 == 0 ? j3 : ((j2 / 4) * 3) + (j3 / 4);
        }

        void j(int i, long j2) {
            j jVarXt = xt(i);
            jVarXt.cw = j(jVarXt.cw, j2);
        }

        boolean j(int i, long j2, long j3) {
            long j4 = xt(i).cw;
            return j4 == 0 || j2 + j4 < j3;
        }

        void j(j jVar, j jVar2, boolean z) {
            if (jVar != null) {
                cw();
            }
            if (!z && this.xt == 0) {
                j();
            }
            if (jVar2 != null) {
                xt();
            }
        }
    }

    public static class kt {
        int av;
        int az;
        private SparseArray<Object> i;
        long jy;
        int vl;
        int ws;
        int j = -1;
        int xt = 0;
        int cw = 0;
        int r = 1;
        int up = 0;
        boolean m = false;
        boolean ae = false;
        boolean tl = false;
        boolean g = false;
        boolean oq = false;
        boolean qv = false;

        public boolean cw() {
            return this.j != -1;
        }

        void j(int i) {
            if ((this.r & i) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i) + " but it is " + Integer.toBinaryString(this.r));
        }

        public int r() {
            return this.ae ? this.xt - this.cw : this.up;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.j + ", mData=" + this.i + ", mItemCount=" + this.up + ", mIsMeasuring=" + this.g + ", mPreviousLayoutItemCount=" + this.xt + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.cw + ", mStructureChanged=" + this.m + ", mInPreLayout=" + this.ae + ", mRunSimpleAnimations=" + this.oq + ", mRunPredictiveAnimations=" + this.qv + '}';
        }

        public boolean xt() {
            return this.qv;
        }

        void j(j jVar) {
            this.r = 1;
            this.up = jVar.j();
            this.ae = false;
            this.tl = false;
            this.g = false;
        }

        public boolean j() {
            return this.ae;
        }
    }

    public static abstract class v {
        private static final List<Object> i = Collections.emptyList();
        RecyclerView av;
        public final View j;
        int oq;
        WeakReference<RecyclerView> xt;
        int cw = -1;
        int r = -1;
        long up = -1;
        int m = -1;
        int ae = -1;
        v tl = null;
        v g = null;
        List<Object> qv = null;
        List<Object> vl = null;
        private int w = 0;
        av jy = null;
        boolean ws = false;
        private int mi = 0;
        int az = -1;

        public v(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.j = view;
        }

        private void a() {
            if (this.qv == null) {
                ArrayList arrayList = new ArrayList();
                this.qv = arrayList;
                this.vl = Collections.unmodifiableList(arrayList);
            }
        }

        boolean L_() {
            return (this.oq & 128) != 0;
        }

        public final long ae() {
            return this.up;
        }

        boolean av() {
            return (this.oq & 1) != 0;
        }

        boolean az() {
            return (this.oq & 2) != 0;
        }

        boolean ch() {
            return (this.oq & 16) == 0 && com.bytedance.sdk.component.widget.recycler.j.cw.ae.m(this.j);
        }

        void f() {
            this.oq = 0;
            this.cw = -1;
            this.r = -1;
            this.up = -1L;
            this.ae = -1;
            this.w = 0;
            this.tl = null;
            this.g = null;
            kt();
            this.mi = 0;
            this.az = -1;
            RecyclerView.cw(this);
        }

        boolean g() {
            return this.jy != null;
        }

        boolean i() {
            return (this.oq & 8) != 0;
        }

        void j(int i2, int i3, boolean z) {
            xt(8);
            j(i3, z);
            this.cw = i2;
        }

        void jy() {
            this.oq &= -257;
        }

        void kt() {
            List<Object> list = this.qv;
            if (list != null) {
                list.clear();
            }
            this.oq &= -1025;
        }

        public final int m() {
            return this.r;
        }

        boolean mi() {
            return (this.oq & 512) != 0 || ws();
        }

        void oq() {
            this.jy.cw(this);
        }

        boolean qv() {
            return (this.oq & 32) != 0;
        }

        public final int r() {
            int i2 = this.ae;
            return i2 == -1 ? this.cw : i2;
        }

        boolean s() {
            return (this.oq & 2) != 0;
        }

        List<Object> tj() {
            if ((this.oq & 1024) != 0) {
                return i;
            }
            List<Object> list = this.qv;
            return (list == null || list.size() == 0) ? i : this.vl;
        }

        public final int tl() {
            return this.m;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("ViewHolder{" + Integer.toHexString(hashCode()) + " position=" + this.cw + " id=" + this.up + ", oldPos=" + this.r + ", pLpos:" + this.ae);
            if (g()) {
                sb.append(" scrap ");
                sb.append(this.ws ? "[changeScrap]" : "[attachedScrap]");
            }
            if (ws()) {
                sb.append(" invalid");
            }
            if (!av()) {
                sb.append(" unbound");
            }
            if (az()) {
                sb.append(" update");
            }
            if (i()) {
                sb.append(" removed");
            }
            if (L_()) {
                sb.append(" ignored");
            }
            if (w()) {
                sb.append(" tmpDetached");
            }
            if (!v()) {
                sb.append(" not recyclable(" + this.w + ")");
            }
            if (mi()) {
                sb.append(" undefined adapter position");
            }
            if (this.j.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }

        public final int up() {
            RecyclerView recyclerView = this.av;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.r(this);
        }

        public final boolean v() {
            return (this.oq & 16) == 0 && !com.bytedance.sdk.component.widget.recycler.j.cw.ae.m(this.j);
        }

        void vl() {
            this.oq &= -33;
        }

        boolean w() {
            return (this.oq & 256) != 0;
        }

        boolean ws() {
            return (this.oq & 4) != 0;
        }

        boolean x() {
            return (this.oq & 16) != 0;
        }

        void xt() {
            if (this.r == -1) {
                this.r = this.cw;
            }
        }

        void xt(int i2) {
            this.oq = i2 | this.oq;
        }

        void j(int i2, boolean z) {
            if (this.r == -1) {
                this.r = this.cw;
            }
            if (this.ae == -1) {
                this.ae = this.cw;
            }
            if (z) {
                this.ae += i2;
            }
            this.cw += i2;
            if (this.j.getLayoutParams() != null) {
                ((oq) this.j.getLayoutParams()).cw = true;
            }
        }

        void xt(RecyclerView recyclerView) {
            recyclerView.j(this, this.mi);
            this.mi = 0;
        }

        void j() {
            this.r = -1;
            this.ae = -1;
        }

        void j(av avVar, boolean z) {
            this.jy = avVar;
            this.ws = z;
        }

        boolean j(int i2) {
            return (i2 & this.oq) != 0;
        }

        void j(int i2, int i3) {
            this.oq = (i2 & i3) | (this.oq & (~i3));
        }

        void j(Object obj) {
            if (obj == null) {
                xt(1024);
            } else if ((1024 & this.oq) == 0) {
                a();
                this.qv.add(obj);
            }
        }

        void j(RecyclerView recyclerView) {
            int i2 = this.az;
            if (i2 != -1) {
                this.mi = i2;
            } else {
                this.mi = com.bytedance.sdk.component.widget.recycler.j.cw.ae.xt(this.j);
            }
            recyclerView.j(this, 4);
        }

        public final void j(boolean z) {
            int i2 = this.w;
            int i3 = z ? i2 - 1 : i2 + 1;
            this.w = i3;
            if (i3 < 0) {
                this.w = 0;
                com.bytedance.sdk.component.utils.vl.r("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z && i3 == 1) {
                this.oq |= 16;
            } else if (z && i3 == 0) {
                this.oq &= -17;
            }
        }
    }

    static class xt extends Observable<cw> {
        xt() {
        }

        public void j() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((cw) ((Observable) this).mObservers.get(size)).j();
            }
        }

        public void j(int i, int i2) {
            j(i, i2, null);
        }

        public void j(int i, int i2, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((cw) ((Observable) this).mObservers.get(size)).j(i, i2, obj);
            }
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private int jy(View view) {
        int id = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id = view.getId();
            }
        }
        return id;
    }

    void qv(View view) {
        up(view);
        List<qv> list = this.ya;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.ya.get(size).xt(view);
            }
        }
    }

    void vl(View view) {
        up(view);
        List<qv> list = this.ya;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.ya.get(size).j(view);
            }
        }
    }

    public void xt(ws wsVar) {
        List<ws> list = this.uq;
        if (list != null) {
            list.remove(wsVar);
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.ol = new w();
        this.up = new av();
        this.tl = new com.bytedance.sdk.component.widget.recycler.ws();
        this.oq = new Runnable() { // from class: com.bytedance.sdk.component.widget.recycler.RecyclerView.1
            @Override // java.lang.Runnable
            public void run() {
                RecyclerView recyclerView = RecyclerView.this;
                if (!recyclerView.mi || recyclerView.isLayoutRequested()) {
                    return;
                }
                RecyclerView recyclerView2 = RecyclerView.this;
                if (!recyclerView2.i) {
                    recyclerView2.requestLayout();
                } else if (recyclerView2.tj) {
                    recyclerView2.kt = true;
                } else {
                    recyclerView2.r();
                }
            }
        };
        this.qv = new Rect();
        this.hh = new Rect();
        this.vl = new RectF();
        this.av = new ArrayList<>();
        this.z = new ArrayList<>();
        this.f8105b = 0;
        this.v = false;
        this.x = false;
        this.sm = 0;
        this.xq = 0;
        this.k = new up();
        this.ch = new com.bytedance.sdk.component.widget.recycler.cw();
        this.aq = 0;
        this.rr = -1;
        this.uc = Float.MIN_VALUE;
        this.ri = Float.MIN_VALUE;
        this.ki = true;
        this.s = new f();
        this.l = r ? new r.j() : null;
        this.p = new kt();
        this.h = false;
        this.la = false;
        this.ik = new ae();
        this.gq = false;
        this.u = new int[2];
        this.qo = new int[2];
        this.rn = new int[2];
        this.ll = new int[2];
        this.wq = new int[2];
        this.uf = new ArrayList();
        this.oy = new Runnable() { // from class: com.bytedance.sdk.component.widget.recycler.RecyclerView.2
            @Override // java.lang.Runnable
            public void run() {
                m mVar = RecyclerView.this.ch;
                if (mVar != null) {
                    mVar.j();
                }
                RecyclerView.this.gq = false;
            }
        };
        this.yl = new ws.xt() { // from class: com.bytedance.sdk.component.widget.recycler.RecyclerView.3
            @Override // com.bytedance.sdk.component.widget.recycler.ws.xt
            public void cw(v vVar, m.xt xtVar, m.xt xtVar2) {
                vVar.j(false);
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.v) {
                    if (recyclerView.ch.j(vVar, vVar, xtVar, xtVar2)) {
                        RecyclerView.this.az();
                    }
                } else if (recyclerView.ch.cw(vVar, xtVar, xtVar2)) {
                    RecyclerView.this.az();
                }
            }

            @Override // com.bytedance.sdk.component.widget.recycler.ws.xt
            public void j(v vVar, m.xt xtVar, m.xt xtVar2) {
                RecyclerView.this.up.cw(vVar);
                RecyclerView.this.xt(vVar, xtVar, xtVar2);
            }

            @Override // com.bytedance.sdk.component.widget.recycler.ws.xt
            public void xt(v vVar, m.xt xtVar, m.xt xtVar2) {
                RecyclerView.this.j(vVar, xtVar, xtVar2);
            }

            @Override // com.bytedance.sdk.component.widget.recycler.ws.xt
            public void j(v vVar) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.ws.j(vVar.j, recyclerView.up);
            }
        };
        if (attributeSet != null) {
            try {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, gx, i2, 0);
                this.g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.vl.j(e);
            }
        } else {
            this.g = true;
        }
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.xp = viewConfiguration.getScaledTouchSlop();
        this.uc = com.bytedance.sdk.component.widget.recycler.j.cw.ae.j(viewConfiguration, context);
        this.ri = com.bytedance.sdk.component.widget.recycler.j.cw.ae.xt(viewConfiguration, context);
        this.y = viewConfiguration.getScaledMinimumFlingVelocity();
        this.nt = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.ch.j(this.ik);
        xt();
        ch();
        x();
        if (com.bytedance.sdk.component.widget.recycler.j.cw.ae.xt(this) == 0) {
            com.bytedance.sdk.component.widget.recycler.j.cw.ae.j(this, 1);
        }
        this.qb = (AccessibilityManager) getContext().getSystemService("accessibility");
        try {
            if (attributeSet != null) {
                setDescendantFocusability(262144);
            } else {
                setDescendantFocusability(262144);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
        setNestedScrollingEnabled(true);
    }

    void m(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int iCw = this.ae.cw();
        if (i2 < i3) {
            i6 = -1;
            i5 = i2;
            i4 = i3;
        } else {
            i4 = i2;
            i5 = i3;
            i6 = 1;
        }
        for (int i8 = 0; i8 < iCw; i8++) {
            v vVarUp = up(this.ae.r(i8));
            if (vVarUp != null && (i7 = vVarUp.cw) >= i5 && i7 <= i4) {
                if (i7 == i2) {
                    vVarUp.j(i3 - i2, false);
                } else {
                    vVarUp.j(i6, false);
                }
                this.p.m = true;
            }
        }
        this.up.j(i2, i3);
        requestLayout();
    }

    public static abstract class mi {
        private g cw;
        private View m;
        private boolean r;
        private boolean tl;
        private boolean up;
        private RecyclerView xt;
        private int j = -1;
        private final j ae = new j(0, 0);

        public static class j {
            private int ae;
            private int cw;
            private int j;
            private boolean m;
            private int r;
            private Interpolator up;
            private int xt;

            public j(int i, int i2) {
                this(i, i2, Integer.MIN_VALUE, null);
            }

            private void xt() {
                if (this.up != null && this.cw <= 0) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.cw <= 0) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            public void j(int i) {
                this.r = i;
            }

            public void update(int i, int i2, int i3, Interpolator interpolator) {
                this.j = i;
                this.xt = i2;
                this.cw = i3;
                this.up = interpolator;
                this.m = true;
            }

            public j(int i, int i2, int i3, Interpolator interpolator) {
                this.r = -1;
                this.m = false;
                this.ae = 0;
                this.j = i;
                this.xt = i2;
                this.cw = i3;
                this.up = interpolator;
            }

            boolean j() {
                return this.r >= 0;
            }

            void j(RecyclerView recyclerView) {
                int i = this.r;
                if (i >= 0) {
                    this.r = -1;
                    recyclerView.j(i);
                    this.m = false;
                    return;
                }
                if (this.m) {
                    xt();
                    Interpolator interpolator = this.up;
                    if (interpolator == null) {
                        int i2 = this.cw;
                        if (i2 == Integer.MIN_VALUE) {
                            recyclerView.s.xt(this.j, this.xt);
                        } else {
                            recyclerView.s.j(this.j, this.xt, i2);
                        }
                    } else {
                        recyclerView.s.j(this.j, this.xt, this.cw, interpolator);
                    }
                    int i3 = this.ae + 1;
                    this.ae = i3;
                    if (i3 > 10) {
                        com.bytedance.sdk.component.utils.vl.r("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.m = false;
                    return;
                }
                this.ae = 0;
            }
        }

        public interface xt {
            PointF cw(int i);
        }

        public boolean ae() {
            return this.up;
        }

        public void cw(int i) {
            this.j = i;
        }

        public int g() {
            return this.xt.ws.mi();
        }

        protected abstract void j();

        protected abstract void j(int i, int i2, kt ktVar, j jVar);

        protected abstract void j(View view, kt ktVar, j jVar);

        void j(RecyclerView recyclerView, g gVar) {
            if (this.tl) {
                com.bytedance.sdk.component.utils.vl.xt("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.xt = recyclerView;
            this.cw = gVar;
            int i = this.j;
            if (i == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.p.j = i;
            this.up = true;
            this.r = true;
            this.m = up(tl());
            this.xt.s.j();
            this.tl = true;
        }

        public boolean m() {
            return this.r;
        }

        public PointF r(int i) {
            Object objR = r();
            if (objR instanceof xt) {
                return ((xt) objR).cw(i);
            }
            com.bytedance.sdk.component.utils.vl.xt("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + xt.class.getCanonicalName());
            return null;
        }

        public int tl() {
            return this.j;
        }

        protected final void up() {
            if (this.up) {
                this.up = false;
                j();
                this.xt.p.j = -1;
                this.m = null;
                this.j = -1;
                this.r = false;
                this.cw.xt(this);
                this.cw = null;
                this.xt = null;
            }
        }

        protected void xt(View view) {
            if (j(view) == tl()) {
                this.m = view;
            }
        }

        public g r() {
            return this.cw;
        }

        public View up(int i) {
            return this.xt.ws.xt(i);
        }

        void j(int i, int i2) {
            PointF pointFR;
            RecyclerView recyclerView = this.xt;
            if (!this.up || this.j == -1 || recyclerView == null) {
                up();
            }
            if (this.r && this.m == null && this.cw != null && (pointFR = r(this.j)) != null) {
                float f = pointFR.x;
                if (f != 0.0f || pointFR.y != 0.0f) {
                    recyclerView.j((int) Math.signum(f), (int) Math.signum(pointFR.y), (int[]) null);
                }
            }
            this.r = false;
            View view = this.m;
            if (view != null) {
                if (j(view) == this.j) {
                    j(this.m, recyclerView.p, this.ae);
                    this.ae.j(recyclerView);
                    up();
                } else {
                    com.bytedance.sdk.component.utils.vl.r("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.m = null;
                }
            }
            if (this.up) {
                j(i, i2, recyclerView.p, this.ae);
                boolean zJ = this.ae.j();
                this.ae.j(recyclerView);
                if (zJ) {
                    if (this.up) {
                        this.r = true;
                        recyclerView.s.j();
                    } else {
                        up();
                    }
                }
            }
        }

        public int j(View view) {
            return this.xt.tl(view);
        }

        protected void j(PointF pointF) {
            float f = pointF.x;
            float f2 = pointF.y;
            float fSqrt = (float) Math.sqrt((f * f) + (f2 * f2));
            pointF.x /= fSqrt;
            pointF.y /= fSqrt;
        }
    }

    public static class oq extends ViewGroup.MarginLayoutParams {
        boolean cw;
        v j;
        boolean r;
        final Rect xt;

        public oq(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.xt = new Rect();
            this.cw = true;
            this.r = false;
        }

        public boolean cw() {
            return this.j.s();
        }

        public boolean j() {
            return this.j.ws();
        }

        public int r() {
            return this.j.r();
        }

        public boolean xt() {
            return this.j.i();
        }

        public oq(int i, int i2) {
            super(i, i2);
            this.xt = new Rect();
            this.cw = true;
            this.r = false;
        }

        public oq(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.xt = new Rect();
            this.cw = true;
            this.r = false;
        }

        public oq(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.xt = new Rect();
            this.cw = true;
            this.r = false;
        }

        public oq(oq oqVar) {
            super((ViewGroup.MarginLayoutParams) oqVar);
            this.xt = new Rect();
            this.cw = true;
            this.r = false;
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        g gVar = this.ws;
        if (gVar != null) {
            return gVar.j(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + j());
    }

    public void xt(int i2) {
        if (this.tj) {
            return;
        }
        g gVar = this.ws;
        if (gVar == null) {
            com.bytedance.sdk.component.utils.vl.r("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            gVar.j(this, this.p, i2);
        }
    }

    private class w extends cw {
        w() {
        }

        @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.cw
        public void j() {
            RecyclerView.this.j((String) null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.p.m = true;
            recyclerView.cw(true);
            if (RecyclerView.this.m.r()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        void xt() {
            if (RecyclerView.cw) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.w && recyclerView.i) {
                    com.bytedance.sdk.component.widget.recycler.j.cw.ae.j(recyclerView, recyclerView.oq);
                    return;
                }
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            recyclerView2.f = true;
            recyclerView2.requestLayout();
        }

        @Override // com.bytedance.sdk.component.widget.recycler.RecyclerView.cw
        public void j(int i, int i2, Object obj) {
            RecyclerView.this.j((String) null);
            if (RecyclerView.this.m.j(i, i2, obj)) {
                xt();
            }
        }
    }

    String j() {
        return " " + super.toString() + ", adapter:" + this.jy + ", layout:" + this.ws + ", context:" + getContext();
    }

    private void j(j jVar, boolean z, boolean z2) {
        j jVar2 = this.jy;
        if (jVar2 != null) {
            jVar2.xt(this.ol);
        }
        if (!z || z2) {
            cw();
        }
        this.m.j();
        j jVar3 = this.jy;
        this.jy = jVar;
        if (jVar != null) {
            jVar.j(this.ol);
        }
        this.up.j(jVar3, this.jy, z);
        this.p.m = true;
    }

    private boolean oq(int i2, int i3) {
        j(this.u);
        int[] iArr = this.u;
        return (iArr[0] == i2 && iArr[1] == i3) ? false : true;
    }

    void ae(int i2, int i3) {
        int iCw = this.ae.cw();
        for (int i4 = 0; i4 < iCw; i4++) {
            v vVarUp = up(this.ae.r(i4));
            if (vVarUp != null && !vVarUp.L_() && vVarUp.cw >= i2) {
                vVarUp.j(i3, false);
                this.p.m = true;
            }
        }
        this.up.xt(i2, i3);
        requestLayout();
    }

    Rect g(View view) {
        oq oqVar = (oq) view.getLayoutParams();
        if (!oqVar.cw) {
            return oqVar.xt;
        }
        if (this.p.j() && (oqVar.cw() || oqVar.j())) {
            return oqVar.xt;
        }
        Rect rect = oqVar.xt;
        rect.set(0, 0, 0, 0);
        int size = this.av.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.qv.set(0, 0, 0, 0);
            this.av.get(i2).j(this.qv, view, this, this.p);
            int i3 = rect.left;
            Rect rect2 = this.qv;
            rect.left = i3 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        oqVar.cw = false;
        return rect;
    }

    public int tl(View view) {
        v vVarUp = up(view);
        if (vVarUp != null) {
            return vVarUp.r();
        }
        return -1;
    }

    void cw(int i2, int i3) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.ff;
        if (edgeEffect == null || edgeEffect.isFinished() || i2 <= 0) {
            zIsFinished = false;
        } else {
            this.ff.onRelease();
            zIsFinished = this.ff.isFinished();
        }
        EdgeEffect edgeEffect2 = this.zz;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i2 < 0) {
            this.zz.onRelease();
            zIsFinished |= this.zz.isFinished();
        }
        EdgeEffect edgeEffect3 = this.ry;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i3 > 0) {
            this.ry.onRelease();
            zIsFinished |= this.ry.isFinished();
        }
        EdgeEffect edgeEffect4 = this.kc;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i3 < 0) {
            this.kc.onRelease();
            zIsFinished |= this.kc.isFinished();
        }
        if (zIsFinished) {
            com.bytedance.sdk.component.widget.recycler.j.cw.ae.cw(this);
        }
    }

    static RecyclerView oq(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            RecyclerView recyclerViewOq = oq(viewGroup.getChildAt(i2));
            if (recyclerViewOq != null) {
                return recyclerViewOq;
            }
        }
        return null;
    }

    void tl(int i2, int i3) {
        this.xq++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX, scrollY);
        ws wsVar = this.t;
        if (wsVar != null) {
            wsVar.j(this, i2, i3);
        }
        List<ws> list = this.uq;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.uq.get(size).j(this, i2, i3);
            }
        }
        this.xq--;
    }

    void up() {
        int i2 = this.f8105b + 1;
        this.f8105b = i2;
        if (i2 != 1 || this.tj) {
            return;
        }
        this.kt = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public boolean xt(int i2, int i3) {
        g gVar = this.ws;
        if (gVar == null) {
            com.bytedance.sdk.component.utils.vl.r("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.tj) {
            return false;
        }
        int iCw = gVar.cw();
        boolean zR = this.ws.r();
        if (iCw == 0 || Math.abs(i2) < this.y) {
            i2 = 0;
        }
        if (!zR || Math.abs(i3) < this.y) {
            i3 = 0;
        }
        if (i2 == 0 && i3 == 0) {
            return false;
        }
        float f2 = i2;
        float f3 = i3;
        if (!dispatchNestedPreFling(f2, f3)) {
            boolean z = iCw != 0 || zR;
            dispatchNestedFling(f2, f3, z);
            vl vlVar = this.im;
            if (vlVar != null && vlVar.j(i2, i3)) {
                return true;
            }
            if (z) {
                if (zR) {
                    iCw = (iCw == true ? 1 : 0) | 2;
                }
                g(iCw, 1);
                int i4 = this.nt;
                int iMax = Math.max(-i4, Math.min(i2, i4));
                int i5 = this.nt;
                this.s.j(iMax, Math.max(-i5, Math.min(i3, i5)));
                return true;
            }
        }
        return false;
    }

    @Deprecated
    public int m(View view) {
        return ae(view);
    }

    void up(int i2, int i3) {
        setMeasuredDimension(g.j(i2, getPaddingLeft() + getPaddingRight(), com.bytedance.sdk.component.widget.recycler.j.cw.ae.r(this)), g.j(i3, getPaddingTop() + getPaddingBottom(), com.bytedance.sdk.component.widget.recycler.j.cw.ae.up(this)));
    }

    public void m(int i2) {
        int iXt = this.ae.xt();
        for (int i3 = 0; i3 < iXt; i3++) {
            this.ae.xt(i3).offsetLeftAndRight(i2);
        }
    }

    public int ae(View view) {
        v vVarUp = up(view);
        if (vVarUp != null) {
            return vVarUp.up();
        }
        return -1;
    }

    static v up(View view) {
        if (view == null) {
            return null;
        }
        return ((oq) view.getLayoutParams()).j;
    }

    void ae(int i2) {
        g gVar = this.ws;
        if (gVar != null) {
            gVar.qv(i2);
        }
        ws wsVar = this.t;
        if (wsVar != null) {
            wsVar.j(this, i2);
        }
        List<ws> list = this.uq;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.uq.get(size).j(this, i2);
            }
        }
    }

    public void j(qv qvVar) {
        if (this.ya == null) {
            this.ya = new ArrayList();
        }
        this.ya.add(qvVar);
    }

    public void up(int i2) {
        int iXt = this.ae.xt();
        for (int i3 = 0; i3 < iXt; i3++) {
            this.ae.xt(i3).offsetTopAndBottom(i2);
        }
    }

    boolean j(View view) {
        up();
        boolean zM = this.ae.m(view);
        if (zM) {
            v vVarUp = up(view);
            this.up.cw(vVarUp);
            this.up.xt(vVarUp);
        }
        j(!zM);
        return zM;
    }

    public void tl(int i2) {
        getScrollingChildHelper().cw(i2);
    }

    void r(int i2, int i3) {
        if (i2 < 0) {
            ae();
            this.ff.onAbsorb(-i2);
        } else if (i2 > 0) {
            tl();
            this.zz.onAbsorb(i2);
        }
        if (i3 < 0) {
            g();
            this.ry.onAbsorb(-i3);
        } else if (i3 > 0) {
            oq();
            this.kc.onAbsorb(i3);
        }
        if (i2 == 0 && i3 == 0) {
            return;
        }
        com.bytedance.sdk.component.widget.recycler.j.cw.ae.cw(this);
    }

    private void cw(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.rr) {
            int i2 = actionIndex == 0 ? 1 : 0;
            this.rr = motionEvent.getPointerId(i2);
            int x = (int) (motionEvent.getX(i2) + 0.5f);
            this.wf = x;
            this.pz = x;
            int y = (int) (motionEvent.getY(i2) + 0.5f);
            this.ln = y;
            this.qa = y;
        }
    }

    public boolean g(int i2, int i3) {
        return getScrollingChildHelper().j(i2, i3);
    }

    private boolean xt(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (this.hl != null) {
            if (action != 0) {
                if (action == 3 || action == 1) {
                    this.hl = null;
                }
                return true;
            }
            this.hl = null;
        }
        if (action != 0) {
            int size = this.z.size();
            for (int i2 = 0; i2 < size; i2++) {
                jy jyVar = this.z.get(i2);
                if (jyVar.j(this, motionEvent)) {
                    this.hl = jyVar;
                    return true;
                }
            }
        }
        return false;
    }

    public boolean g(int i2) {
        return getScrollingChildHelper().j(i2);
    }

    public void j(tl tlVar, int i2) {
        g gVar = this.ws;
        if (gVar != null) {
            gVar.j("Cannot add item decoration during a scroll  or layout");
        }
        if (this.av.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i2 < 0) {
            this.av.add(tlVar);
        } else {
            this.av.add(i2, tlVar);
        }
        i();
        requestLayout();
    }

    void cw(boolean z) {
        this.x = z | this.x;
        this.v = true;
        kt();
    }

    public View cw(View view) {
        Object parent;
        while (true) {
            parent = view.getParent();
            if (parent == null || parent == this || !(parent instanceof View)) {
                break;
            }
            view = (View) parent;
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public v r(View view) {
        View viewCw = cw(view);
        if (viewCw == null) {
            return null;
        }
        return xt(viewCw);
    }

    public v cw(int i2) {
        return j(i2, false);
    }

    public v r(int i2) {
        v vVar = null;
        if (this.v) {
            return null;
        }
        int iCw = this.ae.cw();
        for (int i3 = 0; i3 < iCw; i3++) {
            v vVarUp = up(this.ae.r(i3));
            if (vVarUp != null && !vVarUp.i() && r(vVarUp) == i2) {
                if (!this.ae.cw(vVarUp.j)) {
                    return vVarUp;
                }
                vVar = vVarUp;
            }
        }
        return vVar;
    }

    void xt(boolean z) {
        int i2 = this.sm - 1;
        this.sm = i2;
        if (i2 <= 0) {
            this.sm = 0;
            if (z) {
                la();
                v();
            }
        }
    }

    static void cw(v vVar) {
        WeakReference<RecyclerView> weakReference = vVar.xt;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == vVar.j) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            vVar.xt = null;
        }
    }

    public void j(tl tlVar) {
        j(tlVar, -1);
    }

    public void j(ws wsVar) {
        if (this.uq == null) {
            this.uq = new ArrayList();
        }
        this.uq.add(wsVar);
    }

    void xt(v vVar, m.xt xtVar, m.xt xtVar2) {
        up(vVar);
        vVar.j(false);
        if (this.ch.j(vVar, xtVar, xtVar2)) {
            az();
        }
    }

    int r(v vVar) {
        if (vVar.j(524) || !vVar.av()) {
            return -1;
        }
        return this.m.cw(vVar.cw);
    }

    void j(int i2) {
        g gVar = this.ws;
        if (gVar != null) {
            gVar.r(i2);
            awakenScrollBars();
        }
    }

    boolean xt(v vVar) {
        m mVar = this.ch;
        return mVar == null || mVar.j(vVar, vVar.tj());
    }

    void j(int i2, int i3, int[] iArr) {
        up();
        vl();
        com.bytedance.sdk.component.widget.recycler.j.j.j.j("RV Scroll");
        j(this.p);
        int iJ = i2 != 0 ? this.ws.j(i2, this.up, this.p) : 0;
        int iXt = i3 != 0 ? this.ws.xt(i3, this.up, this.p) : 0;
        com.bytedance.sdk.component.widget.recycler.j.j.j.j();
        f();
        jy();
        j(false);
        if (iArr != null) {
            iArr[0] = iJ;
            iArr[1] = iXt;
        }
    }

    public v xt(View view) {
        ViewParent parent = view.getParent();
        if (parent != null && parent != this) {
            throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
        }
        return up(view);
    }

    boolean j(int i2, int i3, MotionEvent motionEvent) {
        int i4;
        int i5;
        int i6;
        int i7;
        r();
        if (this.jy != null) {
            j(i2, i3, this.wq);
            int[] iArr = this.wq;
            int i8 = iArr[0];
            int i9 = iArr[1];
            i5 = i9;
            i6 = i8;
            i7 = i2 - i8;
            i4 = i3 - i9;
        } else {
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
        }
        if (!this.av.isEmpty()) {
            invalidate();
        }
        int i10 = i4;
        if (j(i6, i5, i7, i4, this.qo, 0)) {
            int i11 = this.wf;
            int[] iArr2 = this.qo;
            int i12 = iArr2[0];
            this.wf = i11 - i12;
            int i13 = this.ln;
            int i14 = iArr2[1];
            this.ln = i13 - i14;
            if (motionEvent != null) {
                motionEvent.offsetLocation(i12, i14);
            }
            int[] iArr3 = this.ll;
            int i15 = iArr3[0];
            int[] iArr4 = this.qo;
            iArr3[0] = i15 + iArr4[0];
            iArr3[1] = iArr3[1] + iArr4[1];
        } else if (getOverScrollMode() != 2) {
            if (motionEvent != null && !com.bytedance.sdk.component.widget.recycler.j.cw.ae.j(motionEvent, 8194)) {
                j(motionEvent.getX(), i7, motionEvent.getY(), i10);
            }
            cw(i2, i3);
        }
        if (i6 != 0 || i5 != 0) {
            tl(i6, i5);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (i6 == 0 && i5 == 0) ? false : true;
    }

    void j(boolean z) {
        if (this.f8105b <= 0) {
            this.f8105b = 1;
        }
        if (!z && !this.tj) {
            this.kt = false;
        }
        if (this.f8105b == 1) {
            if (z && this.kt && !this.tj && this.ws != null && this.jy != null) {
                av();
            }
            if (!this.tj) {
                this.kt = false;
            }
        }
        this.f8105b--;
    }

    public void j(int i2, int i3) {
        j(i2, i3, (Interpolator) null);
    }

    public void j(int i2, int i3, Interpolator interpolator) {
        g gVar = this.ws;
        if (gVar == null) {
            com.bytedance.sdk.component.utils.vl.r("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.tj) {
            return;
        }
        if (!gVar.cw()) {
            i2 = 0;
        }
        if (!this.ws.r()) {
            i3 = 0;
        }
        if (i2 == 0 && i3 == 0) {
            return;
        }
        this.s.j(i2, i3, interpolator);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void j(float f2, float f3, float f4, float f5) {
        boolean z;
        boolean z2 = true;
        if (f3 < 0.0f) {
            ae();
            com.bytedance.sdk.component.widget.recycler.j.cw.j.j(this.ff, (-f3) / getWidth(), 1.0f - (f4 / getHeight()));
        } else {
            if (f3 <= 0.0f) {
                z = false;
                if (f5 >= 0.0f) {
                    g();
                    com.bytedance.sdk.component.widget.recycler.j.cw.j.j(this.ry, (-f5) / getHeight(), f2 / getWidth());
                } else if (f5 > 0.0f) {
                    oq();
                    com.bytedance.sdk.component.widget.recycler.j.cw.j.j(this.kc, f5 / getHeight(), 1.0f - (f2 / getWidth()));
                } else {
                    z2 = z;
                }
                if (z2 && f3 == 0.0f && f5 == 0.0f) {
                    return;
                }
                com.bytedance.sdk.component.widget.recycler.j.cw.ae.cw(this);
            }
            tl();
            com.bytedance.sdk.component.widget.recycler.j.cw.j.j(this.zz, f3 / getWidth(), f4 / getHeight());
        }
        z = true;
        if (f5 >= 0.0f) {
        }
        if (z2) {
        }
        com.bytedance.sdk.component.widget.recycler.j.cw.ae.cw(this);
    }

    public static <T> T j(T t) {
        t.getClass();
        return t;
    }

    private boolean j(View view, View view2, int i2) {
        int i3;
        if (view2 == null || view2 == this || cw(view2) == null) {
            return false;
        }
        if (view == null || cw(view) == null) {
            return true;
        }
        this.qv.set(0, 0, view.getWidth(), view.getHeight());
        this.hh.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.qv);
        offsetDescendantRectToMyCoords(view2, this.hh);
        byte b2 = -1;
        int i4 = this.ws.i() == 1 ? -1 : 1;
        Rect rect = this.qv;
        int i5 = rect.left;
        Rect rect2 = this.hh;
        int i6 = rect2.left;
        if ((i5 < i6 || rect.right <= i6) && rect.right < rect2.right) {
            i3 = 1;
        } else {
            int i7 = rect.right;
            int i8 = rect2.right;
            i3 = ((i7 > i8 || i5 >= i8) && i5 > i6) ? -1 : 0;
        }
        int i9 = rect.top;
        int i10 = rect2.top;
        if ((i9 < i10 || rect.bottom <= i10) && rect.bottom < rect2.bottom) {
            b2 = 1;
        } else {
            int i11 = rect.bottom;
            int i12 = rect2.bottom;
            if ((i11 <= i12 && i9 < i12) || i9 <= i10) {
                b2 = 0;
            }
        }
        if (i2 == 1) {
            return b2 < 0 || (b2 == 0 && i3 * i4 <= 0);
        }
        if (i2 == 2) {
            return b2 > 0 || (b2 == 0 && i3 * i4 >= 0);
        }
        if (i2 == 17) {
            return i3 < 0;
        }
        if (i2 == 33) {
            return b2 < 0;
        }
        if (i2 == 66) {
            return i3 > 0;
        }
        if (i2 == 130) {
            return b2 > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i2 + j());
    }

    private void j(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.qv.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof oq) {
            oq oqVar = (oq) layoutParams;
            if (!oqVar.cw) {
                Rect rect = oqVar.xt;
                Rect rect2 = this.qv;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.qv);
            offsetRectIntoDescendantCoords(view, this.qv);
        }
        this.ws.j(this, view, this.qv, !this.mi, view2 == null);
    }

    void j(String str) {
        if (ws()) {
            if (str == null) {
                throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + j());
            }
            throw new IllegalStateException(str);
        }
        if (this.xq > 0) {
            com.bytedance.sdk.component.utils.vl.xt("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(j()));
        }
    }

    private boolean j(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 3 || action == 0) {
            this.hl = null;
        }
        int size = this.z.size();
        for (int i2 = 0; i2 < size; i2++) {
            jy jyVar = this.z.get(i2);
            if (jyVar.j(this, motionEvent) && action != 3) {
                this.hl = jyVar;
                return true;
            }
        }
        return false;
    }

    final void j(kt ktVar) {
        if (getScrollState() == 2) {
            OverScroller overScroller = this.s.j;
            ktVar.az = overScroller.getFinalX() - overScroller.getCurrX();
            ktVar.av = overScroller.getFinalY() - overScroller.getCurrY();
        } else {
            ktVar.az = 0;
            ktVar.av = 0;
        }
    }

    private void j(long j2, v vVar, v vVar2) {
        int iXt = this.ae.xt();
        for (int i2 = 0; i2 < iXt; i2++) {
            v vVarUp = up(this.ae.xt(i2));
            if (vVarUp != vVar && j(vVarUp) == j2) {
                j jVar = this.jy;
                if (jVar != null && jVar.xt()) {
                    throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + vVarUp + " \n View Holder 2:" + vVar + j());
                }
                throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + vVarUp + " \n View Holder 2:" + vVar + j());
            }
        }
        com.bytedance.sdk.component.utils.vl.r("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + vVar2 + " cannot be found but it is necessary for " + vVar + j());
    }

    void j(v vVar, m.xt xtVar) {
        vVar.j(0, 8192);
        if (this.p.tl && vVar.s() && !vVar.i() && !vVar.L_()) {
            this.tl.j(j(vVar), vVar);
        }
        this.tl.j(vVar, xtVar);
    }

    private void j(int[] iArr) {
        int iXt = this.ae.xt();
        if (iXt == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i2 = Integer.MAX_VALUE;
        int i3 = Integer.MIN_VALUE;
        for (int i4 = 0; i4 < iXt; i4++) {
            v vVarUp = up(this.ae.xt(i4));
            if (!vVarUp.L_()) {
                int iR = vVarUp.r();
                if (iR < i2) {
                    i2 = iR;
                }
                if (iR > i3) {
                    i3 = iR;
                }
            }
        }
        iArr[0] = i2;
        iArr[1] = i3;
    }

    long j(v vVar) {
        return this.jy.xt() ? vVar.ae() : vVar.cw;
    }

    void j(v vVar, m.xt xtVar, m.xt xtVar2) {
        vVar.j(false);
        if (this.ch.xt(vVar, xtVar, xtVar2)) {
            az();
        }
    }

    private void j(v vVar, v vVar2, m.xt xtVar, m.xt xtVar2, boolean z, boolean z2) {
        vVar.j(false);
        if (z) {
            up(vVar);
        }
        if (vVar != vVar2) {
            if (z2) {
                up(vVar2);
            }
            vVar.tl = vVar2;
            up(vVar);
            this.up.cw(vVar);
            vVar2.j(false);
            vVar2.g = vVar;
        }
        if (this.ch.j(vVar, vVar2, xtVar, xtVar2)) {
            az();
        }
    }

    void j(int i2, int i3, boolean z) {
        int i4 = i2 + i3;
        int iCw = this.ae.cw();
        for (int i5 = 0; i5 < iCw; i5++) {
            v vVarUp = up(this.ae.r(i5));
            if (vVarUp != null && !vVarUp.L_()) {
                int i6 = vVarUp.cw;
                if (i6 >= i4) {
                    vVarUp.j(-i3, z);
                    this.p.m = true;
                } else if (i6 >= i2) {
                    vVarUp.j(i2 - 1, -i3, z);
                    this.p.m = true;
                }
            }
        }
        this.up.j(i2, i3, z);
        requestLayout();
    }

    void j(int i2, int i3, Object obj) {
        int i4;
        int iCw = this.ae.cw();
        int i5 = i2 + i3;
        for (int i6 = 0; i6 < iCw; i6++) {
            View viewR = this.ae.r(i6);
            v vVarUp = up(viewR);
            if (vVarUp != null && !vVarUp.L_() && (i4 = vVarUp.cw) >= i2 && i4 < i5) {
                vVarUp.xt(2);
                vVarUp.j(obj);
                ((oq) viewR.getLayoutParams()).cw = true;
            }
        }
        this.up.cw(i2, i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    v j(int i2, boolean z) {
        int iCw = this.ae.cw();
        v vVar = null;
        for (int i3 = 0; i3 < iCw; i3++) {
            v vVarUp = up(this.ae.r(i3));
            if (vVarUp != null && !vVarUp.i()) {
                if (z) {
                    if (vVarUp.cw != i2) {
                        continue;
                    } else {
                        if (!this.ae.cw(vVarUp.j)) {
                            return vVarUp;
                        }
                        vVar = vVarUp;
                    }
                } else if (vVarUp.r() != i2) {
                    continue;
                }
            }
        }
        return vVar;
    }

    public v j(long j2) {
        j jVar = this.jy;
        v vVar = null;
        if (jVar != null && jVar.xt()) {
            int iCw = this.ae.cw();
            for (int i2 = 0; i2 < iCw; i2++) {
                v vVarUp = up(this.ae.r(i2));
                if (vVarUp != null && !vVarUp.i() && vVarUp.ae() == j2) {
                    if (!this.ae.cw(vVarUp.j)) {
                        return vVarUp;
                    }
                    vVar = vVarUp;
                }
            }
        }
        return vVar;
    }

    static void j(View view, Rect rect) {
        oq oqVar = (oq) view.getLayoutParams();
        Rect rect2 = oqVar.xt;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) oqVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) oqVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) oqVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) oqVar).bottomMargin);
    }

    boolean j(v vVar, int i2) {
        if (ws()) {
            vVar.az = i2;
            this.uf.add(vVar);
            return false;
        }
        com.bytedance.sdk.component.widget.recycler.j.cw.ae.j(vVar.j, i2);
        return true;
    }

    public boolean j(int i2, int i3, int i4, int i5, int[] iArr, int i6) {
        return getScrollingChildHelper().j(i2, i3, i4, i5, iArr, i6);
    }

    public boolean j(int i2, int i3, int[] iArr, int[] iArr2, int i4) {
        return getScrollingChildHelper().j(i2, i3, iArr, iArr2, i4);
    }
}
